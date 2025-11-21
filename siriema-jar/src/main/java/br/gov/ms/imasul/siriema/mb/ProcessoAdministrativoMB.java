package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.SortOrder;
import org.primefaces.model.chart.CartesianChartModel;
import org.primefaces.model.chart.ChartSeries;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.ICentroInformacaoBO;
import br.gov.ms.imasul.siriema.bo.IEtapaBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IProcessoAdministrativoBO;
import br.gov.ms.imasul.siriema.bo.ITramitacaoBO;
import br.gov.ms.imasul.siriema.bo.PapelBO;
import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.SituacaoProcesso;
import br.gov.ms.imasul.siriema.domain.SituacaoProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.domain.SituacaoTramitacao;
import br.gov.ms.imasul.siriema.domain.TipoEncaminhamentoEtapa;
import br.gov.ms.imasul.siriema.domain.TipoParecer;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.Etapa;
import br.gov.ms.imasul.siriema.entity.IPessoa;
import br.gov.ms.imasul.siriema.entity.Papel;
import br.gov.ms.imasul.siriema.entity.ParecerProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.imasul.siriema.entity.Tramitacao;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

@Named
@ConversationScoped
public class ProcessoAdministrativoMB extends BaseMB<ProcessoAdministrativo> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IProcessoAdministrativoBO processoAdministrativoBO;
	@EJB IEtapaBO etapaBO;
	@EJB IBaseBO<ProcessoAdministrativoPendencia> processoAdministrativoPendenciaBO;
	@EJB IPessoaBO pessoaBO;
	@Inject PapelBO papelBO;
	@EJB ICentroInformacaoBO centroInformacaoBO;
	@EJB ITramitacaoBO tramitacaoBO;
 	@EJB IBaseBO<ProcessoAdministrativoDocumento> processoAdministrativoDocumentoBO;
	
	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;
	@Inject UploadMB uploadMB;
	@Inject SecurityMB securityMB;
	@EJB IBaseBO<ParecerProcessoAdministrativo> parecerProcessoAdministrativoBO;
	
	/*Constantes que definem os botões da caixa de entrada de processos*/
	private static final int MINHA_PAUTA = 0;
	private static final int CAIXA_ENTRADA = 1;
	private static final int CAIXA_SAIDA = 2;
	private static final int CAIXA_ENTRADA_CI = 3;
	
	/*Constantes que definem os botões da analise de tramitações*/
	private static final String ACEITO = "0";
	private static final String PENDENTE = "1";
	private static final String RECUSADO = "2";
	private static final String RETIDO = "3";
	
	private int checkCaixaProcesso;
	private List<String> botoesTramitacao = new ArrayList<>();
			
	private String numeroDocumentoPessoa = "";
	private Pessoa participe;
	private String nomeParticipe = "";
	private String tipoDeIdentificacaoPessoa = "cpf";
	
	private ProcessoAdministrativoParticipe processoAdministrativoParticipe = new ProcessoAdministrativoParticipe();
	private List<ProcessoAdministrativoParticipe> listProcessoAdministrativoParticipes = new ArrayList<>();
	
	/*Pendencia do ProcessoAdministrativo*/
	private ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
	private ProcessoAdministrativoPendencia pendenciaSelected = new ProcessoAdministrativoPendencia();
	private boolean enviarPendenciaPorEmail = false;
	
	private Papel papel = new Papel();
	
	private boolean editar = false;
	private boolean cancelarPendencia = false;
	private boolean resolverPendencia = false;
	private boolean isSearching = false;
	
	private String arquivo;
	private String numeroProcesso;
	private String justificativaCancelamento;
	
	private Tramitacao tramitacao = new Tramitacao();
	private List<Tramitacao> listTramitacaoEncaminhamento = new ArrayList<Tramitacao>();
	private List<Tramitacao> listTramitacaoParaCancelarEncaminhamento = new ArrayList<Tramitacao>();
	private List<Tramitacao> listTramitacaoParaAceiteRecusa = new ArrayList<Tramitacao>();
	
	private ParecerProcessoAdministrativo parecer = new ParecerProcessoAdministrativo();
	private ParecerProcessoAdministrativo parecerSelected = new ParecerProcessoAdministrativo();
	private List<ParecerProcessoAdministrativo> listPareceres = new ArrayList<ParecerProcessoAdministrativo>();
	
	private ProcessoAdministrativoDocumento documento = new ProcessoAdministrativoDocumento();
	private ProcessoAdministrativoDocumento documentoSelected = new ProcessoAdministrativoDocumento();
	private List<ProcessoAdministrativoDocumento> documentos = new ArrayList<ProcessoAdministrativoDocumento>();
	
	private List<Etapa> listEtapasParaEncaminhamento = new ArrayList<Etapa>();
	private List<CentroInformacao> listCentroInformacaoParaEncaminhamento = new ArrayList<CentroInformacao>();
	private List<PessoaFisica> listTecnicoParaEncaminhamento = new ArrayList<PessoaFisica>();
	private Boolean aceitaProcesso;
	
	private boolean mostraChartTela;
	
	public boolean getMostraChartTela() {
		return mostraChartTela;
	}

	public void setMostraChartTela(boolean mostraChartTela) {
		this.mostraChartTela = mostraChartTela;
	}
	
	public void carregaMostraChartTela(boolean mostra){
		this.mostraChartTela = mostra;
	}

	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<ProcessoAdministrativo>(){
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<ProcessoAdministrativo> load(int startingAt,
					int maxPerPage, String sortField, SortOrder sortOrder,
					Map<String, String> filters) {
				
				if(!isSearching){
					if(checkCaixaProcesso == MINHA_PAUTA){
						datasource = processoAdministrativoBO.findAllProcessosAceite(getTecnico(), startingAt, maxPerPage);
						setRowCount(processoAdministrativoBO.findAllProcessosAceite(getTecnico()).size());
					}else if(checkCaixaProcesso == CAIXA_ENTRADA){
						datasource = processoAdministrativoBO.findAllProcessosNaoAceite(getTecnico(), startingAt, maxPerPage);
						setRowCount(processoAdministrativoBO.findAllProcessosNaoAceite(getTecnico()).size());
					}else if(checkCaixaProcesso == CAIXA_SAIDA){
						datasource = processoAdministrativoBO.findAllProcessosEncaminhados(getTecnico(), startingAt, maxPerPage);
						setRowCount(processoAdministrativoBO.findAllProcessosEncaminhados(getTecnico()).size());
					}else if(checkCaixaProcesso == CAIXA_ENTRADA_CI){
						datasource = processoAdministrativoBO.findAllProcessosPendentesCI(getTecnico().getPropriedadesTecnico().getCentroInformacao(), startingAt, maxPerPage);
						setRowCount(processoAdministrativoBO.findAllProcessosPendentesCI(getTecnico().getPropriedadesTecnico().getCentroInformacao()).size());
					}
				}else{
					datasource = processoAdministrativoBO.findAllByFilters(getFilters(), startingAt, maxPerPage);
					setRowCount(processoAdministrativoBO.findAllByFilters(getFilters()).size());
					isSearching = false;
				}
				return datasource;
			}
		};
	}
	
	@Override
	public String search() {
		if (!filters.isEmpty()) {
			isSearching = true;
			beginConversation();
			
			try {
				if(participe != null){
					filters.put("pessoa", participe);
				}
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}
	
	public List<Etapa> getListEtapa(){
		List<Etapa> etapas = etapaBO.findAll(Etapa.class);
	
		Collections.sort(etapas, new Comparator<Etapa>() {			
			@Override
			public int compare(Etapa o1, Etapa o2) {
				return o1.getNome().compareToIgnoreCase(o2.getNome());
			}
		});
		
		return etapas;
	}
	
	public void autoCompleteParticipe(){
		if(this.getNumeroDocumentoPessoa() != null){
			if(this.getNumeroDocumentoPessoa().length() >= 14 || this.getNumeroDocumentoPessoa().length() <= 18){
				Pessoa pessoa = pessoaBO.findByDocumento(this.getNumeroDocumentoPessoa());
				if(pessoa != null){
					this.setParticipe(pessoa);
				}else{
					this.facesUtil.addWarningMessage(null, "Nenhuma pessoa encontrada com o número de documento informado.");
				}
			}
		}else{
			this.facesUtil.addWarningMessage(null, "Número do documento não foi informado.");
		}
	}
	
	@Override
	public void clearFilters() {
		this.setParticipe(null);
		this.setNomeParticipe(null);
		this.setNumeroDocumentoPessoa(null);
		super.clearFilters();
	}
	
	public List<Papel> getListPapelSemPapelRequerente(){
		List<Papel> listPapel = new ArrayList<>();
		listPapel = papelBO.findAll(Papel.class);
		Iterator<Papel> iterator = listPapel.iterator();
		while (iterator.hasNext()) {
			Papel papel = iterator.next();		
			if(papel.getCodigo().contains("requerente")){
				iterator.remove();
			}
		}
		return listPapel;
	}
	
	public String viewTelaAnalisarProcesso(){
		if(model == null){
			facesUtil.addErrorMessage(null, "Favor Selecionar um processo para esta operação.");
			return null;
		}
		
		if(!model.getSituacaoProcesso().equals(SituacaoProcesso.ATIVO)){
			throw new SGIErrorException("Somente processos ATIVOS podem ser analisados.");
		}
		
		beginConversation();
		return viewTelaAnalise();
	}
	
	public String viewTelaAnalise(){
		return "analise?faces-redirect=true";
	}
	
	public String viewTelaAnalisePessoas(){
		listProcessoAdministrativoParticipes.clear();
		listProcessoAdministrativoParticipes.addAll(model.getProcessoAdministrativoParticipes());
		return "analisepessoas?faces-redirect=true";
	}
	
	public String viewTelaAnaliseTramitacao(){
		return "analisetramitacao?faces-redirect=true";
	}
	
	public String viewTelaPendencias(){
		return "analisependencia?faces-redirect=true";
	} 
	
	public String viewTelaPareceres(){
		listPareceres.clear();
		listPareceres.addAll(processoAdministrativoBO.getParecerProcessoAdministrativos(model));
		return "analisepareceres?faces-redirect=true";
	} 
	
	public String viewTelaAnaliseDocumentos(){
		documentos.clear();
		documentos.addAll(processoAdministrativoBO.getProcessoAdministrativoDocumentos(model));
		return "analisedocumentos.xhtml?faces-redirect=true";
	}
	
	public String viewTelaFormarProcesso(){

		if(model == null){
			facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		
		if(!model.getSituacaoProcesso().equals(SituacaoProcesso.PRE_PROCESSO)){
			facesUtil.addErrorMessage(null, "Somente processos com situação PRÉ-PROCESSO podem ser formados.");
			return null;
		}
		setNumeroFromModel();
		beginConversation();
		return "formarprocesso?faces-redirect=true";
	}
	
	public String viewTelaReterProcesso(){
		
		if(model != null){
			if(model.getTramitacaoAtual().getTecnico().equals(getTecnico())){
				facesUtil.addErrorMessage(null,"Você já é o responsável pelo processo.");
				return null;
			}
		}
		
		setNumeroFromModel();
		beginConversation();
		return "reterprocesso?faces-redirect=true";
	}

	private void setNumeroFromModel() {
		if(model != null && model.getNumero() != null){
			numeroProcesso = model.getNumero();
		}
	}
	
	public String viewTelaEncaminharProcesso(){
		setNumeroFromModel();
		beginConversation();
		return "encaminharprocesso?faces-redirect=true";
	}
	
	public String viewTelaCancelarEncaminhamento(){
		setNumeroFromModel();
		beginConversation();
		return "cancelarencaminhamento?faces-redirect=true";
	}
	
	public String viewTelaAceiteRecusaProcesso(){
		if(model != null && podeEditarProcesso()){
			facesUtil.addErrorMessage(null, "Esse processo já se encontra em sua PAUTA.");
			return null;
		}else if(model != null){
			validaRegrasParaAceiteRecusa();
		}
		
		setNumeroFromModel();
		beginConversation();
		return "aceiterecusaprocesso?faces-redirect=true";
	}
	
	public boolean podeEditarProcesso(){
//		Tramitacao tramitacao = this.model.getTramitacaoAtual();
//		Tecnico tecnicoResponsavel = tramitacao.getTecnico();
//		return this.getTecnico().equals(tecnicoResponsavel);
		return true;
	}
	
	public boolean podeEditarDocumento(ProcessoAdministrativoDocumento documento){
		return getTecnico().equals(documento.getPessoa());
	}
	
	public void editarParticipeProcesso(ProcessoAdministrativoParticipe processoAdministrativoParticipe){
		try {
			this.setEditar(true);
			this.listProcessoAdministrativoParticipes.remove(processoAdministrativoParticipe);
			this.setPapel(processoAdministrativoParticipe.getPapel());
			this.setParticipe(processoAdministrativoParticipe.getPessoa());
			this.setNumeroDocumentoPessoa(participe.getNumeroIdentificacao());
			this.setNomeParticipe(participe.getNomeCompleto());
			boolean cpf = false;
			if(participe instanceof PessoaFisica){
				cpf = true;
			}
			tipoDeIdentificacaoPessoa = cpf ? "cpf" : "cnpj";
		} catch (SGIException e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao carregar os dados do Participe.");;
		}
	}
	
	public void cancelarEdicaoParticipeProcesso(){
		this.setEditar(false);
		this.setPapel(null);
		this.setParticipe(null);
		this.setNumeroDocumentoPessoa(null);
		this.setNomeParticipe(null);
		this.setTipoDeIdentificacaoPessoa("cpf");
		listProcessoAdministrativoParticipes = new ArrayList<>();
		this.listProcessoAdministrativoParticipes.addAll(model.getProcessoAdministrativoParticipes());
	}
	
	public void salvarParticipeDoProcesso(){
		this.validacaoUtil.assertRequired(participe, "Pessoa - Preenchimento Obrigatório.")
							.assertRequired(papel, "Papel - Preenchimento Obrigatório.");
		
		if(!validacaoUtil.isValid()){return;}
		
		try {
			for(ProcessoAdministrativoParticipe pap: model.getProcessoAdministrativoParticipes()){
				if(pap.getPessoa().equals(participe) && !isEditar()){
					facesUtil.addErrorMessage(null, "Uma pessoa não pode assumir dois Papéis no processo.");
					return;
				}
			}
			
			this.setEditar(false);
			ProcessoAdministrativoParticipe processoAdministrativoParticipe = new ProcessoAdministrativoParticipe(model,participe,papel); 
			listProcessoAdministrativoParticipes.add(processoAdministrativoParticipe);
			model = processoAdministrativoBO.save(model, listProcessoAdministrativoParticipes);
			this.cancelarEdicaoParticipeProcesso();
		} catch (SGIException e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao salvar o Participe.");
		}
	}
	
	public void removerProcessoAdministrativoParticipe(ProcessoAdministrativoParticipe processoAdministrativoParticipe){
		listProcessoAdministrativoParticipes = new ArrayList<>();
		model.getProcessoAdministrativoParticipes().remove(processoAdministrativoParticipe);
		listProcessoAdministrativoParticipes.addAll(model.getProcessoAdministrativoParticipes());
		model = processoAdministrativoBO.save(model);
	}
	
	

	public List<Tramitacao> getListTramitacao() {
		try {
			List<Tramitacao> listTramitacao = new ArrayList<>();
			if(botoesTramitacao != null){
				for(String botao : botoesTramitacao){
					if(botao.equalsIgnoreCase(ACEITO)){
						listTramitacao.addAll(processoAdministrativoBO.findAllProcessosAceitoNaTramitacao(model));
						ordenaListaPorDataAceite(listTramitacao);
					}else if(botao.equalsIgnoreCase(PENDENTE)){
						listTramitacao.addAll(processoAdministrativoBO.findAllProcessosPendenteNaTramitacao(model));
						ordenaListaPorDataSaida(listTramitacao);
					}else if(botao.equalsIgnoreCase(RECUSADO)){
						listTramitacao.addAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
						ordenaListaPorDataParecerRecusa(listTramitacao);
					}else if(botao.equalsIgnoreCase(RETIDO)){
						listTramitacao.addAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
						ordenaListaPorDataRetencao(listTramitacao);
					}
				}
				log.debug(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
				removeElementosDoBotaoNaoMarcado(listTramitacao);
			}
			
			return listTramitacao;
		} catch (SGIException e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao processar a Lista de Tramitações.");
		}
		return null;
	}

	private void ordenaListaPorDataParecerRecusa(List<Tramitacao> listTramitacao) {
		Collections.sort(listTramitacao, new Comparator<Tramitacao>() {
			@Override
			public int compare(Tramitacao o1, Tramitacao o2) {
				return o1.getParecerRecusa().compareTo(o2.getParecerRecusa());
			}
		});
	}

	private void ordenaListaPorDataRetencao(List<Tramitacao> listTramitacao) {
		Collections.sort(listTramitacao, new Comparator<Tramitacao>() {
			@Override
			public int compare(Tramitacao o1, Tramitacao o2) {
				return o1.getDataRetencao().compareTo(o2.getDataRetencao());
			}
		});
	}

	private void ordenaListaPorDataSaida(List<Tramitacao> listTramitacao) {
		Collections.sort(listTramitacao, new Comparator<Tramitacao>() {
			@Override
			public int compare(Tramitacao o1, Tramitacao o2) {
				return o1.getDataSaida().compareTo(o2.getDataSaida());
			}
		});
	}

	private void ordenaListaPorDataAceite(List<Tramitacao> listTramitacao) {
		Collections.sort(listTramitacao, new Comparator<Tramitacao>() {
			@Override
			public int compare(Tramitacao o1, Tramitacao o2) {
				return o1.getDataAceite().compareTo(o2.getDataAceite());
			}
		});
	}

	private void removeElementosDoBotaoNaoMarcado(
			List<Tramitacao> listTramitacao) {
		if(!botoesTramitacao.contains(ACEITO)){
			listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosAceitoNaTramitacao(model));
		}
		
		if(!botoesTramitacao.contains(PENDENTE)){
			listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosPendenteNaTramitacao(model));
		}
		
		if(!botoesTramitacao.contains(RECUSADO)){
			listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
		}
		
		if(!botoesTramitacao.contains(RETIDO)){
			listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosRetidoNaTramitacao(model));
		}
	}
	
	public void uploadOficio(FileUploadEvent event){
		try {
			pendencia.setArquivo(upload(event, pendencia.getArquivo()));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public void uploadDocumento(FileUploadEvent event){
		try {
			if(documento == null){
				documento = new ProcessoAdministrativoDocumento();
			}
			documento.setArquivo(upload(event, documento.getArquivo()));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	private String upload(FileUploadEvent event, String path) {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			if (path != null) {
				path = uploadMB.doUploadWithReplace(event, path);
			} else {
				path = uploadMB.doUpload(event);
			}
			return path;
		}
		return null;
	}
	
	public void salvarPendencia(){
		validacaoUtil.assertRequired(pendencia.getTitulo(), "Título - Preenchimento Obrigatório.")
						.assertRequired(pendencia.getArquivo(), "Oficio - Preenchimento Obrigatório.")
						.assertRequired(pendencia.getDescricao(), "Descrição - Preenchimento Obrigatório.");
		
		if(!validacaoUtil.isValid()){return;}
		
		this.removePendenciaFromModel();
		
		pendencia.setProcessoAdministrativo(model);
		
		if(!pendencia.isPersistent()){
			pendencia.setDataCriacao(new Date());
			pendencia.setResponsavelCriacao(this.getTecnico());
		}
		
		pendencia.setSituacao(SituacaoPendencia.ABERTA);
		pendencia = processoAdministrativoPendenciaBO.save(pendencia);
		
		if(enviarPendenciaPorEmail == true){
			this.enviaEmailAvisoPendencia();
		}
		
		model.getProcessoAdministrativoPendencias().add(pendencia);
		model = processoAdministrativoBO.save(model);
		pendencia = new ProcessoAdministrativoPendencia();
		this.setEditar(false);
	}
	
	private void removePendenciaFromModel() {
		if(pendencia.isPersistent()){
			if(!model.getProcessoAdministrativoPendencias().isEmpty()){
				Iterator<ProcessoAdministrativoPendencia> iterator = model.getProcessoAdministrativoPendencias().iterator();
				while(iterator.hasNext()){
					ProcessoAdministrativoPendencia pendencia = iterator.next();
					if(this.pendencia.getId().equals(pendencia.getId())){
						iterator.remove();
						break;
					}
				}
			}
		}
	}

	public void editarPendencia(){
		if(pendenciaSelected != null){
			
			if(pendenciaSelected.getSituacao().equals(SituacaoPendencia.RESOLVIDA)){
				facesUtil.addErrorMessage(null, "Não é permitido a edição de uma pendência com situação resolvida.");
				return;
			}
			
			if(pendenciaSelected.getSituacao().equals(SituacaoPendencia.CANCELADA)){
				facesUtil.addErrorMessage(null, "Não é permitido a edição de uma pendência com situação cancelada.");
				return;
			}
			
			if(!this.tecnicoPodeEditarPendencia(pendenciaSelected)){
				facesUtil.addErrorMessage(null, "A edição desta pendência não é permitida.");
				return;
			}
			
			this.setEditar(true);
			this.setPendencia(pendenciaSelected);
		}else{
			facesUtil.addErrorMessage(null, "Selecione um item para essa operação.");
			return;
		}
	}
	
	public void cancelarEdicaoPendencia(){
			this.setEditar(false);
			pendencia = new ProcessoAdministrativoPendencia();
			pendenciaSelected = null;
	}
	
	public void validaPendenciaAntesDeCancelar(){
		if(pendenciaSelected == null){
			facesUtil.addErrorMessage(null, "Favor selecionar um item para esta operação.");
			return;
		}
		
		if(!this.tecnicoPodeEditarPendencia(pendenciaSelected)){
			facesUtil.addErrorMessage(null, "O cancelamento desta pendência não é permitido.");
			return;
		}
		setCancelarPendencia(true);
		setResolverPendencia(false);
	}
	
	public void mudaSituacaoPendencia(SituacaoPendencia situacaoPendencia){
		if (pendenciaSelected != null && !pendenciaSelected.getSituacao().equals(situacaoPendencia)) {
			pendenciaSelected.setDataFinalizacao(new Date());
			pendenciaSelected.setSituacao(situacaoPendencia);
			pendenciaSelected = processoAdministrativoPendenciaBO.save(pendenciaSelected);
		}
	}
	
	public void cancelarPendencia(){
		if(pendenciaSelected != null && pendenciaSelected.getSituacao().equals(SituacaoPendencia.RESOLVIDA)){
			facesUtil.addErrorMessage(null, "Uma Pendência com situação resolvida não pode ser cancelada.");
			return;
		}
		this.mudaSituacaoPendencia(SituacaoPendencia.CANCELADA);
	}
	
	public void validaPendenciaAntesDeResolver(){
		if(pendenciaSelected == null){
			facesUtil.addErrorMessage(null, "Favor selecionar um item para esta operação.");
			return;
		}
		
		if(!this.tecnicoPodeEditarPendencia(pendenciaSelected)){
			facesUtil.addErrorMessage(null, "A resolução desta pendência não é permitido.");
			return;
		}
		setCancelarPendencia(false);
		setResolverPendencia(true);
	}
	
	public void resolverPendencia(){
		if(pendenciaSelected.getSituacao().equals(SituacaoPendencia.CANCELADA)){
			facesUtil.addErrorMessage(null, "Uma Pendência com situação cancelada não pode ser resolvida.");
			return;
		}
		this.mudaSituacaoPendencia(SituacaoPendencia.RESOLVIDA);
	}
	
	public boolean tecnicoPodeEditarPendencia(ProcessoAdministrativoPendencia pendencia){
		return pendencia.getResponsavelCriacao().equals(this.getTecnico());
	}
	
	public void registrarRecebimentoAR(){
		if(pendenciaSelected == null){
			facesUtil.addErrorMessage(null, "Favor selecionar um item para esta operação.");
			return;
		}
		
		this.setPendencia(pendenciaSelected);
	}
	
	public void salvarNumeroObjeto(){
		validacaoUtil.assertRequired(pendencia.getDataRecebimentoAR(), "Data de Recebimento - Preenchimento Obrigatório","messageDialog");
		validacaoUtil.assertRequired(pendencia.getNumeroObjeto(), "Número do Objeto preenchimento Obrigatório","messageDialog");
		
		if(!validacaoUtil.isValid()){return;}
		
		pendencia.setSituacao(SituacaoPendencia.INFORMADA);	
		pendencia.setResponsavelRecebimentoAR(getTecnico());
		pendencia.setDataFinalizacao(new Date());
		pendencia = processoAdministrativoPendenciaBO.save(pendencia);
		this.resetaPendencia();
	}
	
	public void verDetalhesDaPendencia(){
		if(pendenciaSelected == null){
			facesUtil.addErrorMessage(null, "Favor selecionar um item para esta operação.");
			return;
		}
	}
	
	public void resetaPendencia(){
		this.setPendencia(new ProcessoAdministrativoPendencia());
	}
	
	public void enviaEmailAvisoPendencia(){
		try {
			if(pendenciaSelected != null || pendencia.isPersistent()){
				if(pendenciaSelected != null){
					processoAdministrativoBO.enviarEmailPendencia(model);
					facesUtil.addInfoMessage(null, "E-mail enviado com sucesso.");
				}else if(pendencia.isPersistent()){
					processoAdministrativoBO.enviarEmailPendencia(model);
					facesUtil.addInfoMessage(null, "E-mail enviado com sucesso.");
				}
			}else{
				facesUtil.addErrorMessage(null, "Favor Selecionar um item para essa Operação.");
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public String reterProcesso(){
		try {
			validacaoUtil.assertRequired(tramitacao.getComentario(), "Parecer - Preenchimento Obrigatório.");
			validacaoUtil.assertRequired(tramitacao.getPublico(), "Público - Preenchimento Obrigatório.");
			
			if(!validacaoUtil.isValid()){return null;}
			
			if(model != null && !model.isPersistent()){
				facesUtil.addErrorMessage(null, "Informe o Processo que deseja reter.");
				return null;
			}
			tramitacaoBO.reterProcesso(tramitacao, model,getTecnico());
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addInfoMessage(null, "Operação realizada com sucesso.");
			return viewDefaultRedirect();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	public void salvarParecer(){
		validacaoUtil.assertRequired(parecer.getTipo(), "Tipo do Parecer - Preenchimento Obrigatório");
		validacaoUtil.assertRequired(parecer.getArquivo(), "Arquivo - Preenchimento Obrigatório");
		if(!validacaoUtil.isValid()){return;}
		
		parecer.setPessoa(getTecnico());
		
		try {
			
			if(!parecer.isPersistent()){
				parecer.setData(new Date());
				parecer.setProcessoAdministrativo(model);
			}
			parecerProcessoAdministrativoBO.save(parecer);
			
			if(!ObjectUtil.containsValue(listPareceres, "id", parecer.getId())){
				listPareceres.add(parecer);
			}
			
			resetCamposParecer();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return;
		}
	}

	private void resetCamposParecer() {
		parecer = new ParecerProcessoAdministrativo();
		editar = false;
	}
	
	public void uploadArquivoParecer(FileUploadEvent event){
		try {
			parecer.setArquivo(upload(event, parecer.getArquivo()));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public void editarParecer(){
		if(parecerSelected == null){
			facesUtil.addErrorMessage(null, "Selecione um item para essa operação.");
			return;
		}
		
		if(!getTecnico().equals(model.getTramitacaoAtual().getTecnico())){
			facesUtil.addErrorMessage(null, "Você não é o técnico responsável desse processo.");
			return;
		}
		
		setParecer(parecerSelected);
		editar = true;
	}
	
	public void verDetalhesParecer(){
		if(parecerSelected == null){
			facesUtil.addErrorMessage(null, "Selecione um item para essa operação.");
			return;
		}
		setParecer(parecerSelected);
	}
	
	public void excluirParecer(){
		
		if(parecerSelected == null){
			facesUtil.addErrorMessage(null, "Selecione um item para essa operação.");
			return;
		}
		
		if(!getTecnico().equals(model.getTramitacaoAtual().getTecnico())){
			facesUtil.addErrorMessage(null, "Você não é o técnico responsável desse processo.");
			return;
		}
		
		if(!getTecnico().equals(parecerSelected.getPessoa())){
			facesUtil.addErrorMessage(null, "Você não pode excluir esse parecer.");
			parecerSelected = null;
			return;
		}
		
		processoAdministrativoBO.deleteParecer(listPareceres,parecerSelected);
		facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
	}
	
	public void addTramitacaoParaEncaminhar(){
		try {
			Etapa etapa = tramitacao.getEtapa();
			if(etapa != null && !etapa.getTipoEncaminhamento().equals(TipoEncaminhamentoEtapa.ENCAMINHAMENTO_OPCIONAL)){
				validacaoUtil.assertRequired(tramitacao.getCentroInformacao(), "Centro de Informação - Preenchimento Obrigatório.");
				if(!tramitacao.getEtapa().getTipoEncaminhamento().equals(TipoEncaminhamentoEtapa.ENCAMINHAMENTO_CENTRO_INFORMACAO)){
					validacaoUtil.assertRequired(tramitacao.getTecnico(), "Técnico Responsável - Preenchimento Obrigatório.");
				}
			}
			validacaoUtil.assertRequired(model, "Informe o Processo para encaminhamento.");
			validacaoUtil.assertRequired(tramitacao.getEtapa(), "Etapa - Preenchimento Obrigatório.");
			validacaoUtil.assertRequired(tramitacao.getComentario(), "Informe um parecer de encaminhamento.");
			validacaoUtil.assertRequired(tramitacao.getPublico(), "Informe se o parecer será publico ou não.");
			
			if(!validacaoUtil.isValid()){return;}
			
			if(tramitacao.getCentroInformacao() == null && tramitacao.getTecnico() == null){
				facesUtil.addErrorMessage(null, "Informe um técnico ou centro de informação para encaminhamento do processo.");
				return;
			}
			
			for(Tramitacao t: listTramitacaoEncaminhamento){
				if(t.getId().equals(tramitacao.getId())){
					facesUtil.addErrorMessage(null, "Item já adicionado.");
					return;
				}
			}
			
			tramitacao.setProcessoAdministrativo(model);
			listTramitacaoEncaminhamento.add(tramitacao);
			reset();
			numeroProcesso = "";
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public void editarTramitacaoParaEncaminhar(Tramitacao tramitacao){
		try {
			this.tramitacao = ObjectUtil.<Tramitacao>cloneObject(tramitacao, false);
		} catch (Exception e) {
			e.printStackTrace();
		}
		this.numeroProcesso = tramitacao.getProcessoAdministrativo().getNumero();
		this.excluirTramitacaoParaEncaminhar(tramitacao);
	}
	
	public void excluirTramitacaoParaEncaminhar(Tramitacao tramitacao){
		listTramitacaoEncaminhamento.remove(tramitacao);
	}
	
	public String salvarEncaminhamento(){
		try {
			tramitacaoBO.salvarEncaminhamento(listTramitacaoEncaminhamento, getTecnico());
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addInfoMessage(null, "Operação realizada com sucesso.");
			return viewDefault();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	public void addTramitacaoParaCancelamento(){
		validacaoUtil.assertRequired(model.getNumero(), "Informe o Processo para encaminhamento.");
		if(!validacaoUtil.isValid()){return;}
		
		Tramitacao tramitacaoParaCancelamento = processoAdministrativoBO.findAllProcessosPendenteNaTramitacao(model).get(0);
		
		if(!tramitacaoParaCancelamento.getSituacao().equals(SituacaoTramitacao.PENDENTE)){
			facesUtil.addErrorMessage(null, "Você Não Pode Cancelar o Encaminhamento do Processo "+model.getNumero()+", pois ele já se encontra aceito pelo técnico responsável.");
			return;
		}
		
		if(!podeEditarProcesso()){
			facesUtil.addErrorMessage(null, "Você Não Pode Cancelar o Encaminhamento do Processo "+model.getNumero()+", pois não é o técnico responsável.");
			return;
		}
		
		if(listTramitacaoParaCancelarEncaminhamento.contains(tramitacaoParaCancelamento)){
			facesUtil.addErrorMessage(null, "Item já adicionado.");
			return;
		}
		
		listTramitacaoParaCancelarEncaminhamento.add(tramitacaoParaCancelamento);
		numeroProcesso = "";
		reset();
	}
	
	public void removerTramitacaoParaCancelamento(Tramitacao tramitacao){
		listTramitacaoParaCancelarEncaminhamento.remove(tramitacao);
	}
	
	public String cancelarEncaminhamento(){
		try {
			tramitacaoBO.cancelarEncaminhamento(listTramitacaoParaCancelarEncaminhamento);
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addInfoMessage(null, "Operação realizada com sucesso.");
			return viewDefault();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	public void addTramitacaoParaAceiteRecusa(){
		validacaoUtil.assertRequired(model.getNumero(), "Processo não informado.");
		validacaoUtil.assertRequired(aceitaProcesso, "Informe se deseja aceitar ou recusar o processo.");
		if(aceitaProcesso != null && !aceitaProcesso){
			validacaoUtil.assertRequired(tramitacao.getParecerRecusa(), "Informe a justificativa para a recusa do processo.");
		}
		
		if(!validacaoUtil.isValid()){return;}
		
		if(listTramitacaoParaAceiteRecusa != null && !listTramitacaoParaAceiteRecusa.isEmpty()){
			for(Tramitacao tramitacao: listTramitacaoParaAceiteRecusa){
				if(tramitacao.getId().equals(this.tramitacao.getId())){
					facesUtil.addErrorMessage(null, "Item já informado.");
					return;
				}
			}
		}
		
		if(aceitaProcesso){
			tramitacao.setSituacao(SituacaoTramitacao.ACEITO);
		}else{
			tramitacao.setSituacao(SituacaoTramitacao.RECUSADO);
		}
		
		listTramitacaoParaAceiteRecusa.add(tramitacao);
		reset();
		aceitaProcesso = null;
		numeroProcesso = "";
	}
	
	public void editarTramitacaoParaAceiteRecusa(Tramitacao tramitacao){
		try {
			this.tramitacao = ObjectUtil.cloneObject(tramitacao, false);
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao realizar uma cópia da tramitação do processo para edição.");
			return;
		} 
		listTramitacaoParaAceiteRecusa.remove(tramitacao);
		model = this.tramitacao.getProcessoAdministrativo();
		numeroProcesso = model.getNumero();
	}
	
	public void removerTramitacaoParaAceiteRecusa(Tramitacao tramitacao){
		listTramitacaoParaAceiteRecusa.remove(tramitacao);
	}
	
	public String salvarAceiteRecusaProcesso(){
		try {
			tramitacaoBO.salvarAceiteRecusaProcesso(listTramitacaoParaAceiteRecusa, getTecnico());
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addInfoMessage(null, "Operação realizada com sucesso.");
			return viewDefault();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	public void resetDocumento() {
		documentoSelected = null;
		if(documento.isPersistent()){
			documentos.add(documento);
		}
		documento = new ProcessoAdministrativoDocumento();
	}
	
	public void salvarProcessoAdministrativoDocumento(){
		model.getProcessoAdministrativoDocumentos().clear();
		validacaoUtil.assertRequired(documento.getDocumento(), "Tipo - Preenchimento Obrigatório.");
		validacaoUtil.assertRequired(documento.getArquivo(), "Arquivo - Preenchimento Obrigatório.");
		validacaoUtil.assertRequired(documento.getDataAnalise(), "Data do Recebimento - Preenchimento Obrigatório.");
		if(!validacaoUtil.isValid()){return;}
		
		for(ProcessoAdministrativoDocumento pad: documentos){
			if(pad.getId().equals(documento.getId())){
				facesUtil.addErrorMessage(null, "Item já informado.");
				return;
			}
		}
		documento.setProcessoAdministrativo(model);
		documento.setTecnicoResponsavelAnalise(getTecnico());
		documento.setSituacao(SituacaoProcessoAdministrativoDocumento.ENTREGUE);
		documento.setPessoa(getTecnico());
		documentos.add(processoAdministrativoDocumentoBO.save(documento));
		documento = new ProcessoAdministrativoDocumento();
		model.getProcessoAdministrativoDocumentos().addAll(documentos);
		editar = false;
	}
	
	public void editarProcessoAdministrativoDocumento(){
		validacaoUtil.assertRequired(documentoSelected, "Selecione um item para essa operação.");
		if(!validacaoUtil.isValid()){return;}
		try {
			editar = true;
			this.setDocumento(ObjectUtil.<ProcessoAdministrativoDocumento> cloneObject(documentoSelected, false));
			documentos.remove(documentoSelected);
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Aconteceu um erro ao copiar as propriedades desse documento.");
			return;
		}
	}
	
	public void excluirProcessoAdministrativoDocumento(){
		validacaoUtil.assertRequired(documentoSelected, "Selecione um item para essa operação.");
		if(!validacaoUtil.isValid()) {return;}
		processoAdministrativoDocumentoBO.delete(documentoSelected);
		documentos.remove(documentoSelected);
		model.getProcessoAdministrativoDocumentos().remove(documentoSelected);
		facesUtil.addInfoMessage(null, "Operação realizada com sucesso.");
	}
	
	public void verDetalhesProcessoAdministrativoDocumento(){
		validacaoUtil.assertRequired(documentoSelected, "Selecione um item para essa operação.");
		if(!validacaoUtil.isValid()){return;}
	}
	
	public String getNumeroDocumentoPessoa() {
		return numeroDocumentoPessoa;
	}

	public void setNumeroDocumentoPessoa(String numeroDocumentoPessoa) {
		this.numeroDocumentoPessoa = numeroDocumentoPessoa;
	}

	public ProcessoAdministrativoParticipe getProcessoAdministrativoParticipe() {
		return processoAdministrativoParticipe;
	}

	public void setProcessoAdministrativoParticipe(
			ProcessoAdministrativoParticipe processoAdministrativoParticipe) {
		this.processoAdministrativoParticipe = processoAdministrativoParticipe;
	}

	public boolean isEditar() {
		return editar;
	}

	public void setEditar(boolean editar) {
		this.editar = editar;
	}

	public Papel getPapel() {
		return papel;
	}

	public void setPapel(Papel papel) {
		this.papel = papel;
	}
	
	public List<ProcessoAdministrativoParticipe> getListProcessoAdministrativoParticipes() {
		return listProcessoAdministrativoParticipes;
	}

	public void setListProcessoAdministrativoParticipes(
			List<ProcessoAdministrativoParticipe> listProcessoAdministrativoParticipes) {
		this.listProcessoAdministrativoParticipes = listProcessoAdministrativoParticipes;
	}

	public List<String> getBotoesTramitacao() {
		if(botoesTramitacao.isEmpty()){
			botoesTramitacao.add(ACEITO);
		}
		return botoesTramitacao;
	}

	public void setBotoesTramitacao(List<String> botoesTramitacao) {
		this.botoesTramitacao = botoesTramitacao;
	}

	public ProcessoAdministrativoPendencia getPendencia() {
		return pendencia;
	}

	public void setPendencia(ProcessoAdministrativoPendencia pendencia) {
		this.pendencia = pendencia;
	}
	
	public String getNomeCompletoDoRequerente(){
		ProcessoAdministrativoParticipe administrativoParticipe = processoAdministrativoBO.getProcessoByPapelRequerente(model);
		return administrativoParticipe != null ? administrativoParticipe.getPessoa().getNomeCompleto() : "";
	}
	
	public List<SituacaoProcesso> getListSituacaoProcesso(){
		return Arrays.asList(SituacaoProcesso.values());
	}
	
	public PessoaFisica getTecnico(){
		return (PessoaFisica)pessoaLoggedIn;
	}

	public int getCheckCaixaProcesso() {
		return checkCaixaProcesso;
	}

	public void setCheckCaixaProcesso(int checkCaixaProcesso) {
		this.checkCaixaProcesso = checkCaixaProcesso;
	}

	public String getTipoDeIdentificacaoPessoa() {
		return tipoDeIdentificacaoPessoa;
	}

	public void setTipoDeIdentificacaoPessoa(String tipoDeIdentificacaoPessoa) {
		this.tipoDeIdentificacaoPessoa = tipoDeIdentificacaoPessoa;
	}

	public Pessoa getParticipe() {
		return participe;
	}

	public void setParticipe(Pessoa participe) {
		this.participe = participe;
	}

	public String getNomeParticipe() {
		if(participe == null){
			nomeParticipe = null;
		}else{
			nomeParticipe = participe.getNomeCompleto();
		}
		return nomeParticipe;
	}

	public void setNomeParticipe(String nomeParticipe) {
		this.nomeParticipe = nomeParticipe;
	}

	/**
	 * @return the pendenciaSelected
	 */
	public ProcessoAdministrativoPendencia getPendenciaSelected() {
		return pendenciaSelected;
	}

	/**
	 * @param pendenciaSelected the pendenciaSelected to set
	 */
	public void setPendenciaSelected(ProcessoAdministrativoPendencia pendenciaSelected) {
		this.pendenciaSelected = pendenciaSelected;
	}

	/**
	 * @return the enviarPendenciaPorEmail
	 */
	public boolean getEnviarPendenciaPorEmail() {
		return enviarPendenciaPorEmail;
	}

	/**
	 * @param enviarPendenciaPorEmail the enviarPendenciaPorEmail to set
	 */
	public void setEnviarPendenciaPorEmail(boolean enviarPendenciaPorEmail) {
		this.enviarPendenciaPorEmail = enviarPendenciaPorEmail;
	}

	public boolean isCancelarPendencia() {
		return cancelarPendencia;
	}

	public void setCancelarPendencia(boolean cancelarPendencia) {
		this.cancelarPendencia = cancelarPendencia;
	}

	public boolean isResolverPendencia() {
		return resolverPendencia;
	}

	public void setResolverPendencia(boolean resolverPendencia) {
		this.resolverPendencia = resolverPendencia;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
	public List<Tramitacao> getListTramitacao(ProcessoAdministrativo model){
		this.setModel(model);
		return this.getListTramitacao();
	}

	public Tramitacao getTramitacao() {
		return tramitacao;
	}

	public void setTramitacao(Tramitacao tramitacao) {
		this.tramitacao = tramitacao;
	}
	
	public void getProcessoByNumero(){
		try {
			model = getModelInstance();
			model = processoAdministrativoBO.getProcessoAdministrativoByNumero(getNumeroProcesso());
		} catch (SGIException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
			return;
		}
	}
	
	public void getProcessoByNumeroParaAceiteRecusa(){
		try {
			model = getModelInstance();
			model = processoAdministrativoBO.getProcessoAdministrativoByNumero(getNumeroProcesso());
			validaRegrasParaAceiteRecusa();
		} catch (SGIException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
			return;
		}
	}

	private void validaRegrasParaAceiteRecusa() {
		if(processoAdministrativoBO.findAllProcessosPendenteNaTramitacao(model) != null && processoAdministrativoBO.findAllProcessosPendenteNaTramitacao(model).size() > 0){
			tramitacao = processoAdministrativoBO.findAllProcessosPendenteNaTramitacao(model).get(0);
			if(!tramitacao.getTecnico().equals(getTecnico())){
				facesUtil.addErrorMessage(null, "Esse processo não se encontra encaminhado para você.");
				reset();
				return;
			}else{
				Tramitacao tramitacao = this.tramitacao.getAntecessora();
				if(tramitacao != null && tramitacao.getTecnico().equals(getTecnico())){
					facesUtil.addErrorMessage(null, "Esse processo já se encontra em sua PAUTA.");
					reset();
					return;
				}
			}
		}else{
			facesUtil.addErrorMessage(null, "Não existe um encaminhamento disponível para esse processo.");
			reset();
			return;
		}
	}

	private void reset() {
		tramitacao = new Tramitacao();
		model = getModelInstance();
	}
	
	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}
	
	public boolean isSearching() {
		return isSearching;
	}

	public ParecerProcessoAdministrativo getParecer() {
		return parecer;
	}

	public void setParecer(
			ParecerProcessoAdministrativo parecer) {
		this.parecer = parecer;
	}

	public List<ParecerProcessoAdministrativo> getListPareceres() {
		return listPareceres;
	}

	public void setListPareceres(List<ParecerProcessoAdministrativo> listPareceres) {
		this.listPareceres = listPareceres;
	}
	
	public List<TipoParecer> getListTipoPareceres(){
		return new ArrayList<TipoParecer>(Arrays.asList(TipoParecer.values()));
	}

	public ParecerProcessoAdministrativo getParecerSelected() {
		return parecerSelected;
	}

	public void setParecerSelected(ParecerProcessoAdministrativo parecerSelected) {
		this.parecerSelected = parecerSelected;
	}

	public List<Etapa> getListEtapasParaEncaminhamento(){
		try {
			listEtapasParaEncaminhamento.clear();
			if(model != null){
				Tramitacao tramitacao = model.getTramitacaoAtual();
				if(tramitacao == null){
					facesUtil.addErrorMessage(null, "Esse processo ainda não foi tramitado.");
				}else{
					listEtapasParaEncaminhamento.addAll(etapaBO.getEtapasParaEncaminhamento(tramitacao.getEtapa(), model.getTipoProcesso().getFluxo()));
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return listEtapasParaEncaminhamento;
	}
	
	public List<CentroInformacao> getListCentroInformacaoParaEncaminhamento() {
		try {
			listCentroInformacaoParaEncaminhamento.clear();
			if(tramitacao != null && tramitacao.getEtapa() != null){
				listCentroInformacaoParaEncaminhamento.addAll(etapaBO.getCentroInformacoes(tramitacao.getEtapa()));
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return listCentroInformacaoParaEncaminhamento;
	}
	
	public List<PessoaFisica> getListTecnicoParaEncaminhamento() {
		try {
			listTecnicoParaEncaminhamento.clear();
			if(tramitacao != null && tramitacao.getCentroInformacao() != null){
				listTecnicoParaEncaminhamento.addAll(centroInformacaoBO.getTecnicosByCentroInformacao(tramitacao.getCentroInformacao()));
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return listTecnicoParaEncaminhamento;
	}

	public List<Tramitacao> getListTramitacaoEncaminhamento() {
		return listTramitacaoEncaminhamento;
	}

	public void setListTramitacaoEncaminhamento(
			List<Tramitacao> listTramitacaoEncaminhamento) {
		this.listTramitacaoEncaminhamento = listTramitacaoEncaminhamento;
	}

	public List<Tramitacao> getListTramitacaoParaCancelarEncaminhamento() {
		return listTramitacaoParaCancelarEncaminhamento;
	}

	public void setListTramitacaoParaCancelarEncaminhamento(
			List<Tramitacao> listTramitacaoParaCancelarEncaminhamento) {
		this.listTramitacaoParaCancelarEncaminhamento = listTramitacaoParaCancelarEncaminhamento;
	}

	public String getJustificativaCancelamento() {
		return justificativaCancelamento;
	}

	public void setJustificativaCancelamento(String justificativaCancelamento) {
		this.justificativaCancelamento = justificativaCancelamento;
	}
	
	public String getMessageCancelamento(){
		String mensagem = "";
		if(model != null && model.isPersistent()){
			mensagem = "Este processo foi encaminhado por "
						+ model.getTramitacaoAtual().getTecnico().getNome() 
						+"["+model.getTramitacaoAtual().getTecnico().getPropriedadesTecnico().getCentroInformacao().getNome()+"]." ;
			
		}
		return mensagem;
	}
	
	public String getMessageAceiteRecusa(){
		String mensagem = "";
		if(model != null && model.isPersistent()){
			mensagem = "Este processo foi encaminhado por "
						+ model.getTramitacaoAtual().getTecnico().getNome() 
						+"["+model.getTramitacaoAtual().getTecnico().getPropriedadesTecnico().getCentroInformacao().getNome()+"]. aceita recebe-lo? " ;
			
		}
		return mensagem;
	}
	
	public Boolean getAceitaProcesso() {
		return aceitaProcesso;
	}

	public void setAceitaProcesso(Boolean aceitaProcesso) {
		this.aceitaProcesso = aceitaProcesso;
	}

	public List<Tramitacao> getListTramitacaoParaAceiteRecusa() {
		return listTramitacaoParaAceiteRecusa;
	}

	public void setListTramitacaoParaAceiteRecusa(
			List<Tramitacao> listTramitacaoParaAceiteRecusa) {
		this.listTramitacaoParaAceiteRecusa = listTramitacaoParaAceiteRecusa;
	}

	public ProcessoAdministrativoDocumento getDocumento() {
		return documento;
	}

	public void setDocumento(ProcessoAdministrativoDocumento documento) {
		this.documento = documento;
	}

	public List<ProcessoAdministrativoDocumento> getDocumentos() {
		return documentos;
	}

	public void setDocumentos(List<ProcessoAdministrativoDocumento> documentos) {
		this.documentos = documentos;
	}

	public ProcessoAdministrativoDocumento getDocumentoSelected() {
		return documentoSelected;
	}

	public void setDocumentoSelected(ProcessoAdministrativoDocumento documentoSelected) {
		this.documentoSelected = documentoSelected;
	}
	
	public List<Documento> getListDocumentoOfTipoProcesso(){
		return new ArrayList<Documento>();
	}
	
	public List<String> getDocumentosToGalleria(){
		List<String> paths = new ArrayList<String>();
		if(documentoSelected != null && documentoSelected.getArquivo() != null){
			paths.add(0, documentoSelected.getArquivo());
		}
		for(ProcessoAdministrativoDocumento pad: documentos){
			if(pad.getArquivo() != null && !pad.getArquivo().equals("") && pad != documentoSelected){
				paths.add(pad.getArquivo());
			}
		}
		documentoSelected = null;
		return paths;
	}
	
	public CartesianChartModel getChartTempoPorEtapa(){
		CartesianChartModel chartModel = new CartesianChartModel();
		ChartSeries dados = new ChartSeries();
		
		dados.setLabel("Tempo na Etapa (dias)");
		dados.set("Pré Processo", 9);
		dados.set("Analise Tecnica", 85);
		dados.set("Aguardando Pendência", 15);
		dados.set("Revisão", 8);
		dados.set("Assinatura", 25);
		dados.set("Entrega", 2);
		
		chartModel.addSeries(dados);
		
		return chartModel;
	}
	
	public CartesianChartModel getChartTempoPorTecnico(){
		CartesianChartModel chartModel = new CartesianChartModel();
		ChartSeries dados = new ChartSeries();
		
		dados.setLabel("Tempo com Car (dias)");
		dados.set("Fulano", 15);
		dados.set("Beltrano", 50);
		dados.set("Ciclano", 80);
		dados.set("Tal", 4);
		dados.set("Outrano", 2);
		dados.set("Virginia", 21);
		
		chartModel.addSeries(dados);
		
		return chartModel;
	}
}
