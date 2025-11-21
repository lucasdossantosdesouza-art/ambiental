package br.gov.ms.imasul.siriema.mb;


import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;

import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import org.primefaces.event.FileUploadEvent;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Named;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;

@Named
@ConversationScoped
public class AnaliseOutorgaMB extends BaseAnaliseOutorgaMB {

	private String numeroProcessoAAnexarPortaria;
	private Outorga outorgaAAnexarPortaria;
	private PortariaOutorga portariaAAnexarArquivo;

	@Resource(lookup = "java:app/data/root")
	private String dataDir = null;

	@PostConstruct
	public void postConstruct() {
		setDefaultPackage("/outorga/analise/");
	}

	public AnaliseOutorgaMB() {
		super();
	}

	@Override
	public String getDefaultPage() {
		return "/outorga/analise/default";
	}

	@Override
	public String viewAnalise() {
		setupPortariaOutorga();
		setIsEditPrazoVigencia(false);
		setEtapaAtualAnalise(null);
		setListParticipantes(processoAdministrativoBO.getProcessoAdministrativoParticipes(model));
		setListPareceres(processoAdministrativoBO.getParecerProcessoAdministrativos(model));
		setPessoaRequerente(processoAdministrativoBO.getRequerente(model));
		setListProcessoOutorgaDocumentos(processoOutorgaBO.getProcessoOutorgaDocumentos(model));
		setListDeclaracaoUsos(analiseOutorgaBO.findDeclaracaoUsosByProcessoOutorga(model));
		setDeclaracaoUsoAtual(getListDeclaracaoUsos().get(0));
		populaMapPessoaProcessoDocumento();
		carregaDocumentosProcesso(getListDocumentosComplementares());

		populaMapMemoriaCalculoEmpreendimento();
		populaMapMemoriaCalculoDisponibilidadeHidrica();
		populaMapMemoriaCalculoCaptacaoSuperficial();
		populaMapMemoriaCalculoBarramento();
		populaMapMemoriaCalculoLancamento();

		setupHistoricoAquifero(getDeclaracaoUsoAtual());
		setListDocumentosComplementares(processoAdministrativoDocumentoBO.findAllDocumentosComplementares(model));

		return getDefaultPackage() + "analise?faces-redirect=true";
	}

	@Override
	public void populaListaDePaginas() {
		setPaginas(getEtapas());
	}

	@Override
	protected void criarEtapaAnaliseTecnica(int indice) {
		setEtapaAtualAnalise(EtapaAnaliseTecnicaOutorga.values()[indice]);
	}

	@Override
	public void populaBreadCrumb() {
		if (getBreadCrumb() == null || getBreadCrumb().isEmpty()) {
			setBreadCrumb(getEtapasValues());
		}
	}

	@Override
	public String getPapeisOfPessoaFromProcesso(Pessoa participe) {
		return processoAdministrativoParticipeBO.getPapeisOfPessoaFromProcesso(participe, model);
	}

	@Override
	protected List<String> getEtapas() {
		return Arrays.asList(EtapaAnaliseTecnicaOutorga.getNomesDasConstantesFormatados());
	}

	@Override
	protected List<String> getEtapasValues() {
		return Arrays.asList(EtapaAnaliseTecnicaOutorga.getValores());
	}

	@Override
	protected EnumSet<EtapaAnaliseTecnicaOutorga> getEtapasValuesSet() {
		return EnumSet.copyOf(Arrays.asList(getEtapasValuesArray()));
	}

	@Override
	protected EtapaAnaliseTecnicaOutorga[] getEtapasValuesArray() {
		return EtapaAnaliseTecnicaOutorga.values();
	}

	@Override
	protected EnumSet<EtapaAnaliseTecnicaOutorga> getEtapasAnaliseTecnicaValuesSet() {
		return EnumSet.of(EtapaAnaliseTecnicaOutorga.ANALISE_DO_EMPREENDIMENTO, EtapaAnaliseTecnicaOutorga.DISPONIBILIDADE_HIDRICA, EtapaAnaliseTecnicaOutorga.DOCUMENTACAO);
	}


	@Override
	public String viewDetail() {

		if (model == null) {
			facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}

		setListDeclaracaoUsos(analiseOutorgaBO.findDeclaracaoUsosByProcessoOutorga(model));
		setListParticipantes(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model));
		getListOficioPendencia().clear();
		setListOficioPendencia(oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(this.model, EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.CANCELADO)));
		populaMapPessoaProcessoDocumento();
		carregaDocumentosProcesso(getListDocumentosComplementares());
		carregaTransferenciasProcessoOutorga();

		List<Pessoa> pessoas = processoAdministrativoBO.getRequerentes(model);
		if (pessoas != null && pessoas.size() > 0) {
			setPessoaRequerente(pessoas.get(0));
		}
		populaMapMemoriaCalculoEmpreendimento();
		populaMapMemoriaCalculoDisponibilidadeHidrica();
		populaMapMemoriaCalculoCaptacaoSuperficial();
		populaMapMemoriaCalculoBarramento();
		populaMapMemoriaCalculoLancamento();
		setListDocumentosComplementares(processoAdministrativoDocumentoBO.findAllDocumentosComplementares(this.model));

		getNotificacoesPendencia().clear();

		for (ProcessoAdministrativoPendencia pendencia : processoAdministrativoBO.getPendenciasByProcessos(model)) {
			if (pendencia.getOficio() == null) {
				getNotificacoesPendencia().add(pendencia);
			}
		}

		setListHistoricoBlockchainAnaliseTecnicaOutorga(analiseOutorgaBO.recuperaHistoricoBlockchainAnaliseTecnicaOutorga(model.getId()));
		setListHistoricoBlockchainProcessoOutorga(analiseOutorgaBO.recuperaHistoricoBlockchainProcessoOutorga(model.getId()));
		setListHistoricoBlockchainProcessoOutorgaDocumento(analiseOutorgaBO.recuperaHistoricoBlockchainProcessoOutorgaDocumento(model.getId()));
		setUrlBlockchainQRCode(HostClient.HOST_URL_BLOCKCHAIN+"qrcode?offchain_hash=");

		return getViewDetail();
	}

	public String viewAnexarPortaria() {
		beginConversation();
		return "/outorga/analise/anexarportaria?faces-redirect=true";
	}

	public String concluirAnaliseDeOutorga() {
		try {
			validacaoUtil.assertRequired(getTramitacao().getEtapa(), "Próxima Etapa - Preenchimento Obrigatório.");
			validacaoUtil.assertRequired(getTramitacao().getCentroInformacao(), "Próximo Setor - Preenchimento Obrigatório.");

			if (getTramitacao().getEtapa() != null && getTramitacao().getEtapa().getTipoEncaminhamento().equals(TipoEncaminhamentoEtapa.ENCAMINHAMENTO_OBRIGATORIO))
				validacaoUtil.assertRequired(getTramitacao().getTecnico(), "Próximo Responsável - Preenchimento Obrigatório.");

			if (!validacaoUtil.isValid()) {
				return null;
			}
			if (!analiseOutorgaBO.validaPendenciasNaConclusao(model)) {
				facesUtil.addErrorMessage(null, "Não é possível concluir a análise técnica desse Processo de Outorga, pois ainda existem pendências em aberto.");
				return null;
			}

			if (getIsEditPrazoVigencia()) {
				facesUtil.addErrorMessage(null, "Visualize o rascunho da Portaria de Outorga antes de concluir a análise.");
				return null;
			}

			PortariaOutorga portaria = portariaOutorgaBO.findBySituacaoAndProcessoOutorga(model, SituacaoPortariaOutorga.RASCUNHO);
			if (portaria == null) {
				facesUtil.addErrorMessage(null, "Visualize o rascunho da Portaria de Outorga antes de concluir a análise.");
				return null;
			}

			boolean isDeferido = validaDeferimento();
			boolean isOutorgaDeferida = SituacaoOutorga.DEFERIDO.equals(model.getSituacaoOutorga());

			if (isDeferido && !isOutorgaDeferida && !possuiProcessoOutorgaPreRequisito()) {
				analiseOutorgaBO.atualizaDebitoAquifero(model, getMemoriaCalculoDisponibilidadeHidricaMap());
			}

			analiseOutorgaBO.concluirAnaliseTecnicaOutorga(model, getTramitacao(), getTecnico(), getAnaliseTecnica(), true, isDeferido);

			setAnaliseTecnica(new AnaliseTecnicaOutorga());

			setEtapaAtualAnalise(null);

			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addInfoMessage(null, "Operação realizada com sucesso.");

			return viewDefaultRedirect();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao concluir a Analise de Outorga. Favor entrar em contato com o suporte.");
			return null;
		}
	}

	public boolean isTecnico(){
		return security.getProfile().equals(TipoPessoa.TECNICO);
	}

	public boolean hasEtapaAtualCAT() {
		if (model != null && model.getTramitacaoAtual() != null &&
				(TipoEtapa.ARQUIVO_DEFERIDO.equals(model.getTramitacaoAtual().getEtapa().getTipo())
				|| (TipoEtapa.ARQUIVO_INDEFERIDO.equals(model.getTramitacaoAtual().getEtapa().getTipo()))
				&& (SituacaoOutorga.DEFERIDO.equals(model.getSituacaoOutorga()))
				|| (SituacaoOutorga.INDEFERIDO.equals(model.getSituacaoOutorga())))) {
			return true;
		} else {
			return false;
		}
	}

	public StreamedContent downloadArquivoPortariaDigitalizada(PortariaOutorga portariaOutorga) {
		try {
			portariaOutorgaBO.geraCodigoSeguranca(portariaOutorga);
			byte[] pdfAssinado = findPdfAssinado(portariaOutorga);
			InputStream stream = null;
			if(pdfAssinado != null) {
				stream = new ByteArrayInputStream(pdfAssinado);
			} else {
				stream = new FileInputStream(dataDir + portariaOutorga.getArquivo());
			}

			return new DefaultStreamedContent(stream, "application/pdf", model.getNumero() + ".pdf");
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Erro ao fazer o download da portaria digitalizada, arquivo não encontrado!");
			return null;
		}
	}

	public boolean isRenderedDownloadPortariaDigitalizada(PortariaOutorga portariaOutorga){
		return ((isTecnico() && portariaOutorga.getArquivo() != null) || (!isTecnico() && portariaOutorga.getArquivo() != null && hasEtapaAtualCAT()));
	}

	public boolean isRenderedEmitirPortariaOutorga(PortariaOutorga portaria){
		return ((isTecnico() && SituacaoPortariaOutorga.EMITIDA.equals(portaria.getSituacao())) || (isTecnico() && SituacaoPortariaOutorga.VENCIDA.equals(portaria.getSituacao())));
	}

	public void searchProcessoAnexarPortaria() {
		try {
			Outorga outorga = analiseOutorgaBO.findProcessoOutorgaDeferidoParaAnexarPortariaByNumero(getNumeroProcessoAAnexarPortaria());

			if (outorga == null) {
				facesUtil.addWarningMessage("componentMessages", "Este processo não se encontra Arquivado na CAT.");
				limparProcessoAAnexarPortaria();
			} else {
				PortariaOutorga portariaEmitida = getPortariaEmitida(outorga);
				if (portariaEmitida == null) {
					facesUtil.addWarningMessage("componentMessages", "O Processo informado não possui Portaria de Outorga com situação \"Emitida\".");
					limparProcessoAAnexarPortaria();
				} else {
					setOutorgaAAnexarPortaria(outorga);
					setPortariaAAnexarArquivo(portariaEmitida);
					setNumeroProcessoAAnexarPortaria(null);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, e.getMessage());
		}

	}

	public void limparProcessoAAnexarPortaria() {
		setNumeroProcessoAAnexarPortaria(null);
		setOutorgaAAnexarPortaria(null);
		setPortariaAAnexarArquivo(null);
	}

	public boolean isProcessoEPortariaAAnexarEncontratos() {
		return (getOutorgaAAnexarPortaria() != null && getPortariaAAnexarArquivo() != null);
	}

	public String getArquivoPortariaDigitalizadaAnexada() {
		if (getPortariaAAnexarArquivo() != null && getPortariaAAnexarArquivo().getArquivo() != null) {
			return getPortariaAAnexarArquivo().getArquivo();
		}
		return null;
	}

	public void uploadAnexarPortariaAssinadaDigitalizada(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			uploadPortariaAssinadaDigitalizada(event, getPortariaAAnexarArquivo());
		}
	}

	public String getNumeroProcessoAAnexarPortaria() {
		return numeroProcessoAAnexarPortaria;
	}

	public void setNumeroProcessoAAnexarPortaria(String numeroProcessoAAnexarPortaria) {
		this.numeroProcessoAAnexarPortaria = numeroProcessoAAnexarPortaria;
	}

	public Outorga getOutorgaAAnexarPortaria() {
		return outorgaAAnexarPortaria;
	}

	public void setOutorgaAAnexarPortaria(Outorga outorgaAAnexarPortaria) {
		this.outorgaAAnexarPortaria = outorgaAAnexarPortaria;
	}

	public PortariaOutorga getPortariaAAnexarArquivo() {
		return portariaAAnexarArquivo;
	}

	public void setPortariaAAnexarArquivo(PortariaOutorga portariaAAnexarArquivo) {
		this.portariaAAnexarArquivo = portariaAAnexarArquivo;
	}

	@Override
	public String tramitarProcesso() {
		try {
			validacaoUtil.assertRequired(getTramitacao().getEtapa(), "Próxima Etapa - Preenchimento Obrigatório.");
			validacaoUtil.assertRequired(getTramitacao().getCentroInformacao(), "Próximo Setor - Preenchimento Obrigatório.");
			validacaoUtil.assertRequired(getTramitacao().getComentario(), "Texto - Preenchimento Obrigatório.");
			validacaoUtil.assertRequired(getTramitacao().getPublico(), "Deseja exibir o seu Parecer para os Partícipes do Processo? - Preenchimento Obrigatório.");

			if (getTramitacao().getEtapa() != null && getTramitacao().getEtapa().getTipoEncaminhamento().equals(TipoEncaminhamentoEtapa.ENCAMINHAMENTO_OBRIGATORIO))
				validacaoUtil.assertRequired(getTramitacao().getTecnico(), "Próximo Responsável - Preenchimento Obrigatório.");

			if (!validacaoUtil.isValid()) {
				return null;
			}

			analiseOutorgaBO.validarSePortariaFoiEmitida(getTramitacao(), this.model);
			analiseOutorgaBO.validarSePortariaAssinadaEDigitalizadaFoiAnexada(getTramitacao(), this.model);

			analiseOutorgaBO.tramitar(getTramitacao(), this.model);
			setTramitacao(model.getTramitacaoAtual());

			validarSaldoAquiferoEntrega();

			model.setPortariasOutorga(getListPortariasOutorgaByProcessoOutorga());
			model.setOutorgaDeclaracoesUso(analiseOutorgaBO.findProcessoOutorgaDeclaracaoUsosByProcessoOutorga(model));

			analiseOutorgaBO.alterarSituacaoDURHsParaOutorgado(this.model);

			return viewDefaultRedirect();

		} catch (Exception ex) {
			facesUtil.addErrorMessage(null, ex.getMessage());
			return null;
		}
	}
}