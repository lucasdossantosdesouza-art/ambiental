package br.gov.ms.imasul.siriema.mb;

import br.com.nexen.xfweb.exception.HTTPException;
import br.com.nexen.xfweb.exception.XMailException;
import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.mail.XSendMail;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.imp.CeurhServiceClientImp;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.dto.request.blockchain.BlockchainBase64RequestDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainBase64ResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainMiltecResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.PontoInterferencia;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.model.CoordenadaDMS;
import br.gov.ms.imasul.siriema.repository.DocumentoDeclaracaoUsoRepository;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import br.gov.ms.sgi.crud.view.util.ValidacaoUtil;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import net.sf.jasperreports.engine.*;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang.StringUtils;
import org.primefaces.component.tabview.TabView;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.FlowEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.TabChangeEvent;
import org.primefaces.model.SortOrder;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.SessionScoped;
import javax.enterprise.context.spi.CreationalContext;
import javax.enterprise.inject.spi.Bean;
import javax.enterprise.inject.spi.BeanManager;
import javax.faces.application.ConfigurableNavigationHandler;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.*;

import static br.gov.ms.imasul.siriema.util.Util.formatNumber;


@Named
@SessionScoped
public class DeclaracaoUsoMB extends BaseMB<DeclaracaoUso> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IDeclaracaoUsoBO declaracaoUsoBO;
	@EJB ITecnicoBO tecnicoBO;
	@EJB IEmpreendimentoBO empreendimentoBO;
	@EJB IConfiguracaoVazaoCaptacaoBO configuracaoVazaoCaptacaoBO;
	@EJB IRetificacaoCEURHBO retificacaoCEURHBO;
	@EJB IProcessoOutorgaBO processoOutorgaBO;
	@EJB IPessoaFisicaBO pessoaFisicaBO;
	@EJB IInteressadoDeclaracaoUsoBO interessadoDeclaracaoUsoBO;


	@Inject SecurityMB security;
	@Inject PessoaMB pessoaMB;
	@Inject GeoUtil geoUtil;
	@Inject BeanManager beanManager;
	@Inject UploadMB uploadMB;
	@Inject protected ValidacaoUtil validacaoUtil;
	@Inject DocumentoDeclaracaoUsoRepository documentoDeclaracaoUsoRepository;
	@Inject DessedentacaoAnimalMB dessedentacaoAnimalMB;

	private List<Empreendimento> listEmpreendimento;
	
	private List<Empreendimento> listEmpreendimentoSalvar = new ArrayList<Empreendimento>();
	
	private List<DeclaracaoUso> listReferenciaDeclaracaoUso;

	private List<HistoricoBlockchain> listHistoricoBlockchainDeclaracaoUso;
	private String urlBlockchainQRCode;

	private List<HistoricoBlockchain> listHistoricoBlockchainPendencia;

	private Empreendimento empreendimentoSelecionado;
	
	private Integer codigoTipoFinalidadeUso;

	private String sourcePage;

	private String sourcePageFinalidadeUso;
	
	private String sourcePagePontoResumo;
	
	private String sourcePageFinalidadeResumo;
	
	private Integer tipoPontoInterferenciaAnterior;
	
	private FinalidadeUso finalidadeUsoAnterior;
	
	private String latDetailSisla;
	
	private String longDetailSisla;

	private Integer id;
	
	private String numeroDURH;
	
	private String jsessionid;
	
	private BaseMB<PontoInterferencia> pontoInterferenciaMB;

	private BaseMB<FinalidadeUso> finalidadeUsoMB;
	
	private DeclaracaoUso gerada;
	
	private String observacao;
	
	private String numero;

	private TabView tab;
	
	private PessoaFisica responsavelTecnico = new PessoaFisica();
	
	private CoordenadaDMS coordenadaPesquisa = new CoordenadaDMS();
	
	private String tipoIdentificacao = "CPF";
	
	private List<Integer> listHoras;
	private List<Integer> listMinutos;
	
	private Integer minAno;
	private Integer maxAno;
	private Integer minAnoSelected;
	private Integer maxAnoSelected;
	
	private List<MesesAno> listMesesAno = new ArrayList<MesesAno>();

	private ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao = new ConfiguracaoVazaoCaptacao();
	private ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacaoAnterior = new ConfiguracaoVazaoCaptacao();
	private List<ConfiguracaoVazaoCaptacao> listConfiguracaoVazaoCaptacao = new ArrayList<ConfiguracaoVazaoCaptacao>();
	
	private Boolean todosAnos = false;
	private Boolean atualizandoConfiguracaoVazaoCaptacao = false;
	private Boolean todosMeses;
	private Boolean isDetailAnalise = false;

	private DocumentoDeclaracaoUso documentoDeclaracaoUso = new DocumentoDeclaracaoUso();
	private List<DocumentoDeclaracaoUso> documentosDeclaracaoUso = new ArrayList<>();
	private String caminhoArquivoVisualizador;
	private String urlReturn;
	private InteressadoDeclaracaoUso interessadoDURH;
	private String cpfInteressadoDeclaracaoUso = new String();

	public DeclaracaoUsoMB() {
		super();
	}
	
	private SistemaIrrigacao sistemaIrrigacao = new SistemaIrrigacao();
	private List<SistemaIrrigacao> listSistemaIrrigacao = new ArrayList<>();

	/**
	 * @return the sourcePage
	 */
	public String getSourcePage() {
		return sourcePage;
	}

	/**
	 * @param sourcePage
	 *            the sourcePage to set
	 */
	public void setSourcePage(String sourcePage) {
		this.sourcePage = sourcePage;
	}

	/**
	 * @return the sourcePageFinalidadeUso
	 */
	public String getSourcePageFinalidadeUso() {
		return sourcePageFinalidadeUso;
	}

	/**
	 * @param sourcePageFinalidadeUso
	 *            the sourcePageFinalidadeUso to set
	 */
	public void setSourcePageFinalidadeUso(String sourcePageFinalidadeUso) {
		this.sourcePageFinalidadeUso = sourcePageFinalidadeUso;
	}

	/**
	 * @return the codigoTipoFinalidadeUso
	 */
	public Integer getCodigoTipoFinalidadeUso() {
		return codigoTipoFinalidadeUso;
	}

	/**
	 * @param codigoTipoFinalidadeUso
	 *            the codigoTipoFinalidadeUso to set
	 */
	public void setCodigoTipoFinalidadeUso(Integer codigoTipoFinalidadeUso) {
		this.codigoTipoFinalidadeUso = codigoTipoFinalidadeUso;
	}
	
	/**
	 * @return the sourcePagePontoResumo
	 */
	public String getSourcePagePontoResumo() {
		return sourcePagePontoResumo;
	}

	/**
	 * @param sourcePagePontoResumo the sourcePagePontoResumo to set
	 */
	public void setSourcePagePontoResumo(String sourcePagePontoResumo) {
		this.sourcePagePontoResumo = sourcePagePontoResumo;
	}
	
	public void changeListenerPonto(TabChangeEvent e) {
		String durh = StringUtils.deleteWhitespace(e.getTab().getTitle().split("-")[0]);
		String id = StringUtils.deleteWhitespace(e.getTab().getTitletip());
		if (id != null)
			setId(Integer.parseInt(id));
		setNumero(durh);
		setIsDetailAnalise(true);
		preRenderPontoInterferencia();
		FacesUtil.getFacesContext().renderResponse();
	}
	

	public void changeListenerFinalidade(TabChangeEvent e) {
		String durh = StringUtils.deleteWhitespace(e.getTab().getTitle().split("-")[0]);
		String id = StringUtils.deleteWhitespace(e.getTab().getTitletip());
		if (id != null)
			setId(Integer.parseInt(id));
		setNumero(durh);
		preRenderFinalidadeUso();
		FacesUtil.getFacesContext().renderResponse();
	}
	
	public boolean getExisteParametrosQualidade(){
		return (this.model.getFinalidadeUso() != null && (this.model.getFinalidadeUso().getDbo()!=null	
				|| 	this.model.getFinalidadeUso().getTemperatura()!=null
				|| 	this.model.getFinalidadeUso().getNitrogenioAmoniacalTotal()!=null
				|| 	this.model.getFinalidadeUso().getFosforoTotal()!=null));
	}
	
	public boolean getExisteTipoTratamento(){
		boolean tipoTratamento=false;
		if(this.model.getFinalidadeUso() instanceof OutrasFinalidades){
			tipoTratamento= (((OutrasFinalidades)(this.model.getFinalidadeUso())).getTipoTratamento())!=null;
		}
		else if(this.model.getFinalidadeUso() instanceof Mineracao){
			tipoTratamento= (((Mineracao)(this.model.getFinalidadeUso())).getTipoTratamento())!=null;
		}
		else if(this.model.getFinalidadeUso() instanceof Aquicultura){
			tipoTratamento= (((Aquicultura)(this.model.getFinalidadeUso())).getTipoTratamento())!=null;
		}
		else if(this.model.getFinalidadeUso() instanceof EstacaoTratamentoEsgoto){
			tipoTratamento= (((EstacaoTratamentoEsgoto)(this.model.getFinalidadeUso())).getTipoTratamento())!=null;
		}
		else if(this.model.getFinalidadeUso() instanceof Industria){
			tipoTratamento= (((Industria)(this.model.getFinalidadeUso())).getTipoTratamento())!=null;
		}
		else if(this.model.getFinalidadeUso() instanceof DessedentacaoAnimal){
			tipoTratamento= (((DessedentacaoAnimal)(this.model.getFinalidadeUso())).getTipoTratamento())!=null;
		}
		else if(this.model.getFinalidadeUso() instanceof Termeletrica){
			tipoTratamento= (((Termeletrica)(this.model.getFinalidadeUso())).getTipoTratamento())!=null;
		}
		return (tipoTratamento 
				|| (this.model.getFinalidadeUso() != null && (this.model.getFinalidadeUso().getMediaDbo()!=null	
					|| 	this.model.getFinalidadeUso().getMediaNitrogenioAmoniacalTotal()!=null
					|| 	this.model.getFinalidadeUso().getMediaFosforoTotal()!=null)));
	}

	/**
	 * @return the sourcePageFinalidadeResumo
	 */
	public String getSourcePageFinalidadeResumo() {
		return sourcePageFinalidadeResumo;
	}

	/**
	 * @param sourcePageFinalidadeResumo the sourcePageFinalidadeResumo to set
	 */
	public void setSourcePageFinalidadeResumo(String sourcePageFinalidadeResumo) {
		this.sourcePageFinalidadeResumo = sourcePageFinalidadeResumo;
	}

	/**
	 * @return the tipoPontoInterferenciaAnterior
	 */
	public Integer getTipoPontoInterferenciaAnterior() {
		return tipoPontoInterferenciaAnterior;
	}

	/**
	 * @param tipoPontoInterferenciaAnterior the tipoPontoInterferenciaAnterior to set
	 */
	public void setTipoPontoInterferenciaAnterior(
			Integer tipoPontoInterferenciaAnterior) {
		this.tipoPontoInterferenciaAnterior = tipoPontoInterferenciaAnterior;
	}

	/**
	 * @return the finalidadeUsoAnterior
	 */
	public FinalidadeUso getFinalidadeUsoAnterior() {
		return finalidadeUsoAnterior;
	}

	/**
	 * @param finalidadeUsoAnterior the finalidadeUsoAnterior to set
	 */
	public void setFinalidadeUsoAnterior(FinalidadeUso finalidadeUsoAnterior) {
		this.finalidadeUsoAnterior = finalidadeUsoAnterior;
	}
	
	/**
	 * @return the observacao
	 */
	public String getObservacao() {
		return observacao;
	}

	/**
	 * @param observacao the observacao to set
	 */
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	/**
	 * Método para chamada de uma nova declaração de uso
	 * 
	 * @return wizardnew.xhtml
	 */
	public String newDeclaracaoUso() {
		if (!this.getConversation().isTransient()) {
			this.getConversation().end();
		}
		this.getConversation().begin();

		this.viewNew();
		setSourcePage("");
		setSourcePageFinalidadeUso("");
		model.setDataCriacao(new Date());
		model.setSituacao(SituacaoDeclaracaoUso.INCOMPLETA);
		this.getListConfiguracaoVazaoCaptacao().clear();
		this.getListEmpreendimentoSalvar().clear();
		
		return "wizardnew?faces-redirect=true";
	}

	public void preRenderViewDefault()  {
		try {
			security.check("EXT_CEURH_DECLARACAOUSO",false,"VIEW");
			if (this.getConversation().isTransient()) {
				this.getConversation().begin();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}
	
	
	
	public void preRenderViewDefaultInterno()  {
		try {
			security.check("CEURH_DECLARACAOUSO",false,"VIEW");			
			if (this.getConversation().isTransient()) {
				this.getConversation().begin();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}
	
	
	
	@Override
	public String viewNew() {
		carregaAnosVazaoCaptacao();
		
		return super.viewNew();
	}
	
	private void carregaAnosVazaoCaptacao() {
		Calendar cal = Calendar.getInstance(); 
		this.minAno = cal.get(Calendar.YEAR); 
		this.maxAno = this.minAno + 30;
		this.configuracaoVazaoCaptacao.setAnoInicio(this.minAno);
		this.configuracaoVazaoCaptacao.setAnoFim(this.maxAno-20);
	}

	public String viewEdit(String urlReturn) {
		this.urlReturn = urlReturn;
		return viewEdit();
	}

	/**
	 * Método para alterar declarações de usos incompletas
	 */
	@Override
	public String viewEdit() {
		try {
			String returnViewEdit = super.viewEdit();

			if(returnViewEdit == null) {
				return null;
			}

			if(isEditavel()){

				carregaAnosVazaoCaptacao();

				setupConfiguracaoVazaoCaptacao();

				carregaPontoInterferencia();

				if(StringUtils.isEmpty(returnViewEdit)){
					return null;
				}

				if(TipoPontoInterferencia.BARRAMENTO.equals(model.getTipoPontoInterferencia())
						&& (getIsArmazenamentoAgua() != null && getIsArmazenamentoAgua())){

					carregarInformacoesDaDeclaracaoUso();
				}
				if(getModel().getTipoFinalidadeUso() != null){

				   carregaFinalidadeUso();
				}

				carregarInformacoesDaDeclaracaoUso();


				if(!SituacaoDeclaracaoUso.INCOMPLETA.equals(model.getSituacao())
						&& !SituacaoDeclaracaoUso.ENVIADA.equals(model.getSituacao())
						&& !SituacaoDeclaracaoUso.RETIFICADA.equals(model.getSituacao())) {

					alterarSituacaoDeclaracaoUsoParaEmRetificacao();

				}
				return returnViewEdit;
			}

			return null;
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}

    private void carregarInformacoesDaDeclaracaoUso() {
        setTipoPontoInterferenciaAnterior(this.getModel().getTipoPontoInterferencia().getId());

        realizaConversaoDeCoordenadas();

        setSourcePage("/ceurh/" + this.model.getPontoInterferencia().getClass().getSimpleName().toLowerCase() + "/edit.xhtml");

        if (this.getModel().getFinalidadeUso() != null) {
            setFinalidadeUsoAnterior(this.getModel().getFinalidadeUso());
            finalidadeUsoMB.setModel(this.getModel().getFinalidadeUso());
            carregaComboFinalidadeUso();

            setSourcePageFinalidadeUso("/ceurh/" + this.model.getFinalidadeUso().getClass().getSimpleName().toLowerCase() + "/edit.xhtml");
        }

        List<DeclaracaoUsoEmpreendimento> list = declaracaoUsoBO.getDeclaracaoUsoEmpreendimentos(this.model);
        if(list != null){
            List<Empreendimento> listE = new ArrayList<Empreendimento>();
            for(DeclaracaoUsoEmpreendimento declaracao : list){
                listE.add(declaracao.getEmpreendimento());
            }
            listEmpreendimentoSalvar.clear();
            listEmpreendimentoSalvar.addAll(listE);
        }

        this.responsavelTecnico = this.model.getResponsavelTecnico();
    }

    public boolean isEditavel() {

		if (todosOsProcessosOutorgaVinculadosAEssaDurhEstaoComSituacaoDeferida()) return false;

        switch(getModel().getSituacao()){
			case INCOMPLETA:
			case PENDENTE:
			case SUJEITA_A_OUTORGA:
			case EM_RETIFICACAO:

                if (possuiProcessoOutorgaVinculadoAEstaDurhQuePermiteEdicaoDestaDeclaracaoUso()) return false;

                return true;
			case OUTORGADO:
				return validarEditarDURHOutorgado();
			case EM_SOLICITACAO:
				return durhEmSolicitacaoEstaVinculadoAUmProcessoIncompletoEmRetificacaoOuPendente();
			default:
				this.facesUtil.addErrorMessage(null, "Declaração de Uso com tipo de situação " + getModel().getSituacao().getValor() + " não pode ser editada.");
				return false;
		}
	}

	private boolean durhEmSolicitacaoEstaVinculadoAUmProcessoIncompletoEmRetificacaoOuPendente() {
		if (processoOutorgaBO.durhEmSolicitacaoEstaVinculadoAUmProcessoIncompletoEmRetificacaoOuPendente(model)) {
			return true;
		} else {
			facesUtil.addErrorMessage(null, "Não é possível editar uma declaração de uso vinculada a um processo de outorga deferido." +
					" Caso seja necessário realizar edições na(s) DURH(s) para solicitação de um novo processo, acessar \"Solicitações ao ÓRGÃO AMBIENTAL > Processo de Outorga\" " +
					"e inicie o processo, o qual permitirá edição deste(s) após avançar para a etapa \"Partícipe\".");
			return false;
		}
	}

	private boolean validarEditarDURHOutorgado() {
		this.facesUtil.addWarningMessage(null, "Não é possível editar uma declaração de uso" +
				" vinculada a um processo de outorga deferido. Caso seja necessário realizar edições na(s) DURH(s)" +
				" para solicitação de um novo processo (Direito de Uso), acessar \"Solicitações ao ÓRGÃO AMBIENTAL > Processo" +
				" de Outorga\" e inicie o processo, o qual criará cópia(s) da(s) DURH(s) com status \"Em Solicitação\"." +
				" Realize a edição nesta(s) antes do envio do processo.\n" +
				" Maiores dúvidas entrar em contato pelo telefone 3318-6047.");
		return false;
	}

    private void realizaConversaoDeCoordenadas() {
        this.getModel().getPontoInterferencia().loadCoordenada();
        pontoInterferenciaMB.setModel(this.getModel().getPontoInterferencia());
    }

    private void carregaPontoInterferencia() {
        try {
            pontoInterferenciaMB = this.producesPontoInterferenciaMB();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void carregaFinalidadeUso() {
        try {
			if(getModel().getTipoFinalidadeUso() != null) {

				finalidadeUsoMB = this.producesFinalidadeUsoMB();
				finalidadeUsoMB.setModel(this.getModel().getFinalidadeUso());
				finalidadeUsoMB.viewEdit();
			}
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    private boolean possuiProcessoOutorgaVinculadoAEstaDurhQuePermiteEdicaoDestaDeclaracaoUso() {
        if(processoOutorgaBO.possuiProcessoOutorgaVinculadoAEstaDurhQuePermiteEdicaoDestaDeclaracaoUso(this.getModel())){
            facesUtil.addErrorMessage(null, "Não é possível realizar a edição dessa Declaração de Uso, pois ela já está vinculada a um Processo de Outorga.");
            return true;
        }
        return false;
    }

    private boolean todosOsProcessosOutorgaVinculadosAEssaDurhEstaoComSituacaoDeferida() {
        if (processoOutorgaBO.todosOsProcessosOutorgaVinculadosAEssaDurhEstaoComSituacaoDeferida(getModel())) {
            facesUtil.addErrorMessage(null, "Não é possível editar uma declaração de uso vinculada a um processo de outorga deferido." +
                    " Caso seja necessário realizar edições na(s) DURH(s) para solicitação de um novo processo, acessar 'Solicitações ao ÓRGÃO AMBIENTAL > Processo de Outorga' " +
                    "e inicie o processo, o qual permitirá edição deste(s) após avançar para a etapa 'Partícipe'.");
            return true;
        }
        return false;
    }

    private void setupConfiguracaoVazaoCaptacao() {
		this.listConfiguracaoVazaoCaptacao = declaracaoUsoBO.getConfiguracaoVazaoCaptacoes(this.model);
	}

	/**
	 * Método para chamada do modulo detail
	 * 
	 * @return detail
	 */
	public String viewDetailDeclaracaoUso(Boolean showDetail) throws SGIException {
		listReferenciaDeclaracaoUso = null;

		listHistoricoBlockchainDeclaracaoUso = declaracaoUsoBO.recuperaHistoricoBlockchainDeclaracaoUso(model.getId());
		urlBlockchainQRCode = HostClient.HOST_URL_BLOCKCHAIN+"qrcode?offchain_hash=";

		listHistoricoBlockchainPendencia = declaracaoUsoBO.recuperaHistoricoBlockchainPendencia(model.getId());

		if(!SituacaoDeclaracaoUso.RETIFICADA.equals(model.getSituacao())){
		      listReferenciaDeclaracaoUso = declaracaoUsoBO.recuperaRefereciaDeclaracaoUso(model);
		}		
		
		if (model == null) {
			facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		
		if (this.getConversation().isTransient()) {
			this.getConversation().begin();
		}
		
		try {
			this.pontoInterferenciaMB = this.producesPontoInterferenciaMB();
			this.finalidadeUsoMB = this.producesFinalidadeUsoMB();
		} catch (ClassNotFoundException e) {
			this.facesUtil.addErrorMessage(null, "Classe não encontrada! "+e.getMessage());
		}
		if(this.getModel().getPontoInterferencia() != null) {
			pontoInterferenciaMB.setModel( this.getModel().getPontoInterferencia() );
			pontoInterferenciaMB.viewEdit();
		}


		if (this.finalidadeUsoMB != null && this.getModel().getFinalidadeUso() != null) {
			
			FinalidadeUso fuso = this.getModel().getFinalidadeUso();
			finalidadeUsoMB.setModel(fuso);
			finalidadeUsoMB.viewEdit();
		} else {
			log.info("--> Finalidade de Uso MB não encontrada! <--");
		}
		
		this.listConfiguracaoVazaoCaptacao = declaracaoUsoBO.getConfiguracaoVazaoCaptacoes(this.model);
		
		populaDocumentosDeclaracaoUso();
		
		if (showDetail) {
			if(this.model.getPontoInterferencia() != null) {
				setSourcePage( "/ceurh/" + this.model.getPontoInterferencia().getClass().getSimpleName().toLowerCase() + "/detail.xhtml" );
			}

			if (this.finalidadeUsoMB != null && this.getModel().getFinalidadeUso() != null) {
				setSourcePageFinalidadeUso("/ceurh/"
						+ this.model.getFinalidadeUso().getClass().getSimpleName().toLowerCase()
						+ "/detail.xhtml");
			}
		
			return "detail?faces-redirect=true";
		} else {
			setSourcePagePontoResumo("/ceurh/"
					+ this.model.getPontoInterferencia().getClass().getSimpleName().toLowerCase()
					+ "/detail.xhtml");

			if (this.finalidadeUsoMB != null && this.getModel().getFinalidadeUso() != null) {
				setSourcePageFinalidadeResumo("/ceurh/"
						+ this.model.getFinalidadeUso().getClass().getSimpleName().toLowerCase()
						+ "/detail.xhtml");
			}
			
			return null;
		}
	}

	/**
	 * Método para o controle dos passos do componente wizard
	 * 
	 * @param event
	 * @return event.getNewStep();
	 * @throws SGIException 
	 */
	@SuppressWarnings("static-access")
	public String onFlowProcess(FlowEvent event) {
		
		if(event.getNewStep().equals("stepFinalidadeUso") && (!this.model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.OUTROSUSOS)
				&& !this.model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.BARRAMENTO))){
			
			if(!validacaoUtil.isValid()) return event.getOldStep();
		}
			
		if (event.getNewStep().equals("stepEmpreendimento")) {
			getListEmpreendimento();
		}
		
		if (event.getNewStep().equals("stepResponsavel")) {
			try {
				viewDetailDeclaracaoUso(false);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		try {
			String nextStep = saveModelNextStep(event);
//			log.info("PROXIMO PASSO: "+nextStep);
//			return event.getNewStep();
			
			if (this.facesUtil.getFacesContext().getMessageList() != null && this.facesUtil.getFacesContext().getMessageList().size() > 0) {
				
				return event.getOldStep();
			} else {
				//Avança da Ponto de Interferência para Empreendimento  
				if(event.getOldStep().equals("stepPontoInterferencia") && 
						this.model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.BARRAMENTO)){
					
					if(((Barramento)this.model.getPontoInterferencia()).getArmazenamentoAgua()){
						return "stepEmpreendimento";
					}
				}
				
				return nextStep;
			}
		} catch (Exception e) {
			e.printStackTrace();
//			this.facesUtil.addMessage(e);
		}
		return null;
	}
	
	/**
	 * Método para salvar a associação da Declaração com o Empreendimento
	 * @param
	 */
	public void setEmpreendimentoDeclaracaoUso(List<Empreendimento> listEmpreendimento) {
		try {
			List<DeclaracaoUsoEmpreendimento> list = new ArrayList<DeclaracaoUsoEmpreendimento>();
			DeclaracaoUso declaracaoUso = (DeclaracaoUso) this.model;
			for(Empreendimento empreendimento : listEmpreendimento){
				DeclaracaoUsoEmpreendimento due = new DeclaracaoUsoEmpreendimento();
				due.setEmpreendimento(empreendimento);
				due.setDeclaracaoUso(declaracaoUso);
				list.add(due);
			}
			this.model = declaracaoUsoBO.save(this.model, list);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
		}
	}
	
	/**
	 * Método para salvar os passos da declaração de uso e retornar o proximo
	 * passo do componente wizard
	 * 
	 * @param event
	 * @return event.getNewStep();
	 */
	public String saveModelNextStep(FlowEvent event) throws SGIException {
//		Primeiro - Salvar o ponto de interferencia informado
		try {
//			SAVE declaracao associada ao ponto de interferencia na saida da tab de ponto de interferencia 
			if (this.getModel().getTipoPontoInterferencia() != null && event.getOldStep().equals("stepPontoInterferencia") && event.getNewStep().equals("stepFinalidadeUso")) {
				
//				Deletar ponto de interferencia anterior associado a declaracao de uso 
				if (getTipoPontoInterferenciaAnterior() != this.getModel().getTipoPontoInterferencia().getId() && 
						this.pontoInterferenciaMB != null) {
					if (getTipoPontoInterferenciaAnterior() != null) {
						deletePontoInterferencia();
					}
					setTipoPontoInterferenciaAnterior(this.getModel().getTipoPontoInterferencia().getId());
				}

				//Save novo ponto de interferencia e set a declaracao de uso.
				try {
					this.getModel().setPontoInterferencia(savePontoInterferencia());
				} catch (Exception e) {
					throw new SGIErrorException(e.getMessage());
				}
				
				// Segundo - Salvar uma declaração de uso com o requerente,
				// situação incompleta e associada a um ponto de interferencia.
				if (this.getModel().getPontoInterferencia() != null) {
					if (this.getModel().getFinalidadeUso() != null && getFinalidadeUsoAnterior() != null 
					&& this.getModel().getFinalidadeUso().getId() == null && getFinalidadeUsoAnterior().getId() != null) {
						saveDeclaracaoUsoAssociatePontoInterferencia(this.getModel(), this.getModel().getPontoInterferencia(), getFinalidadeUsoAnterior());
					}
					else if(event.getOldStep().equals("step") && 
							this.model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.BARRAMENTO)){
						
						this.getModel().setTipoFinalidadeUso(null);
						saveDeclaracaoUsoAssociatePontoInterferencia(this.getModel(), this.getModel().getPontoInterferencia(), null);
					}
					else {
						saveDeclaracaoUsoAssociatePontoInterferencia(this.getModel(), this.getModel().getPontoInterferencia(), this.getModel().getFinalidadeUso());
					}
				}
				
				
				try {
					if(this.model.getTipoPontoInterferencia() != TipoPontoInterferencia.BARRAMENTO 
							&& this.model.getTipoPontoInterferencia() != TipoPontoInterferencia.OUTROSUSOS){
						if(!this.listConfiguracaoVazaoCaptacao.isEmpty()){
							
							declaracaoUsoBO.saveDeclaracaoVazaoCaptacao(model, listConfiguracaoVazaoCaptacao);
							this.model.getConfiguracaoVazaoCaptacoes().addAll(this.listConfiguracaoVazaoCaptacao);
							
						} else {
							this.facesUtil.addErrorMessage(null, "Favor informar ao menos um Regime de Captação.");
							return null;
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
					throw new SGIErrorException(e.getMessage());
				}
			}

//			SAVE declaracao associada a finalidade de uso na saida da tab de finalidade de uso 			
			if (this.getModel().getTipoFinalidadeUso() != null && event.getOldStep().equals("stepFinalidadeUso") && event.getNewStep().equals("stepEmpreendimento")) {

//				Deletar finalidade de uso anterior associada a declaracao de uso.
				if (getFinalidadeUsoAnterior() != null) {
					if (!getFinalidadeUsoAnterior().equals(this.getModel().getFinalidadeUso()) && this.finalidadeUsoMB != null) {
						if (getFinalidadeUsoAnterior().getId() != null) {
							deleteFinalidadeUso();
						}
						if (this.getModel().getFinalidadeUso() != null) {
							setFinalidadeUsoAnterior(this.getModel().getFinalidadeUso());
						}
					}
				}
				

				if(this.getModel().getFinalidadeUso() == null){
					changeSourcePageFinalidadeUso();
				}
				
//				Save nova finalidade de uso e set a declaracao de uso.
				this.getModel().setFinalidadeUso(saveFinalidadeUso());
				
				if (this.getModel().getFinalidadeUso() != null) {
					saveDeclaracaoUsoAssociatePontoInterferencia(this.getModel(), this.getModel().getPontoInterferencia(), this.getModel().getFinalidadeUso());
				} 
			}
			
			// Volta de empreendimento para Finalidade de Uso
			if (event.getOldStep().equals("stepEmpreendimento") && event.getNewStep().equals("stepFinalidadeUso")) {
				
				//Volta do Empreendimento para Ponto de Interferência						
				if(event.getOldStep().equals("stepEmpreendimento") && 
						event.getNewStep().equals("stepFinalidadeUso") && 
						this.model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.BARRAMENTO)){
					
					if(((Barramento)this.model.getPontoInterferencia()).getArmazenamentoAgua()){
						return "stepPontoInterferencia";
					}
				}
				
				finalidadeUsoMB.setModel(this.getModel().getFinalidadeUso());
				finalidadeUsoMB.viewEdit();
				carregaComboFinalidadeUso();
			}
			
//			SAVE empreendimentos da declaração
			if (event.getOldStep().equals("stepEmpreendimento") && event.getNewStep().equals("stepResponsavel")) {
				if (listEmpreendimentoSalvar != null) {
					setEmpreendimentoDeclaracaoUso(listEmpreendimentoSalvar);
				}
			}

//			SAVE associar a declaração ao responsavel tecnico
			if (event.getOldStep().equals("stepResponsavel") && event.getNewStep().equals("stepResumoDeclaracaoUso")) {

				if (this.getModel().getResponsavelTecnico() != null && this.getModel().getResponsavelTecnico().getId() != null) {
					saveDeclaracaoUsoAssociatePontoInterferencia(this.getModel(), this.getModel().getPontoInterferencia(), this.getModel().getFinalidadeUso());
				}
			}
			
			if (event.getOldStep().equals("stepFinalidadeUso") && event.getNewStep().equals("stepPontoInterferencia")) {
				setFinalidadeUsoAnterior(this.getModel().getFinalidadeUso());
				this.getModel().getPontoInterferencia().loadCoordenada();
			}

		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			throw new SGIException("ERRO saveModelNextStep :"+e.getMessage(), Level.ERROR);

		}

		if (this.getConversation().isTransient()) {
			this.getConversation().begin();
		}
		this.responsavelTecnico = new PessoaFisica();
		this.responsavelTecnico = this.model.getResponsavelTecnico();
		
		return event.getNewStep();
	}

	/**
	 * Método para recuperar e persistir o Ponto de Interferencia selecionado
	 * pela declaração de uso
	 * 
	 * @return PontoInterferencia
	 * @throws Exception
	 */
	public PontoInterferencia savePontoInterferencia() throws SGIException {
		try {
			this.pontoInterferenciaMB = this.producesPontoInterferenciaMB();
			
			if (pontoInterferenciaMB.getModel().getSubBacia() == null) {
				throw new SGIErrorException("Não foi encontrada nenhuma Sub-Bacia nas coordenadas geográficas informadas.");
			}
			
			this.pontoInterferenciaMB.save(false);
			return this.pontoInterferenciaMB.getModel();
		} catch (ClassNotFoundException e) {
			log.info("ERRO"+e.getMessage());
			this.facesUtil.addErrorMessage(null, e.getMessage());
		} catch (SGIException e) {
			throw new SGIErrorException(e.getMessage());
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
		return null;
	}	

	/**
	 * Método para recuperar e persistir o Finalidade de Uso selecionado pela
	 * declaração de uso
	 * 
	 * @return FinalidadeUso
	 */
	public FinalidadeUso saveFinalidadeUso() throws SGIException {
		try {
			this.finalidadeUsoMB = this.producesFinalidadeUsoMB();
			
			this.finalidadeUsoMB.save(false);
			return this.finalidadeUsoMB.getModel();
		} catch (ClassNotFoundException e) {
			throw new SGIException("Classe finalidade de uso não encontrada!",Level.ERROR);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(),Level.ERROR); 
		}
	}

	/**
	 * Método utilizado para salvar e recuperar o objeto DeclaracaoUso
	 * associando a um ponto de interferencia.
	 * 
	 * @param declaracaoUso
	 * @return DeclracaoUso
	 */
	public void saveDeclaracaoUsoAssociatePontoInterferencia(
			DeclaracaoUso declaracaoUso, PontoInterferencia pontoInterferencia,
			FinalidadeUso finalidadeUso) throws SGIException {
		try {
			Pessoa pessoa = pessoaMB.getSessionPessoa();
			if (pessoa != null) {
				declaracaoUso.setRequerente(pessoa);
			} else {
				throw new SGIException(
						"Requerente da declaração de uso obrigatório!",
						Level.WARNING);
			}

			
			if (pontoInterferencia != null) {
				declaracaoUso.setPontoInterferencia(pontoInterferencia);
			}

			if (finalidadeUso != null) {
				declaracaoUso.setFinalidadeUso(finalidadeUso);
			} else {
				declaracaoUso.setFinalidadeUso(null);
			}
			
			this.setModel(declaracaoUsoBO.save(getModel()));
		} catch (EJBException e) {
			throw new SGIException("Erro ao salvar no banco.",Level.ERROR);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(),Level.ERROR);

		}
	}	

	

	/**
	 * Método responsável por carregar o valor do combo de finalidade de uso na edição.
	 */
	public void carregaComboFinalidadeUso() {
		if (this.model.getFinalidadeUso() instanceof AbastecimentoPublico) {
			codigoTipoFinalidadeUso = 1;
		} else if (this.model.getFinalidadeUso() instanceof Aquicultura) {
			codigoTipoFinalidadeUso = 2;
		} else if (this.model.getFinalidadeUso() instanceof AtividadesTuristicas) {
			codigoTipoFinalidadeUso = 3;
		} else if (this.model.getFinalidadeUso() instanceof ConsumoHumano) {
			codigoTipoFinalidadeUso = 4;
		} else if (this.model.getFinalidadeUso() instanceof DessedentacaoAnimal) {
			codigoTipoFinalidadeUso = 5;
		} else if (this.model.getFinalidadeUso() instanceof EstacaoTratamentoEsgoto) {
			codigoTipoFinalidadeUso = 6;
		} else if (this.model.getFinalidadeUso() instanceof Hidreletrica) {
			codigoTipoFinalidadeUso = 7;
		} else if (this.model.getFinalidadeUso() instanceof Termeletrica) {
			codigoTipoFinalidadeUso = 8;
		} else if (this.model.getFinalidadeUso() instanceof Industria) {
			codigoTipoFinalidadeUso = 9;
		} else if (this.model.getFinalidadeUso() instanceof InfraEstrutura) {
			codigoTipoFinalidadeUso = 10;
		} else if (this.model.getFinalidadeUso() instanceof Irrigacao) {
			codigoTipoFinalidadeUso = 11;
		} else if (this.model.getFinalidadeUso() instanceof Mineracao) {
			codigoTipoFinalidadeUso = 12;
		} else if (this.model.getFinalidadeUso() instanceof OutrasFinalidades) {
			codigoTipoFinalidadeUso = 13;
		}
	}

	/**
	 * Método para alterar a situação da Declaração de Uso para enviada
	 */
	public String sendDeclaracaoUso() {
		try {
			declaracaoUsoBO.enviarDeclaracaoUso(this.model);
			return getRedirect();
		} catch(FalhaEnvioEmailException e){
			e.printStackTrace();
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addWarningMessage(null, e.getMessage());
            return getRedirect();
        }catch (SGIException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		} catch (Exception e){
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar enviar esta Declaração de Uso. Favor contatar o suporte.");
		}
		return null;
	}

	public String getRedirect() {
		if (urlReturn != null){
			String url = new String(urlReturn);
			urlReturn = null;
			return url;
		}
		return  super.viewDefaultRedirect();

	}

	/**
	 * Método para verificar se a declaração de uso é sujeita a Outorga
	 */
	public void passivelDeOutorga(){
		if (this.getModel().getPontoInterferencia().getLatitude() != null
				&& this.getModel().getPontoInterferencia() != null) {
			// Buscando os pontos de interferência no mesmo ponto
			try {
				String lat = geoUtil.segundoDecimalToGrauDecimal(
						this.getModel().getPontoInterferencia().getLatitude()).toString();
				String lon = geoUtil.segundoDecimalToGrauDecimal(
						this.getModel().getPontoInterferencia().getLongitude()).toString();

				if (lat != null && lon != null && !lat.isEmpty() && !lon.isEmpty()) {
					// Chamando método para busca
					Integer pontos[] = geoUtil
							.pesquisaPontosPorCoordenada(
									lat,
									lon,
									Integer.parseInt(this.getModel()
											.getPontoInterferencia()
											.getProjecaoLocalizacaoPonto()
											.getCodigo()), 0);

					if (pontos != null && pontos.length > 0) {

					}
				}
			} catch (SGIException e) {
				this.facesUtil.addMessage(e);
			}
		}
	}
	
	/**
	 * Método para retornar à tela default quando envio não é confirmado
	 */
	public String dontSendDeclaracaoUso() {
		try {
			return getRedirect();
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		}
		return null;
	}
	
	/**
	 * Método para mudar a pagina do ponto de interferencia
	 * @throws SGIException 
	 */
	public void changeSourcePage() throws SGIException {
		if (getModel().getTipoPontoInterferencia() != null) {
			
			if (getTipoPontoInterferenciaAnterior() == null) {
				setTipoPontoInterferenciaAnterior(this.getModel().getTipoPontoInterferencia().getId());
			}
			switch (this.getModel().getTipoPontoInterferencia()) {
			case BARRAMENTO:
				this.getModel().setPontoInterferencia(new Barramento());
				break;
			case CAPTACAOSUPERFICIAL:
				this.getModel().setPontoInterferencia(new CaptacaoSuperficial());
				break;
			case CAPTACAOSUBTERRANEA:
				this.getModel().setPontoInterferencia(new CaptacaoSubterranea());
				break;
			case LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES:
				this.getModel().setPontoInterferencia(new Lancamento());
				break;
			case OUTROSUSOS:
				this.getModel().setPontoInterferencia(new OutrosUsos());
				break;
			default:
				setSourcePage("");
				break;
			}
			resetConfiguracaoVazaoCaptacao();
			setSourcePage("/ceurh/"
					+ this.model.getPontoInterferencia().getClass().getSimpleName().toLowerCase()
					+ "/new.xhtml");
			
		} else {
			setSourcePage("");
		}
	}
	
	public void changeSourcePageFinalidadeUso() throws SGIException {
		if (this.getModel().getTipoFinalidadeUso() != null) {
			
			setFinalidadeUsoAnterior(this.getModel().getFinalidadeUso());
			
			switch (this.getModel().getTipoFinalidadeUso()) {
			case ABASTECIMENTOPUBLICO:
				this.getModel().setFinalidadeUso(new AbastecimentoPublico());
				break;
			
			case AQUICULTURA:
				this.getModel().setFinalidadeUso(new Aquicultura());
				break;
			
			case ATIVIDADESTURISTICAS:
				this.getModel().setFinalidadeUso(new AtividadesTuristicas());
				break;
			
			case CONSUMOHUMANO:
				this.getModel().setFinalidadeUso(new ConsumoHumano());
				break;
			
			case DESSENDENTACAOANIMAL:
				this.getModel().setFinalidadeUso(new DessedentacaoAnimal());
				break;
			
			case ESTACAODETRATAMENTODEESGOTO:
				this.getModel().setFinalidadeUso(new EstacaoTratamentoEsgoto());
				break;
			
			case GERACAODEENERGIAHIDRELETRICA:
				this.getModel().setFinalidadeUso(new Hidreletrica());
				break;

			case GERACAODEENERGIATERMELETRICA:
				this.getModel().setFinalidadeUso(new Termeletrica());
				break;

			case INDUSTRIA:
				this.getModel().setFinalidadeUso(new Industria());
				break;

			case INFRAESTRUTURA:
				this.getModel().setFinalidadeUso(new InfraEstrutura());
				break;

			case IRRIGACAO:
				this.getModel().setFinalidadeUso(new Irrigacao());
				break;

			case MINERACAO:
				this.getModel().setFinalidadeUso(new Mineracao());
				break;

			case OUTRASFINALIDADESDEUSO:
				this.getModel().setFinalidadeUso(new OutrasFinalidades());
				break;
			
			/* 
			 * Adicionado para Tipo de Interferência do tipo Lançamento 
			 */
			case ESGOTAMENTOSANITARIO:
				this.getModel().setFinalidadeUso(new EstacaoTratamentoEsgoto());
				break;

			default:
				break;
			}

			setSourcePageFinalidadeUso("/ceurh/"
					+ this.model.getFinalidadeUso().getClass().getSimpleName().toLowerCase()
					+ "/new.xhtml");
		} else if(this.getModel().getTipoFinalidadeUso() == null) {
			setSourcePageFinalidadeUso(null);
		}
	}


	@SuppressWarnings({ "unchecked", "rawtypes" })
	public BaseMB<PontoInterferencia> producesPontoInterferenciaMB() throws ClassNotFoundException {
		if (this.getModel() == null || this.getModel()
				.getPontoInterferencia() == null) {
			return null;
		}
		Class<? extends PontoInterferencia> entityClass = this.getModel().getPontoInterferencia().getClass();
		
		Package packageMB = this.getClass().getPackage();
		
		String beanName = packageMB.getName()+"."+entityClass.getSimpleName()+ "MB";
		Bean bean = (Bean) beanManager.getBeans(Class.forName(beanName)).iterator().next();
		CreationalContext cc = beanManager.createCreationalContext(bean);
		BaseMB<PontoInterferencia> baseMB = (BaseMB<PontoInterferencia>) beanManager.getReference(bean, Class.forName(beanName), cc);
		return baseMB;
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public BaseMB<FinalidadeUso> producesFinalidadeUsoMB() throws ClassNotFoundException {
		
		if (getFinalidadeUsoAnterior() != null && this.getModel().getFinalidadeUso() == null ) {
			if(this.getModel().getTipoPontoInterferencia().equals(TipoPontoInterferencia.BARRAMENTO) && !((Barramento)this.getModel().getPontoInterferencia()).getArmazenamentoAgua())
				this.getModel().setFinalidadeUso(getFinalidadeUsoAnterior());
		}
		
		if (getFinalidadeUsoAnterior() == null && this.getModel() == null || this.getModel().getFinalidadeUso() == null) {
			return null;
		}
		
		Class<? extends FinalidadeUso> entityClass = this.getModel().getFinalidadeUso().getClass();
		
		Package packageMB = this.getClass().getPackage();
		
		String beanName = packageMB.getName()+"."+entityClass.getSimpleName()+ "MB";
		Bean bean = (Bean) beanManager.getBeans(Class.forName(beanName)).iterator().next();
		
		CreationalContext cc = beanManager.createCreationalContext(bean);
		BaseMB<FinalidadeUso> baseMB = (BaseMB<FinalidadeUso>) beanManager
				.getReference(bean, Class.forName(beanName), cc);

		return baseMB;
	}

	public String cancelarDeclaracaoUso() throws SGIException {
		if (model == null) {
			facesUtil.addWarningMessage(null, "Favor selecionar uma Declaração de Uso.");
			return null;
		}
		switch (model.getSituacao()){
			case INCOMPLETA:
			case RETIFICADA:
			case EM_RETIFICACAO:
			case OUTORGADO:
				facesUtil.addWarningMessage(null, "Declaração de Uso " + model.getNumero() + " está em " + model.getSituacao().getValor() + " não é possivel cancelar.");
				return null;
		}
		if (model.getSituacao().equals(SituacaoDeclaracaoUso.CANCELADA)) {
			facesUtil.addWarningMessage(null, "Declaração de Uso " + model.getNumero() + " já foi cancelada.");
			return null;
		}
		try {
			if(model.getSituacao().equals(SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA)){
				if(processoOutorgaBO.existeProcessoVinculadoPermiteCancelarEstaDeclaracaoUso(model)){
					declaracaoUsoBO.validaSeEstaComProcessoOutorgaCancelado(model);
				}
			}
		} catch (SGIException e) {
			facesUtil.addWarningMessage(null, e.getMessage());
			return null;
		}

		if (this.getConversation().isTransient()) {
			this.getConversation().begin();
		}

		return "cancelar?faces-redirect=true";
	}

	public String saveCancelarDeclaracaoUso() {
		try {
			declaracaoUsoBO.cancelarDeclaracaoUso(model);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		} finally {
			try {
				sendMailGrh(this.model);
			} catch (Exception exception) {
				facesUtil.addErrorMessage(null, exception.getMessage());
				return null;
			}
		}
		return "default?faces-redirect=true";
	}
	
	public String validarDeclaracaoUso() throws SGIException {
		if (model == null) {
			facesUtil.addWarningMessage(null, "Favor selecionar uma Declaração de Uso.");
			return null;
		}

		setObservacao(null);
		setCoordenadasDetailSisla();
		viewDetailDeclaracaoUso(true);
		return "validar?faces-redirect=true";
	}
	
	public String outorgaDeclaracaoUso() throws SGIException {
		try {
			declaracaoUsoBO.outorgarDeclaracaoUso(model);
			return	facesUtil.redirectToPageWithMessage("default?faces-redirect=true","Uso outorgável realizado com sucesso!", SGIException.Level.INFO);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}

	public String aceitarDeclaracaoUso() {
		try {
			this.model.setObservacoes(getObservacao());
			declaracaoUsoBO.validarDeclaracaoUso(model, getSessionTecnico());
			//envia email
			sendEmailAceitar();			
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		return "default?faces-redirect=true"; 		
	}	
	
	public String recusarDeclaracaoUso() {
		try {
			this.model.setObservacoes(getObservacao());
			declaracaoUsoBO.recusarDeclaracaoUso(model, getSessionTecnico());
			//envia email
			sendEmailRecusar();			
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		return "default?faces-redirect=true";
	}
	
	public String viewDetailInterno() {
		if (model == null) {
			facesUtil.addWarningMessage(null, "Favor selecionar uma Declaração de Uso.");
			return null;
		}

		setCoordenadasDetailSisla();
			
		if (this.getConversation().isTransient()) {
			this.getConversation().begin();
		}
		
		try {
			viewDetailDeclaracaoUso(true);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		
		return "detail?faces-redirect=true";
	}

	public PessoaFisica getSessionTecnico() throws SGIException {
		Integer pessoaFisicaId = pessoaMB.getSessionPessoaFisica().getId();
		return tecnicoBO.findById(PessoaFisica.class, pessoaFisicaId);
	}
	
	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<DeclaracaoUso>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<DeclaracaoUso> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
				if (security.getProfile().equals(TipoPessoa.TECNICO)) {
					datasource = declaracaoUsoBO.findAllInterno(startingAt, maxPerPage);
					if (getRowCount() == 0) {
						setRowCount(declaracaoUsoBO.countAllInterno().intValue());
					}
				} else {
					datasource = list = declaracaoUsoBO.findAllExterno(security.getLoggedIn(), startingAt, maxPerPage);
					if (getRowCount() == 0) {
						setRowCount(declaracaoUsoBO.countAllExterno(security.getLoggedIn()).intValue());
					}
				}
				
				setPageSize(maxPerPage);
				return datasource;
			}
		};
	}

	public void sendEmailAceitar() {
		if (model.getRequerente() == null || "".equals(model.getRequerente().getEmail()))
			return;
		
		try {
			XSendMail mail = new XSendMail();
			// Variáveis do template
			String template = FacesUtil.getContextPath() +  "public/email/declaracaouso/declaracaoAceite.html"; 

			// recuperando JSP que será utilizado no template do email
			String messageTemplate = null;
			messageTemplate = XMail.generateTemplate(template,XMail.FILE);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("DECLARACAO.NUMERO", model.getNumero());
			map.put("PESSOA.NOME", model.getRequerente().getNomePessoa());
			map.put("SERVER.HOST", XContext.VariableModule.getVariableByName("SERVER.HOST"));

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);

			//mail.addEmail("leandrocm87@gmail.com");
			mail.addEmail(model.getRequerente().getEmail());
			mail.setSubject("IMASUL - Declaração de Uso aceita");
			mail.setMessage(messageBody);
			mail.send();
		} catch (XMailException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		} catch (HTTPException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		}
	}

	public void sendEmailRecusar() {
		if (model.getRequerente() == null || "".equals(model.getRequerente().getEmail()))
			return;
		
		try {
			XSendMail mail = new XSendMail();
			// Variáveis do template
			String template = FacesUtil.getContextPath() +  "public/email/declaracaouso/declaracaoRecusa.html"; 

			// recuperando JSP que será utilizado no template do email
			String messageTemplate = null;
			messageTemplate = XMail.generateTemplate(template,XMail.FILE);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("DECLARACAO.NUMERO", model.getNumero());
			map.put("PESSOA.NOME", model.getRequerente().getNomePessoa());
			map.put("SERVER.HOST", XContext.VariableModule.getVariableByName("SERVER.HOST"));

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);

			//mail.addEmail("leandrocm87@gmail.com");
			mail.addEmail(model.getRequerente().getEmail());
			mail.setSubject("IMASUL - Declaração de Uso recusada");
			mail.setMessage(messageBody);
			mail.send();
		} catch (XMailException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		} catch (HTTPException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		}
	}
	
	/**
	 * Método para o envio de email ao grupo da GRH para comunicar o cancelamento de uma declaração de uso.
	 * @param numeroDeclaracaoUso
	 * @throws SGIInfoException
	 */
	public void sendMailGrh(DeclaracaoUso declaracaoUso) throws SGIInfoException{
		if(declaracaoUso == null){
			throw new SGIInfoException("Declaração de uso inválido!");
		}
		
		try{
			XSendMail mail = new XSendMail();
			// Variáveis do template
			String template = FacesUtil.getContextPath() +  "public/email/declaracaouso/declaracaoCancelamento.html"; 

			// recuperando JSP que será utilizado no template do email
			String messageTemplate = null;
			messageTemplate = XMail.generateTemplate(template,XMail.FILE);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("DECLARACAO.NUMERO", declaracaoUso.getNumero());
//			map.put("PESSOA.NOME", model.getRequerente().getNomePessoa());
			map.put("SERVER.HOST", XContext.VariableModule.getVariableByName("SERVER.HOST"));

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);

			mail.addEmail(XContext.VariableModule.getVariableByName("FLORESTAL.EMAIL.GRH"));
			mail.setSubject("IMASUL - Cancelamento da Declaração de Uso");
			mail.setMessage(messageBody);
			mail.send();
		} catch (XMailException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		} catch (HTTPException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIInfoException("Falha no envio do email, favor contactar ÓRGÃO AMBIENTAL.");
		}
	}	
	
	public void validaImprimir() {
		try {
			if (model == null) {
				this.facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
				return;
			}
			if ((SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA).equals(this.getModel().getSituacao())) {
				this.facesUtil.addErrorMessage(null, "Para Declarações de Uso que estão Sujeito a Outorga, não há emissão de certificado" +
																			", visto que a Outorga deve ser solicitada conforme o estabelecido. ");
				//"estabelecido pelo art. 28 do Decreto Estadual 13.990 de 2 de Julho de 2014");
				return;
			}
			if (!(SituacaoDeclaracaoUso.VALIDADA).equals(this.getModel().getSituacao())) {
				this.facesUtil.addErrorMessage(null, "O Certificado de Declaração de Uso só pode ser impresso após ser validado.");
				return;
			}
		} catch(Exception e){
			e.printStackTrace();
		}
	}

	public void validaImprimirCertificadoInscricao() {
		try {
			if (model == null) {
				this.facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
				return;
			}
			if(!EnumSet.of(SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA, SituacaoDeclaracaoUso.ENVIADA).contains(this.getModel().getSituacao())){
				this.facesUtil.addErrorMessage(null, "O Certificado de Inscrição no Cadastro Declaração de Uso só pode ser impresso nas situações Enviada ou Sujeito a Outorga. " +
						"Caso sua Declaração esteja validada imprima o Certificado de Declaração de Uso.");
				return;
			}
		} catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void imprimir() {

		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection();
		try {				
				Map<String, Object> params = new HashMap<String, Object>();
				params.put("id", model.getId());

				HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
				String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
				params.put("IMAGE_DIR", imageDir);
				String port = String.valueOf(request.getServerPort());
				String serverName = request.getScheme() + "://" + request.getServerName();
				params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));

				params.put("hashblockchain", model.getHashBlockchain());

				params.put("urlqrcode", HostClient.HOST_URL_BLUETRIX);

				String report = reportUtil.getCaminhoArquivo() + "/" + "certificadoDeclaracaoUso.jasper";
				JasperPrint print = JasperFillManager.fillReport(report, params, conn);

				reportUtil.viewRelatorio("application/pdf", print);
			
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		} catch (JRException e) {
			e.printStackTrace();
		} finally {
			try {
				conn.close();
			} catch (SQLException e) {
				facesUtil.addErrorMessage(null, e.getMessage());
			}
		}
	}

	public void imprimirCertificadoInscricao() {

		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection();
		String qrCode = "";
		try {
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("id", model.getId());

			HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
			String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
			params.put("IMAGE_DIR", imageDir);
			String port = String.valueOf(request.getServerPort());
			String serverName = request.getScheme() + "://" + request.getServerName();
			params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));

			params.put("hashblockchain", model.getHashBlockchain());

			params.put("urlqrcode", HostClient.HOST_URL_BLUETRIX);

			String report = reportUtil.getCaminhoArquivo() + "/" + "certificadoInscricaoCEURH.jasper";
			JasperPrint print = JasperFillManager.fillReport(report, params, conn);

			reportUtil.viewRelatorio("application/pdf", print);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		} catch (JRException e) {
			e.printStackTrace();
		} finally {
			try {
				conn.close();
			} catch (SQLException e) {
				facesUtil.addErrorMessage(null, e.getMessage());
			}
		}
	}

	public String duplicarDeclaracaoUso() {
		if (model == null) {
			facesUtil.addErrorMessage(null, "É necessário selecionar uma Declaração de Uso.");
			return null;
		}
		try {
			setModel(declaracaoUsoBO.duplicarDeclaracaoUso(model));
			return viewEdit();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}


	public String registraBlockchainBase64(JasperPrint print, boolean desconectar) throws JRException {

		byte[] byteArray = JasperExportManager.exportReportToPdf(print);
		String encodeToString = Base64.encodeBase64String(byteArray);

		BlockchainBase64RequestDTO blockchainBase64RequestDTO = new BlockchainBase64RequestDTO();
		blockchainBase64RequestDTO.setBase64Documento(encodeToString);

		CeurhServiceClientImp ceurhServiceClient = new CeurhServiceClientImp();
		BlockchainBase64ResponseDTO response = ceurhServiceClient.registrarBlockchainBase64(blockchainBase64RequestDTO, desconectar);
		return response.getHashBlockchain();
	}


	public void deletePontoInterferencia() throws SGIException {
		if (this.getModel().getPontoInterferencia() != null) {
			
			try {
				this.pontoInterferenciaMB.getBo().delete(this.getModel().getPontoInterferencia());
			} catch (Exception e) {
				throw new SGIException("Não foi possivel excluir o ponto de interferencia relacionado anteriormente.",Level.ERROR);
			}
		}
	}
	
	public void deleteFinalidadeUso() throws SGIException {
		if (this.getModel().getFinalidadeUso() != null) {
			
			try {
				this.finalidadeUsoMB.getBo().delete(this.getModel().getFinalidadeUso());
			} catch (Exception e) {
				throw new SGIException("Não foi possivel excluir a finalidade de uso relacionado anteriormente.",Level.ERROR);
			}
		}
	}
	
	public DeclaracaoUso getGerada() {
		try {
			gerada = declaracaoUsoBO.findAllDeclaracoesGeradas(model);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		
		return gerada;
	}

	public void setGerada(DeclaracaoUso gerada) {
		this.gerada = gerada;
	}
	
	public void viewDetailGerada() {
		this.model = this.gerada;
		try {
			viewDetailDeclaracaoUso(true);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public String getLatDetailSisla() {
		return latDetailSisla;
	}

	public void setLatDetailSisla(String latDetailSisla) {
		this.latDetailSisla = latDetailSisla;
	}

	public String getLongDetailSisla() {
		return longDetailSisla;
	}

	public void setLongDetailSisla(String longDetailSisla) {
		this.longDetailSisla = longDetailSisla;
	}

	public String getDataDetail() {
		return new SimpleDateFormat("dd/MM/yyyy").format(model.getDataCriacao());
	}

	@Override
	public String delete() {
		try {
			declaracaoUsoBO.delete(model);
			list = declaracaoUsoBO.findAllExterno(pessoaMB.getSessionPessoa());
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return "default";
		}
		//Definindo o model como null para que o crudBar desabilite o botão de excluir.
		model = null;
		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return "default";
	}

	public void handleRedirectDetail() {
		try {
			FacesUtil.getFacesContext().getExternalContext().redirect(
					FacesUtil.getContextPath() + "/ceurh/declaracaouso/interno/detail.xhtml");
		} catch (IOException e) {
			e.printStackTrace();
		} 
	}

	/**
	 * Método para setar o objeto pessoa na seleção do componente
	 * @param event
	 */
	public void handleSelectPessoaFisica(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof PessoaFisica) {
			this.model.setResponsavelTecnico((PessoaFisica) event.getObject());
		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar responsavel técnico.");
		}
	}
	
	/**
	 * Método para o retorno da soma das vazões em L/s
	 */
	public Double getSomaVazoes(){
		List<DeclaracaoUso> listDeclaracoes = getDeclaracoesNoMesmoPonto();
		Double soma = 0.0d;
		for(DeclaracaoUso declaracaoUso : listDeclaracoes){
			ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao = declaracaoUsoBO.getMaxConfiguracaoVazaoCaptacaoByDeclaracaoUso(declaracaoUso);
			if(configuracaoVazaoCaptacao != null){
				if(configuracaoVazaoCaptacao.getUnidadeVazaoCaptacao().equals(UnidadeVazao.LITROS_POR_SEGUNDO)){
					soma += configuracaoVazaoCaptacao.getCapacidade();
				} else {
					soma += configuracaoVazaoCaptacao.getCapacidade() * UnidadeVazao.LITROS_POR_SEGUNDO.getFator();
				}
			}
		}
		
		return soma;
	}
	
	public String getSomaVazoesFormatado(){
		Double soma = getSomaVazoes();
		String somaLps = formatNumber(soma);
		String somaMcph = formatNumber(soma * UnidadeVazao.METROS_CUBICOS_POR_HORA.getFator());
		return String.format("%s %s ou %s %s", somaLps, UnidadeVazao.LITROS_POR_SEGUNDO.getSimbolo(),
				somaMcph , UnidadeVazao.METROS_CUBICOS_POR_HORA.getSimbolo());
	}
	
	/**
	 * Método que verifica se a pessoa é do tipo TÉCNICO
	 * @return
	 */
	public boolean getIsTecnico(){
		return pessoaMB.getSessionPessoa().getTipo().equals(TipoPessoa.TECNICO);
	}
	
	public boolean getIsDetailAnalise(){
		return isDetailAnalise;
	}
	
	public void setIsDetailAnalise(Boolean isDetailAnalise) {
		this.isDetailAnalise = isDetailAnalise;
	}
	
	/*
	 * 
	 * MÉTODOS PARA MANIPULAÇÃO DE COORDENADAS
	 * 
	 */
	
	private void setCoordenadasDetailSisla(){
		if (this.getModel().getPontoInterferencia() instanceof Barramento) {
			setLatDetailSisla(((Barramento) this.getModel().getPontoInterferencia()).getLatitudeEixo());
			setLongDetailSisla(((Barramento) this.getModel().getPontoInterferencia()).getLongitudeEixo());
		} else {
			setLatDetailSisla(getModel().getPontoInterferencia().getLatitude());
			setLongDetailSisla(getModel().getPontoInterferencia().getLongitude());
		}
			
		setLatDetailSisla(getLatDetailSisla().replace("'", "\\'"));
		setLongDetailSisla(getLongDetailSisla().replace("'", "\\'"));

		setLatDetailSisla(getLatDetailSisla().replace("\"", ""));
		setLongDetailSisla(getLongDetailSisla().replace("\"", ""));
	}
	
	public void addEmpreendimento(){
		if(!listEmpreendimentoSalvar.contains(empreendimentoSelecionado)){
			listEmpreendimentoSalvar.add(empreendimentoSelecionado);
		}else{
			this.facesUtil.addInfoMessage(null, "Este empreendimento já está na lista.");
		}
		empreendimentoSelecionado = null;
	}
	
	public void removeEmpreendimento(Empreendimento empreendimento){
		if(listEmpreendimentoSalvar.contains(empreendimento)){
			listEmpreendimentoSalvar.remove(empreendimento);
		}
	}

	public List<Empreendimento> getListEmpreendimento() {
		if (listEmpreendimento == null && security.getLoggedIn() != null) {
			listEmpreendimento = empreendimentoBO.findAllByRequerente(security.getLoggedIn());
		}
		return listEmpreendimento;
	}

	public void setListEmpreendimento(List<Empreendimento> listEmpreendimento) {
		this.listEmpreendimento = listEmpreendimento;
	}

	public Empreendimento getEmpreendimentoSelecionado() {
		return empreendimentoSelecionado;
	}

	public void setEmpreendimentoSelecionado(
			Empreendimento empreendimentoSelecionado) {
		this.empreendimentoSelecionado = empreendimentoSelecionado;
	}

	public List<Empreendimento> getListEmpreendimentoSalvar() {
		return listEmpreendimentoSalvar;
	}

	public void setListEmpreendimentoSalvar(
			List<Empreendimento> listEmpreendimentoSalvar) {
		this.listEmpreendimentoSalvar = listEmpreendimentoSalvar;
	}

	public TabView getTab() {
		return tab;
	}

	public void setTab(TabView tab) {
		this.tab = tab;
	}
	
	public List<DeclaracaoUso> getDeclaracoesNoMesmoPonto() {
		List<DeclaracaoUso> declaracoesUso = new ArrayList<>();
		if(model != null && model.getPontoInterferencia() != null){
			if (this.getModel().getPontoInterferencia().getLatitude() != null
					&& this.getModel().getPontoInterferencia() != null) {
				// Buscando os pontos de interferência no mesmo ponto
				try {
					if (model.getPontoInterferencia().getLatitude() != null && model.getPontoInterferencia().getLongitude() != null) {
						// Chamando método para busca
						Integer pontos[] = declaracaoUsoBO.getPontosPorWKT(model);
						if (pontos != null && pontos.length > 0) {
							declaracoesUso = declaracaoUsoBO.findByPontosInterferencia(model, pontos);
							return declaracoesUso;
						}
					}
				} catch (SGIException e) {
					this.facesUtil.addMessage(e);
				}
			}
		}
		
		return declaracoesUso;
	}
	
	public List<DeclaracaoUso> getSomaVazaoDeclaracoesSemModel() {
		List<DeclaracaoUso> declaracoesUso = new ArrayList<>();
		if(this.model != null && this.model.getPontoInterferencia() != null){
			if (this.getModel().getPontoInterferencia().getLatitude() != null
					&& this.getModel().getPontoInterferencia() != null) {
				// Buscando os pontos de interferência no mesmo ponto
				try {
					if (model.getPontoInterferencia().getLatitude() != null && model.getPontoInterferencia().getLongitude() != null) {
						// Chamando método para busca
						Integer pontos[] = declaracaoUsoBO.getPontosPorWKT(model);
						if (pontos != null && pontos.length > 0) {
							declaracoesUso = declaracaoUsoBO.findByPontosInterferencia(model, pontos);
							if (declaracoesUso.contains(model)) {
								declaracoesUso.remove(model);
							}
							return declaracoesUso;
						}
					}
				} catch (SGIException e) {
					this.facesUtil.addMessage(e);
				}
			}
		}
		return declaracoesUso;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
		this.model = declaracaoUsoBO.findById(DeclaracaoUso.class, id);
		viewDetailInterno();
	}

	public PessoaFisica getResponsavelTecnico() {
		return responsavelTecnico;
	}

	public void setResponsavelTecnico(PessoaFisica responsavelTecnico) {
		this.responsavelTecnico = responsavelTecnico;
	}

	/**
	 * @return the coordenadaPesquisa
	 */
	public CoordenadaDMS getCoordenadaPesquisa() {
		return coordenadaPesquisa;
	}

	/**
	 * @param coordenadaPesquisa the coordenadaPesquisa to set
	 */
	public void setCoordenadaPesquisa(CoordenadaDMS coordenadaPesquisa) {
		this.coordenadaPesquisa = coordenadaPesquisa;
	}

	/**
	 * @return the tipoIdentificacao
	 */
	public String getTipoIdentificacao() {
		return tipoIdentificacao;
	}

	/**
	 * @param tipoIdentificacao the tipoIdentificacao to set
	 */
	public void setTipoIdentificacao(String tipoIdentificacao) {
		this.tipoIdentificacao = tipoIdentificacao;
	}

	@Override
	public void clearFilters() {
		coordenadaPesquisa = new CoordenadaDMS();
		tipoIdentificacao = "CPF";
		super.clearFilters();
	}

	@Override
	public String lazySearch() {
		if (coordenadaPesquisa.isValid()) {
			filters.put("coordenadaPonto", coordenadaPesquisa);
		}
		return super.lazySearch();
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(DeclaracaoUso.class, declaracaoUsoBO, filters);
		}
	}
	
	public List<Integer> getListHoras() {
		if(list != null){
			return listHoras;
		}else{
			listHoras = new ArrayList<>();
			for(int i=1; i<=24; i++){
				listHoras.add(i);
			}
			return listHoras;
		}
	}
	
	public List<Integer> getListMinutos() {
		if(list != null){
			return listMinutos;
		}else{
			listMinutos = new ArrayList<>();
			for(int i=0; i<=60; i++){
				listMinutos.add(i);
			}
			return listMinutos;
		}
	}
	
	public void changeTodosAnos() {
		this.todosAnos = !this.todosAnos;
	}
	
	public boolean addConfiguracaoVazaoCaptacao() {
		
		if(model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES) && listConfiguracaoVazaoCaptacao.size() >= 1 && !atualizandoConfiguracaoVazaoCaptacao){
			facesUtil.addErrorMessage(null, "Para o Ponto de Interferência Lançamento, Transporte e Disposição Final de Efluentes é permitido somente um Regime de Lançamento.");
			return false;
		}

		if(!validaHorasEminutosVazao()) {
			facesUtil.addErrorMessage(null, "Ao incluir um Regime de Captação/Lançamento não é permitido que os campos de horas e minutos " +
					"estejam zerados.");
			return false;
		}
		
		if(this.listMesesAno.isEmpty()) {
			this.facesUtil.addErrorMessage(null, "Mêses - Preenchimento Obrigatório");
			return false;
		}
		
		validacaoUtil.assertRequired(this.configuracaoVazaoCaptacao.getCapacidade(), "Vazão de Captação Máxima Instantânea - Preenchimento Obrigatório");
		
		if(model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES)){
			validacaoUtil.assertRequired(this.configuracaoVazaoCaptacao.getVazaoMedia(), "Vazão Média de Lançamento - Preenchimento Obrigatório");
		}
		
		validacaoUtil.assertRequired(this.configuracaoVazaoCaptacao.getHorasDia(), "Horas por Dia - Preenchimento Obrigatório")
		.assertRequired(this.configuracaoVazaoCaptacao.getMinutosDia(), "Horas por Dia - Preenchimento Obrigatório")
		.assertRequired(this.configuracaoVazaoCaptacao.getDiaMes(), "Dias do Mês - Preenchimento Obrigatório");
		
		if(!validacaoUtil.isValid()) {
			return false;
		}
		
		if(this.configuracaoVazaoCaptacao.getCapacidade() <= new Double(0)){
			if(model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES)){
				this.facesUtil.addErrorMessage(null, "Vazão Máxima de Lançamento - Valor deve ser maior que zero.");
			}else{
				this.facesUtil.addErrorMessage(null, "Vazão de Captação Máxima Instantânea - Valor deve ser maior que zero.");
			}
			return false;
		}
		
		this.configuracaoVazaoCaptacao.setDeclaracaoUso(this.model);
		if (this.listConfiguracaoVazaoCaptacao.contains(configuracaoVazaoCaptacao)) {
			this.listConfiguracaoVazaoCaptacao
					.remove(configuracaoVazaoCaptacao);
		}
		if(todosAnos) {
			for(MesesAno mes : this.listMesesAno) {
				for(ConfiguracaoVazaoCaptacao configuracao : this.listConfiguracaoVazaoCaptacao){					
					List<MesesAno> meses = new ArrayList<MesesAno>();
					for(ConfiguracaoVazaoCaptacaoMesesAno configuracaoMeses : configuracao.getConfiguracaoVazaoCaptacaoMesesAnos()) {
						meses.add(configuracaoMeses.getMesesAno());
					}
					
					if(meses.contains(mes)) {
						this.facesUtil.addErrorMessage(null, "O período informado já está cadastrado em outro regime de captação.");
						return false;
					}
				}
			}
			
			this.configuracaoVazaoCaptacao.setAnoInicio(null);
			this.configuracaoVazaoCaptacao.setAnoFim(null);
		} else {
			for(int ano = this.configuracaoVazaoCaptacao.getAnoInicio(); ano <= this.configuracaoVazaoCaptacao.getAnoFim(); ano++) {
				for(MesesAno mes : this.listMesesAno) {
					for(ConfiguracaoVazaoCaptacao configuracao : this.listConfiguracaoVazaoCaptacao){
						List<MesesAno> meses = new ArrayList<MesesAno>();
						for(ConfiguracaoVazaoCaptacaoMesesAno configuracaoMeses : configuracao.getConfiguracaoVazaoCaptacaoMesesAnos()) {
							meses.add(configuracaoMeses.getMesesAno());
						}
						
						if(meses.contains(mes) && ((configuracao.getAnoInicio() == null && configuracao.getAnoFim() == null) || (ano >= configuracao.getAnoInicio() && ano <= configuracao.getAnoFim()))){
							this.facesUtil.addErrorMessage(null, "O período informado já está cadastrado em outro regime de captação.");
							return false;
						}
					}
				}
			}
		}
		
		if(this.configuracaoVazaoCaptacao.getHorasDia() == 24){
			this.configuracaoVazaoCaptacao.setMinutosDia(0);
		}
		
		setupConfiguracaoVazaoCaptacaoMesesAno();
		this.listConfiguracaoVazaoCaptacao.add(this.configuracaoVazaoCaptacao);
		resetConfiguracaoVazaoCaptacao();
		return true;
	}
	
	public void setupConfiguracaoVazaoCaptacaoMesesAno() {
		this.configuracaoVazaoCaptacao.getConfiguracaoVazaoCaptacaoMesesAnos().clear();
		for(MesesAno mes : this.listMesesAno) {
			ConfiguracaoVazaoCaptacaoMesesAno configuracaoMes = new ConfiguracaoVazaoCaptacaoMesesAno(this.configuracaoVazaoCaptacao, mes);
			this.configuracaoVazaoCaptacao.getConfiguracaoVazaoCaptacaoMesesAnos().add(configuracaoMes);
		}
	}
	
	public void deleteConfiguracaoVazaoCaptacao(ConfiguracaoVazaoCaptacao configuracao) {
		this.listConfiguracaoVazaoCaptacao.remove(configuracao);
	}
	
	public void atualizarConfiguracaoVazaoCaptacao(ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao) {
		atualizandoConfiguracaoVazaoCaptacao = true;
		this.configuracaoVazaoCaptacao = configuracaoVazaoCaptacao;
		this.configuracaoVazaoCaptacaoAnterior = configuracaoVazaoCaptacao;
		if(configuracaoVazaoCaptacao.getAnoInicio() == null && configuracaoVazaoCaptacao.getAnoFim() == null){
			this.todosAnos = true;
			this.configuracaoVazaoCaptacao.setAnoInicio(this.minAno+10);
			this.configuracaoVazaoCaptacao.setAnoFim(this.maxAno-10);
		}
		this.listMesesAno = new ArrayList<MesesAno>();
		
		for(ConfiguracaoVazaoCaptacaoMesesAno configuracoesMeses : configuracaoVazaoCaptacao.getConfiguracaoVazaoCaptacaoMesesAnos()){
			this.listMesesAno.add(configuracoesMeses.getMesesAno());
		}
	}
	
	public void resetConfiguracaoVazaoCaptacao(){
		this.listMesesAno = new ArrayList<MesesAno>();
		this.todosAnos = false;
		this.configuracaoVazaoCaptacao = new ConfiguracaoVazaoCaptacao();
		this.configuracaoVazaoCaptacaoAnterior = new ConfiguracaoVazaoCaptacao();
		this.configuracaoVazaoCaptacao.setAnoInicio(this.minAno);
		this.configuracaoVazaoCaptacao.setAnoFim(this.maxAno-20);
		this.atualizandoConfiguracaoVazaoCaptacao = false;
	}
	
	public void cancelarConfiguracaoVazaoCaptacao(){
		listConfiguracaoVazaoCaptacao.add(this.configuracaoVazaoCaptacaoAnterior);
		
		resetConfiguracaoVazaoCaptacao();
	}
	
	public String mesesAnoByConfiguracaoVazaoCaptacao(ConfiguracaoVazaoCaptacao configuracao){
		String meses = "";
		String mesesOrdenados[] = new String[12];
		for(ConfiguracaoVazaoCaptacaoMesesAno configuracaoMeses : configuracao.getConfiguracaoVazaoCaptacaoMesesAnos()) {
			mesesOrdenados[configuracaoMeses.getMesesAno().getId()]=configuracaoMeses.getMesesAno().getValor();
		}
		
		boolean first = true;
		
		for(int i=0;i<12;i++){
			if(mesesOrdenados[i] != null){
				if(first){
					meses += mesesOrdenados[i];
					first = false;
				} else {
					meses += ", "+mesesOrdenados[i];;
				}
			}
			
		}
		return meses;
	}
	
	public String intervaloAnosByConfiguracaoVazaoCaptacao(ConfiguracaoVazaoCaptacao configuracao) {		
		if(configuracao.getAnoInicio() == null && configuracao.getAnoFim() == null){
			return "Todos os Anos";
		} else if((configuracao.getAnoInicio() != null && configuracao.getAnoFim() != null) 
				&& (!configuracao.getAnoInicio().equals(configuracao.getAnoFim()))) {
			return "De "+configuracao.getAnoInicio()+" Até "+configuracao.getAnoFim();
		} else {
			return ""+configuracao.getAnoInicio();
		}
	}
	
	public List<DeclaracaoUso> getListDeclaracoesUsoOrigem(){
		try {
			return declaracaoUsoBO.findAllByRequerenteAndTipoFinalidadeAndNotTipoPonto(security.getLoggedIn(), this.model);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
		}
		return null;
	}

	public SistemaIrrigacao getSistemaIrrigacao() {
		return sistemaIrrigacao;
	}

	public void setSistemaIrrigacao(SistemaIrrigacao sistemaIrrigacao) {
		this.sistemaIrrigacao = sistemaIrrigacao;
	}

	public List<SistemaIrrigacao> getListSistemaIrrigacao() {
		return listSistemaIrrigacao;
	}

	public void setListSistemaIrrigacao(List<SistemaIrrigacao> listSistemaIrrigacao) {
		this.listSistemaIrrigacao = listSistemaIrrigacao;
	}

	public Integer getMinAno() {
		return minAno;
	}

	public void setMinAno(Integer minAno) {
		this.minAno = minAno;
	}

	public Integer getMaxAno() {
		return maxAno;
	}

	public void setMaxAno(Integer maxAno) {
		this.maxAno = maxAno;
	}

	public Integer getMinAnoSelected() {
		return minAnoSelected;
	}

	public void setMinAnoSelected(Integer minAnoSelected) {
		this.minAnoSelected = minAnoSelected;
	}

	public Integer getMaxAnoSelected() {
		return maxAnoSelected;
	}

	public void setMaxAnoSelected(Integer maxAnoSelected) {
		this.maxAnoSelected = maxAnoSelected;
	}

	public List<MesesAno> getListMesesAno() {
		return listMesesAno;
	}

	public void setListMesesAno(List<MesesAno> listMesesAno) {
		this.listMesesAno = listMesesAno;
	}

	public ConfiguracaoVazaoCaptacao getConfiguracaoVazaoCaptacao() {
		return configuracaoVazaoCaptacao;
	}

	public void setConfiguracaoVazaoCaptacao(ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao) {
		this.configuracaoVazaoCaptacao = configuracaoVazaoCaptacao;
	}

	public List<ConfiguracaoVazaoCaptacao> getListConfiguracaoVazaoCaptacao() {
		return listConfiguracaoVazaoCaptacao;
	}
	
	public List<ConfiguracaoVazaoCaptacao> listConfiguracaoVazaoCaptacao(DeclaracaoUso declaracaoUso) {
		return declaracaoUsoBO.getConfiguracaoVazaoCaptacoes(declaracaoUso);
	}

	public void setListConfiguracaoVazaoCaptacao(
			List<ConfiguracaoVazaoCaptacao> listConfiguracaoVazaoCaptacao) {
		this.listConfiguracaoVazaoCaptacao = listConfiguracaoVazaoCaptacao;
	}

	public Boolean getTodosAnos() {
		return todosAnos;
	}

	public void setTodosAnos(Boolean todosAnos) {
		this.todosAnos = todosAnos;
	}

	public Boolean getAtualizandoConfiguracaoVazaoCaptacao() {
		return atualizandoConfiguracaoVazaoCaptacao;
	}

	public void setAtualizandoConfiguracaoVazaoCaptacao(
			Boolean atualizandoConfiguracaoVazaoCaptacao) {
		this.atualizandoConfiguracaoVazaoCaptacao = atualizandoConfiguracaoVazaoCaptacao;
	}

	public ConfiguracaoVazaoCaptacao getConfiguracaoVazaoCaptacaoAnterior() {
		return configuracaoVazaoCaptacaoAnterior;
	}

	public void setConfiguracaoVazaoCaptacaoAnterior(
			ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacaoAnterior) {
		this.configuracaoVazaoCaptacaoAnterior = configuracaoVazaoCaptacaoAnterior;
	}

	public Boolean getTodosMeses() {
		return todosMeses;
	}

	public void setTodosMeses(Boolean todosMeses) {
		this.todosMeses = todosMeses;
	}

	public Boolean getIsArmazenamentoAgua(){
		if (model.getTipoPontoInterferencia() != null && model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.BARRAMENTO)) {
			Barramento b = (Barramento) model.getPontoInterferencia();
			if(b.getArmazenamentoAgua()==null){
				return model.getFinalidadeUso()==null;
			}
			else{
				return b.getArmazenamentoAgua();
			}
		}
		return true;
	}
	
	public boolean hasNotificacao(DeclaracaoUso model) {
		try {
			if (model != null) {
				return declaracaoUsoBO.hasPendencia(model);
			}
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, "Ocorreu ao verificar se o imóvel possui conflitos.");
			return false;
		}
		return false;
	}
	
	public void preRenderFinalidadeUso() {
		setarDeclaracaoUso();
		System.out.println("DURH: "+model);
		viewDetailDeclaracaoUso(false);
	}
	
	public void preRenderPontoInterferencia() {
		setarDeclaracaoUso();
		viewDetailDeclaracaoUso(false);
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
		setarDeclaracaoUso();
		viewDetailDeclaracaoUso(true);
	}

	private void setarDeclaracaoUso() {
		if (getId() != null) {
			this.model = this.declaracaoUsoBO.findById(DeclaracaoUso.class, getId());
		} else {
			this.model = this.declaracaoUsoBO.findDeclaracaoUsoByNumero(getNumero()).get(0);
		}
	}

	public String getNumeroDURH() {
		return numeroDURH;
	}

	public void setNumeroDURH(String numeroDURH) {
		this.numeroDURH = numeroDURH;
		List<DeclaracaoUso> decs = declaracaoUsoBO.findDeclaracaoUsoByNumero(numeroDURH);
		
		if(!decs.isEmpty()) {
			this.model = decs.get(0);
		}

		viewDetailInterno();
	}

	public String getJsessionid() {
		return jsessionid;
	}

	public void setJsessionid(String jsessionid) {
		this.jsessionid = jsessionid;
		String idSession = FacesUtil.getHttpSession().getId();
		FacesContext context = FacesUtil.getFacesContext();
		ConfigurableNavigationHandler handler = (ConfigurableNavigationHandler) context.getApplication().getNavigationHandler();
		
		if(!jsessionid.equals(idSession)) {
			handler.performNavigation("session_page");
		}
	}
	
	public boolean mostraTabFinalidadeUso(){
		if(model.getPontoInterferencia() instanceof Barramento){
			Boolean boo = model.getPontoInterferencia().<Barramento>self().getArmazenamentoAgua();
			return (boo != null && !boo);
		}
		
		return true;
	}

	public void updateFinalidadeUso(){
		if (getFinalidadeUsoAnterior() != null) {
			if (!getFinalidadeUsoAnterior().equals(this.getModel().getFinalidadeUso()) && this.finalidadeUsoMB != null) {
				if (getFinalidadeUsoAnterior().getId() != null) {
					deleteFinalidadeUso();
				}
				if (this.getModel().getFinalidadeUso() != null) {
					setFinalidadeUsoAnterior(this.getModel().getFinalidadeUso());
				}
			}
		}

		//		Save nova finalidade de uso e set a declaracao de uso.
		this.getModel().setFinalidadeUso(saveFinalidadeUso());

		if (this.getModel().getFinalidadeUso() != null) {
			saveDeclaracaoUsoAssociatePontoInterferencia(this.getModel(), this.getModel().getPontoInterferencia(), this.getModel().getFinalidadeUso());
		}
	}
	
	public void validaTornarUsoInsignificante(){
		try {
			if (model == null) {
				facesUtil.addWarningMessage(null,"Favor selecionar um item para essa operação.");
				return;
			}
			if (SituacaoDeclaracaoUso.ENVIADA.equals(model.getSituacao())){
				facesUtil.addErrorMessage(null, "Esta DURH já está como Uso Insignificante.");
				return;
			} else if (!SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA.equals(model.getSituacao())){
				facesUtil.addErrorMessage(null, "Somente uma DURH com situação igual a Sujeita a Outorga pode ter seu uso alterado para insignificante.");
				return;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void validarUsoOutorgavel() {
		try {
			if (model == null) {
				facesUtil.addWarningMessage(null,"Favor selecionar um item para essa operação.");
				return;
			}
			if (SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA.equals(model.getSituacao())){
				facesUtil.addErrorMessage(null, "Esta DURH já está com Situação " + model.getSituacao().getValor());
				return;
			} else if (!SituacaoDeclaracaoUso.ENVIADA.equals(model.getSituacao())) {
				facesUtil.addErrorMessage(null, "Somente DURH com situação igual a Enviada pode ter seu uso Outorgável.");
				return;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void tornarEnviada() {
		if (model.getJustificativaUsoInsignificante() == null
				|| model.getJustificativaUsoInsignificante() == "") {
			validacaoUtil.assertRequired(model.getJustificativaUsoInsignificante(), "Justificativa - Preenchimento obrigatório","attr_usoInsignificante");
			return;
		} else {
			model.setTecnicoUsoInsignificante(security.getLoggedIn().<PessoaFisica>self());
			model.setSituacao(SituacaoDeclaracaoUso.ENVIADA);
			model = bo.save(model);
			facesUtil.addInfoMessage(null, "Uso insignificante realizado com sucesso!");

			//registra blockchain da recusa da declaração
			BlockchainMiltecResponseDTO response = declaracaoUsoBO.registraBlockchain(model, true);

			if ((response.getHTTPStatus() != 200) && (response.getHTTPStatus() != 201)) {
				throw new SGIException("Erro ao registrar blockchain no uso insignificante da declaração: "+response.getMessage(), SGIException.Level.ERROR);
			}
		}
	}
	
	public boolean getFosforoTotalIsObrigatorio(){
		if(model.getPontoInterferencia() != null && model.getPontoInterferencia() instanceof Lancamento){
			return model.getPontoInterferencia().<Lancamento>self().getCaptarDeBarramento();
		}
		return false;
	}
	
	public boolean getnitrogenioAmoniacalTotalIsObrigatorio(){
		if(model.getPontoInterferencia() != null && model.getPontoInterferencia() instanceof Lancamento){
			return model.getPontoInterferencia().<Lancamento>self().getCaptarDeBarramento();
		}
		return false;
	}
	
	public void horaMaximaDia(){
		if(this.configuracaoVazaoCaptacao.getHorasDia() != null && this.configuracaoVazaoCaptacao.getHorasDia() == 24 ){
			this.configuracaoVazaoCaptacao.setMinutosDia(0);
		}
	}

	private boolean validaHorasEminutosVazao() {
		if (configuracaoVazaoCaptacao.getHorasDia() == 0 && configuracaoVazaoCaptacao.getMinutosDia() == 0) {
			return false;
		} return true;
	}
	
	public Locale getLocale(){
		return new Locale("pt", "BR");
	}
	public void alterarSituacaoDeclaracaoUsoParaEmRetificacao()throws SGIException {
		try {
			if (model == null) {
				facesUtil.addWarningMessage(null,"Favor selecionar um item para essa operação.");
				return;
			} else {

				if (!SituacaoDeclaracaoUso.EM_RETIFICACAO.equals(model.getSituacao())) {
					retificacaoCEURHBO.snapshot(model, security.getLoggedIn());
					model.setSituacaoAnterior(model.getSituacao());
					model.setSituacao(SituacaoDeclaracaoUso.EM_RETIFICACAO);
					model = bo.save(model);
				}

			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}
	
	public String viewInserirDocumento() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		documentoDeclaracaoUso = new DocumentoDeclaracaoUso();
		populaDocumentosDeclaracaoUso();
		return "inserirdocumentos?faces-redirect=true";
	}
	
	public void uploadArquivoDocumento(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			if (this.documentoDeclaracaoUso != null) {
				String path = uploadMB.doUpload(event);
				this.documentoDeclaracaoUso.setArquivo(path);
			}
		}
	}
	
	public void addDocumento() {
		try {
			declaracaoUsoBO.adicionarDocumentoDeclaracaoUso(this.documentoDeclaracaoUso, documentosDeclaracaoUso, model, security.getLoggedIn());
			this.documentoDeclaracaoUso = new DocumentoDeclaracaoUso();

		} catch (FalhaEnvioEmailException fe) {
			this.facesUtil.addWarningMessage(null, fe.getMessage());
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar salvar o documento.");
		}
	}

	public void removerDocumento(DocumentoDeclaracaoUso documento) {
		try {
			declaracaoUsoBO.removerDocumentoDeclaracaoUso(documento, documentosDeclaracaoUso);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar salvar o documento.");
		}
	}
	
	public void populaDocumentosDeclaracaoUso() {
		try {
			this.documentosDeclaracaoUso = declaracaoUsoBO.findAllDocumentosByDeclaracaoUso(model);
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar buscar os documentos da Declaração de Uso.");
		}
	}
	
	public List<String> getArquivosParaGaleria() {
		List<String> arquivos = new ArrayList<>();
		
		for(DocumentoDeclaracaoUso documento : documentosDeclaracaoUso) {
			arquivos.add(documento.getArquivo());
		}
		
		return arquivos;
	}

	public List<DeclaracaoUso> getListReferenciaDeclaracaoUso() {
		return listReferenciaDeclaracaoUso;
	}

	public String getUrlBlockchainQRCode() {
		return urlBlockchainQRCode;
	}

	public void setUrlBlockchainQRCode(String urlBlockchainQRCode) {
		this.urlBlockchainQRCode = urlBlockchainQRCode;
	}

	public List<HistoricoBlockchain> getListHistoricoBlockchainDeclaracaoUso() {
		return listHistoricoBlockchainDeclaracaoUso;
	}

	public void setListHistoricoBlockchainDeclaracaoUso(
			List<HistoricoBlockchain> listHistoricoBlockchainDeclaracaoUso) {
		this.listHistoricoBlockchainDeclaracaoUso = listHistoricoBlockchainDeclaracaoUso;
	}

	public List<HistoricoBlockchain> getListHistoricoBlockchainPendencia() {
		return listHistoricoBlockchainPendencia;
	}

	public void setListHistoricoBlockchainPendencia(List<HistoricoBlockchain> listHistoricoBlockchainPendencia) {
		this.listHistoricoBlockchainPendencia = listHistoricoBlockchainPendencia;
	}

	public void setListReferenciaDeclaracaoUso(
			List<DeclaracaoUso> listReferenciaDeclaracaoUso) {
		this.listReferenciaDeclaracaoUso = listReferenciaDeclaracaoUso;
	}

	public List<DocumentoDeclaracaoUso> getDocumentosDeclaracaoUso() {
		return documentosDeclaracaoUso;
	}

	public void setDocumentosDeclaracaoUso(List<DocumentoDeclaracaoUso> documentosDeclaracaoUso) {
		this.documentosDeclaracaoUso = documentosDeclaracaoUso;
	}

	public DocumentoDeclaracaoUso getDocumentoDeclaracaoUso() {
		return documentoDeclaracaoUso;
	}

	public void setDocumentoDeclaracaoUso(DocumentoDeclaracaoUso documentoDeclaracaoUso) {
		this.documentoDeclaracaoUso = documentoDeclaracaoUso;
	}

	public String getCaminhoArquivoVisualizador() {
		return caminhoArquivoVisualizador;
	}

	public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
		this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
	}

	public boolean isDesabilitarPontoInterferencia() {
		if (model.isPersistent() && Arrays.asList(SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA,
				SituacaoDeclaracaoUso.EM_RETIFICACAO,
				SituacaoDeclaracaoUso.ENVIADA,
				SituacaoDeclaracaoUso.VALIDADA,
				SituacaoDeclaracaoUso.OUTORGADO).contains(model.getSituacao())) {
			return true;
		}
		return false;
	}

	public String viewRelacionarInteressados() throws SGIException {
		if (model == null) {
			facesUtil.addWarningMessage(null, "Favor selecionar uma Declaração de Uso.");
			return null;
		}

		if(model.getInteressadoDeclaracaoUsos()==null){
			model.setInteressadoDeclaracaoUsos(new ArrayList<InteressadoDeclaracaoUso>());
		}

		if(isValidoRelacionarInteressadosComDURH(model.getSituacao())) {
			interessadoDURH = new InteressadoDeclaracaoUso(model,security.getLoggedIn(), null);
			return "relacionarinteressados?faces-redirect=true";
		}else {
			facesUtil.addWarningMessage(null, "Não é possível relacionar interessados com a situação da Declaração de Uso diferente de: Outorgada, Validada ou Sujeita à Outorga.");
			return null;
		}
	}

	private boolean isValidoRelacionarInteressadosComDURH(SituacaoDeclaracaoUso situacao){
		switch (situacao){
			case OUTORGADO:
			case VALIDADA:
			case ENVIADA:
			case SUJEITA_A_OUTORGA:
				return true;
			default:
				return false;
		}
	}

	public void autoCompleteInteressadoDURH() {
		if (cpfInteressadoDeclaracaoUso == null) {
			interessadoDURH.setInteressado(null);
		} else {
			try {
				PessoaFisica pessoa = pessoaFisicaBO.findByCPF(cpfInteressadoDeclaracaoUso);
				if (pessoa != null) {
					if(validaInteressadoDuplicado(pessoa)){
						facesUtil.addErrorMessage(null, pessoa.getNomeCompleto() + " já está relacionado(a) a esta Declaração de Uso.");
						return;
					}

					interessadoDURH.setInteressado(pessoa);
					cpfInteressadoDeclaracaoUso = null;
				} else {
					facesUtil.addWarningMessage(null, "Nenhum cadastro encontrado para o CPF informado.");
				}
			} catch (SGIException e) {
				facesUtil.addMessage(e);
			}
		}
	}

	private boolean validaInteressadoDuplicado(final Pessoa interessado){
		boolean interessadoDuplicado = FluentIterable.from(model.getInteressadoDeclaracaoUsos()).firstMatch(new Predicate<InteressadoDeclaracaoUso>() {
			public boolean apply(InteressadoDeclaracaoUso input) {
				return interessado.equals(input.getInteressado());
			}
		}).isPresent();

		return interessadoDuplicado;
	}

	public void addInteressado() {
		if(interessadoDURH.getInteressado()==null){
			facesUtil.addErrorMessage(null, "CPF - Preenchimento Obrigatório.");
			return;
		}

		if(validaInteressadoDuplicado(interessadoDURH.getInteressado())){
			facesUtil.addErrorMessage(null, interessadoDURH.getInteressado().getNomeCompleto() + " já está relacionado(a) a esta Declaração de Uso.");
			return;
		}

		model.getInteressadoDeclaracaoUsos().add(interessadoDURH);
		interessadoDURH = new InteressadoDeclaracaoUso(model,security.getLoggedIn(), null);
	}

	public String saveRelacionarInteressados() {
		try {
			bo.save(model);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		return facesUtil.redirectToPageWithMessage("default?faces-redirect=true", "Operação realizada com sucesso", Level.INFO);
	}

	public void removeInteressado(InteressadoDeclaracaoUso interessadoDeclaracaoUso) {
		model.getInteressadoDeclaracaoUsos().remove(interessadoDeclaracaoUso);
	}

	public InteressadoDeclaracaoUso getInteressadoDURH() {
		return interessadoDURH;
	}

	public void setInteressadoDURH(InteressadoDeclaracaoUso interessadoDURH) {
		this.interessadoDURH = interessadoDURH;
	}

	public String getCpfInteressadoDeclaracaoUso() {
		return cpfInteressadoDeclaracaoUso;
	}

	public void setCpfInteressadoDeclaracaoUso(String cpfInteressadoDeclaracaoUso) {
		this.cpfInteressadoDeclaracaoUso = cpfInteressadoDeclaracaoUso;
	}


}