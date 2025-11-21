package br.gov.ms.imasul.siriema.mb;

import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.*;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.OutorgaCopyUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.apache.commons.collections.CollectionUtils;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.SortOrder;

import javax.ejb.EJB;
import javax.enterprise.context.spi.CreationalContext;
import javax.enterprise.inject.spi.Bean;
import javax.enterprise.inject.spi.BeanManager;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.naming.NamingException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.*;

import static br.gov.ms.imasul.siriema.util.cdi.CDIServiceLocator.getBeanManager;

@Named
public abstract class BaseProcessoOutorgaMB extends BaseMB<Outorga> {


    @EJB
    IProcessoOutorgaBO processoOutorgaBO;
    @EJB
    IPessoaBO pessoaBO;
    @EJB
    IAnaliseOutorgaBO analiseOutorgaBO;
    @EJB
    IDeclaracaoUsoBO declaracaoUsoBO;
    @EJB
    IPessoaDocumentoBO pessoaDocumentoBO;
    @EJB
    IRetificacaoOutorgaBO retificacaoOutorgaBO;
    @EJB
    IRetificacaoCEURHBO retificacaoCEURHBO;


    @Inject
    SecurityMB security;
    @Inject
    DeclaracaoUsoMB declaracaoUsoMB;
    @Inject
    PapelBO papelBO;

    @EJB
    IDocumentoBO documentoBO;

    @EJB
    ITipoProcessoBO tipoProcessoBO;

    @EJB
    IProcessoAdministrativoDocumentoBO processoAdministrativoDocumentoBO;

    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;

    ProcessoAdministrativoDocumento relatorioFotografico;

    @EJB
    IEtapaBO etapaBO;

    @Inject
    UploadMB uploadMB;

    @Inject
    OutorgaCopyUtil copyUtil;

    @EJB
    ITipoProcessoOutorgaBO tipoProcessoOutorgaBO;

    @EJB
    IProcessoAdministrativoParticipeBO processoAdministrativoParticipeBO;

    @EJB
    IPortariaOutorgaBO portariaOutorgaBO;

    @EJB
    IOficioPendenciaBO oficioPendenciaBO;

    @EJB
    ISecretariaBO secretariaBO;

    private List<ProcessoAdministrativoPendencia> notificacoesPendencia = new ArrayList<ProcessoAdministrativoPendencia>();

    private ProcessoAdministrativoPendencia pendenciaSelected = new ProcessoAdministrativoPendencia();
    /**
     *
     */
    private static final long serialVersionUID = 1L;

    @SuppressWarnings("unused")
    private static final long CONVERSATION_TIMEOUT = 1800000;

    private static final String PAGE_DECLARACAOUSO = "declaracaodeuso.xhtml";
    private static final String PAGE_DOCUMENTOS = "documentos.xhtml";
    private static final String PAGE_PARTICIPES = "participesdoprocesso.xhtml";
    private static final String PAGE_RESUMO = "resumo.xhtml";

    protected static final int TAB_DECLARACAODEUSO = 0;
    private static final int TAB_PARTICIPES = 1;
    private static final int TAB_DOCUMENTOS = 2;
    private static final int TAB_RESUMO = 3;

    protected static final String PERFIL_REQUERENTE = CodigoPapel.REQUERENTE.getValue();
    protected static final String PERFIL_PROCURADOR = CodigoPapel.PROCURADOR.getValue();
    protected static final String PERFIL_REQUERENTE_TRANSFERENCIA = CodigoPapel.REQUERENTE_TRANSFERENCIA.getValue();

    private boolean isNew;
    private boolean isOrdered;

    private String perfilCadastrante;
    private String numeroDocumentoPessoa = "";
    private Pessoa participe;
    private String nomeParticipe = "";
    private String tipoDeIdentificacaoPessoa = "cpf";
    private String mensagemParaView = "";
    private String tipoPessoa;
    private String update = null;

    private List<HistoricoBlockchain> listHistoricoBlockchainAnaliseTecnicaOutorga;
    private List<HistoricoBlockchain> listHistoricoBlockchainProcessoOutorga;
    private List<HistoricoBlockchain> listHistoricoBlockchainProcessoOutorgaDocumento;
    private String urlBlockchainQRCode;

    TipoProcessoOutorga tipoProcessoOutorga = new TipoProcessoOutorga();
    TipoPontoInterferencia tipoPontoInterferenciaToSearch;
    TipoFinalidadeUso tipoFinalidadeUsoToSearch;

    private ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso = new ProcessoOutorgaDeclaracaoUso();
    private List<ProcessoOutorgaDeclaracaoUso> listProcessoOutorgaDeclaracaoUso = new ArrayList<ProcessoOutorgaDeclaracaoUso>();
    private List<DeclaracaoUso> filteredDeclaracoes;
    private String declaracaoUsoFind;
    private List<DeclaracaoUso> listDeclaracoesEncontradas = new ArrayList<DeclaracaoUso>();

    private ProcessoAdministrativoParticipe processoAdministrativoParticipe = new ProcessoAdministrativoParticipe();
    private List<ProcessoAdministrativoParticipe> listProcessoAdministrativoParticipes = new ArrayList<ProcessoAdministrativoParticipe>();

    private List<Documento> listDocumentosExigidos = new ArrayList<Documento>();

    private Documento documentoComplementar;
    ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento();
    private List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos = new ArrayList<ProcessoAdministrativoDocumento>();
    private List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentosComplementares = new ArrayList<ProcessoAdministrativoDocumento>();
    private ProcessoAdministrativoDocumento processoOutorgaDocumentoCarregado = new ProcessoAdministrativoDocumento();

    private Map<ProcessoAdministrativoDocumento, String> processoDocumentoMap = new HashMap<ProcessoAdministrativoDocumento, String>();

    private String caminhoArquivoVisualizador;

    private String pathFile;

    private List<String> listPendencias = new ArrayList<String>();

    private List<Papel> listPapeisSelecionados = new ArrayList<Papel>();

    private Set<ProcessoAdministrativoParticipe> processoAdministrativoParticipes = new HashSet<ProcessoAdministrativoParticipe>();

    private Map<ProcessoAdministrativoParticipe, List<PessoaDocumento>> mapParticipesDocumento
            = new HashMap<ProcessoAdministrativoParticipe, List<PessoaDocumento>>();

    private Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapPapDocumento = new HashMap<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>>();

    private List<ProcessoAdministrativoParticipe> listParticipantes;

    private List<OficioPendencia> listOficioPendencia = new ArrayList<>();

    /*Constantes que definem os botões da analise de tramitações*/
    private static final String ACEITO = "0";
    private static final String PENDENTE = "1";
    private static final String RECUSADO = "2";
    private static final String RETIDO = "3";

    private List<String> botoesTramitacao = new ArrayList<>();
    List<Tramitacao> listTramitacao = new ArrayList<>();
    private List<DeclaracaoUso> listDeclaracaoUsos;

    private Map<Pessoa, List<ProcessoAdministrativoDocumento>> mapPessoaProcessoDocumento = new HashMap<Pessoa, List<ProcessoAdministrativoDocumento>>();

    private Pessoa pessoaRequerente;
    private List<ProcessoAdministrativoDocumento> listDocumentosComplementares = new ArrayList<ProcessoAdministrativoDocumento>();
    private List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumento = new ArrayList<ProcessoAdministrativoDocumento>();

    private Outorga processoOutorgaPreRequisito;
    private List<Outorga> listProcessosOutorgasPreRequisito = new ArrayList<>();
    private CentroInformacao centroInformacaoCAT;
    private List<ProcessoOutorgaDeclaracaoUso> listProcessoOutorgaDeclaracaoUsoPreRequisito = new ArrayList<ProcessoOutorgaDeclaracaoUso>();
    private List<Documento> typeDocumentsOutorgaRequired = new ArrayList<>();
    private List<Outorga> transferenciasOutorga = new ArrayList<Outorga>();
    private List<ProcessoAdministrativoDocumento> documentosProcessoAnterior = new ArrayList<>();

    private boolean isViewEdit;
    private boolean naoPodeAvancar;

    private String defaultPackage;

    boolean portariaTemPdfAssinado;

    boolean isProcessoRenovacao;

    private List<ProcessoAdministrativoDocumento> documentosProcessoPreventivo = new ArrayList<>();

    public List<ProcessoAdministrativoDocumento> getDocumentosProcessoPreventivo() {
        return documentosProcessoPreventivo;
    }

    public void setDocumentosProcessoPreventivo(List<ProcessoAdministrativoDocumento> documentosProcessoPreventivo) {
        this.documentosProcessoPreventivo = documentosProcessoPreventivo;
    }

    public List<ProcessoAdministrativoDocumento> getDocumentosProcessoAnterior() {
        return documentosProcessoAnterior;
    }

    public void setDocumentosProcessoAnterior(List<ProcessoAdministrativoDocumento> documentosProcessoAnterior) {
        this.documentosProcessoAnterior = documentosProcessoAnterior;
    }
    public List<TipoFinalidadeUso> getListFinalidadeUso() {
        return new ArrayList<TipoFinalidadeUso>(Arrays.asList(TipoFinalidadeUso.values()));
    }

    public List<Etapa> getListEtapa() {
        if (filters.get("tipoProcesso") != null) {
            return etapaBO.findAllByTipoProcesso((TipoProcessoAdministrativo) filters.get("tipoProcesso"));
        }
        return null;
    }

    public List<DeclaracaoUso> getListDeclaracoesEncontradas() {
        return listDeclaracoesEncontradas;
    }

    public void setListDeclaracoesEncontradas(
            List<DeclaracaoUso> listDeclaracoesEncontradas) {
        this.listDeclaracoesEncontradas = listDeclaracoesEncontradas;
    }

    public void setupDefaultPackage() {
        if (model.getProcessoOutorgaTransferido() != null) {
            setDefaultPackage("/outorga/transferenciaoutorga/");
        }
    }

    @Override
    public String viewDefault() {
        try {
            endConversation();
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
        }
        return getDefaultPage();
    }

    @Override
    public String viewNew() {
        setupNewModel();
        beginConversation();

        return getDefaultPackage() + "cadastrante?faces-redirect=true";
    }

    public String getViewEdit() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        } else {
            setupDefaultPackage();
            beginConversation();
            return getDefaultPackage() + "edit?faces-redirect=true";
        }
    }

    @Override
    public String viewEdit() {
        try {
            if (model == null) {
                facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }

            if (!EnumSet.of(SituacaoOutorga.INCOMPLETO, SituacaoOutorga.RECUSADO).contains(model.getSituacaoOutorga())) {
                this.facesUtil.addWarningMessage(null, "Não é possivel editar um processo com situação " + this.model.getSituacaoOutorga().getValor() + ".");
                return null;
            }

            if (tipoProcessoOutorgaBO.tipoProcessoPossuiDependencia(model.getTipoProcesso())) {
                setupProcessoComPreRequisitoToEdit();
                return getViewEdit();
            }

            setupModelToEdit();
        } catch (SGIException e) {
            e.printStackTrace();
        }
        return getViewEdit();
    }

    protected void loadListProcessoAdministrativoParticipe() {
        setListProcessoAdministrativoParticipes(new ArrayList<ProcessoAdministrativoParticipe>());
        if (model.getProcessoOutorgaRenovacao() != null && SituacaoOutorga.INCOMPLETO.equals(model.getSituacaoOutorga())) {
            setListProcessoAdministrativoParticipes(model.getProcessoOutorgaRenovacao().getProcessoAdministrativoParticipes());
        } else {
            for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : getListProcessoAdministrativoParticipes()) {
                getListMbProcessoAdministrativoParticipes().add(processoAdministrativoParticipe);
            }
        }
    }

    protected void setupDocumentos() {
        setListProcessoOutorgaDocumentosComplementares(processoOutorgaBO.getProcessoOutorgaDocumentosComplementares(model));
        if (getListProcessoOutorgaDocumentosComplementares() == null || getListProcessoOutorgaDocumentosComplementares().size() == 0) {
            setListProcessoOutorgaDocumentosComplementares(new ArrayList<ProcessoAdministrativoDocumento>());
        }
        setupMapDocumentosProcessoToEdit();
        setupMapParticipesDocumento();
    }

    private void setupMapDocumentosProcessoToEdit() {
        if(model.getProcessoOutorgaRenovacao() != null) {
            getDocumentosProcessoAnterior().clear();
            carregaDocumentosProcessoAnterior();
            carregaDocumentosExigidosProcessoRenovacao();
        } else if(model.getProcessoOutorgaPreventiva() != null){
            getDocumentosProcessoPreventivo().clear();
            carregaDocumentosProcessoPreventiva();
            carregaDocumentosExigidosProcessoPreventiva();
        } else {
            setListProcessoOutorgaDocumentos(processoOutorgaBO.getProcessoOutorgaDocumentos(model));
            carregaDocumentosExigidos();
        }
    }

    protected void carregaDocumentosProcessoPreventiva() {
        listProcessoOutorgaDocumentos.clear();
        List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos = new ArrayList<>();

        if (model.getProcessoAdministrativoDocumentos().isEmpty()) {
            for (ProcessoAdministrativoDocumento documento : model.getProcessoOutorgaPreventiva().getProcessoAdministrativoDocumentos()) {
                for (ReferenciaDocumento referenciaDocumento : documento.getDocumento().getReferenciaDocumentos()) {
                    if (DocumentoReferente.PROCESSO.equals(referenciaDocumento.getDocumentoReferente())
                            && !processoAdministrativoDocumentos.contains(documento)) {
                        processoAdministrativoDocumentos.add(documento);
                    }
                }
            }
        } else {
            for (ProcessoAdministrativoDocumento documentoPreventiva : model.getProcessoOutorgaPreventiva().getProcessoAdministrativoDocumentos()) {
                for (ProcessoAdministrativoDocumento documento : model.getProcessoAdministrativoDocumentos()) {
                    if (documentoPreventiva.getDocumento().getNome().equalsIgnoreCase(documento.getDocumento().getNome())) {
                        for (ReferenciaDocumento referenciaDocumento : documento.getDocumento().getReferenciaDocumentos()) {
                            if (DocumentoReferente.PROCESSO.equals(referenciaDocumento.getDocumentoReferente())
                                    && !processoAdministrativoDocumentos.contains(documento)) {
                                processoAdministrativoDocumentos.add(documento);
                            }
                        }
                    }
                }
            }
        }
        setDocumentosProcessoPreventivo(processoAdministrativoDocumentos);
    }

    protected void carregaDocumentosExigidosProcessoPreventiva() {
        List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorga = null;
        List<OutorgaPontoDocumento> documentosTipoPontoInterferencia = new ArrayList<>();
        List<PontoFinalidadeDocumento> documentosTipoFinalidadeUso = new ArrayList<>();
        List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorgaRequired = null;
        List<OutorgaPontoDocumento> documentosTipoPontoInterferenciaRequired = new ArrayList<>();
        List<PontoFinalidadeDocumento> documentosTipoFinalidadeUsoRequired = new ArrayList<>();

        List<OutorgaDocumento> documentosProcessoOutorga = new ArrayList<>();

        Boolean temDocumento;

        documentosTipoProcessoOutorga = addTipoDocumentosOutorga(documentosTipoProcessoOutorga);
        documentosTipoPontoInterferencia = addTipoDocumentosTipoInterferencia(documentosTipoPontoInterferencia);
        documentosTipoFinalidadeUso = addTipoDocumentosTipoFinalidadeUso(documentosTipoFinalidadeUso);
        documentosTipoProcessoOutorgaRequired = addTipoDocumentosOutorgaRequired(documentosTipoProcessoOutorgaRequired);
        documentosTipoPontoInterferenciaRequired = addTipoDocumentosTipoInterferenciaOutorgaRequired(documentosTipoPontoInterferenciaRequired);
        documentosTipoFinalidadeUsoRequired = addTipoDocumentosTipoFinalidadeUsoOutorgaRequired(documentosTipoFinalidadeUsoRequired);
        removeDocumentsDuplicate(documentosTipoProcessoOutorga, documentosTipoProcessoOutorgaRequired);
        removeDocumentsDuplicate(documentosTipoPontoInterferencia, documentosTipoPontoInterferenciaRequired);
        removeDocumentsDuplicate(documentosTipoFinalidadeUso, documentosTipoFinalidadeUsoRequired);
        removeDocumentsRequiredNotAddPreventiva(documentosTipoProcessoOutorgaRequired, documentosTipoFinalidadeUsoRequired, documentosTipoPontoInterferenciaRequired);
        documentosTipoProcessoOutorga.addAll(documentosTipoProcessoOutorgaRequired);
        documentosTipoPontoInterferencia.addAll(documentosTipoPontoInterferenciaRequired);
        documentosTipoFinalidadeUso.addAll(documentosTipoFinalidadeUsoRequired);
        addDocumentsTypeRequired(documentosTipoProcessoOutorgaRequired, documentosTipoFinalidadeUsoRequired, documentosTipoPontoInterferenciaRequired);

        documentosProcessoOutorga.addAll(documentosTipoProcessoOutorga);
        documentosProcessoOutorga.addAll(documentosTipoPontoInterferencia);
        documentosProcessoOutorga.addAll(documentosTipoFinalidadeUso);

        //Adiciona os Documentos do Processo
        for (OutorgaDocumento outorgaDocumento: documentosProcessoOutorga) {
            //Verifica se o documento ja esta adicionado
            temDocumento = documentIsAdd(outorgaDocumento.getDocumento(), outorgaDocumento.getObrigatorio());
            if (!temDocumento) {
                addDocumentOnListDocuments(outorgaDocumento.getDocumento(), outorgaDocumento.getObrigatorio());
            }
        }
        generatedErAndMessageAllowTypesDocuments();
    }

    private void carregaDocumentosExigidosProcessoRenovacao() {
        List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorga =
                ((TipoProcessoOutorga) model.getTipoProcesso()).getTipoProcessoOutorgaDocumentos();
        if (CollectionUtils.isNotEmpty(documentosTipoProcessoOutorga)) {
            //Adiciona os Documentos de Tipo Processo
            for (TipoProcessoOutorgaDocumento tipoProcessoOutorgaDocumento : documentosTipoProcessoOutorga) {
                //Verifica se o documento ja esta adicionado
                if(!documentIsAdd(tipoProcessoOutorgaDocumento.getDocumento(), tipoProcessoOutorgaDocumento.getObrigatorio())){
                    //Se o documento não estiver adicionado, adicione-o
                    addDocumentOnListDocuments(tipoProcessoOutorgaDocumento.getDocumento(), tipoProcessoOutorgaDocumento.getObrigatorio());
                }
            }
        }
        generatedErAndMessageAllowTypesDocuments();
    }

    private void carregaDocumentosProcessoAnterior() {
        List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos = new ArrayList<>();

        for (ProcessoAdministrativoDocumento documento : model.getProcessoOutorgaRenovacao().getProcessoAdministrativoDocumentos()) {
            for (ReferenciaDocumento referenciaDocumento : documento.getDocumento().getReferenciaDocumentos()) {
                if (DocumentoReferente.PROCESSO.equals(referenciaDocumento.getDocumentoReferente())
                        && !processoAdministrativoDocumentos.contains(documento)) {
                    processoAdministrativoDocumentos.add(documento);
                }
            }
        }
        setDocumentosProcessoAnterior(processoAdministrativoDocumentos);
    }

    public void carregaDocumentosExigidosProcessoRenovacaoToViewDetail() {
        if (model.getProcessoOutorgaRenovacao() !=  null) {
            listProcessoAdministrativoDocumento.clear();
            List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorga = new ArrayList<>();

            List<TipoProcessoOutorgaDocumento> documentosTipoPreRequisitoOutorga = ((TipoProcessoOutorga) model.getTipoProcesso()).getTipoProcessoOutorgaDocumentos();
            if (documentosTipoPreRequisitoOutorga != null) {
                documentosTipoProcessoOutorga.addAll(documentosTipoPreRequisitoOutorga);
            }

            //Adiciona os Documentos de Tipo Processo
            for (TipoProcessoOutorgaDocumento tipoProcessoOutorgaDocumento : documentosTipoProcessoOutorga) {
                //Verifica se o documento ja esta adicionado
                documentAdd(tipoProcessoOutorgaDocumento.getDocumento());
            }
        }
    }

    private void documentAdd(Documento doc) {
        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : model.getProcessoAdministrativoDocumentos()) {
            if (processoAdministrativoDocumento.getDocumento().equals(doc)
                    && !listProcessoAdministrativoDocumento.contains(processoAdministrativoDocumento)) {
                listProcessoAdministrativoDocumento.add(processoAdministrativoDocumento);
            }
        }
    }

    public abstract void setupProcessoComPreRequisitoToEdit();

    protected String getViewDetail() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        } else {
            carregaDocumentosExigidosProcessoRenovacaoToViewDetail();
            carregaPdfsAssinadosByOutorga();
            beginConversation();
            return getDefaultPackage() + "detail?faces-redirect=true";
        }
    }

    private void carregaPdfsAssinadosByOutorga() {
        portariaTemPdfAssinado = false;
        for (PortariaOutorga portariaOutorga : model.getPortariasOutorga()) {
            portariaTemPdfAssinado |= portariaTemPdfAssinado || portariaOutorgaBO.deveImprimirPortariaAssinadaExterna(portariaOutorga);
            portariaOutorga.setTemAssinaturaDigital(portariaOutorgaBO.deveImprimirPortariaAssinadaExterna(portariaOutorga));
        }
    }

    protected void carregaDocumentosProcesso(List<ProcessoAdministrativoDocumento> listDocumentosComplementares) {
        listProcessoAdministrativoDocumento = processoAdministrativoDocumentoBO
                .findAllByProcessoAdministrativoAndExistsDocumentos(this.model,
                        EnumSet.of(DocumentoReferente.PROCESSO));
        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : listDocumentosComplementares) {
            if (listProcessoAdministrativoDocumento.contains(processoAdministrativoDocumento)) {
                listProcessoAdministrativoDocumento.remove(processoAdministrativoDocumento);
            }
        }

    }

    protected void carregaTransferenciasProcessoOutorga() {
        setTransferenciasOutorga(analiseOutorgaBO.findProcessosTransferenciaDeferidoByNumeroProcessoTransferido(model));
    }

    public abstract void setupNewModel();

    public String setupProcurador() {
        Pessoa procurador = security.getLoggedIn();
        addParticipe(procurador, papelBO.getProcurador());
        perfilCadastrante = PERFIL_PROCURADOR;

        return getDefaultPackage() + "new?faces-redirect=true";
    }

    public Papel getPapelPerfil() {
        List<Papel> papeis = processoAdministrativoBO.getPapelByPessoa(model, security.getLoggedIn());
        for (Papel papel : papeis) {
            if (PERFIL_REQUERENTE.equals(papel.getCodigo()) ||
                PERFIL_PROCURADOR.equals(papel.getCodigo()) ||
                PERFIL_REQUERENTE_TRANSFERENCIA.equals(papel.getCodigo())) {
                return papel;
            }
        }
        return null;
    }

    public void addParticipe(Pessoa pessoa, Papel papel) {
        ProcessoAdministrativoParticipe processoAdministrativoParticipe = new ProcessoAdministrativoParticipe(model, pessoa, papel);

        if (!getListMbProcessoAdministrativoParticipes().contains(processoAdministrativoParticipe)) {
            getListMbProcessoAdministrativoParticipes().add(processoAdministrativoParticipe);
        }

        model.getProcessoAdministrativoParticipes().clear();
        model.getProcessoAdministrativoParticipes().addAll(getListMbProcessoAdministrativoParticipes());
    }

    public void autoCompleteParticipe() {
        if (this.getNumeroDocumentoPessoa() != null) {
            if (this.getNumeroDocumentoPessoa().length() >= 14 || this.getNumeroDocumentoPessoa().length() <= 18) {
                Pessoa pessoa = pessoaBO.findByDocumento(this.getNumeroDocumentoPessoa());
                if (pessoa != null) {
                    this.setParticipe(pessoa);
                } else {
                    this.facesUtil.addWarningMessage(null, "Nenhuma pessoa encontrada com o número de documento informado.");
                }
            }
        } else {
            this.facesUtil.addWarningMessage(null, "Número do documento não foi informado.");
        }
    }

    public void addProcessoAdministrativoParticipe() {
        if (!validaAdicionarParticipeTipoProcessoRenovacao()) {
            return;
        }
        if (!validaAddProcessoAdministrativoParticipe()) {
            return;
        }

        for (Papel papel : listPapeisSelecionados) {
            processoAdministrativoParticipe = new ProcessoAdministrativoParticipe();
            processoAdministrativoParticipe.setPessoa(participe);
            processoAdministrativoParticipe.setPapel(papel);
            processoAdministrativoParticipe.setProcessoAdministrativo(model);
            if (!getListMbProcessoAdministrativoParticipes().contains(processoAdministrativoParticipe)) {
                getListMbProcessoAdministrativoParticipes().add(processoAdministrativoParticipe);
            }
            if (!getListProcessoAdministrativoParticipes().contains(processoAdministrativoParticipe)) {
                model.getProcessoAdministrativoParticipes().add(processoAdministrativoParticipe);
            }
        }
        this.resetDadosParticipe();
        mapParticipesDocumento.clear();
    }

    private boolean validaAdicionarParticipeTipoProcessoRenovacao() {
        if (model.getTipoProcesso().getSigla().equals("RENOV")) {
            for (Papel papel : listPapeisSelecionados) {

                if (papel.getCodigo().equalsIgnoreCase("requerente")) {
                    facesUtil.addWarningMessage(null, "Não é possível alterar o requerente do processo de Outorga ao solicitar uma Renovação." +
                            " Caso deseje alterar a titularidade da Outorga é necessário que o novo requerente solicite um processo" +
                            " de Transferência de Outorga.");
                    return false;
                }
                if (papel.getCodigo().equalsIgnoreCase("procurador")) {
                    List<Pessoa> representantes =
                            pessoaBO.getRepresentantes(model.getRequerente());
                    if (!representantes.contains(this.participe)) {
                        facesUtil.addWarningMessage(null, "Esta pessoa não está identificada como procuradora do requerente do processo.");
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public  abstract Boolean validaAddProcessoAdministrativoParticipe();

    private void resetDadosParticipe() {
        this.setParticipe(null);
        this.setNomeParticipe(null);
        this.setNumeroDocumentoPessoa(null);
        this.listPapeisSelecionados = new ArrayList<Papel>();
    }

    public abstract void removeParticipe(ProcessoAdministrativoParticipe participe);

    public void saveTabParticipes() {
        try {
            validarERecuperarDeclaracoesDeUso();
            model = processoOutorgaBO.saveEtapaParticipes(model, getListMbProcessoAdministrativoParticipes());
            setupMapParticipesDocumento();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void saveTabDocumentos() {
        try {
            if (model.getProcessoOutorgaPreventiva() != null) {
                for (ProcessoAdministrativoDocumento documentoPreventivo : documentosProcessoPreventivo) {
                    for (ProcessoAdministrativoDocumento documentoProcessoNovo : listProcessoOutorgaDocumentos) {
                        if (documentoPreventivo.getDocumento().getNome().equalsIgnoreCase(documentoProcessoNovo.getDocumento().getNome())
                                && documentoPreventivo.getArquivo() != null)  {
                            documentoProcessoNovo.setArquivo(documentoPreventivo.getArquivo());
                            documentoProcessoNovo.setAnexoOriginalAlterado(documentoPreventivo.getAnexoOriginalAlterado() != null ?
                                    documentoPreventivo.getAnexoOriginalAlterado() : false);
                        }
                    }
                }
            }

            for (ProcessoAdministrativoDocumento documentoProcesso : listProcessoOutorgaDocumentos) {
                boolean obrigatorio = documentoProcesso.getObrigatorio() != null ? documentoProcesso.getObrigatorio() : false;
                if ((documentoProcesso.getArquivo() != null || !obrigatorio) && documentoProcesso.getSituacao() == null) {
                    documentoProcesso.setSituacao(SituacaoProcessoAdministrativoDocumento.ENTREGUE);
                }
                documentoProcesso.setPessoa(security.getLoggedIn());
            }

            for (ProcessoAdministrativoDocumento documentoProcesso : listProcessoOutorgaDocumentosComplementares) {
                documentoProcesso.setPessoa(security.getLoggedIn());
            }
            validarERecuperarDeclaracoesDeUso();
            model = processoOutorgaBO.saveEtapaDocumentos(model, listProcessoOutorgaDocumentos, listProcessoOutorgaDocumentosComplementares, mapParticipesDocumento);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    protected void validarERecuperarDeclaracoesDeUso() {
        if(model.getOutorgaDeclaracoesUso() == null || model.getOutorgaDeclaracoesUso().isEmpty() ) {
            model.setOutorgaDeclaracoesUso(processoOutorgaBO.getProcessoOutorgaDeclaracaoUso(model));
        }
    }

    public String concluiProcessoOutorga() {
        try {
            validarERecuperarDeclaracoesDeUso();
            model = processoOutorgaBO.concluirProcessoOutorga(model, mapParticipesDocumento);
            if (model.isEmRetificacao()) {
                preparaEnvioEmailRetificacao(model);
                return viewDefaultRedirect();
            }
            return "finalizacao?faces-redirect=true";
        } catch(FalhaEnvioEmailException e){
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
            return viewDefaultRedirect();
        }catch (ProcessoOutourgaComDURHComSituacaoEmRetificacaoException e) {
            inserePassoAtual(TAB_DECLARACAODEUSO);
            setUpdate("tabView");
            facesUtil.addErrorMessage(null, e.getMessage());
        } catch (ProcessoPreRequisitoEJBException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        } catch (ProcessoTransferidoEJBException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        } catch (SGIErrorException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        } catch (SGIException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
        return null;
    }

    protected void preparaEnvioEmailRetificacao(Outorga model) throws FalhaEnvioEmailException {
        for (ProcessoAdministrativoParticipe participe :
                model.getProcessoAdministrativoParticipes()) {
            enviaEmailRetificacao(model,participe);
        }
    }

    protected void enviaEmailRetificacao(Outorga model, ProcessoAdministrativoParticipe participe) throws FalhaEnvioEmailException{
        try {
            if (participe.getPessoa() == null) {
                throw new SGIErrorException("Pessoa não encontrada!");
            }

            if (participe.getPessoa().getEmail() == null || participe.getPessoa().getEmail().isEmpty()) {
                throw new SGIErrorException("E-mail não encontrado!");
            }

            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile("outorga/templates/emailRetificacao.html");

            Map<String, Object> map = new HashMap<>();
            map.put("OUTORGA.NOMEPESSOA", participe.getPessoa().getNomePessoa());
            map.put("OUTORGA.NUMEROIDENTIFICACAO", participe.getPessoa().getNumeroIdentificacao());
            map.put("OUTORGA.NUMERO", model.getNumero());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,map);

            mail.addEmail(model.getRequerente().getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - OUTORGA");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            e.printStackTrace();
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }

    }

    public void imprimirBoleto() {
        try {
            Boleto boleto = processoOutorgaBO.getBoleto(model);
            if (boleto != null) {
                String redirect = "/servlet/xcontroller?XFWEB_FACADE=FacadeImprimirBoleto&XFWEB_OID="
                        + boleto.getId();
                FacesUtil.getHttpServletResponse().sendRedirect(redirect);
            }
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Não foi possível solicitar a impressão do boleto. " + e.getMessage());
        }
    }

    public void inserePassoAtual(Integer passoAtual) {
        this.model.setPassoAtual(passoAtual);
    }

    public abstract void carregaDocumentosExigidos();



    protected void removeDocumentsDuplicate(List<? extends OutorgaDocumento> documentosProcessoOutorga, List<? extends OutorgaDocumento> documentosProcessoOutorgaRequired) {
        List<OutorgaDocumento> documentosRemove = new ArrayList<>();
        if (documentosProcessoOutorga != null && documentosProcessoOutorgaRequired != null) {
            for (OutorgaDocumento documento : documentosProcessoOutorga) {
                for (OutorgaDocumento documentoRequired : documentosProcessoOutorgaRequired) {
                    if (documento.getDocumento().getId() == documentoRequired.getDocumento().getId()) {
                        documentosRemove.add(documentoRequired);
                    }
                }
            }
            documentosProcessoOutorgaRequired.removeAll(documentosRemove);
        }
    }

    protected List<Documento> geraListaDocumentosPreventiva(List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos) {
        List<Documento> documentos = new ArrayList<>();
        for (ProcessoAdministrativoDocumento processoAdmDocumento: processoAdministrativoDocumentos) {
            documentos.add(processoAdmDocumento.getDocumento());
        }
        return documentos;
    }

    protected void removeDocumentsNotNecessary(List<Documento> totalDocumentos, List<ProcessoAdministrativoDocumento> documents) {
        Iterator<ProcessoAdministrativoDocumento> iterator = documents.iterator();
        while (iterator.hasNext()) {
            ProcessoAdministrativoDocumento processoDocumento = iterator.next();
            if (!totalDocumentos.contains(processoDocumento.getDocumento())) {
                iterator.remove();
                if (processoDocumento.isPersistent()) {
                    processoAdministrativoDocumentoBO.delete(processoDocumento);
                }
            }
        }
    }

    protected void removeDocumentsNotNecessaryList(List<Documento> totalDocumentos, List<ProcessoAdministrativoDocumento> documents) {
        Iterator<ProcessoAdministrativoDocumento> iterator = documents.iterator();
        while (iterator.hasNext()) {
            ProcessoAdministrativoDocumento processoDocumento = iterator.next();
            if (!totalDocumentos.contains(processoDocumento.getDocumento())) {
                iterator.remove();
            }
        }
    }

    protected Boolean documentIsAdd(Documento doc, Boolean obrigatorio) {
        boolean doc1, doc2;

        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : this.listProcessoOutorgaDocumentos) {
            if (processoAdministrativoDocumento.getDocumento().equals(doc)) {
                doc1 = processoAdministrativoDocumento.getObrigatorio() == null;
                doc2 = obrigatorio == null;
                //Se o documento ja esta adicionado: verifica se um dos dois é obrigatorio.
                if (!doc1 && !doc2 && !processoAdministrativoDocumento.getObrigatorio().equals(obrigatorio)) {
                    processoAdministrativoDocumento.setObrigatorio(true);
                }
                return true;
            }
        }
        return false;
    }

    protected void addDocumentOnListDocuments(Documento documento, boolean required) {
        this.processoAdministrativoDocumento = new ProcessoAdministrativoDocumento();
        processoAdministrativoDocumento.setDocumento(documento);
        processoAdministrativoDocumento.setProcessoAdministrativo(model);
        processoAdministrativoDocumento.setObrigatorio(required);

        if (model.getProcessoOutorgaPreventiva() != null &&
                !model.getProcessoOutorgaPreventiva().getProcessoAdministrativoDocumentos().isEmpty()) {
            for (ProcessoAdministrativoDocumento documentoOutorgaPreventiva : model.getProcessoOutorgaPreventiva().
                    getProcessoAdministrativoDocumentos()) {
                if (documento.getNome().equalsIgnoreCase(documentoOutorgaPreventiva.getDocumento().getNome())) {
                    processoAdministrativoDocumento.setAnexoClonado(true);
                    processoAdministrativoDocumento.setAnexoOriginalAlterado(false);
                    break;
                }
            }
        }

        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : model.getProcessoAdministrativoDocumentos()) {
            if (documento.equals(processoAdministrativoDocumento.getDocumento())
                    && processoAdministrativoDocumento.getArquivo() != null) {
                this.processoAdministrativoDocumento.setArquivo(processoAdministrativoDocumento.getArquivo());
            }
        }

        this.listProcessoOutorgaDocumentos.add(this.processoAdministrativoDocumento);
    }

    protected List<TipoProcessoOutorgaDocumento> addTipoDocumentosOutorga(List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorga) {
        if (model != null && model.getTipoProcesso() != null) {
            documentosTipoProcessoOutorga = ((TipoProcessoOutorga) model.getTipoProcesso()).getTipoProcessoOutorgaDocumentos();
        }
        return documentosTipoProcessoOutorga;
    }

    protected List<TipoProcessoOutorgaDocumento> addTipoDocumentosOutorgaRequired(List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorga) {
        documentosTipoProcessoOutorga = new ArrayList<>();
        if (model.getProcessoOutorgaPreventiva() != null) {
            List<TipoProcessoOutorgaDocumento> documentosTipoPreRequisitoOutorga = ((TipoProcessoOutorga) model.getProcessoOutorgaPreventiva().getTipoProcesso()).getTipoProcessoOutorgaDocumentos();
            if (documentosTipoPreRequisitoOutorga != null) {
                documentosTipoProcessoOutorga.addAll(documentosTipoPreRequisitoOutorga);
            }
        }
        return documentosTipoProcessoOutorga;
    }

    protected List<OutorgaPontoDocumento> addTipoDocumentosTipoInterferencia(List<OutorgaPontoDocumento> documentosTipoPontoInterferencia) {
        for (ProcessoOutorgaDeclaracaoUso processo : getListProcessoOutorgaDeclaracaoUso()) {
            documentosTipoPontoInterferencia.addAll(findDocumentosTipoPontoInterferencia(processo));
        }
        return documentosTipoPontoInterferencia;
    }

    protected List<PontoFinalidadeDocumento> addTipoDocumentosTipoFinalidadeUso(List<PontoFinalidadeDocumento> documentosTipoFinalidadeUso) {
        for (ProcessoOutorgaDeclaracaoUso processo : getListProcessoOutorgaDeclaracaoUso()) {
            documentosTipoFinalidadeUso.addAll(findDocumentosTipoFinalidadeUso(processo));
        }
        return documentosTipoFinalidadeUso;
    }

    protected List<OutorgaPontoDocumento> addTipoDocumentosTipoInterferenciaOutorgaRequired(List<OutorgaPontoDocumento> documentosTipoPontoInterferencia) {
        for (ProcessoOutorgaDeclaracaoUso processo : getListProcessoOutorgaDeclaracaoUsoPreRequisito()) {
            documentosTipoPontoInterferencia.addAll(findDocumentosTipoPontoInterferencia(processo));
        }
        return documentosTipoPontoInterferencia;
    }

    protected List<PontoFinalidadeDocumento> addTipoDocumentosTipoFinalidadeUsoOutorgaRequired(List<PontoFinalidadeDocumento> documentosTipoFinalidadeUso) {
        for (ProcessoOutorgaDeclaracaoUso processo : getListProcessoOutorgaDeclaracaoUsoPreRequisito()) {
            documentosTipoFinalidadeUso.addAll(findDocumentosTipoFinalidadeUso(processo));
        }
        return documentosTipoFinalidadeUso;
    }

    protected List<OutorgaPontoDocumento> findDocumentosTipoPontoInterferencia(ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso) {
        List<ConfiguracaoOutorgaPonto> configuracoes = ((TipoProcessoOutorga) processoOutorgaDeclaracaoUso.getProcessoOutorga().getTipoProcesso()).getConfiguracaoOutorgaPontos();
        List<OutorgaPontoDocumento> listOutorgaPontoDocumentos = new ArrayList<OutorgaPontoDocumento>();

        for (ConfiguracaoOutorgaPonto configuracao : configuracoes) {
            if (configuracao.getTipoPontoInterferencia().equals(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoPontoInterferencia())) {
                listOutorgaPontoDocumentos.addAll(configuracao.getOutorgaPontoDocumentos());
                break;
            }
        }

        return listOutorgaPontoDocumentos;
    }

    protected List<PontoFinalidadeDocumento> findDocumentosTipoFinalidadeUso(ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso) {
        List<ConfiguracaoOutorgaPonto> configuracoesPonto = ((TipoProcessoOutorga) processoOutorgaDeclaracaoUso.getProcessoOutorga().getTipoProcesso()).getConfiguracaoOutorgaPontos();
        List<ConfiguracaoPontoFinalidade> configuracoesFinalidade = new ArrayList<ConfiguracaoPontoFinalidade>();
        List<PontoFinalidadeDocumento> listPontoFinalidadeDocumentos = new ArrayList<PontoFinalidadeDocumento>();

        for (ConfiguracaoOutorgaPonto configuracao : configuracoesPonto) {
            if (configuracao.getTipoPontoInterferencia().equals(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoPontoInterferencia())) {
                configuracoesFinalidade.addAll(configuracao.getConfiguracaoPontoFinalidades());
                break;
            }
        }

        for (ConfiguracaoPontoFinalidade configuracao : configuracoesFinalidade) {
            if (configuracao.getTipoFinalidadeUso().equals(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoFinalidadeUso())) {
                listPontoFinalidadeDocumentos.addAll(configuracao.getPontoFinalidadeDocumentos());
                break;
            }
        }

        return listPontoFinalidadeDocumentos;
    }

    protected void addDocumentsTypeRequired(List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorgaRequired,
                                          List<PontoFinalidadeDocumento> documentosTipoFinalidadeUsoRequired,
                                          List<OutorgaPontoDocumento> documentosTipoPontoInterferenciaRequired) {
        for (OutorgaDocumento doc : documentosTipoProcessoOutorgaRequired) {
            getTypeDocumentsOutorgaRequired().add(doc.getDocumento());
        }
        for (OutorgaDocumento doc : documentosTipoFinalidadeUsoRequired) {
            getTypeDocumentsOutorgaRequired().add(doc.getDocumento());
        }
        for (OutorgaDocumento doc : documentosTipoPontoInterferenciaRequired) {
            getTypeDocumentsOutorgaRequired().add(doc.getDocumento());
        }
    }

    protected List<Documento> geraListaDocumentos(
            List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorga,
            List<OutorgaPontoDocumento> documentosTipoPontoInterferencia,
            List<PontoFinalidadeDocumento> documentosTipoFinalidadeUso) {

        List<Documento> totalDocumentos = new ArrayList<Documento>();

        if (documentosTipoProcessoOutorga != null) {
            for (TipoProcessoOutorgaDocumento documento : documentosTipoProcessoOutorga) {
                if (!totalDocumentos.contains(documento.getDocumento())) {
                    totalDocumentos.add(documento.getDocumento());
                }
            }
        }
        if (documentosTipoPontoInterferencia != null) {
            for (OutorgaPontoDocumento documento : documentosTipoPontoInterferencia) {
                if (!totalDocumentos.contains(documento.getDocumento())) {
                    totalDocumentos.add(documento.getDocumento());
                }
            }
        }
        if (documentosTipoFinalidadeUso != null) {
            for (PontoFinalidadeDocumento documento : documentosTipoFinalidadeUso) {
                if (!totalDocumentos.contains(documento.getDocumento())) {
                    totalDocumentos.add(documento.getDocumento());
                }
            }
        }

        return totalDocumentos;
    }

    public void uploadArquivoDocumentoComplementar(FileUploadEvent event) throws SGIException {

        String stringID = event.getComponent().getId();
        int a = stringID.indexOf('-');
        int b = stringID.lastIndexOf('-');
        Integer idDocumento = Integer.parseInt(stringID.substring(++a, b));

        Documento documento = documentoBO.findById(Documento.class, idDocumento);

        for (ProcessoAdministrativoDocumento processoDocumento : listProcessoOutorgaDocumentosComplementares) {
            if (documento.equals(processoDocumento.getDocumento())) {
                if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
                    event.setPhaseId(PhaseId.INVOKE_APPLICATION);
                    event.queue();
                } else {
                    String path = processoDocumento.getArquivo();
                    if (path != null) {
                        path = uploadMB.doUploadWithReplace(event, path);
                    } else {
                        path = uploadMB.doUpload(event);
                    }
                    processoDocumento.setArquivo(path);
                }
                break;
            }
        }
    }

    public void uploadArquivoProcessoOutorga(FileUploadEvent event) throws SGIException {
        try {
            String stringID = event.getComponent().getId();
            stringID = stringID.replaceAll("idDocumentoModelo-", "").trim();
            stringID = stringID.replaceAll("idDocumento-", "").trim();
            String id = stringID.substring(0, stringID.indexOf('-'));
            Integer idDocumento = Integer.parseInt(id);

            Documento documento = documentoBO.findById(Documento.class, idDocumento);

            for (ProcessoAdministrativoDocumento processoDocumento : listProcessoOutorgaDocumentos) {
                if (documento.equals(processoDocumento.getDocumento())) {
                    if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
                        event.setPhaseId(PhaseId.INVOKE_APPLICATION);
                        event.queue();
                    } else {
                        String path = processoDocumento.getArquivo();
                        if (path != null) {
                            path = uploadMB.doUploadWithReplace(event, path, !SituacaoOutorga.EM_RETIFICACAO.equals(model.getSituacaoOutorga()));
                        } else {
                            path = uploadMB.doUpload(event);
                        }
                        processoDocumento.setDocProcessoAtual(true);
                        processoDocumento.setArquivo(path);
                    }
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void uploadArquivoProcessoOutorgaPreventivo(FileUploadEvent event) throws SGIException {
        try {
            String stringID = event.getComponent().getId();
            stringID = stringID.replaceAll("idDocumentoModelo-", "").trim();
            stringID = stringID.replaceAll("idDocumento-", "").trim();
            String id = stringID.substring(0, stringID.indexOf('-'));
            Integer idDocumento = Integer.parseInt(id);

            Documento documento = documentoBO.findById(Documento.class, idDocumento);

            for (ProcessoAdministrativoDocumento processoDocumento : documentosProcessoPreventivo) {
                if (documento.equals(processoDocumento.getDocumento())) {
                    if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
                        event.setPhaseId(PhaseId.INVOKE_APPLICATION);
                        event.queue();
                    } else {
                        String path = processoDocumento.getArquivo();
                      if (path != null) {
                            path = uploadMB.doUploadWithReplace(event, path, false);
                        } else {
                            path = uploadMB.doUpload(event);
                        }
                        processoDocumento.setArquivo(path);
                        processoDocumento.setPessoa(processoDocumento.getPessoa());
                        processoDocumento.setAnexoOriginalAlterado(true);
                        atualizarListProcessoOutorgaDocumentos(processoDocumento, path);
                    }
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void atualizarListProcessoOutorgaDocumentos(ProcessoAdministrativoDocumento processoDocumento, String path) {
        for (ProcessoAdministrativoDocumento documentoPreventivo: listProcessoOutorgaDocumentos) {
            if (documentoPreventivo.getDocumento().equals(processoDocumento.getDocumento())) {
                documentoPreventivo.setArquivo(path);
                documentoPreventivo.setPessoa(processoDocumento.getPessoa());
                documentoPreventivo.setAnexoOriginalAlterado(true);
                break;
            }
        }
    }

    public void uploadArquivoProcessoOutorgaDocumentosPessoa(FileUploadEvent event) throws SGIException {
        String stringID = event.getComponent().getId();
        stringID = stringID.replaceAll("id-", "").trim();
        stringID = stringID.substring(0, stringID.indexOf("-"));

        String[] ids = stringID.split("n");

        Integer idPessoa = Integer.parseInt(ids[0]);
        Integer docId = Integer.parseInt(ids[1]);

        Documento documento = documentoBO.findById(Documento.class, docId);

        for (Map.Entry<ProcessoAdministrativoParticipe, List<PessoaDocumento>> map : mapParticipesDocumento.entrySet()) {
            List<PessoaDocumento> pessoaDocumentos = map.getValue();
            for (PessoaDocumento pessoaDocumento : pessoaDocumentos) {
                if (documento.equals(pessoaDocumento.getDocumento()) && pessoaDocumento.getPessoa().getId().equals(idPessoa)) {
                    if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
                        event.setPhaseId(PhaseId.INVOKE_APPLICATION);
                        event.queue();
                    } else {
                        String path = pessoaDocumento.getArquivo();
                        if (path != null) {
                            path = uploadMB.doUploadWithReplace(event, path);
                        } else {
                            path = uploadMB.doUpload(event);
                        }
                        pessoaDocumento.setArquivo(path);
                    }
                    break;
                }
            }
        }
    }

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void lazySearchList() throws Exception {
        if (!filters.isEmpty()) {
            Pessoa usuarioLogado = security.getLoggedIn();
            filters.put("pessoa", usuarioLogado);
            lazyList = new FilteredLazyDataModel(Outorga.class, processoOutorgaBO, filters);
        }
    }

    private String getCodigoPapel(Outorga model) {
        if (model != null && processoOutorgaBO.contemProcessoOutorgaTransferido(model)) {
            return CodigoPapel.REQUERENTE_TRANSFERENCIA.getValue();
        } else {
            return CodigoPapel.REQUERENTE.getValue();
        }
    }


    public String getRequerenteNome(Outorga model) {
        try {
            Papel papelRequerente = papelBO.findByCodigo(getCodigoPapel(model));
            Papel papelRequerenteTecnico = papelBO.findByCodigo(CodigoPapel.RESPONSAVEL_TECNICO.getValue());

            List<ProcessoAdministrativoParticipe> requerentes = processoAdministrativoBO.getProcessoAdministrativoParticipesByPapel(model, papelRequerente);

            if (requerentes.size() > 0) {
                return requerentes.get(0).getPessoa().getNomePessoa();
            } else {
                requerentes = processoAdministrativoBO.getProcessoAdministrativoParticipesByPapel(model, papelRequerenteTecnico);

                if (requerentes.size() > 0) {
                    return requerentes.get(0).getPessoa().getNomePessoa();
                } else {
                    return null;
                }
            }
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return null;
    }

    public String getRequerenteIdentificacao(Outorga model) {
        try {
            Papel papelRequerente = papelBO.findByCodigo(getCodigoPapel(model));
            Papel papelRequerenteTecnico = papelBO.findByCodigo(CodigoPapel.RESPONSAVEL_TECNICO.getValue());

            List<ProcessoAdministrativoParticipe> requerentes = processoAdministrativoBO.getProcessoAdministrativoParticipesByPapel(model, papelRequerente);

            if (requerentes.size() > 0) {
                return requerentes.get(0).getPessoa().getNumeroIdentificacao();
            } else {
                requerentes = processoAdministrativoBO.getProcessoAdministrativoParticipesByPapel(model, papelRequerenteTecnico);

                if (requerentes.size() > 0) {
                    return requerentes.get(0).getPessoa().getNumeroIdentificacao();
                } else {
                    return null;
                }
            }
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return null;
    }

    public List<ProcessoAdministrativoDocumento> carregaDocumentosAnexados() {
        List<ProcessoAdministrativoDocumento> listFiltrada = new ArrayList<ProcessoAdministrativoDocumento>();

        for (ProcessoAdministrativoDocumento processoDocumento : this.listProcessoOutorgaDocumentos) {
            for (ReferenciaDocumento referenciaDocumento : processoDocumento.getDocumento().getReferenciaDocumentos()) {
                if (DocumentoReferente.PROCESSO.equals(referenciaDocumento.getDocumentoReferente())
                        && processoDocumento.getArquivo() != null
                        && processoDocumento.getAnexoClonado() != null) {
                   if (!processoDocumento.getAnexoClonado()) {
                       listFiltrada.add(processoDocumento);
                   }

                }
            }
        }
        return listFiltrada;
    }

    public List<Tramitacao> getListTramitacoes() {
        return processoAdministrativoBO.getTramitacoes(model);
    }

    public byte[] findPdfAssinado(PortariaOutorga po) {
        return portariaOutorgaBO.getPortariaOutorgaAssinada(po.getId());
    }

    public void verPortariaOutorgaDetalhes(PortariaOutorga po) {
        ReportUtil reportUtil = new ReportUtil();
        byte[] pdfAssinado = findPdfAssinado(po);

        if(pdfAssinado != null){
            reportUtil.viewRelatorio("application/pdf", pdfAssinado);
        } else {

            Connection conn = reportUtil.getConnection();
            try {
                portariaOutorgaBO.geraCodigoSeguranca(po);
                Map<String, Object> params = new HashMap<String, Object>();
                params.put("id", getIdParaGerarPortaria(po));

                params.put("REPORT_LOCALE", new Locale("pt", "BR"));

                if (portariaOutorgaBO.isRelatorioPortaria(getModel())) {
                    params.put("textoCondicionantes", portariaOutorgaBO.geraTextoCondicionantes(getModel(), po));
                }

                HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
                String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
                params.put("IMAGE_DIR", imageDir);
                String port = String.valueOf(request.getServerPort());
                String serverName = request.getScheme() + "://" + request.getServerName();
                params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));

                String report = null;
                if (portariaOutorgaBO.isRelatorioPortaria(getModel())) {
                    report = reportUtil.getCaminhoArquivo() + "/" + (isPortariaIndeferida() ? "portariaOutorgaIndeferida.jasper" : "portariaOutorga.jasper");
                } else {
                    report = reportUtil.getCaminhoArquivo() + "/" + "desativacaoDePoco.jasper";
                }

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
    }

    private boolean isPortariaIndeferida() {
        List<AnaliseTecnicaOutorga> listAnaliseTecnicaOutorgas = analiseOutorgaBO.findAnalisesTecnicaByOutorgaAndEtapas(model, EnumSet.copyOf(Arrays.asList(EtapaAnaliseTecnicaOutorga.values())));
        boolean portariaIndeferida = false;
        for (AnaliseTecnicaOutorga analiseTecnicaOutorga : listAnaliseTecnicaOutorgas) {
            if (analiseTecnicaOutorga.getSituacao().equals(SituacaoAnaliseTecnicaOutorga.INDEFERIDA)) {
                portariaIndeferida = true;
            }
        }
        return portariaIndeferida;
    }

    private Integer getIdParaGerarPortaria(PortariaOutorga po) {
        return portariaOutorgaBO.isRelatorioPortaria(model) ? po.getId() : model.getId();
    }

    public List<PortariaOutorga> getListPortariasOutorgaByProcessoOutorga() {
        try {
            List<PortariaOutorga> list = portariaOutorgaBO.findAllByProcessoOutorgaAndEmitida(this.model);
            return list;
        } catch (SGIErrorException e) {
            facesUtil.addErrorMessage(null, "Não foram encontradas Portarias de Outorga.");
            return new ArrayList<PortariaOutorga>();
        }
    }

    public List<Tramitacao> getListTramitacao() {
        try {
            List<Tramitacao> listTramitacao = new ArrayList<>();
            if (botoesTramitacao != null) {
                for (String botao : botoesTramitacao) {
                    if (botao == ACEITO) {
                        listTramitacao.addAll(processoAdministrativoBO.findAllProcessosAceitoNaTramitacao(model));
                        ordenaListaPorDataAceite(listTramitacao);
                    } else if (botao == PENDENTE) {
                        listTramitacao.addAll(processoAdministrativoBO.findAllProcessosPendenteNaTramitacao(model));
                        ordenaListaPorDataSaida(listTramitacao);
                    } else if (botao == RECUSADO) {
                        listTramitacao.addAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
                        ordenaListaPorDataParecerRecusa(listTramitacao);
                    } else if (botao == RETIDO) {
                        listTramitacao.addAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
                        ordenaListaPorDataRetencao(listTramitacao);
                    }
                }
                removeElementosDoBotaoNaoMarcado(listTramitacao);
            }

            return listTramitacao;
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao recuperar a Lista de Tramitação.");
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
        if (!botoesTramitacao.contains(ACEITO)) {
            listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosAceitoNaTramitacao(model));
        }

        if (!botoesTramitacao.contains(PENDENTE)) {
            listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosPendenteNaTramitacao(model));
        }

        if (!botoesTramitacao.contains(RECUSADO)) {
            listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
        }

        if (!botoesTramitacao.contains(RETIDO)) {
            listTramitacao.removeAll(processoAdministrativoBO.findAllProcessosRecusadoNaTramitacao(model));
        }
    }

    public String delete() {
        try {
            processoOutorgaBO.delete(model);
        } catch (SGIException e) {
            this.facesUtil.addErrorMessage(null, e.getMessage());
            return null;
        }

        this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
        return viewDefaultRedirect();
    }

    public void imprimirSolicitacaoProcessoOutorga() {

        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = new HashMap<String, Object>();
            params.put("id", model.getId());

            HttpServletRequest origRequest = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = origRequest.getRequestURL().toString().replace(origRequest.getRequestURI(), "/resources/img");
            params.put("IMAGE_DIR", imageDir);
            params.put("secretaria", secretariaBO.getSecretaria());

            String report = reportUtil.getCaminhoArquivo() + "/" + "report_solicitacaoOutorga.jasper";
            JasperPrint print = JasperFillManager.fillReport(report, params, conn);
            reportUtil.viewRelatorio("application/pdf", print);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        } catch (JRException e) {
            e.printStackTrace();
            this.facesUtil.addErrorMessage(null, "Não foi possível solicitar a impressão da Solicitação de Processo de Outorga. ");
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage(null, e.getMessage());
            }
        }
    }

    public void validaImpressaoSolicitacaoOutorga() {
        try {
            if (model == null) {
                this.facesUtil.addWarningMessage(null,
                        "Favor selecionar um Processo de Outorga.");
                return;
            } else if (!(model.getSituacaoProcesso().equals(SituacaoProcesso.ATIVO) && EnumSet.of(SituacaoOutorga.CRIADO, SituacaoOutorga.DEFERIDO, SituacaoOutorga.PENDENTE, SituacaoOutorga.EM_RETIFICACAO).contains(model.getSituacaoOutorga()))) {
                this.facesUtil.addWarningMessage(null,
                        "Somente Processos de Outorga formalizados e ativos podem ter seu requerimento emitido.");
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<ProcessoAdministrativoDocumento> getArquivosEtapaDocumentacao() {
        List<ProcessoAdministrativoDocumento> arquivos = processoAdministrativoDocumentoBO
                .findAllByProcessoAdministrativo(this.model,
                        new DefaultSorting(), new DefaultPaging());

        return arquivos;
    }

    public void setListTramitacao(List<Tramitacao> listTramitacao) {
        this.listTramitacao = listTramitacao;
    }

    public List<String> getBotoesTramitacao() {
        if (botoesTramitacao.isEmpty()) {
            botoesTramitacao.add(ACEITO);
        }
        return botoesTramitacao;
    }

    public void setBotoesTramitacao(List<String> botoesTramitacao) {
        this.botoesTramitacao = botoesTramitacao;
    }

    public int getTabParticipes() {
        return TAB_PARTICIPES;
    }

    public int getTabDocumentos() {
        return TAB_DOCUMENTOS;
    }

    public int getTabResumo() {
        return TAB_RESUMO;
    }

    public String getNomeParticipe() {
        if (participe == null) {
            nomeParticipe = null;
        } else {
            nomeParticipe = participe.getNomeCompleto();
        }
        return nomeParticipe;
    }

    public String getNumeroDocumentoPessoa() {
        return numeroDocumentoPessoa;
    }

    public void setNumeroDocumentoPessoa(String numeroDocumentoPessoa) {
        this.numeroDocumentoPessoa = numeroDocumentoPessoa;
    }

    public Pessoa getParticipe() {
        return participe;
    }

    public void setParticipe(Pessoa pessoa) {
        this.participe = pessoa;
    }

    public String getTipoDeIdentificacaoPessoa() {
        return tipoDeIdentificacaoPessoa;
    }

    public void setTipoDeIdentificacaoPessoa(String tipoDeIdentificacaoPessoa) {
        this.tipoDeIdentificacaoPessoa = tipoDeIdentificacaoPessoa;
    }


    public ProcessoOutorgaDeclaracaoUso getProcessoOutorgaDeclaracaoUso() {
        return processoOutorgaDeclaracaoUso;
    }

    public void setProcessoOutorgaDeclaracaoUso(
            ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso) {
        this.processoOutorgaDeclaracaoUso = processoOutorgaDeclaracaoUso;
    }

    public List<ProcessoOutorgaDeclaracaoUso> getListProcessoOutorgaDeclaracaoUso() {
        return listProcessoOutorgaDeclaracaoUso;
    }

    public void setListProcessoOutorgaDeclaracaoUso(
            List<ProcessoOutorgaDeclaracaoUso> listProcessoOutorgaDeclaracaoUso) {
        this.listProcessoOutorgaDeclaracaoUso = listProcessoOutorgaDeclaracaoUso;
    }

    public List<DeclaracaoUso> getFilteredDeclaracoes() {
        return filteredDeclaracoes;
    }

    public void setFilteredDeclaracoes(List<DeclaracaoUso> filteredDeclaracoes) {
        this.filteredDeclaracoes = filteredDeclaracoes;
    }

    /**
     * @return the declaracaoUsoFind
     */
    public String getDeclaracaoUsoFind() {
        return declaracaoUsoFind;
    }

    public void generatedErAndMessageAllowTypesDocuments() {

        for (ProcessoAdministrativoDocumento pad : this.listProcessoOutorgaDocumentos) {
            List<DocumentoTipoArquivo> listDocumentoTipo = documentoBO.getDocumentoTipoArquivos(pad.getDocumento());
            String er, messageAllowTypes = "O formato do arquivo deve ser ";
            int i = 0;

            if (!listDocumentoTipo.isEmpty()) {
                er = "/\\.(";

                for (DocumentoTipoArquivo dta : listDocumentoTipo) {
                    if (i == 0) {
                        if (dta.getTipoArquivo().getExtensao().equals("jpg")
                                || dta.getTipoArquivo().getExtensao().equals("jpeg")) {
                            er += "jpe?g";
                            messageAllowTypes += dta.getTipoArquivo().getExtensao().toUpperCase();
                        } else {
                            er += dta.getTipoArquivo().getExtensao().toLowerCase();
                            messageAllowTypes += dta.getTipoArquivo().getExtensao().toUpperCase();
                        }
                    } else {
                        if (dta.getTipoArquivo().getExtensao().equals("jpg")
                                || dta.getTipoArquivo().getExtensao().equals("jpeg")) {
                            er += "|jpe?g";

                            if ((listDocumentoTipo.size()) - 1 == i) {
                                messageAllowTypes += " ou " + dta.getTipoArquivo().getExtensao().toUpperCase();
                            } else {
                                messageAllowTypes += ", " + dta.getTipoArquivo().getExtensao().toUpperCase();
                            }
                        } else {
                            er += ("|" + dta.getTipoArquivo().getExtensao().toLowerCase());

                            if ((listDocumentoTipo.size() - 1) == i) {
                                messageAllowTypes += " ou " + dta.getTipoArquivo().getExtensao().toUpperCase();
                            } else {
                                messageAllowTypes += ", " + dta.getTipoArquivo().getExtensao().toUpperCase();
                            }
                        }
                    }

                    i++;
                }

                er += ")$/";
                messageAllowTypes += ". ";
                pad.getDocumento().setMessageAllowTypes(messageAllowTypes);
                pad.getDocumento().setErAllowTypes(er);

            } else {
                pad.getDocumento().setMessageAllowTypes("O formato do arquivo deve ser PDF, GIF, JPEG ou PNG. ");
                pad.getDocumento().setErAllowTypes("/\\.(pdf|gif|jpe?g|png)$/");
            }
        }
    }

    /**
     * @param declaracaoUsoFind the declaracaoUsoFind to set
     */
    public void setDeclaracaoUsoFind(String declaracaoUsoFind) {
        this.declaracaoUsoFind = declaracaoUsoFind;
    }

    public List<ProcessoAdministrativoParticipe> getListProcessoAdministrativoParticipes() {
        return model.getProcessoAdministrativoParticipes();
    }

    public List<ProcessoAdministrativoParticipe> getListMbProcessoAdministrativoParticipes() {
        return this.listProcessoAdministrativoParticipes;
    }

    public void setListProcessoAdministrativoParticipes(
            List<ProcessoAdministrativoParticipe> listProcessoAdministrativoParticipes) {
        this.listProcessoAdministrativoParticipes = listProcessoAdministrativoParticipes;
    }

    public ProcessoAdministrativoParticipe getProcessoAdministrativoParticipe() {
        return processoAdministrativoParticipe;
    }

    public void setProcessoAdministrativoParticipe(
            ProcessoAdministrativoParticipe processoAdministrativoParticipe) {
        this.processoAdministrativoParticipe = processoAdministrativoParticipe;
    }

    public void setNomeParticipe(String nomeParticipe) {
        this.nomeParticipe = nomeParticipe;
    }

    public String getMensagemParaView() {
        return mensagemParaView;
    }

    public void setMensagemParaView(String mensagemParaView) {
        this.mensagemParaView = mensagemParaView;
    }

    /**
     * @return the listDocumentosExigidos
     */
    public List<Documento> getListDocumentosExigidos() {
        return listDocumentosExigidos;
    }

    /**
     * @param listDocumentosExigidos the listDocumentosExigidos to set
     */
    public void setListDocumentosExigidos(List<Documento> listDocumentosExigidos) {
        this.listDocumentosExigidos = listDocumentosExigidos;
    }

    /**
     * @return the listProcessoOutorgaDocumentos
     */
    public List<ProcessoAdministrativoDocumento> getListProcessoOutorgaDocumentos() {
        return listProcessoOutorgaDocumentos;
    }

    /**
     * @param listProcessoOutorgaDocumentos the listProcessoOutorgaDocumentos to set
     */
    public void setListProcessoOutorgaDocumentos(
            List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos) {
        this.listProcessoOutorgaDocumentos = listProcessoOutorgaDocumentos;
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoOutorgaDocumentosComplementares() {
        return listProcessoOutorgaDocumentosComplementares;
    }

    public void setListProcessoOutorgaDocumentosComplementares(
            List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentosComplementares) {
        this.listProcessoOutorgaDocumentosComplementares = listProcessoOutorgaDocumentosComplementares;
    }

    public ProcessoAdministrativoDocumento getProcessoAdministrativoDocumento() {
        return processoAdministrativoDocumento;
    }

    public Documento getDocumentoComplementar() {
        return documentoComplementar;
    }

    public void setDocumentoComplementar(Documento documentoComplementar) {
        this.documentoComplementar = documentoComplementar;
    }

    public void setProcessoAdministrativoDocumento(
            ProcessoAdministrativoDocumento processoAdministrativoDocumento) {
        this.processoAdministrativoDocumento = processoAdministrativoDocumento;
    }

    /**
     * @return the pathFile
     */
    public String getPathFile() {
        return pathFile;
    }

    /**
     * @param pathFile the pathFile to set
     */
    public void setPathFile(String pathFile) {
        this.pathFile = pathFile;
    }

    public String getTipoPessoa() {
        return tipoPessoa;
    }

    public void setTipoPessoa(String tipoPessoa) {
        this.tipoPessoa = tipoPessoa;
    }

    public TipoProcessoOutorga getTipoProcessoOutorga() {
        return tipoProcessoOutorga;
    }

    public void setTipoProcessoOutorga(TipoProcessoOutorga tipoProcessoOutorga) {
        this.tipoProcessoOutorga = tipoProcessoOutorga;
    }

    public TipoPontoInterferencia getTipoPontoInterferenciaToSearch() {
        return tipoPontoInterferenciaToSearch;
    }

    public void setTipoPontoInterferenciaToSearch(
            TipoPontoInterferencia tipoPontoInterferenciaToSearch) {
        this.tipoPontoInterferenciaToSearch = tipoPontoInterferenciaToSearch;
    }

    public TipoFinalidadeUso getTipoFinalidadeUsoToSearch() {
        return tipoFinalidadeUsoToSearch;
    }

    public void setTipoFinalidadeUsoToSearch(
            TipoFinalidadeUso tipoFinalidadeUsotoSearch) {
        this.tipoFinalidadeUsoToSearch = tipoFinalidadeUsotoSearch;
    }

    public ProcessoAdministrativoDocumento getProcessoOutorgaDocumentoCarregado() {
        return processoOutorgaDocumentoCarregado;
    }

    public void setProcessoOutorgaDocumentoCarregado(
            ProcessoAdministrativoDocumento processoOutorgaDocumentoCarregado) {
        this.processoOutorgaDocumentoCarregado = processoOutorgaDocumentoCarregado;
    }

    public Map<ProcessoAdministrativoDocumento, String> getProcessoDocumentoMap() {
        return processoDocumentoMap;
    }

    public void setProcessoDocumentoMap(Map<ProcessoAdministrativoDocumento, String> processoDocumentoMap) {
        this.processoDocumentoMap = processoDocumentoMap;
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public List<String> getListPendencias() {
        return listPendencias;
    }

    public void setListPendencias(List<String> listPendencias) {
        this.listPendencias = listPendencias;

    }


    @Override
    public void loadLazyList() throws Exception {
        lazyList = new BaseLazyDataModel<Outorga>() {

            /**
             *
             */
            private static final long serialVersionUID = 1L;

            @Override
            public List<Outorga> load(int startingAt, int maxPerPage, final String sortField, final SortOrder sortOrder, Map<String, String> filterss) {

                datasource = processoOutorgaBO.findByPessoa(security.getLoggedIn(), new DefaultPaging(startingAt, maxPerPage), sortField, getSortOrder(sortOrder));

                if (sortField.contains("tipoProcesso") || sortField.contains("tramitacaoAtual") || sortField.contains("situacaoOutorga")) {
                    Collections.sort(datasource, new Comparator<Outorga>() {
                        @Override
                        public int compare(Outorga o1, Outorga o2) {
                            List<Field> fields = ObjectUtil.getDeclaredFields(Outorga.class);

                            for (Field field : fields) {
                                if (field.getName().equalsIgnoreCase(sortField)) {
                                    try {
                                        Object obj1 = field.get(o1);
                                        Object obj2 = field.get(o2);
                                        if (obj1 instanceof Tramitacao) {
                                            return sort(((Tramitacao) obj1).getEtapa().getNome(), ((Tramitacao) obj2).getEtapa().getNome(), sortOrder);
                                        } else if (obj1 instanceof TipoProcessoAdministrativo) {
                                            return sort(((TipoProcessoAdministrativo) obj1).getNome(), ((TipoProcessoAdministrativo) obj2).getNome(), sortOrder);
                                        } else if (obj1 instanceof SituacaoOutorga) {
                                            return sort(((SituacaoOutorga) obj1).getValor(), ((SituacaoOutorga) obj2).getValor(), sortOrder);
                                        }

                                    } catch (Exception e) {

                                    }
                                }
                            }
                            String numero1 = o1.getNumero() != null ? o1.getNumero() : "";
                            String numero2 = o2.getNumero() != null ? o2.getNumero() : "";

                            return sort(numero1, numero2, sortOrder);
                        }

                        int sort(String s1, String s2, SortOrder sortOrder) {
                            boolean asc = sortOrder.equals(SortOrder.ASCENDING);
                            if (asc) {
                                return s1.compareTo(s2);
                            } else {
                                return s2.compareTo(s1);
                            }
                        }
                    });
                }

                if (getRowCount() == 0) {
                    setRowCount(processoOutorgaBO.countByPessoa(security.getLoggedIn()).intValue());
                }
                setPageSize(maxPerPage);
                return datasource;
            }
        };
    }

    public Pessoa getPessoaLogada() {
        return security.getLoggedIn();
    }

    public String getPerfilRequerente() {
        return PERFIL_REQUERENTE;
    }

    public String getPerfilProcurador() {
        return PERFIL_PROCURADOR;
    }

    public String getPerfilCadastrante() {
        return perfilCadastrante;
    }

    public void setPerfilCadastrante(String perfilCadastrante) {
        this.perfilCadastrante = perfilCadastrante;
    }

    public List<Papel> getListPapeisSelecionados() {
        return listPapeisSelecionados;
    }

    public void setListPapeisSelecionados(List<Papel> listPapeisSelecionados) {
        this.listPapeisSelecionados = listPapeisSelecionados;
    }

    public Double getCustasProcessuais() {
        try {

            if (model.getTipoProcesso() == null || model.getPassoAtual() != TAB_RESUMO) {
                return 0.0d;
            }

            Boleto boleto = processoOutorgaBO.emitirBoleto(model);
            return boleto.getValorReal();
        } catch (SGIErrorException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, e.getMessage());
            return 0.0d;
        }
    }

    public String getIdEmpreendimentos() {
        StringBuilder ids = new StringBuilder();
        for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : listProcessoOutorgaDeclaracaoUso) {
            List<Empreendimento> listEmpreendimentos = declaracaoUsoBO.getEmpreendimentos(processoOutorgaDeclaracaoUso.getDeclaracaoUso());
            if (!listEmpreendimentos.isEmpty()) {
                for (Empreendimento empreendimento : listEmpreendimentos) {
                    if (ids.length() > 0) {
                        ids.append(",");
                    }
                    ids.append(empreendimento.getId());
                }
            }
        }

        return ids.toString();

    }

    public String getNumerosDURH() {
        StringBuilder numeros = new StringBuilder();
        for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : listProcessoOutorgaDeclaracaoUso) {
            if (numeros.length() > 0) {
                numeros.append(",");
            }
            numeros.append(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getNumero());
        }

        return numeros.toString();

    }

    public Set<ProcessoAdministrativoParticipe> getProcessoAdministrativoParticipes() {
        return processoAdministrativoParticipes;
    }

    public void setProcessoAdministrativoParticipes(
            Set<ProcessoAdministrativoParticipe> processoAdministrativoParticipes) {
        this.processoAdministrativoParticipes = processoAdministrativoParticipes;
    }

    public List<Documento> getDocumentosRequeridosPessoaFisica() {
        return documentoBO.getDocumentoByRequeridoPFAndDocumentoReferente();
    }

    public List<Documento> getDocumentosRequeridosPessoaJuridica() {
        return documentoBO.getDocumentoByRequeridoPJAndDocumentoReferente();
    }

    public List<Map.Entry<ProcessoAdministrativoParticipe, List<PessoaDocumento>>> getMapParticipesDocumento() {
        return new ArrayList<Map.Entry<ProcessoAdministrativoParticipe, List<PessoaDocumento>>>(this.mapParticipesDocumento.entrySet());
    }

    public void setMapParticipesDocumento(Map<ProcessoAdministrativoParticipe, List<PessoaDocumento>> mapParticipesDocumento) {
        this.mapParticipesDocumento = mapParticipesDocumento;
    }

    public boolean getIsNew() {
        return isNew;
    }

    public void setIsNew(boolean isNew) {
        this.isNew = isNew;
    }

    public void setupMapParticipesDocumento() {
        this.mapParticipesDocumento.clear();

        processoAdministrativoParticipes = new TreeSet<>(processoAdministrativoBO.getProcessoAdministrativoParticipes(model));
        for (ProcessoAdministrativoParticipe pap : processoAdministrativoParticipes) {
            List<PessoaDocumento> documentosPendente = pessoaDocumentoBO.findDocumentosPendentesByPessoa(pap.getPessoa());
            List<PessoaDocumento> documentosPreenchidos = pessoaDocumentoBO.getDocumentosAtuais(pap.getPessoa());
            if (!mapParticipesDocumento.containsKey(pap)) {
                if (!documentosPendente.isEmpty()) {
                    mapParticipesDocumento.put(pap, documentosPendente);
                    if (!documentosPreenchidos.isEmpty()) {
                        mapParticipesDocumento.get(pap).addAll(
                                documentosPreenchidos);
                    }
                } else {
                    mapParticipesDocumento.put(pap, documentosPreenchidos);
                }
            }
        }
    }

    public void populaMapPessoaProcessoDocumento() {
        List<Pessoa> participesProcesso = processoAdministrativoBO.getPessoas(model);
        mapPessoaProcessoDocumento.clear();
        for (Pessoa pessoa : participesProcesso) {
            List<ProcessoAdministrativoDocumento> listDocumentos = processoAdministrativoDocumentoBO.findAllByProcessoAndPessoa(model, pessoa);
            if (listDocumentos != null && !listDocumentos.isEmpty()) {
                mapPessoaProcessoDocumento.put(pessoa, listDocumentos);
            }
        }
    }

    public abstract String getPapeisFromListParticipes(Pessoa participe);

    public String getPapeisOfPessoaFromProcesso(Pessoa participe) {
        return processoAdministrativoParticipeBO.getPapeisOfPessoaFromProcesso(participe, model);
    }

    public abstract void setupModelToEdit();

    protected void setupPerfil() throws SGIException {
        Papel perfil = getPapelPerfil();
        if (perfil != null) {
            if (PERFIL_REQUERENTE.equals(perfil.getCodigo())) {
                setPerfilCadastrante(PERFIL_REQUERENTE);
                return;
            }
            if (PERFIL_PROCURADOR.equals(perfil.getCodigo())) {
                setPerfilCadastrante(PERFIL_PROCURADOR);
                return;
            }
            if (PERFIL_REQUERENTE_TRANSFERENCIA.equals(perfil.getCodigo())) {
                setPerfilCadastrante(PERFIL_REQUERENTE);
                return;
            }
        }
    }

    public String retificar() {
        try {
            if (model == null) {
                facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }

            if (!SituacaoOutorga.EM_RETIFICACAO.equals(model.getSituacaoOutorga())) {
                if (!SituacaoProcesso.ATIVO.equals(model.getSituacaoProcesso())) {
                    facesUtil.addWarningMessage(null, "O Processo somente poderá ser retificado após sua formação.");
                    return null;
                }

                if (this.model.getSituacaoOutorga().equals(SituacaoOutorga.PENDENTE)) {
                    PortariaOutorga portaria = portariaOutorgaBO.findBySituacaoAndProcessoOutorga(model, SituacaoPortariaOutorga.EMITIDA);

                    if (portaria != null && DateUtil.compare(portaria.getDataValidade(), new Date()) < 0) {
                        facesUtil.addWarningMessage(null, "Não é possível retificar esse Processo de Outorga, a Portaria de Outorga está com data de validade vencida.");
                        return null;
                    } else {
                        retificacaoOutorgaBO.snapshot(model, security.getLoggedIn().<Pessoa>self());
                        retificacaoOutorgaBO.setEtapaAtualInSnapshot(model);
                        model.setPassoAtual(TAB_DECLARACAODEUSO);
                        model.setSituacaoOutorga(SituacaoOutorga.EM_RETIFICACAO);
                        model.setEmRetificacao(true);
                        validarERecuperarDeclaracoesDeUso();
                        model = bo.save(model);
                    }
                } else {
                    facesUtil.addWarningMessage(null, "Somente Processos de Outorga com situação igual a Pendente podem ser retificados.");
                    return null;
                }

                PortariaOutorga portaria = portariaOutorgaBO.findBySituacaoAndProcessoOutorga(model, SituacaoPortariaOutorga.EMITIDA);
                if ((model.getTramitacaoAtual() != null && !model.getTramitacaoAtual().getEtapa().getTipo().equals(TipoEtapa.ARQUIVO_DEFERIDO))
                        && (portaria != null && DateUtil.compare(portaria.getDataValidade(), new Date()) > 0)) {
                    facesUtil.addWarningMessage(null, "Somente Processos de Outorga com situação igual a Pendente podem ser retificados.");
                    return null;
                }
            }

            setIsNew(false);
            setupModelToEdit();
            //beginConversation(CONVERSATION_TIMEOUT);
            return toPassoAtual(model.isEmRetificacao());
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, e.getMessage());
            return null;
        }
    }

    public String toPassoAtual(Boolean retificar) {
        if (retificar) {
            return getDefaultPackage() + "retificar.xhtml?faces-redirect=true";
        } else {
            return getDefaultPackage() + "edit.xhtml?faces-redirect=true";
        }
    }

    @SuppressWarnings("unused")
    private String getPage(int index) {
        switch (index) {
            case TAB_DECLARACAODEUSO:
                return PAGE_DECLARACAOUSO;
            case TAB_DOCUMENTOS:
                return PAGE_DOCUMENTOS;
            case TAB_PARTICIPES:
                return PAGE_PARTICIPES;
            case TAB_RESUMO:
                return PAGE_RESUMO;
            default:
                return "";
        }
    }

    public List<OficioPendencia> getListOficioPendencia() {
        return listOficioPendencia;
    }

    public void setListOficioPendencia(List<OficioPendencia> listOficioPendencia) {
        this.listOficioPendencia = listOficioPendencia;
    }

    public Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> getMapPapDocumento() {
        return mapPapDocumento;
    }

    public void setMapPapDocumento(
            Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapPapDocumento) {
        this.mapPapDocumento = mapPapDocumento;
    }

    public List<ProcessoAdministrativoParticipe> getListParticipantes() {
        return listParticipantes;
    }

    public void setListParticipantes(
            List<ProcessoAdministrativoParticipe> listParticipantes) {
        this.listParticipantes = listParticipantes;
    }

    public List<DeclaracaoUso> getListDeclaracaoUsos() {
        return listDeclaracaoUsos;
    }

    public void setListDeclaracaoUsos(List<DeclaracaoUso> listDeclaracaoUsos) {
        this.listDeclaracaoUsos = listDeclaracaoUsos;
    }

    public List<Map.Entry<Pessoa, List<ProcessoAdministrativoDocumento>>> getMapPessoaProcessoDocumento() {
        return new ArrayList<Map.Entry<Pessoa, List<ProcessoAdministrativoDocumento>>>(this.mapPessoaProcessoDocumento.entrySet());
    }

    public void setMapPessoaProcessoDocumento(
            Map<Pessoa, List<ProcessoAdministrativoDocumento>> mapPessoaProcessoDocumento) {
        this.mapPessoaProcessoDocumento = mapPessoaProcessoDocumento;
    }

    public Pessoa getPessoaRequerente() {
        return pessoaRequerente;
    }

    public void setPessoaRequerente(Pessoa pessoaRequerente) {
        this.pessoaRequerente = pessoaRequerente;
    }

    public String getNumerosDURHToSisla() {
        List<DeclaracaoUso> declaracoes = processoOutorgaBO.getDeclaracoesUsoByProcessoOutorga(model);
        StringBuilder numeros = new StringBuilder();
        for (DeclaracaoUso declaracaoUso : declaracoes) {
            if (numeros.length() > 0) {
                numeros.append(",");
            }
            numeros.append(declaracaoUso.getNumero());
        }
        return numeros.toString();
    }

    public String getServerUrl() {
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        String port = String.valueOf(request.getServerPort());
        String serverName = request.getScheme() + "://" + request.getServerName();
        return serverName + (port.equals("80") ? "/" : ":" + port + "/");
    }

    public String getSessionId() {
        FacesContext fCtx = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) fCtx.getExternalContext().getSession(false);
        return session.getId();
    }

    public String getEmpreendimentosIdToSisla() {
        StringBuilder idsEmpreendimento = new StringBuilder();

        for (DeclaracaoUso declaracaoUso : processoOutorgaBO.getDeclaracoesUsoByProcessoOutorga(model)) {
            for (Empreendimento empreendimento : declaracaoUsoBO.getEmpreendimentos(declaracaoUso)) {
                if (idsEmpreendimento.length() > 0) {
                    idsEmpreendimento.append(",");
                }
                idsEmpreendimento.append(empreendimento.getId());
            }
        }

        return idsEmpreendimento.toString();
    }

    public List<ProcessoAdministrativoPendencia> getNotificacoesPendencia() {
        return notificacoesPendencia;
    }

    public void setNotificacoesPendencia(
            List<ProcessoAdministrativoPendencia> notificacoesPendencia) {
        this.notificacoesPendencia = notificacoesPendencia;
    }

    public ProcessoAdministrativoPendencia getPendenciaSelected() {
        return pendenciaSelected;
    }

    public void setPendenciaSelected(ProcessoAdministrativoPendencia pendenciaSelected) {
        this.pendenciaSelected = pendenciaSelected;
    }

    public List<ProcessoAdministrativoDocumento> getListDocumentosComplementares() {
        return listDocumentosComplementares;
    }

    public void setListDocumentosComplementares(
            List<ProcessoAdministrativoDocumento> listDocumentosComplementares) {
        this.listDocumentosComplementares = listDocumentosComplementares;
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoAdministrativoDocumento() {
        return listProcessoAdministrativoDocumento;
    }

    public void setListProcessoAdministrativoDocumento(
            List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumento) {
        this.listProcessoAdministrativoDocumento = listProcessoAdministrativoDocumento;
    }

    public List<ProcessoAdministrativoDocumento> findProcessoAdministrativoDocumentosOutorgaPreventiva() {
      return processoAdministrativoDocumentoBO
                .findAllByProcessoAdministrativoAndExistsDocumentos(this.model.getProcessoOutorgaPreventiva(),
                        EnumSet.of(DocumentoReferente.PROCESSO));
    }

    public List<ProcessoAdministrativoDocumento> findProcessoAdministrativoDocumentosSubstituidoDaOutorgaAnterior() {
        return processoAdministrativoDocumentoBO
                .findAllByProcessoAdministrativoAndExistsDocumentos(this.model,
                        EnumSet.of(DocumentoReferente.PROCESSO), true, true);
    }

    public List<ProcessoAdministrativoDocumento> carregaProcessoAdministrativoDocumentosSubstituidoDaOutorgaAnterior() {
       List<ProcessoAdministrativoDocumento> documentosAlterados = new ArrayList<>();

       if (model.getProcessoOutorgaPreventiva() != null) {
           for (ProcessoAdministrativoDocumento documentoAnterior : model.getProcessoOutorgaPreventiva().getProcessoAdministrativoDocumentos()) {
               for (ProcessoAdministrativoDocumento documentoProcessoNovo : model.getProcessoAdministrativoDocumentos()) {
                    if(!documentoAnterior.getArquivo().equalsIgnoreCase(documentoProcessoNovo.getArquivo())
                            && documentoProcessoNovo.getAnexoClonado() != null
                            && documentoProcessoNovo.getDocumento().getNome().equalsIgnoreCase(documentoAnterior.getDocumento().getNome())) {
                        if(documentoProcessoNovo.getAnexoClonado()) {
                            documentosAlterados.add(documentoProcessoNovo);
                        }
                    }
               }
           }
       }
       return documentosAlterados;
    }

    public boolean isPortaria() {
        return portariaOutorgaBO.isRelatorioPortaria(model);
    }

    public ProcessoAdministrativoDocumento getRelatorioFotografico() {
        return relatorioFotografico;
    }

    public void setRelatorioFotografico(
            ProcessoAdministrativoDocumento relatorioFotografico) {
        this.relatorioFotografico = relatorioFotografico;
    }

    public String editDURH(ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso) {
        declaracaoUsoMB.setModel(processoOutorgaDeclaracaoUso.getDeclaracaoUso());
        String viewEditReturn = declaracaoUsoMB.viewEdit("/outorga/processooutorga/retificar.xhtml?faces-redirect=true");
        if (viewEditReturn == null) {
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar fazer o redirecionamento para a edição dessa DURH. Favor contatar o suporte.");
            return null;
        }
        return "/ceurh/declaracaouso/" + viewEditReturn;
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoOutorgaDocumentosComValidacoes() {
        return processaValidacoesDocumentosObrigatorios(listProcessoOutorgaDocumentos);
    }

    public List<ProcessoAdministrativoDocumento> processaValidacoesDocumentosObrigatorios(List<ProcessoAdministrativoDocumento> processosAdministrativoDocumento) {
        if (this.model.getPossuiProtocoloSPI() != null && this.model.getPossuiProtocoloSPI() || verificaDurhComLicencaOuAutorizacao(listProcessoOutorgaDeclaracaoUso)) {
            atualizarObrigatoriedadeLicencaAmbiental(processosAdministrativoDocumento, true);
        } else if (this.model.getPossuiProtocoloSPI() == null || !this.model.getPossuiProtocoloSPI() || !verificaDurhComLicencaOuAutorizacao(listProcessoOutorgaDeclaracaoUso)) {
            atualizarObrigatoriedadeLicencaAmbiental(processosAdministrativoDocumento, false);
        }
        return processosAdministrativoDocumento;
    }

    private boolean verificaDurhComLicencaOuAutorizacao(List<ProcessoOutorgaDeclaracaoUso> processosOutorgaDeclaracaoUso) {
        EnumSet<PossuiLicensaAutorizacao> enumSetPossuiLicensa =
                EnumSet.of(PossuiLicensaAutorizacao.SIM, PossuiLicensaAutorizacao.EM_PROCESSO_DE_LICENCIAMENTO);

        for (ProcessoOutorgaDeclaracaoUso durh : processosOutorgaDeclaracaoUso) {
            if (enumSetPossuiLicensa.contains(durh.getDeclaracaoUso().getPontoInterferencia().getPossuiLicensaAutorizacao())) {
                return true;
            }
        }
        return false;
    }

    private void atualizarObrigatoriedadeLicencaAmbiental(List<ProcessoAdministrativoDocumento> processosAdministrativoDocumento, Boolean obrigatorio) {
        for (ProcessoAdministrativoDocumento documento : processosAdministrativoDocumento) {
            if (CodigoDocumentoProcessoOutorga.LICENCA_AUTORIZACAO_AMBIENTAL.getCodigo().equals(documento.getDocumento().getCodigoDocumento())) {
                documento.setObrigatorio(obrigatorio);
                return;
            }
        }
    }

    public Outorga getProcessoOutorgaPreRequisito() {
        return processoOutorgaPreRequisito;
    }

    public void setProcessoOutorgaPreRequisito(Outorga processoOutorgaPreRequisito) {
        this.processoOutorgaPreRequisito = processoOutorgaPreRequisito;
    }

    public List<Outorga> getListProcessosOutorgasPreRequisito() {
        return listProcessosOutorgasPreRequisito;
    }

    public void setListProcessosOutorgasPreRequisito(List<Outorga> listProcessosOutorgasPreRequisito) {
        this.listProcessosOutorgasPreRequisito = listProcessosOutorgasPreRequisito;
    }

    public void listarProcessosOutorgasPreRequisito() {
        try {

            if(!model.getTipoProcesso().isAtivo()) {
                facesUtil.addWarningMessage(null, "Este Tipo de Processo não está disponível para solicitação, " +
                        "favor entrar em contato com a Gerência de Recursos Hídricos do ÓRGÃO AMBIENTAL através do telefone 3318-6047 para maiores esclarecimentos.");

                model.setTipoProcesso(null);

                return;
            }

            final String perfil = ObjectUtil.firstNonNull(
                    perfilCadastrante, //perfil para novo processo
                    getPapelPerfil() != null ? getPapelPerfil().getCodigo() : null, //perfil para processo em edição
                    PERFIL_REQUERENTE); //excecao

            this.listProcessosOutorgasPreRequisito = processoOutorgaBO.findProcessosPreRequisitosByTipoProcessoAndUsuarioLogado(model.getTipoProcesso(), security.getLoggedIn(), perfil.equals(PERFIL_REQUERENTE));
            permiteUsuarioAvancarParaEtapaParticipes();
            if (model.getTipoProcesso().getSigla().equals("RENOV")){
                isProcessoRenovacao = true;
            }else{
                isProcessoRenovacao = false;
            }
        } catch (ProcessosDePreRequisitosException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, e.getMessage());
            impedeUsuarioDeAvancarParaEtapaParticipes();
        }
    }


    public void atualizarProcessoOutorgaPreRequisito(SelectEvent event) throws IOException, ParseException {
        Outorga outorgaPreRequisito = (Outorga) event.getObject();

        if (model.getTipoProcesso().getSigla().equals("RENOV")){
            if (validacoesSeForProcessoRenovacao(outorgaPreRequisito)) return;
                model.setProcessoOutorgaRenovacao(outorgaPreRequisito);
        }else{
            model.setProcessoOutorgaPreventiva(outorgaPreRequisito);
        }

        listarDeclaracoesDeUsoProcessosOutorgaPreRequisito(outorgaPreRequisito);

    }

    private boolean validacoesSeForProcessoRenovacao(Outorga outorgaPreRequisito) throws ParseException {
         if (outorgaPreRequisito != null) {
            PortariaOutorga portariaEmitida = portariaOutorgaBO.findLastPortariaByOutorgaAndSituacao(outorgaPreRequisito, SituacaoPortariaOutorga.EMITIDA);
            if (portariaEmitida != null) {
                if (portariaEmitida.getDataValidade().after(new Date())) {
                    if (processoOutorgaBO.calculaDiferencaEntreDatas(portariaEmitida.getDataValidade()) < 120) {
                        facesUtil.addWarningMessage(null, "A renovação da outorga deverá ser solicitada " +
                                "com antecedência mínima de 120 (cento e vinte) dias da data limite " +
                                "de sua vigência. Neste caso, solicite um novo processo de outorga.");
                        return true;
                    }
                }

                List<Outorga> listProcessoOutorga = processoOutorgaBO.findAllProcessoRenovacao(outorgaPreRequisito);
                boolean validaProcessoVinculado = false;
                if(outorgaPreRequisito.getTipoProcesso().
                        getSigla().equals("OP")) {
                    if(!listProcessoOutorga.isEmpty()) {
                        for (Outorga processoOutorgaPreventivaRenovacao : listProcessoOutorga) {
                            if ((EnumSet.of(SituacaoOutorga.DEFERIDO,
                                    SituacaoOutorga.CRIADO,
                                    SituacaoOutorga.EM_RETIFICACAO,
                                    SituacaoOutorga.INCOMPLETO, SituacaoOutorga.PENDENTE).contains(processoOutorgaPreventivaRenovacao.getSituacaoOutorga()))) {
                                validaProcessoVinculado = true;
                                break;
                            }
                        }
                    }
                }else{
                    if(!listProcessoOutorga.isEmpty()){
                        for (Outorga outorga :listProcessoOutorga) {
                            if((EnumSet.of(SituacaoOutorga.CRIADO,
                                    SituacaoOutorga.PENDENTE,
                                    SituacaoOutorga.EM_RETIFICACAO,
                                    SituacaoOutorga.INCOMPLETO).contains(outorga.getSituacaoOutorga()))){
                                validaProcessoVinculado = true;
                                break;
                            }
                        }

                    }
                }

                if(validaProcessoVinculado){
                    facesUtil.addWarningMessage(null,"Este processo já está vinculado a outro processo" +
                            " de Renovação de Outorga, por isso não é possível solicitar uma nova renovação.");
                    return true;
                }
            }
        }
        return false;
    }

    public void listarDeclaracoesDeUsoProcessosOutorgaPreRequisito(Outorga outorgaPreRequisito) {
        if (!model.isPersistent()) {
            setListDeclaracoesEncontradas(processoOutorgaBO.getDeclaracoesUsoByProcessoOutorga(outorgaPreRequisito));
            listProcessoOutorgaDeclaracaoUso = parseListDeclaracaoUsoToProcessoOutorgaDeclaracaoUso(outorgaPreRequisito, getListDeclaracoesEncontradas());
        } else {
            setListDeclaracoesEncontradas(processoOutorgaBO.getDeclaracoesUsoByProcessoOutorga(model));
            listProcessoOutorgaDeclaracaoUso = model.getOutorgaDeclaracoesUso();
        }
    }

    private List<ProcessoOutorgaDeclaracaoUso> parseListDeclaracaoUsoToProcessoOutorgaDeclaracaoUso(Outorga processoOutorga,
                                                                                                    List<DeclaracaoUso> declaracaoUsoList) {
        List<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsoList = new ArrayList<>();

        for (DeclaracaoUso declaracaoUso : declaracaoUsoList) {
            processoOutorgaDeclaracaoUsoList.add(new ProcessoOutorgaDeclaracaoUso(processoOutorga, declaracaoUso));
        }

        return processoOutorgaDeclaracaoUsoList;
    }

    public boolean isExisteProcessoOutorgaPreRequisito() {
        return getListProcessosOutorgasPreRequisito() != null && !getListProcessosOutorgasPreRequisito().isEmpty();
    }

    public boolean isProcessoTransferidoNaoInformado() {
        return null == model.getProcessoOutorgaTransferido();
    }

    public abstract void checkLoadDocumentsOutorgaRequired();

    public void loadDocumentsOutorgaRequired() {
        if (processoOutorgaBO.hasCopyDocumentsRequired(this.model)) {
            try {
                this.listProcessoOutorgaDocumentos = copyUtil.copyDocumentsOutorgaRequired(listProcessoOutorgaDocumentos, this.model);
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
                facesUtil.addErrorMessage(null, "Erro ao buscar o(s) documento(s) do Processo de Outorga Original.");
            }
        }
    }

    public List<ProcessoOutorgaDeclaracaoUso> getListProcessoOutorgaDeclaracaoUsoPreRequisito() {
        if (null == listProcessoOutorgaDeclaracaoUsoPreRequisito || listProcessoOutorgaDeclaracaoUsoPreRequisito.isEmpty()) {
            this.listProcessoOutorgaDeclaracaoUsoPreRequisito = processoOutorgaBO.getProcessoOutorgaDeclaracaoUso(model.getProcessoOutorgaPreventiva());
        }
        return listProcessoOutorgaDeclaracaoUsoPreRequisito;
    }

    public void setListProcessoOutorgaDeclaracaoUsoPreRequisito(List<ProcessoOutorgaDeclaracaoUso> listProcessoOutorgaDeclaracaoUsoPreRequisito) {
        this.listProcessoOutorgaDeclaracaoUsoPreRequisito = listProcessoOutorgaDeclaracaoUsoPreRequisito;
    }

    public boolean getIsOrdered() {
        return isOrdered;
    }

    public void setIsOrdered(boolean isOrdered) {
        this.isOrdered = isOrdered;
    }

    public List<ProcessoAdministrativoDocumento> getDocumentsOutorga() {
        if (listProcessoOutorgaDocumentos != null) {
            List<ProcessoAdministrativoDocumento> documents = processoOutorgaBO.filterDocuments(getListProcessoOutorgaDocumentosComValidacoes(),
                    getIsOrdered(), typeDocumentsOutorgaRequired);
            setIsOrdered(true);
            return documents;
        }
        return new ArrayList<>();
    }

    public boolean tipoProcessoPossuiPreRequisito() {
        if (model.getTipoProcesso() != null) {
            return tipoProcessoOutorgaBO.tipoProcessoPossuiDependencia(model.getTipoProcesso());
        }
        return false;
    }

    public abstract boolean necessitaConfirmacaoParaAvancar();

    private void impedeUsuarioDeAvancarParaEtapaParticipes() {
        setNaoPodeAvancar(true);
    }

    private void permiteUsuarioAvancarParaEtapaParticipes() {
        setNaoPodeAvancar(false);
    }

    public boolean isViewEdit() {
        return isViewEdit;
    }

    public void setViewEdit(boolean viewEdit) {
        isViewEdit = viewEdit;
    }

    public boolean isNaoPodeAvancar() {
        return naoPodeAvancar;
    }

    public void setNaoPodeAvancar(boolean naoPodeAvancar) {
        this.naoPodeAvancar = naoPodeAvancar;
    }

    public boolean isOrdered() {
        return isOrdered;
    }

    public void setOrdered(boolean ordered) {
        this.isOrdered = ordered;
    }

    public boolean renderContemOutorgaPreRequisito() {
        return processoOutorgaBO.contemProcessoOutorgaPreRequisito(model);
    }

    public String getUpdate() {
        return update;
    }

    public void setUpdate(String update) {
        this.update = update;
    }

    public List<Documento> getTypeDocumentsOutorgaRequired() {
        return typeDocumentsOutorgaRequired;
    }

    public void setTypeDocumentsOutorgaRequired(List<Documento> typeDocumentsOutorgaRequired) {
        this.typeDocumentsOutorgaRequired = typeDocumentsOutorgaRequired;
    }

    public String getDefaultPackage() {
        setupDefaultPackage();
        return defaultPackage;
    }

    public void setDefaultPackage(String defaultPackage) {
        this.defaultPackage = defaultPackage;
    }

    public String getDefaultPage() {
        return getDefaultPackage() + "default";
    }

    public Object getBean() {
        String bean = (model == null || model.getProcessoOutorgaTransferido() == null ? "processoOutorgaMB" : "processoTransferenciaOutorgaMB");
        BeanManager bm = null;
        try {
            bm = getBeanManager();
            Bean mb = bm.getBeans(bean).iterator().next();
            CreationalContext ctx = bm.createCreationalContext(mb);
            BaseProcessoOutorgaMB baseMB = (BaseProcessoOutorgaMB) bm.getReference(mb, mb.getBeanClass(), ctx);
            baseMB.setModel(this.model);
            return baseMB;
        } catch (NamingException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Outorga> getTransferenciasOutorga() {
        return transferenciasOutorga;
    }

    public void setTransferenciasOutorga(List<Outorga> transferenciasOutorga) {
        this.transferenciasOutorga = transferenciasOutorga;
    }

    public boolean getPortariaTemPdfAssinado() {
        return portariaTemPdfAssinado;
    }

    public void setPortariaTemPdfAssinado(boolean portariaTemPdfAssinado) {
        this.portariaTemPdfAssinado = portariaTemPdfAssinado;
    }

    public boolean deveImprimirPortariaAssinadaExterna(Outorga outorga){
        return portariaOutorgaBO.temPortariaAssinadaEmitidaPorOutorga(outorga);
    }

    public boolean hasEtapaAtualCAT(Outorga outorga) {
        if (outorga != null && outorga.getTramitacaoAtual() != null &&
                (TipoEtapa.ARQUIVO_DEFERIDO.equals(outorga.getTramitacaoAtual().getEtapa().getTipo())
                        || (TipoEtapa.ARQUIVO_INDEFERIDO.equals(outorga.getTramitacaoAtual().getEtapa().getTipo()))
                        && (SituacaoOutorga.DEFERIDO.equals(outorga.getSituacaoOutorga()))
                        || (SituacaoOutorga.INDEFERIDO.equals(outorga.getSituacaoOutorga())))) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isProcessoRenovacao() {
        return isProcessoRenovacao;
    }

    public void setProcessoRenovacao(boolean processoRenovacao) {
        isProcessoRenovacao = processoRenovacao;
    }

    protected void removeDocumentsRequiredNotAddPreventiva(List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorgaRequired,
                                                         List<PontoFinalidadeDocumento> documentosTipoFinalidadeUsoRequired,
                                                         List<OutorgaPontoDocumento> documentosTipoPontoInterferenciaRequired) {
        List<Documento> documentosPreventivaList = geraListaDocumentosPreventiva(model.getProcessoOutorgaPreventiva().
                getProcessoAdministrativoDocumentos());
        findAndRemoveDocumentRequiredNotAdd(documentosTipoProcessoOutorgaRequired, documentosPreventivaList);
        findAndRemoveDocumentRequiredNotAdd(documentosTipoFinalidadeUsoRequired, documentosPreventivaList);
        findAndRemoveDocumentRequiredNotAdd(documentosTipoPontoInterferenciaRequired, documentosPreventivaList);
    }

    private void findAndRemoveDocumentRequiredNotAdd(List<? extends OutorgaDocumento> documentosOutorgaRequired,
                                                     List<Documento> documentosPreventivaList) {
        List<OutorgaDocumento> documentosQueSeraoRemovidos = new ArrayList<>();
        for (OutorgaDocumento documentoRequiredPreventiva: documentosOutorgaRequired) {
            //remove os documentos obrigatorios da preventiva que na epoca nao eram obrigatorios e por esse motivo nao foram anexados
            if(!documentosPreventivaList.contains(documentoRequiredPreventiva.getDocumento())) {
                documentosQueSeraoRemovidos.add(documentoRequiredPreventiva);
            }
        }
        documentosOutorgaRequired.removeAll(documentosQueSeraoRemovidos);
    }

    public List<HistoricoBlockchain> getListHistoricoBlockchainAnaliseTecnicaOutorga() {
        return listHistoricoBlockchainAnaliseTecnicaOutorga;
    }

    public void setListHistoricoBlockchainAnaliseTecnicaOutorga(List<HistoricoBlockchain> listHistoricoBlockchainAnaliseTecnicaOutorga) {
        this.listHistoricoBlockchainAnaliseTecnicaOutorga = listHistoricoBlockchainAnaliseTecnicaOutorga;
    }

    public List<HistoricoBlockchain> getListHistoricoBlockchainProcessoOutorga() {
        return listHistoricoBlockchainProcessoOutorga;
    }

    public void setListHistoricoBlockchainProcessoOutorga(List<HistoricoBlockchain> listHistoricoBlockchainProcessoOutorga) {
        this.listHistoricoBlockchainProcessoOutorga = listHistoricoBlockchainProcessoOutorga;
    }

    public List<HistoricoBlockchain> getListHistoricoBlockchainProcessoOutorgaDocumento() {
        return listHistoricoBlockchainProcessoOutorgaDocumento;
    }

    public void setListHistoricoBlockchainProcessoOutorgaDocumento(List<HistoricoBlockchain> listHistoricoBlockchainProcessoOutorgaDocumento) {
        this.listHistoricoBlockchainProcessoOutorgaDocumento = listHistoricoBlockchainProcessoOutorgaDocumento;
    }

    public String getUrlBlockchainQRCode() {
        return urlBlockchainQRCode;
    }

    public void setUrlBlockchainQRCode(String urlBlockchainQRCode) {
        this.urlBlockchainQRCode = urlBlockchainQRCode;
    }
}
