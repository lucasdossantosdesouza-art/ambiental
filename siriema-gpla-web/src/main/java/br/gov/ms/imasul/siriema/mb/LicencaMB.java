package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.consumer.ConsumerGeoService;
import br.gov.ms.imasul.siriema.consumer.ConsumerTransparenciaGPLA;
import br.gov.ms.imasul.siriema.domain.SituacaoLaudoTecnicoGRF;
import br.gov.ms.imasul.siriema.domain.SituacaoLicenca;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.service.EflorestalService;
import br.gov.ms.imasul.siriema.util.*;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.imasul.siriema.wrapper.DadosLicencaRelatorioWrapper;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.PrimefacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.ParseException;
import java.util.*;

import static br.gov.ms.imasul.siriema.domain.SituacaoLicenca.*;

/**
 *
 */
@Named
@ConversationScoped
public class LicencaMB extends BaseMB<Licenca> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String PROCESSOS_MODULE_CODE = "#1108";
	
	@EJB ILicencaBO licencaBO;
	
	@Inject ProcessoBO processoBO;

	@Inject
	TipoEmpreendimentoBO tipoEmpreendimentoBO;

	@EJB IProcessoAdministrativoBO processoAdministrativoBO;
	
	@Inject BlocoDetalhamentoBO blocoDetalhamentoBO;
	
	@Inject CondicionanteEspecificaBO condicionanteEspecificaBO;
	
	@Inject RelatorioBO relatorioBO;
	
	@Inject SecurityMB security;

	@Inject
	PendenciaProcessoBO pendenciaProcessoBO;

	@Inject
	private CacheBO cacheBO;

	@Inject
	private PessoaProcessoBO pessoaProcessoBO;

	@EJB ILaudoTecnicoGRFBO laudoTecnicoGRFBO;

	@Inject
	private ConsumerUtil consumerUtil;

	@EJB
	private IEmpreendimentoCarBO empreendimentoCarBO;

	@Inject
	private ConsumerGeoService consumerGeoService;

	@EJB
	private LicenciamentoAmbientalBO licenciamentoAmbientalBO;

	private String codigoSeguranca;

	private Integer newAnoValidade;
	
	private Date newDataExpedicao;
	
	private Date oldDataExpedicao;
	
	private Date newDataValidade;
	
	private Integer processoID;

	private boolean possuiIndice;


	private Integer licencaID;
	
	private Processo processo;
	
	private CondicionanteEspecifica condicionanteEspecifica = new CondicionanteEspecifica();
	
	private List<CondicionanteEspecifica> listCondicionantes = new ArrayList<CondicionanteEspecifica>();

	@Inject
	ConsumerTransparenciaGPLA consumerTransparenciaGPLA;


	private static final String ETAPA_UNICA = "Etapa Única";
	private static final String AUTORIZACAO_AMBIENTAL = "AA - AUTORIZAÇÃO AMBIENTAL";
	private static final String RENOVACAO_DE_AUTORIZACAO_AMBIENTAL = "RAA - RENOVAÇÃO DE AUTORIZAÇÃO AMBIENTAL";

	/**
	 * @return the codigoSeguranca
	 */
	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	/**
	 * @param codigoSeguranca the codigoSeguranca to set
	 */
	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	/**
	 * @return the newAnoValidade
	 */
	public Integer getNewAnoValidade() {
		return newAnoValidade;
	}

	/**
	 * @param newAnoValidade the newAnoValidade to set
	 */
	public void setNewAnoValidade(Integer newAnoValidade) {
		this.newAnoValidade = newAnoValidade;
	}

	/**
	 * @return the newDataExpedicao
	 */
	public Date getNewDataExpedicao() {
		return newDataExpedicao;
	}

	/**
	 * @param newDataExpedicao the newDataExpedicao to set
	 */
	public void setNewDataExpedicao(Date newDataExpedicao) {
		this.newDataExpedicao = newDataExpedicao;
	}

	/**
	 * @return the oldDataExpedicao
	 */
	public Date getOldDataExpedicao() {
		return oldDataExpedicao;
	}

	/**
	 * @param oldDataExpedicao the oldDataExpedicao to set
	 */
	public void setOldDataExpedicao(Date oldDataExpedicao) {
		this.oldDataExpedicao = oldDataExpedicao;
	}

	/**
	 * @return the newDataValidade
	 */
	public Date getNewDataValidade() {
		return newDataValidade;
	}

	/**
	 * @param newDataValidade the newDataValidade to set
	 */
	public void setNewDataValidade(Date newDataValidade) {
		this.newDataValidade = newDataValidade;
	}

	/**
	 * @return the processoID
	 */
	public Integer getProcessoID() {
		return processoID;
	}

	/**
	 * @param processoID the processoID to set
	 */
	public void setProcessoID(Integer processoID) {
		this.processoID = processoID;
	}

	/**
	 * @return the licencaID
	 */
	public Integer getLicencaID() {
		return licencaID;
	}

	/**
	 * @param licencaID the licencaID to set
	 */
	public void setLicencaID(Integer licencaID) {
		this.licencaID = licencaID;
	}

	/**
	 * @return the processo
	 */
	public Processo getProcesso() {
		return processo;
	}

	/**
	 * @param processo the processo to set
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	/**
	 * @return the condicionanteEspecifica
	 */
	public CondicionanteEspecifica getCondicionanteEspecifica() {
		return condicionanteEspecifica;
	}

	/**
	 * @param condicionanteEspecifica the condicionanteEspecifica to set
	 */
	public void setCondicionanteEspecifica(
			CondicionanteEspecifica condicionanteEspecifica) {
		this.condicionanteEspecifica = condicionanteEspecifica;
	}

	/**
	 * @return the listCondicionantes
	 */
	public List<CondicionanteEspecifica> getListCondicionantes() {
		return listCondicionantes;
	}

	/**
	 * @param listCondicionantes the listCondicionantes to set
	 */
	public void setListCondicionantes(
			List<CondicionanteEspecifica> listCondicionantes) {
		this.listCondicionantes = listCondicionantes;
	}

	private static final String REQUERENTE = "REQUERENTE";
	private static final String RESPONSAVEL_TECNICO = "RESPONSÁVEL TÉCNICO";

	/**
	 * Possíveis relatórios para o processo da licença
	 * @return lista de relatórios
	 */
	public List<Relatorio> getRelatoriosProcesso() {
		List<Relatorio>	relatorios = new ArrayList<Relatorio>();
		try {
			relatorios = relatorioBO.findAllByProcesso(processo);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return relatorios;
	}

	public List<Licenca> listByRequerente(Pessoa requerente){
		if(requerente == null){
			return null;
		}
		return licencaBO.findAllByRequerente(requerente);
	}

	public String validacaoLicenca() {
		if (codigoSeguranca != null && !codigoSeguranca.equals("")) {
			try {
				this.setModel(licencaBO.findLicencaByCodigoSeguranca(codigoSeguranca));

				if (this.model == null) {
					this.facesUtil.addErrorMessage(null, "O código informado não pertence a uma Licença/Autorização Ambiental válida.");
				}
				else {
					this.setProcesso(model.getProcesso());
					if(this.model.getSituacao().equals(CANCELADA)){
						this.facesUtil.addErrorMessage(null, "Essa Licença está Cancelada.");
					} else if ( this.model.getSituacao().equals(SUSPENSA) ) {
						this.facesUtil.addErrorMessage(null, "Essa Licença está Suspensa." );
					} else if (!this.model.getSituacao().equals(EMITIDA)) {
						this.facesUtil.addErrorMessage(null, "A licença precisa estar com a situação de emitida para sua impressão.");
					} else if (!processoBO.validaConclusao(processo)) {
						this.facesUtil.addErrorMessage(null, "O processo precisa ser concluído para a impressão da licença.");
					}else if(this.model.getDataValidade() != null && this.model.getDataValidade().before(DateUtil.today())){
						this.facesUtil.addErrorMessage(null, "O código de segurança informado pertence a uma Licença com situação Vencida.");
					}else {
						imprimir();
					}
				}
			} catch (SGIException e) {
				this.facesUtil.addMessage(e);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		} else {
			this.facesUtil.addErrorMessage(null, "Código Segurança - Preenchimento obrigatório.");
		}
		return null;
	}

	private void notificacaoLegado(String message, Level level ) {
		facesUtil.addLegacyMessage(message, level);
		FacesUtil.getNavigationHandler().performNavigation("/jsp/core/CloseWindow.jsp");
	}
	
	public void preRenderViewNew() {
		if (!FacesUtil.isPostback()) {
			if (!security.hasUserPermissionInModule(PROCESSOS_MODULE_CODE,false,"INSERT")) {
				notificacaoLegado("Você não possui as permissões necessárias para realizar esta operação.", Level.ERROR);
				return;
			}

			try {
				processo = processoBO.findByIdComEvictCache(processoID);
				if (processo == null) {
					notificacaoLegado("O processo selecionado não foi encontrado.", Level.ERROR);
					return;
				}

				if(licencaBO.validaNumeroARTVazioParaAlgunsBlocosDetalhamentos(processoID)){
					//validaParticipes(processo);
				}

				if (security.getLoggedIn() instanceof PessoaFisica && security.getLoggedIn().isTecnico()) {
					if (!processoBO.validaCargaProcesso(processo, (PessoaFisica) security.getLoggedIn())) {
						notificacaoLegado("O processo não está em sua carga.", Level.WARNING);
						return;
					}
				}


				LicenciamentoAmbiental licenciamentoAmbiental = licenciamentoAmbientalBO.findByIdProcesso(processoID);
				if(CollectionUtils.isNotEmpty(processoAdministrativoBO.findOficioPendenciaByProcessoAdministrativoAndManySituacao(
						licenciamentoAmbiental, EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.ENVIADO,
								SituacaoOficioPendencia.RESPONDIDO)))) {
					notificacaoLegado("Não é permitido Gerar um Rascunho de Licença pois o processo contém Pendências não Resolvidas.", Level.ERROR);
					return;
				}

				if(!licencaBO.validaNumeroARTVazioParaAlgunsBlocosDetalhamentos(processoID)){
					notificacaoLegado("O Campo [ART] não está preenchido. Acesse a Aba [Resumo Técnico] e atualize-o.", Level.WARNING);
					return;
				}

				if (!processoBO.validaRascunhoUnico(processo)) {
					notificacaoLegado("É permitido apenas um único rascunho de licença por processo.", Level.WARNING);
					return;
				}

				if(temLicencaEmitidaOuSuspensa(processo)) {
					notificacaoLegado("Já existe uma licença emitida ou suspensa para este processo. Para criar um novo rascunho é necessário cancelar a licença atual.", Level.WARNING);
					return;
				}

				if (!processoBO.validaDadosPosseImovel(processo)) {
					notificacaoLegado("Um ou mais imóveis associados ao processo não possui dados de propriedade, posse ou concessão.", Level.WARNING);
					return;
				}
				TipoEmpreendimento tipoEmpreendimento = tipoEmpreendimentoBO.findByTipo("9.8.2");
				if(!verificaLaudosAtivos() && processo.getEmpreendimento().getTipoEmpreendimento().getPkTipoEmpreendimento()
						== tipoEmpreendimento.getPkTipoEmpreendimento()){
					notificacaoLegado("Não é possível emitir rascunho de Licença sem antes criar um Laudo Técnico para o processo.",Level.WARNING);
				}
			} catch (SGIException e) {
				log.error(e);
				notificacaoLegado("Ocorreu um erro durante a recuperação do processo.", Level.ERROR);
			}

			model = new Licenca(processo);
			beginConversation();
		}
	}

	private boolean temLicencaEmitidaOuSuspensa(Processo model) {
		List<Licenca> licencasEmitidas = licencaBO.findAllByProcessoESituacoes(model, EnumSet.of(SituacaoLicenca.EMITIDA, SituacaoLicenca.SUSPENSA));
		return licencasEmitidas != null && !licencasEmitidas.isEmpty();
	}

	public void preRenderViewEdit() {
		if (!FacesUtil.isPostback()) {
			if (licencaID == null) {
				notificacaoLegado("Favor selecionar um item para essa operação.", Level.WARNING);
				return;
			}
			if (!security.hasUserPermissionInModule(PROCESSOS_MODULE_CODE,false,"UPDATE")) {
				notificacaoLegado("Você não possui as permissões necessárias para realizar esta operação.", Level.ERROR);
				return;
			}
			
			Licenca licenca = null;
			try {
				licenca = bo.findById(Licenca.class, licencaID);
				if (licenca == null) {
					notificacaoLegado("A licença selecionada não foi encontrada.", Level.WARNING);
					return;
				}
				
				if (security.getLoggedIn() instanceof PessoaFisica && security.getLoggedIn().isTecnico()) {
					if (!processoBO.validaCargaProcesso(licenca.getProcesso(), (PessoaFisica) security.getLoggedIn())) {
						notificacaoLegado("O processo não está em sua carga.", Level.WARNING);
						return;
					}
				}
				
				if(!licenca.getSituacao().equals(RASCUNHO)){
					if(licenca.getSituacao().equals(EMITIDA)){
						if (!security.hasUserPermissionInModule(PROCESSOS_MODULE_CODE,false,"EDITARLICENCAEMITIDA")) {
							notificacaoLegado("Você não possui as permissões necessárias para realizar esta operação.", Level.ERROR);
							return;
						}
						facesUtil.addInfoMessage(null, "Esta licença atualmente é válida até "+ DateUtil.format(licenca.getDataValidade()) + ".");
					} else {
						notificacaoLegado("Apenas licenças com situação atual rascunho podem ser modificadas.", Level.WARNING);
						return;
					}
				}
				
				if(EnumSet.of(CANCELADA, SUSPENSA).contains(licenca.getSituacao())){
					notificacaoLegado("A licença está cancelada ou suspensa e não pode ser editada.", Level.WARNING);
					return;
				}
				
			} catch (SGIException e) {
				log.error(e);
				notificacaoLegado("Ocorreu um erro durante a recuperação da licença.", Level.ERROR);
			}
	
			this.model = licenca;
			listCondicionantes = condicionanteEspecificaBO.findAllByLicenca(this.model);
			oldDataExpedicao = model.getDataExpedicao();
			newAnoValidade = model.getAnoValidade();
			newDataValidade = (model.getAnoValidade() !=  null ? null : model.getDataValidade());
			processo = model.getProcesso();
			beginConversation();
		}
	}

	public void preRenderViewDetail() {
		if (!FacesUtil.isPostback()) {
			if (licencaID == null) {
				notificacaoLegado("Favor selecionar um item para essa operação.", Level.WARNING);
				return;
			}
			if (!security.hasUserPermissionInModule(PROCESSOS_MODULE_CODE,false,"VIEW")) {
				notificacaoLegado("Você não possui as permissões necessárias para realizar esta operação.", Level.ERROR);
				return;
			}
			
			Licenca licenca = null;
			try {
				licenca = bo.findById(Licenca.class, licencaID);
				if (licenca == null) {
					notificacaoLegado("A licença selecionada não foi encontrada.", Level.WARNING);
					return;
				}
			} catch (SGIException e) {
				log.error(e);
				notificacaoLegado("Ocorreu um erro durante a recuperação da licença.", Level.ERROR);
			}
	
			this.model = licenca;
			listCondicionantes = condicionanteEspecificaBO.findAllByLicenca(this.model);
			beginConversation();
		}
	}
	
	public void preRenderViewCancelar() {
		if (!FacesUtil.isPostback()) {
			if (licencaID == null) {
				notificacaoLegado("Favor selecionar um item para essa operação.", Level.WARNING);
				return;
			}
			if (!security.hasUserPermissionInModule(PROCESSOS_MODULE_CODE, false, "CANCELARLICENCA")) {
				notificacaoLegado("Você não possui as permissões necessárias para realizar esta operação.", Level.ERROR);
				return;
			}
			
			Licenca licenca = null;
			try {
				licenca = bo.findById(Licenca.class, licencaID);
				if (licenca == null) {
					notificacaoLegado("A licença selecionada não foi encontrada.", Level.WARNING);
					return;
				}

				if (!licenca.getSituacao().equals(EMITIDA)) {
					notificacaoLegado("Apenas licenças com situação atual emitida podem ser canceladas.", Level.WARNING);
					return;
				}
			} catch (SGIException e) {
				log.error(e);
				notificacaoLegado("Ocorreu um erro durante a recuperação da licença.", Level.ERROR);
			}
	
			this.model = licenca;
			beginConversation();
		}
	}
	
	public void preRenderViewEmissao() {
		if (!FacesUtil.isPostback()) {
			if (licencaID == null) {
				notificacaoLegado("Favor selecionar um item para essa operação.", Level.WARNING);
				return;
			}
			if (!security.hasUserPermissionInModule(PROCESSOS_MODULE_CODE, false, "EMITIRLICENCA")) {
				notificacaoLegado("Você não possui as permissões necessárias para realizar esta operação.",	Level.ERROR);
				return;
			}

			Licenca licenca = null;
			try {
				licenca = bo.findById(Licenca.class, licencaID);

				if (licenca == null) {
					notificacaoLegado("A licença selecionada não foi encontrada.", Level.WARNING);
					return;
				}

				if (security.getLoggedIn() instanceof PessoaFisica && security.getLoggedIn().isTecnico()) {
					if (!processoBO.validaCargaProcesso(licenca.getProcesso(), (PessoaFisica) security.getLoggedIn())) {
						notificacaoLegado("O processo não está em sua carga.", Level.WARNING);
						return;
					}
				}
				processo = processoBO.findByIdComEvictCache(licenca.getProcesso().getId());
				LicenciamentoAmbiental licenciamentoAmbiental = licenciamentoAmbientalBO.findByIdProcesso(processo.getPkProcesso());
				if(CollectionUtils.isNotEmpty(processoAdministrativoBO.findOficioPendenciaByProcessoAdministrativoAndManySituacao(
						licenciamentoAmbiental, EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.ENVIADO,
								SituacaoOficioPendencia.RESPONDIDO)))) {
					notificacaoLegado("Não é permitido Emitir a Licença pois o processo contém Pendências não Resolvidas.",	Level.ERROR);
					return;
				}

				if(!licencaBO.validaNumeroARTVazioParaAlgunsBlocosDetalhamentos(licenca.getProcesso().getId())){
					notificacaoLegado("O Campo [ART] não está preenchido. Acesse a Aba [Resumo Técnico] e atualize-o.", Level.WARNING);
					return;
				}

				if (!licenca.getSituacao().equals(RASCUNHO)) {
					notificacaoLegado("Apenas licenças com situação atual rascunho podem ser emitidas.", Level.WARNING);
					return;
				}
				
				if (!processoBO.validaEmitidaUnica(licenca.getProcesso())) {
					notificacaoLegado("É permitido apenas uma licença emitida por processo.", Level.WARNING);
					return;
				}
			} catch (SGIException e) {
				log.error(e);
				notificacaoLegado("Ocorreu um erro durante a recuperação da licença.", Level.ERROR);
			}
			
			this.model = licenca;
			listCondicionantes = condicionanteEspecificaBO.findAllByLicenca(this.model);
			beginConversation();
		}
	}
	
	public void preRenderViewImprimir() {
		if (!FacesUtil.isPostback()) {
			if (licencaID == null) {
				notificacaoLegado("Favor selecionar um item para essa operação.", Level.WARNING);
				return;
			}
			if (!security.hasUserPermissionInModule(PROCESSOS_MODULE_CODE,false,"IMPRIMIRLICENCA")) {
				notificacaoLegado("Você não possui as permissões necessárias para realizar esta operação.", Level.ERROR);
				return;
			}
			
			Licenca licenca = null;
			try {
				licenca = bo.findById(Licenca.class, licencaID);
				if (licenca == null) {
					notificacaoLegado("A licença selecionada não foi encontrada.", Level.WARNING);
					return;
				}
				if(!EnumSet.of(RASCUNHO, EMITIDA, CANCELADA).contains(licenca.getSituacao())) {
					notificacaoLegado("Licenças com situação atual "+licenca.getSituacao().getValor()+" não podem ser impressas.", Level.WARNING);
					return;
				}
			} catch (SGIException e) {
				log.error(e);
				notificacaoLegado("Ocorreu um erro durante a recuperação da licença.", Level.ERROR);
			}
	
			this.model = licenca;
			beginConversation();
			imprimir();
		}
	}

	public Licenca findById(Integer licencaID) {
		return licencaBO.findById(Licenca.class, licencaID);

	}

	public void preRenderSuspenderOrAtivarLicenca() {
		if (!FacesUtil.isPostback()) {
			if (licencaID == null) {
				notificacaoLegado("Favor selecionar um item para essa operação.", Level.WARNING);
				return;
			}

			try {
				model = findById(licencaID);
				model.setMotivoSuspensao(null);

				if (!isEmitida() && !isSuspensa()) {
					notificacaoLegado("Essa Licença não pode ser suspensa.", Level.WARNING);
					return;
				}

			} catch (SGIException e) {
				log.error(e);
				notificacaoLegado("Ocorreu um erro durante a recuperação da licença.", Level.ERROR);
			}

			beginConversation();
		}
	}

	public void suspender() {
		if (model.getId() != null){
			model.setSituacao(SituacaoLicenca.SUSPENSA);
			licencaBO.save(model);
			cacheBO.clearCache();
		}
	}

	public void reativarLicenca() {
		if (model.getId() != null) {
			model.setSituacao(SituacaoLicenca.EMITIDA);
			licencaBO.save(model);
			cacheBO.clearCache();
		}
	}

	public boolean isEmitida() {
		return SituacaoLicenca.EMITIDA.equals(model.getSituacao());
	}

	public boolean isSuspensa() {
		return SituacaoLicenca.SUSPENSA.equals(model.getSituacao());
	}

	private void setupModel() {
		model.setDataExpedicao(newDataExpedicao);
		model.setDataValidade(newDataValidade);
		model.setAnoValidade(newAnoValidade);
		if (!model.isPersistent()) {
			model.setDataRegistro(new Date());
		}
	}
	
	@Override
	public String save() {
		if (model != null) {
			try {
				setupModel();

				switch (model.getSituacao()) {
					case RASCUNHO:
						saveRascunho();
						break;

					case EMITIDA:
						saveEmitida();
						break;

					default:
						break;
				}
			} catch (SGIException e) {
				facesUtil.addMessage(e, System.getProperty("line.separator"));
			}
		}
		return null;
	}
	
	private void saveRascunho() throws SGIException {
		model = licencaBO.save(model);
	}
	
	private void saveEmitida()  throws SGIException {
		if (!security.hasUserPermissionInModule(PROCESSOS_MODULE_CODE,false,"EDITARLICENCAEMITIDA")) {
			notificacaoLegado("Você não possui as permissões necessárias para realizar esta operação.", Level.ERROR);
			return;
		}
		if (DateUtil.getYear(newDataExpedicao) != DateUtil.getYear(oldDataExpedicao)) {
			PrimefacesUtil.addCallbackParam("anoModificado", true);
			return;
		}
		model = licencaBO.save(model, listCondicionantes);
	}
	
	public void emitir() {
		try {
			validacaoUtil.assertRequired(this.newDataExpedicao, "Data de Expedição - Preenchimento obrigatório.");
			if (!validacaoUtil.isValid()){
				return; 
			}

			if(!licencaBO.validaNumeroARTVazioParaAlgunsBlocosDetalhamentos(model.getProcesso().getId())){
				notificacaoLegado("O Campo [ART] não está preenchido. Acesse a Aba [Resumo Técnico] e atualize-o.", Level.WARNING);
				return;
			}
			
			model.setDataExpedicao(newDataExpedicao);
			licencaBO.emitir(this.model, listCondicionantes);
			atualizaDadosLicencaGEOMS(model);
			desbloquearEdicaoCar(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}

	public void cancelar() throws SGIException {
		try {
			validacaoUtil.assertRequired(this.model.getMotivoCancelamento(), "Motivo do Cancelamento - Preenchimento obrigatório.");
			if (!validacaoUtil.isValid()){
				return;
			}

			model = licencaBO.cancelar(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}
	
	private byte[] geraImpressao() throws Exception {
		Map<String, Object> params = new HashMap<String, Object>();
		if (model != null) {
			if (model.getId() == null) {
				throw new NullPointerException("O valor do id da licença é obrigatório.");
			} else {
				params.put("pkLicenca", model.getId().toString());
				params.put("usuarioImpressao", security.getLoggedIn() != null ? security.getLoggedIn().getNomePessoa() : null);
				params.put("SERVER_NAME", consumerTransparenciaGPLA.createServerName());
			}
		}


		byte[] pdfAssinado = licencaBO.getLicencaAssinada(model.getId());

		if(pdfAssinado != null){
			return pdfAssinado;
		}

		byte[] documentoLicenca = JasperUtil.export(getCaminhoRelatorio(), params);

		Empreendimento empreendimento = model.getProcesso().getEmpreendimento();
		if (empreendimento.possuiShapefile()) {
			byte[] documentoMapa = new ShapeRenderUtil().renderShapeToPDF(model);
			return JasperUtil.merge(documentoLicenca, documentoMapa);
		} else {
			return documentoLicenca;
		}			
	}
	
	private void imprimir(){
		if (model != null) {
			try {
				switch (model.getSituacao()) {
					case RASCUNHO:
						imprimirRascunho();
						break;

					case EMITIDA:
						imprimirEmitida();
						break;

					case CANCELADA:
						imprimirCancelada();
						break;

					default:
						break;
				}
			} catch (SGIException e) {
				facesUtil.addMessage(e);
			} catch (Exception e) {
				e.printStackTrace();
				facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado durante a geração da licença.");
			}
		}
		return;
	}
	
	private void imprimirEmitida() throws Exception {
		byte[] pdf = geraImpressao();
		String fileprefix = "LICENCA_"+model.getNumeracaoAnual().replace("/", "");
		ReportUtil.view(fileprefix, pdf);
	}

	private void imprimirRascunho() throws Exception {
		model = licencaBO.atualizaBlocosECondicionantes(model);
		atualizaDadosLicencaGEOMS(model);
		byte[] pdf = geraImpressao();
		try {
			byte[] pdfComMarca = JasperUtil.watermark(pdf, FacesUtil.getRealPath("/resources/img/watermark_rascunho.png"));
			String fileprefix = "RASCUNHO_"+model.getProcesso().getNumero().replace("/", "");
			ReportUtil.view(fileprefix, pdfComMarca);
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar o recurso de marca d'água da licença.");
		}
	}

	private void imprimirCancelada() throws Exception {
		byte[] pdf = geraImpressao();
		try {
			byte[] pdfComMarca = JasperUtil.watermark(pdf, FacesUtil.getRealPath("/resources/img/watermark_cancelado.png"));
			String fileprefix = "CANCELADA_"+model.getProcesso().getNumero().replace("/", "");
			ReportUtil.view(fileprefix, pdfComMarca);
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar o recurso de marca d'água da licença.");
		}
	}

	public void addCondicionanteEspecifica() {
		validacaoUtil
				.assertRequired(condicionanteEspecifica.getNumero(), "Número da Condicionante - Preenchimento obrigatório")
				.assertRequired(condicionanteEspecifica.getTitulo(), "Título da Condicionante - Preenchimento obrigatório")
				.assertRequired(condicionanteEspecifica.getTexto(), "Texto da Condicionante - Preenchimento obrigatório");

		if (!validacaoUtil.isValid()) {
			return;
		}

		if (!listCondicionantes.contains(condicionanteEspecifica)) {
			listCondicionantes.add(condicionanteEspecifica);
			condicionanteEspecifica = new CondicionanteEspecifica();
		}
	}

	public void delCondicionanteEspecifica(CondicionanteEspecifica _condicionanteEspecifica) {
		if (listCondicionantes.contains(_condicionanteEspecifica)) {
			listCondicionantes.remove(_condicionanteEspecifica);
		}
	}

	private String getCaminhoRelatorio() {
		String path = null;
		if ( ObjectUtil.allNotNull(this.model,this.model.getRelatorio()) ) {

			String uri = model.getRelatorio().getFileName();

			if( ObjectUtil.allNotNull(model.getProcesso(),model.getProcesso().getEmpreendimento(),model.getProcesso().getEmpreendimento().getCar()) ) {
				int indexStr = StringUtils.lastIndexOf(model.getRelatorio().getFileName(), ".");
				StringBuilder stringBuilder = new StringBuilder(model.getRelatorio().getFileName());
				uri = stringBuilder.insert(indexStr, "CAR").toString();
			}

			path = FacesUtil.getFacesContext().getExternalContext().getRealPath(uri);
		}
		return path;
	}

	private void validaParticipes(Processo processo) throws SGIException {
		List<PessoaProcesso> participes = null;
		List<PessoaProcesso> pessoasEmPendencia = new ArrayList<>();
		participes = pessoaProcessoBO.findPessoaProcessoByProcesso(processo);


		if(participes.size() > 0) {
			for(PessoaProcesso participe: participes) {
				if ((REQUERENTE.equals(participe.getPapel().getNome()) || RESPONSAVEL_TECNICO.equals(participe.getPapel().getNome()))){
					if(!callSinaflorService(participe.getPessoa()))
						pessoasEmPendencia.add(participe);
				}
			}
		}

		if(pessoasEmPendencia.size() > 0) {
			notificacaoLegado("Não foi possível Emitir a Licença. O Cadastro de "
					+ printParticipesEmPendencia(pessoasEmPendencia) +
					" não consta no CTF - Cadastro Técnico Federal. Favor solicitar o cadastramento.", Level.ERROR);

		}
	}

	private String printParticipesEmPendencia(List<PessoaProcesso> pessoas) {
		StringBuffer listaNomes = new StringBuffer();
		for (PessoaProcesso pessoaProcesso : pessoas) {
			listaNomes.append(pessoaProcesso.getPessoa().getNomeCompleto() + ", ");

		}
		listaNomes.substring(0, listaNomes.length() - 2);
		return listaNomes.toString();
	}


	private Boolean callSinaflorService(Pessoa pessoa) throws SGIException{
		try {

			URL url = new URL(createLink() + pessoa.getPkPessoa());

			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("GET");
			conn.setRequestProperty("Accept", "application/json");

			if (conn.getResponseCode() != 200) {
				throw new RuntimeException("Falha : HTTP error code : "
						+ conn.getResponseCode());
			}

			BufferedReader br = new BufferedReader(new InputStreamReader(
					(conn.getInputStream())));

			String output;
			while ((output = br.readLine()) != null) {
				if(output.equals("false")) {
					return false;
				}
			}
			conn.disconnect();

		} catch (IOException e) {
			e.printStackTrace();
		}
		return true;
	}

	private String createLink() {
		String endPointSinaflor = "/sinaflor/checkRegisterSinaflor/";
		String hostDev = consumerUtil.getConsumerBundle().getString("hostMicroservicoDev");
		if(hostDev.equals("")) {
			return consumerUtil.getConsumerBundle().getString("hostMicroservico") + "/api/sinaflor"+ endPointSinaflor;
		}
		return null;
	}

	private void atualizaDadosLicencaGEOMS(Licenca model) {
		if(model.getProcesso().getEmpreendimento().getCar() != null || licencaTemImovelVersao1(model)) {
			deleteDadosRelatorioGeoService(model.getPkLicenca());
			saveDadosRelatorioGeoService(model);
		}
	}

	private boolean licencaTemImovelVersao1(Licenca model) {
		// Imóveis na versao 0 não tem feições
		return (CollectionUtils.isNotEmpty(model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis())
				&& model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getVersao() == 1);
	}


	private void saveDadosRelatorioGeoService(Licenca licenca){
		Integer idCar = null;
		Integer idImovel = null;
		if(model.getProcesso().getEmpreendimento().getCar() != null){
			idCar = model.getProcesso().getEmpreendimento().getCar().getId();
		} else if(licencaTemImovelVersao1(model)){
			idImovel = licenca.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getId();
		}

		DadosLicencaRelatorioWrapper model = new DadosLicencaRelatorioWrapper(
				idCar, licenca.getPkLicenca(),
				licenca.getProcesso().getEmpreendimento().getPkEmpreendimento(), idImovel);
		consumerGeoService.saveDadosLicencaRelatorio(model);
	}

	private void deleteDadosRelatorioGeoService(Integer idLicenca){
		consumerGeoService.deleteDadosLicencaRelatorio(idLicenca);
	}

	private void desbloquearEdicaoCar(Licenca licenca) {
		Processo processo = processoBO.findByNumero(licenca.getNumeroProcesso());
		if(processo.getEmpreendimento().getCar() != null) {
			CAR car = empreendimentoCarBO.findById(CAR.class, processo.getEmpreendimento().getCar().getId());
			car.setBloqueadoEdicao(Boolean.FALSE);
			car.setOrigemBloqueio(null);
			empreendimentoCarBO.save(car);
		}
	}

	public void preRenderViewImprimirProcessoDigital() {
		if (!FacesUtil.isPostback()) {
			if (processoID == null) {
				notificacaoLegado("Favor selecionar um item para essa operação.", Level.WARNING);
				return;
			}

			if (validarImpressoProcessoDigital(processoID)) {
				imprimirProcessoDigital(processoID, possuiIndice);
			}
		}
	}

	private boolean validarImpressoProcessoDigital(Integer processoID) {
		Processo processo = processoBO.findById(Processo.class, processoID);

		if (processo == null) {
			throw new SGIException("Erro ao buscar processo! Não foi possível gerar processo digital, entre em contato com o suporte.");
		}

		if (isEtapaUnica(processo)) {
			return true;
		}

		if ((isAutorizacaoAmbiental(processo) || isRenovacaoDeAutorizacao(processo))) {
			if (isProcessoFormalizado(processo)) {
				return true;
			} else {
				facesUtil.addErrorMessage(null, "Processo deve ser formalizado antes de realizar esta operação.");
				return false;
			}
		}

		return false;
	}

	private void imprimirProcessoDigital(Integer processoID, boolean possuiIndice) {
		final EflorestalService eflorestalService = new EflorestalService();
		try {
			byte[] pdf = eflorestalService.geraProcessoDigital(processoID, possuiIndice);
			String fileprefix = "PROCESSO DIGITAL";
			ReportUtil.view(fileprefix, pdf);
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao imprimir o processo digital.");
		}
	}

	private boolean isEtapaUnica(Processo processo) {
		return ETAPA_UNICA.equals(processo.getCaminho().getEtapa().getNome());
	}

	private boolean isRenovacaoDeAutorizacao(Processo processo) {
		return isTipoProcessoOuNomeNaoNulo(processo)
				&& RENOVACAO_DE_AUTORIZACAO_AMBIENTAL.equals(processo.getTipoProcesso().getNome());
	}

	private boolean isAutorizacaoAmbiental(Processo processo) {
		return isTipoProcessoOuNomeNaoNulo(processo)
				&& AUTORIZACAO_AMBIENTAL.equals(processo.getTipoProcesso().getNome());
	}

	private boolean isTipoProcessoOuNomeNaoNulo(Processo processo) {
		return processo.getTipoProcesso() != null
				&& processo.getTipoProcesso().getNome() != null;
	}

	private boolean isProcessoFormalizado(Processo processo) {
		return processo.getDataFormacao() != null;
	}

	public boolean isPossuiIndice() {
		return possuiIndice;
	}

	public void setPossuiIndice(boolean possuiIndice) {
		this.possuiIndice = possuiIndice;
	}

	public boolean verificaLaudosAtivos(){
		List<LaudoTecnicoGRF> laudoTecnicoGRFS = laudoTecnicoGRFBO.buscarLaudosPorProcesso(
				processoID );
		for (LaudoTecnicoGRF laudoTecnicoGRF: laudoTecnicoGRFS) {
			if(!SituacaoLaudoTecnicoGRF.EXCLUIDO.equals(laudoTecnicoGRF.getSituacaoLaudoTecnicoGRF())){
				return true;
			}
		}
		return false;
	}

}