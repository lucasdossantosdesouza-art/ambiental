package br.gov.ms.imasul.siriema.mb;

import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.Consumer.ConsumerAmbientalMapa;
import br.gov.ms.imasul.siriema.Consumer.ConsumerInterseccaoMataAtlantica;
import br.gov.ms.imasul.siriema.Consumer.ConsumerSicar;
import br.gov.ms.imasul.siriema.Consumer.ConsumerTransparencia;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.bo.rule.TransacaoMovimentacaoCompensacaoBO;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.MicroServiceSicarClient;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchainCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.exception.*;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.schedule.CARSchedule;
import br.gov.ms.imasul.siriema.util.*;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.imasul.siriema.wrapper.CompensacaoTCRAEWrapper;
import br.gov.ms.imasul.siriema.wrapper.TransferenciaTCRAEWrapper;
import br.gov.ms.imasul.siriema.wrapper.ValidacaoCompensacao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.PrimefacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import br.gov.ms.sgi.crud.view.util.UploadUtil;
import com.lowagie.text.pdf.codec.Base64;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.javers.common.collections.Lists;
import org.javers.common.collections.Sets;
import org.primefaces.context.PrimeFacesContext;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.SortOrder;
import org.primefaces.model.StreamedContent;
import org.primefaces.model.UploadedFile;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.faces.application.FacesMessage;
import javax.faces.application.ViewExpiredException;
import javax.faces.bean.RequestScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.faces.event.PhaseId;
import javax.faces.event.ValueChangeEvent;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import javax.transaction.RollbackException;
import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Map.Entry;

/**
 * @author Rayner Correa
 * @version 1.0.1
 * @since 15/10/2013
 */
@Named
@ConversationScoped
//@RequestScoped
public class ImovelCarMB extends BaseMB<CAR> {

    private static final long serialVersionUID = 1L;

    private static final Path FS_BASE_DIR = Paths.get(
            System.getProperty("siriema.data.dir", "/usr/local/www/data")
    );

    private static final String URL_BASE_PREFIX = "/uploads";
    private static final String REL_DIR = "uploads/tmp";
    private static final String DATA_PREFIX = "/data/";

    private static final int TAB_DADOSGERAIS = 0;
    private static final int TAB_DOCUMENTACAO = 1;
    private static final int TAB_AREASDOIMOVEL = 2;
    private static final int TAB_GEORREFERENCIAMENTO = 3;
    private static final int TAB_REGULARIZACAOPASSIVO = 4;
    private static final int TAB_RESUMO = 5;

    private static final String PAGE_DADOSGERAIS = "dadosgerais.xhtml";
    private static final String PAGE_DOCUMENTACAO = "documentacao.xhtml";
    private static final String PAGE_GEORREFERENCIAMENTO = "georreferenciamento.xhtml";
    private static final String PAGE_REGULARIZACAOPASSIVO = "regularizacaopassivo.xhtml";
    private static final String PAGE_RESUMO = "resumo.xhtml";
    private static final String PAGE_AREASDOIMOVEL = "areasdoimovel.xhtml";

    private static final String REGRA_INSERT = "INSERT";
    private static final String REGRA_UPDATE = "UPDATE";

    private static final String PANTANAL_CERRADO = "Pantanal/Cerrado";
    private static final String BIOMA_CERRADO = "BIOMA CERRADO";
    private static final String BIOMA_PANTANAL = "BIOMA PANTANAL";

    private boolean isNew;

    private String idsEmpreendimentos;

    private static final Logger logger = Logger.getLogger(ImovelCarMB.class);

    private ClasseAreaImovel classeSelecionada;
    private String sistemaReferencia;
    private List<ArquivoShapeCar> listaShapesAreaImovel = new ArrayList<ArquivoShapeCar>();
    private Map<String, BigDecimal> larguraPorSecao = new HashMap<>();


    @Inject
    private ConsumerAmbientalMapa consumerAmbientalMapa;

    @EJB
    ICarBO carBO;

    @EJB
    IRetificacaoCARBO retificacaoCARBO;

    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;

    @EJB
    IEmpreendimentoBO empreendimentoBO;

    @EJB
    CARSchedule carSchedule;

    @Inject
    PapelBO papelBO;

    @EJB
    IImovelBO imovelBO;

    @Inject
    ProcessoBO processoBO;

    @EJB
    ITcraeCarBO tcraeCarBO;
    @EJB
    IDownloadTcraeCar iDownloadTcraeCar;

    @EJB
    private GeradorCobrancaTcraeCarBO geradorCobrancaTcraeCarBO;

    @EJB
    IDocumentoReservaLegalAprovadaBO documentoReservaLegalAprovadaBO;

    @EJB
    IDocumentoPropriedadeImovelBO documentoPropriedadeImovelBO;

    @EJB
    IProcessoAdministrativoParticipeBO processoAdministrativoParticipeBO;

    @EJB
    IBaseBO<DocumentoComprobatorioCar> documentoComprobatorioCarBO;

    @EJB
    IBaseBO<AlternativaCompensacaoCar> alternativaCompensacaoCarBO;

    @EJB
    IBaseBO<PassivoInfracaoCar> passivoInfracaoCarBO;

    @EJB
    IBaseBO<PradeCar> pradeCarBO;

    @EJB
    IAreaImovelBO areaImovelBO;

    @EJB
    IBaseBO<TermoAjusteConduta> termoAjusteCondutaBO;

    @EJB
    IBaseBO<Pessoa> pessoaBaseBO;

    @EJB
    IPessoaFisicaBO pessoaFisicaBO;

    @EJB
    IBaseBO<ProcessoReservaLegalAndamentoCAR> processoReservaLegalAprovadaBO;

    @EJB
    IPessoaDocumentoBO pessoaDocumentoBO;

    @EJB
    IDocumentoBO documentoBO;

    @EJB
    IPessoaJuridicaBO pessoaJuridicaBO;

    @EJB
    IDispensaDocumentoBO dispensaDocumentoBO;

    @EJB
    ISecretariaBO secretariaBO;

    @EJB
    ISequenciaBO sequenciaBO;

    @EJB
    IBaseBO<ParecerProcessoAdministrativo> parecerProcessoAdministrativoBO;
    @EJB
    IProcessoAdministrativoDocumentoBO processoAdministrativoDocumentoBO;

    @EJB
    ILicencaBO licencaBO;

    @EJB
    MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;

    @EJB
    ITransferenciaCotasBO transferenciaCotasBO;

    @EJB
    IDownloadCertificadoCar downloadCertificadoCar;

    @Inject
    SecurityMB security;

    @Inject
    ImovelMB imovelMB;

    @Inject
    SearchPessoaMB searchPessoaMB;

    @Inject
    UploadUtil uploadUtil;

    @Inject
    UploadMB uploadMB;

    @Inject
    TipoImovelMB tipoImovelMB;

    @Inject
    FacesUtil facesUtil;

    @EJB
    IPessoaBO pessoaBO;

    @EJB
    IOficioPendenciaBO oficioPendenciaBO;

    @Inject
    ProjecaoBO projecaoBO;

    @Inject
    BiomaBO biomaBO;

    @Inject
    ConsumerSicar consumerSicar;

    @Inject
    ConsumerInterseccaoMataAtlantica consumerInterseccaoMataAtlantica;

    @Inject
    SaldoCompensacaoCarBO saldoCompensacaoCarBO;

    @Inject
    ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

    @EJB
    SolicitacaoCancelamentoTcraeBO solicitacaoCancelamentoTcraeBO;

    @EJB
    IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

    @EJB
    IDownloadTermoDeCompensacaoDeReservaLegal downloadTermoDeCompensacaoDeReservaLegal;

    @EJB
    IDownloadTermoDeSolicitacaoCompensacaoDeReservaLegal downloadTermoDeSolicitacaoCompensacaoDeReservaLegal;

    @EJB
    TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;

    @Inject
    ConsumerTransparencia consumerTransparencia;

    @EJB
    private IArquivoShapeCarBO arquivoShapeCarBO;


    private boolean temSolicitacaoServicoCARComSituacoesProcessoValidas;

    private List<HistoricoBlockchainCar> listHistoricoBlockchainCarAnaliseTecnica;
    private List<HistoricoBlockchainCar> listHistoricoBlockchainCarInscricao;
    private String urlBlockchainQRCode;

    private List<ProcessoAdministrativoParticipe> listParticipantes = new ArrayList<ProcessoAdministrativoParticipe>();
    private ProcessoAdministrativoParticipe responsavelTecnico = new ProcessoAdministrativoParticipe();
    private String caminhoArquivoVisualizador;

    private static final long CONVERSATION_TIMEOUT = 1800000;


    private static final String PERFIL_REQUERENTE = "requerente";
    private static final String PERFIL_PROCURADOR = "procurador";
    private static final String ORGAO_IMASUL = "IMASUL";
    private static final String ORGAO_OUTRO = "OUTRO";

    private String posse = PERFIL_REQUERENTE;
    private String nomePessoa = null;
    private String numeroDocumentoPessoa = null;
    private String urlReciboCar = null;
    private PessoaFisica pessoaFisicaCadastro = new PessoaFisica();
    private String motivoRecusaTransacaoTCRAE;

    private DocumentoPropriedadePessoa documentoPropriedadePessoa = new DocumentoPropriedadePessoa();
    private List<DocumentoPropriedadePessoa> listDocumentoPropriedadePessoa = new ArrayList<DocumentoPropriedadePessoa>();
    private List<ProcessoAdministrativoParticipe> listProcuradoresImovel = new ArrayList<ProcessoAdministrativoParticipe>();
    private String orgaoExpeditor;
    private DocumentoReservaLegalAprovada documentoReservaLegalAprovada = new DocumentoReservaLegalAprovada();
    private List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovada = new ArrayList<DocumentoReservaLegalAprovada>();
    private Boolean processaDocumentoReservalegal = false;
    private Boolean isTituloDeCotas = true;

    private UploadedFile arquivoGeorreferenciamento;

    private DocumentoPropriedadeImovel documentoPropriedadeImovel = new DocumentoPropriedadeImovel();
    private List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel = new ArrayList<DocumentoPropriedadeImovel>();
    private List<DocumentoPropriedadePessoa> documentoPropriedadePessoas = new ArrayList<DocumentoPropriedadePessoa>();

    private DocumentoPropriedadeImovel selectedDocumentoPropriedadeImovel = new DocumentoPropriedadeImovel();

    private DocumentoComprobatorioCar documentoComprobatorioCar = new DocumentoComprobatorioCar();
    private List<DocumentoComprobatorioCar> listDocumentoComprobatorioCar = new ArrayList<DocumentoComprobatorioCar>();

    private String tabSelecionada = "";

    private TipoRelacaoPosse tipoRelacaoPosse = TipoRelacaoPosse.PROPRIEDADE;

    private Estado cartorioEstado;

    private Pessoa pessoa;

    private Boolean isNaturezaJuridicaPublico;

    private TituloCotaReservaLegal tituloCotaReservaLegal = new TituloCotaReservaLegal();

    private AlternativaCompensacaoCar alternativaCompensacaoCar = new AlternativaCompensacaoCar();
    private List<AlternativaCompensacaoCar> alternativasCompensacaoCar = new ArrayList<AlternativaCompensacaoCar>();
    private String numeroCar;
    private String numeroTermoTransferenciaOuTituloCotas;

    private String numeroCarBeneficiado;
    private Bioma biomaCarBeneficiado;
    private Double areaTCRAEBeneficiado;

    //Temporariedade do titulo do CAR
    private TipoTemporariedadeTCRAE temporariedadeCRAECAR;

    private TipoTemporariedadeTCRAE temporariedadeCarBeneficiadoTCRAE;
    private TipoTemporariedadeTCRAE temporariedadeCarBeneficiadoTCRAEEscolhaCAR;

    private Integer duracaoTemporariedadeCarBeneficiadoTCRAE;

    private TipoTemporariedadeTCRAE temporariedadeCarCompesadoTCRAE;
    private Integer duracaoTemporariedadeCarCompensadoTCRAE;

    private CAR carDestinoTCRAE;

    private Double areaTCRLCBeneficiado;

    private List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE = new ArrayList<MovimentacaoCompensacao>();

    private List<MovimentacaoCompensacao> movimentacoesDoacaoTCRLC = new ArrayList<MovimentacaoCompensacao>();

    private PassivoInfracaoCar passivoInfracaoCar = new PassivoInfracaoCar();
    private List<PassivoInfracaoCar> listPassivoInfracaoCar = new ArrayList<PassivoInfracaoCar>();

    private PradeCar pradeCar = new PradeCar();
    private List<PradeCar> listPradeCar = new ArrayList<PradeCar>();

    private Map<ClasseAreaImovel, Double> areasImovel = new HashMap<ClasseAreaImovel, Double>();
    private TermoAjusteConduta termoAjusteConduta = new TermoAjusteConduta();

    private TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar;

    private RegularizacaoPassivoApp regularizacaoPassivoApp = new RegularizacaoPassivoApp();
    private RegularizacaoPassivoRL regularizacaoPassivoRL = new RegularizacaoPassivoRL();

    private String cpfTecnico = new String();

    private ProcessoReservaLegalAndamentoCAR processoReservaLegalAndamento = new ProcessoReservaLegalAndamentoCAR();
    private List<ProcessoReservaLegalAndamentoCAR> listProcessoReservaLegalAndamento = new ArrayList<ProcessoReservaLegalAndamentoCAR>();

    private List<PessoaDocumento> listDocumentosPessoais = new ArrayList<PessoaDocumento>();
    private Boolean atualizandoDocumentosPessoais = false;
    private Boolean documentacaoParticipesPendente = false;

    private TipoImovel validaTipoImovel;

    private ProcessoAdministrativoParticipe participeBoleto;

    private List<ParecerProcessoAdministrativo> listPareceres = new ArrayList<ParecerProcessoAdministrativo>();

    private String arquivoParecer;

    @Resource(lookup = "java:app/data/temp")
    private String pathTemp = null;

    private boolean validarShapeFile;
    private boolean tornarPublicoTituloDeCotas = false;

    private List<ProcessoAdministrativoPendencia> notificacoesPendencia = new ArrayList<ProcessoAdministrativoPendencia>();

    private List<ProcessoAdministrativoPendencia> notificacoesPendenciaResolvidas = new ArrayList<ProcessoAdministrativoPendencia>();

    private ProcessoAdministrativoPendencia pendenciaSelected = new ProcessoAdministrativoPendencia();

    private ProcessoAdministrativoPendencia pendenciaResolvidasSelected = new ProcessoAdministrativoPendencia();

    private int i;

    private List<OficioPendencia> listOficioPendencia = new ArrayList<>();

    private List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumentos = new ArrayList<ProcessoAdministrativoDocumento>();

    private List<ProcessoAdministrativoDocumento> listProcessoAdministrativoAnaliseTecnica = new ArrayList<ProcessoAdministrativoDocumento>();

    private ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento();

    private Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapParticipesDocumento
            = new HashMap<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>>();

    private List<ComprovanteDispensaDocumento> listComprovanteDispensaDocumentos = new ArrayList<ComprovanteDispensaDocumento>();

    private DispensaDocumento dispensaDocumento = new DispensaDocumento();

    private boolean existeDocumentacaoPendenteParticipe;

    private List<CAR> carsRetificados = new ArrayList<CAR>();

    private Integer idDetail;

    private RetornoSicar retornoSicar = new RetornoSicar();

    private List<DocumentoTecnicoCar> listDocumentoTecnicoCars = new ArrayList<DocumentoTecnicoCar>();

    private Pessoa procuradorParaRemover;

    private Boolean visualizarFerramentaDesenho;

    private MovimentacaoCompensacao movimentacaoCompensacaoTcrae;

    private Boolean contemBiomaPantanalRenderer;

    private Bioma biomaSelecionado;

    private Bioma biomaTCRAE;

    private List<Bioma> biomasTCRAE;

    private Bioma biomaPantanal;

    private TcraeCar tcraeCar = new TcraeCar();

    private TcraeCar tcraeCarCompensacao;

    private List<TcraeCar> listTcraeCar;

    private Boolean possuiTransacaoMovimentacaoCompensacaoAguardandoDocumentacao;

    private Boolean possuiTransacaoMovimentacaoCompensacaoAceita;

    private Boolean possuiPendenciaAbertaTransacaoMovimentacaoCompensacao;

    private TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao;

    private SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE;

    private boolean possuiSolicitacaoCancelamentoTcraeAguardandoDocumentacao;

    private String motivoRecusaTCRAEEtapaAnalise;

    private Integer mostraAnexoSimpleDetail;

    private Processo processoselect = new Processo();

    private TransferenciaCotasTCRAE transferenciaCotasTCRAE = new TransferenciaCotasTCRAE();

    private AnaliseAutomaticaCAR analiseAutomaticaCAR;

    private Calendar dataUltimaVerificacaoConflito = null;

    private String dataUltimaVerificacaoConflitoFMT;

    private Pessoa requerentePrincipalTransacaoMovimentacao;

    private Integer id;

    private String secaoCorrente;

    private Map<String, ClasseAreaImovel> classeSelecionadaPorSecao = new HashMap<>();

//	private Map<String, UIComponent> tabelaPorSecao = new HashMap<>();

    public TransferenciaCotasTCRAE getTransferenciaCotasTCRAE() {
        return transferenciaCotasTCRAE;
    }

    public void setTransferenciaCotasTCRAE(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        this.transferenciaCotasTCRAE = transferenciaCotasTCRAE;
    }

    public SolicitacaoCancelamentoTCRAE getSolicitacaoCancelamentoTCRAE() {
        return solicitacaoCancelamentoTCRAE;
    }

    public void setSolicitacaoCancelamentoTCRAE(SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE) {
        this.solicitacaoCancelamentoTCRAE = solicitacaoCancelamentoTCRAE;
    }

    public TransacaoMovimentacaoCompensacao getTransacaoMovimentacaoCompensacao() {
        return transacaoMovimentacaoCompensacao;
    }

    public void setTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        this.transacaoMovimentacaoCompensacao = transacaoMovimentacaoCompensacao;
    }

    public List<DocumentoPropriedadeImovel> getDocumentoPropriedadeImovelCompensacoesList() {
        return documentoPropriedadeImovelCompensacoesList;
    }

    public void setDocumentoPropriedadeImovelCompensacoesList(List<DocumentoPropriedadeImovel> documentoPropriedadeImovelCompensacoesList) {
        this.documentoPropriedadeImovelCompensacoesList = documentoPropriedadeImovelCompensacoesList;
    }

    private List<DocumentoPropriedadeImovel> documentoPropriedadeImovelCompensacoesList = new ArrayList<>();

    public TcraeCar getTcraeCarCompensacao() {
        return tcraeCarCompensacao;
    }

    public void setTcraeCarCompensacao(TcraeCar tcraeCarCompensacao) {
        this.tcraeCarCompensacao = tcraeCarCompensacao;
    }

    public List<TcraeCar> getListTcraeCar() {
        return listTcraeCar;
    }

    public void setListTcraeCar(List<TcraeCar> listTcraeCar) {
        this.listTcraeCar = listTcraeCar;
    }

    public TcraeCar getTcraeCar() {
        return tcraeCar;
    }

    public void setTcraeCar(TcraeCar tcraeCar) {
        this.tcraeCar = tcraeCar;
    }

    public Calendar getDataUltimaVerificacaoConflito() {
        return dataUltimaVerificacaoConflito;
    }

    public void setDataUltimaVerificacaoConflito(Calendar dataUltimaVerificacaoConflito) {
        this.dataUltimaVerificacaoConflito = dataUltimaVerificacaoConflito;
    }

    public String getDataUltimaVerificacaoConflitoFMT() {
        if (getDataUltimaVerificacaoConflito() != null) {
            return DateUtil.format(getDataUltimaVerificacaoConflito().getTime(), DateUtil.DEFAULT_DATETIME_FORMAT);
        }
        return null;
    }

    public void setDataUltimaVerificacaoConflitoFMT(String dataUltimaVerificacaoConflitoFMT) {
        this.dataUltimaVerificacaoConflitoFMT = dataUltimaVerificacaoConflitoFMT;
    }

    public AnaliseAutomaticaCAR getAnaliseAutomaticaCAR() {
        return analiseAutomaticaCAR;
    }

    public void setAnaliseAutomaticaCAR(AnaliseAutomaticaCAR analiseAutomaticaCAR) {
        this.analiseAutomaticaCAR = analiseAutomaticaCAR;
    }


    private MovimentacaoCompensacao movimentacaoCompensacao;

    private List<MovimentacaoCompensacao> listMovimentacoesTCRAEDoBeneficiario;

    @Resource(lookup = "java:app/data/root")
    private String dataDir = null;

    private Licenca licencaDetail;

    private List<Processo> processosViewDetail;

    public List<Processo> getProcessosViewDetail() {
        return processosViewDetail;
    }

    public void setProcessosViewDetail(List<Processo> processosViewDetail) {
        this.processosViewDetail = processosViewDetail;
    }

    public Processo getProcessoselect() {
        return processoselect;
    }

    public void setProcessoselect(Processo processoselect) {
        this.processoselect = processoselect;
    }

    public Licenca getLicencaDetail() {
        return licencaDetail;
    }

    public void setLicencaDetail(Licenca licencaDetail) {
        this.licencaDetail = licencaDetail;
    }


    public int getI() {
        return i;
    }

    public void setI(int i) {
        this.i = i;
    }

    public Boolean getDocumentacaoParticipesPendente() {
        return documentacaoParticipesPendente;
    }

    public void setDocumentacaoParticipesPendente(
            Boolean documentacaoParticipesPendente) {
        this.documentacaoParticipesPendente = documentacaoParticipesPendente;
    }

    public Boolean getAtualizandoDocumentosPessoais() {
        return atualizandoDocumentosPessoais;
    }

    public void setAtualizandoDocumentosPessoais(
            Boolean atualizandoDocumentosPessoais) {
        this.atualizandoDocumentosPessoais = atualizandoDocumentosPessoais;
    }

    public List<PessoaDocumento> getListDocumentosPessoais() {
        return listDocumentosPessoais;
    }

    public void setListDocumentosPessoais(
            List<PessoaDocumento> listDocumentosPessoais) {
        this.listDocumentosPessoais = listDocumentosPessoais;
    }

    private Boleto boleto = new Boleto();

    private String codigoSeguranca;

    private List<ProcessoAdministrativoBoleto> boletosEmitidos;
    private List<ProcessoAdministrativoBoleto> boletotosTcrae;

    private ContaCorrenteCompensacao contaCorrenteToRemoveMovimentacoesPendente = new ContaCorrenteCompensacao();

    public List<ProcessoReservaLegalAndamentoCAR> getListProcessoReservaLegalAndamento() {
        return listProcessoReservaLegalAndamento;
    }

    public void setListProcessoReservaLegalAndamento(List<ProcessoReservaLegalAndamentoCAR> listProcessoReservaLegalAndamento) {
        this.listProcessoReservaLegalAndamento = listProcessoReservaLegalAndamento;
    }

    public ProcessoReservaLegalAndamentoCAR getProcessoReservaLegalAndamento() {
        return processoReservaLegalAndamento;
    }

    public void setProcessoReservaLegalAndamento(ProcessoReservaLegalAndamentoCAR processoReservaLegalAndamento) {
        this.processoReservaLegalAndamento = processoReservaLegalAndamento;
    }

    public PessoaFisica getPessoaFisicaCadastro() {
        return pessoaFisicaCadastro;
    }

    public void setPessoaFisicaCadastro(PessoaFisica pessoaFisicaCadastro) {
        this.pessoaFisicaCadastro = pessoaFisicaCadastro;
    }

    public String getNumeroDocumentoPessoa() {
        return numeroDocumentoPessoa;
    }

    public void setNumeroDocumentoPessoa(String numeroDocumentoPessoa) {
        this.numeroDocumentoPessoa = numeroDocumentoPessoa;
    }

    public boolean isTornarPublicoTituloDeCotas() {
        return tornarPublicoTituloDeCotas;
    }

    public void setTornarPublicoTituloDeCotas(boolean tornarPublicoTituloDeCotas) {
        this.tornarPublicoTituloDeCotas = tornarPublicoTituloDeCotas;
    }

    public String getNomePessoa() {
        if (documentoPropriedadePessoa.getPessoa() != null) {
            if (documentoPropriedadePessoa.getPessoa() instanceof PessoaFisica) {
                this.nomePessoa = ((PessoaFisica) documentoPropriedadePessoa.getPessoa()).getNomeCompleto();
            }
        }
        return this.nomePessoa;
    }

    public void setNomePessoa(String nomePessoa) {
        this.nomePessoa = nomePessoa;
    }

    public String getTabSelecionada() {
        return tabSelecionada;
    }

    public void setTabSelecionada(String tabSelecionada) {
        this.tabSelecionada = tabSelecionada;
    }

    public String getUrlReciboCar() {
        return urlReciboCar;
    }

    public List<ProcessoAdministrativoParticipe> getListProcuradoresImovel() {
        return listProcuradoresImovel;
    }

    public void setListProcuradoresImovel(List<ProcessoAdministrativoParticipe> listProcuradoresImovel) {
        this.listProcuradoresImovel = listProcuradoresImovel;
    }

    public Pessoa getRequerentePrincipalTransacaoMovimentacao() {
        return requerentePrincipalTransacaoMovimentacao;
    }

    public void setRequerentePrincipalTransacaoMovimentacao(Pessoa requerentePrincipalTransacaoMovimentacao) {
        this.requerentePrincipalTransacaoMovimentacao = requerentePrincipalTransacaoMovimentacao;
    }

    public ImovelCarMB() {
        atualizaDataUltimaVerificacaoConflitoPerimetro();
    }

    @Override
    public String viewNew() {
        if (posse == null) {
            setPerfil();
        }
        setIsNew(true);
        this.pessoa = security.getLoggedIn();

        String perfil = (String) FacesUtil.getFlash().get("PERFIL");

        if (perfil != null && perfil.equals(PERFIL_PROCURADOR)) {
            this.setIsNaturezaJuridicaPublico(carBO.ehProcuradorDeEmpresaDireitoPublico(this.pessoa));
        } else
            setIsNaturezaJuridicaPublico(false);

        this.nomePessoa = null;
        return viewNew(new Imovel());
    }

    private void permitirVisualizarFerramentaDeDesenho() {
        if (model != null && model.getPessoaCadastrante() != null) {
            this.setVisualizarFerramentaDesenho(carBO.ehProcuradorDeEmpresaDireitoPublico(this.model.getPessoaCadastrante()));
        }
    }


    public String viewNew(Imovel imovel) {
        try {
            if (imovel.isPersistent()) {
                Imovel imovelClone = (Imovel) BeanUtils.cloneBean(imovel);
                PropertyUtils.setProperty(imovelClone, "id", null);
                PropertyUtils.setProperty(imovelClone, "antecessor", imovel);
                setupNewModel(imovelClone);
            } else {
                setupNewModel(imovel);
            }
            beginConversation(CONVERSATION_TIMEOUT);
            this.orgaoExpeditor = ORGAO_IMASUL;

            permitirVisualizarFerramentaDeDesenho();

            return toPassoAtual();
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public String viewEdit() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        }

        if (SituacaoCar.CANCELADO.equals(model.getSituacaoCar())) {
            this.facesUtil.addWarningMessage(null, "Não é possível alterar CAR CANCELADO.");
            return null;
        }

        if (SituacaoCar.EM_RETIFICACAO.equals(model.getSituacaoCar()) || model.isEmRetificacao()) {
            facesUtil.addWarningMessage(null, "Para editar um processo com a situação EM RETIFICAÇÃO clique no botão RETIFICAR.");
            return null;
        }

        if (SituacaoCar.IRREGULAR.equals(model.getSituacaoCar())) {
            facesUtil.addWarningMessage(null, "Para editar um processo com a situação IRREGULAR clique no botão RETIFICAR.");
            return null;
        }


        if (SituacaoCar.SUSPENSO.equals(model.getSituacaoCar())) {
            facesUtil.addWarningMessage(null, "Não é possivel realizar esta operação enquanto o CAR estiver na situação SUSPENSO para reativar o CAR, solicite a Reativação em Imprimir > " +
                    "Boleto de Reativação.");
            return null;
        }

        if (model.getBloqueadoEdicao()) {
            facesUtil.addWarningMessage(null,
                    "Não é possível editar o CAR temporariamente devido ao vínculo dele com um processo de licenciamento ambiental em análise técnica. Em casos de dúvidas, entre em contato com a Gerência de Recursos Florestais do órgão Ambiental.");
            return null;
        }

        setIsNew(false);

        if (model.getSituacaoProcesso() != null
                && !model.getSituacaoProcesso().equals(SituacaoProcesso.PRE_PROCESSO)) {
            facesUtil.addWarningMessage(null, "Este processo já foi formalizado e só poderá ser modificado através de sua retificação.");
            return null;
        } else if (model.getSituacaoCar() != null
                && model.getSituacaoCar().equals(SituacaoCar.INSCRITO)) {
            model.setPassoAtual(TAB_DADOSGERAIS);
            model.setAceitoTermoAdesaoPRA(false);
        }

        if (getPapelPerfil() != null) {
            if (PERFIL_PROCURADOR.equals(getPapelPerfil().getCodigo())) {
                this.setIsNaturezaJuridicaPublico(carBO.ehProcuradorDeEmpresaDireitoPublico(security.getLoggedIn()));
            } else
                setIsNaturezaJuridicaPublico(false);
        }

        alterarLimiteDeAdesaoPRA();

        carregaMovimentacoes();

        setupModel();

        permitirVisualizarFerramentaDeDesenho();

        beginConversation(CONVERSATION_TIMEOUT);
        return toPassoAtual();
    }

    private void setupNewModel(Imovel imovel) {
        model = getModelInstance();
        model.setImovel(imovel);
        model.setPessoaCadastrante(security.getLoggedIn());
        model.setSituacaoCar(SituacaoCar.INCOMPLETO);
        model.setDataCriacao(new Date());
        imovel.setAreaTotal(0.0);
        imovel.setPossuiCAR(true);
        addParticipeCadastrante();
        if (posse.equals(PERFIL_PROCURADOR)) {
            addParticipesImovel(imovel);
        }
        model.setPassoAtual(TAB_DADOSGERAIS);
    }

    private void addParticipesImovel(Imovel imovel) {
        Papel papel = papelBO.getRequerente();
        List<Pessoa> proprietarios = imovelBO.getPessoas(imovel);
        for (Pessoa proprietario : proprietarios) {
            ProcessoAdministrativoParticipe participe = new ProcessoAdministrativoParticipe(model, proprietario, papel);
            addParticipe(participe);
        }

    }

    private void setupModel() {
        try {
            viewParticipesDetail();

            listDocumentoPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis(this.model);

            listDocumentoComprobatorioCar = carBO.getDocumentosComprobatoriosCar(this.model);

            listPassivoInfracaoCar = carBO.getPassivoInfracoesCar(this.model);

            listPradeCar = carBO.getPradesCar(this.model);

            alternativasCompensacaoCar = carBO.getAlternativasCompensacaoCarComTransacao(this.model);

            this.regularizacaoPassivoRL = this.model.getRegularizacaoPassivoRL() == null ? new RegularizacaoPassivoRL() : this.model.getRegularizacaoPassivoRL();
            this.regularizacaoPassivoApp = this.model.getRegularizacaoPassivoApp() == null ? new RegularizacaoPassivoApp() : this.model.getRegularizacaoPassivoApp();

            setupTermoAjusteConduta();

            documentosReservaLegalAprovada = carBO.getDocumentoReservaLegalAprovadas(this.model);
            processaDocumentoReservalegal = !documentosReservaLegalAprovada.isEmpty();

            orgaoExpeditor = ORGAO_IMASUL;
            for (DocumentoReservaLegalAprovada obj : documentosReservaLegalAprovada) {
                if (obj.getOrgao() != null) {
                    orgaoExpeditor = ORGAO_OUTRO;
                    break;
                }
            }

            if (model.getPossuiTituloCotaReservaLegal() != null && model.getPossuiTituloCotaReservaLegal()) {
                tituloCotaReservaLegal = carBO.getTituloCotaReservaLegal(this.model);

                if (tituloCotaReservaLegal == null)

                    tituloCotaReservaLegal = new TituloCotaReservaLegal();

                if (tituloCotaReservaLegal == null)
                    tituloCotaReservaLegal = new TituloCotaReservaLegal();
            }

            if (model.getTermoAjusteConduta() != null) {
                termoAjusteConduta = model.getTermoAjusteConduta();
            }

            listProcessoReservaLegalAndamento = carBO.getProcessosReservaLegalAndamentoCAR(this.model);

            dispensaDocumento = carBO.getDispensaDocumentos(model);
            if (dispensaDocumento != null) {
                listComprovanteDispensaDocumentos = dispensaDocumentoBO.getComprovanteDispensaDocumentos(dispensaDocumento);
            } else {
                setDispensaDocumento(new DispensaDocumento());
            }

            setTemporariedadeCRAECAR(model.getTemporariedadeTCRAE());

            setupPerfil();
            setupResponsavelTecnico();
        } catch (SGIException e) {
            e.printStackTrace();
        }
    }

    private void setupTermoAjusteConduta() {
        this.termoAjusteConduta = model.getTermoAjusteConduta() != null ? model.getTermoAjusteConduta() : new TermoAjusteConduta();
    }

    private void setupPerfil() throws SGIException {
        Papel perfil = getPapelPerfil();
        if (perfil != null) {
            if (perfil.getCodigo().equals(PERFIL_REQUERENTE)) {
                posse = PERFIL_REQUERENTE;
                return;
            }
            if (perfil.getCodigo().equals(PERFIL_PROCURADOR)) {
                posse = PERFIL_PROCURADOR;
                return;
            }
        }
    }

    public Papel getPapelPerfil() {
        List<Papel> papeis = processoAdministrativoBO.getPapelByPessoa(model, security.getLoggedIn());
        for (Papel papel : papeis) {
            if (papel.getCodigo().equals(PERFIL_REQUERENTE) || (papel.getCodigo().equals(PERFIL_PROCURADOR))) {
                return papel;
            }
        }
        return null;
    }

    private void setupResponsavelTecnico() {
        responsavelTecnico = new ProcessoAdministrativoParticipe();
        for (ProcessoAdministrativoParticipe pap : listParticipantes) {
            if (pap.isResponsavelTecnico())
                responsavelTecnico = pap;
        }
    }

    public String viewHome() {
        endConversation();
        return "welcome?faces-redirect=true";
    }

    public String viewCadastrante() {
        endConversation();
        return "cadastrante?faces-redirect=true";
    }

    public String viewImovelProprietario() {
        endConversation();
        FacesUtil.getFlash().put("PERFIL", PERFIL_REQUERENTE);
        return "imovel?faces-redirect=true";
    }

    public String viewImovelProcurador() {
        endConversation();
        FacesUtil.getFlash().put("PERFIL", PERFIL_PROCURADOR);
        return "imovel?faces-redirect=true";
    }

    public String viewImovel() {
        String view = null;
        if (posse.equals(PERFIL_REQUERENTE)) {
            view = viewImovelProprietario();
        } else if (posse.equals(PERFIL_PROCURADOR)) {
            view = viewImovelProcurador();
        }
        return view;
    }

    public void preRenderViewImovel() {
        log.debug("#CAR -> Definindo perfil de visualização ... [" + FacesUtil.getFlash().get("PERFIL") + "]");
        beginConversation(CONVERSATION_TIMEOUT);
        setPerfil();
    }

    private void setPerfil() {
        posse = FacesUtil.getFlash().containsKey("PERFIL") ? (String) FacesUtil.getFlash().get("PERFIL") : PERFIL_REQUERENTE;
    }

    public void atualizaInformacoesImovel(SelectEvent event) throws IOException {
        Imovel imovel = (Imovel) event.getObject();
        if (carBO.findCARByImovel(imovel) == null) {
            FacesUtil.getNavigationHandler().performNavigation(viewNew(imovel));
        } else {
            facesUtil.addErrorMessage(null, "Não é possível selecionar um Imóvel já inscrito no CAR.");
        }
    }

    public String saveDadosGerais() {
        try {

            if (model.getImovel() != null) {
                validacaoUtil.assertRequired(model.getImovel().getNome(), "Nome do Imóvel - Preenchimento obrigatório");
                validacaoUtil.assertRequired(model.getImovel().getTipo(), "Zona de Localização - Preenchimento obrigatório");

                if (model.getImovel().getAreaTotalDiferenteAnteriorMarco() != null && model.getImovel().getAreaTotalDiferenteAnteriorMarco()) {
                    validacaoUtil.assertRequired(model.getImovel().getAreaTotalAnteriorMarco(),
                            "Área Total do Imóvel em 22 de Julho de 2008 (ha) - Preenchimento obrigatório");
                    validacaoUtil.assertRequired(model.getImovel().getMunicipio(), "Município da Sede - Preenchimento obrigatório");
                }

                if (model.getImovel().getLoteReformaAgraria() != null && model.getImovel().getLoteReformaAgraria()) {
                    validacaoUtil.assertRequired(model.getImovel().getMunicipio(), "Município da Sede - Preenchimento obrigatório");
                    validacaoUtil.assertRequired(model.getImovel().getRoteiroAcesso(), "Roteiro de Acesso Detalhado - Preenchimento obrigatório");
                    validacaoUtil.assertRequired(model.getImovel().getOrgaoAssentamento(), "Órgão do assentamento - Preenchimento obrigatório");
                    validacaoUtil.assertRequired(model.getImovel().getNomeAssentamento(), "Nome do assentamento - Preenchimento obrigatório");
                    validacaoUtil.assertRequired(model.getImovel().getDataCriacaoAssentamento(), "Data de criação do assentamento - Preenchimento obrigatório");
                    validacaoUtil.assertRequired(model.getImovel().getNumeroLotesAssentamento(), "Número de Lotes do assentamento - Preenchimento obrigatório");
                    validacaoUtil.assertRequired(model.getImovel().getCodigoProjetoAssentamento(), "Código de Projeto do Assentamento - Preenchimento obrigatório");
                }
            }

            if (!validacaoUtil.isValid()) {
                return null;
            }

            this.model = carBO.saveDadosGerais(model, listParticipantes);
            return toPassoAtual();

        } catch (SGIException e) {
            this.facesUtil.addWarningMessage(null, e.getMessage());
        }
        return null;
    }

    public String saveDocumentacao() {
        try {

            if (!listComprovanteDispensaDocumentos.isEmpty() && (dispensaDocumento.getJustificativa() == null || dispensaDocumento.getJustificativa().isEmpty())) {
                facesUtil.addErrorMessage(null, "Justificativa Jurídica - Preenchimento Obrigatório.");
                return null;
            }

            if (this.model.getImovel().getPeriodoReservaLegal() == null) {
                facesUtil.addErrorMessage(null, "Informe o campo \"A Reserva Legal do Imóvel está submetida à legislação de qual período?\"");
                return null;
            }

			/*if (!TipoRelacaoPosse.PROPRIEDADE.equals(documentoPropriedadeImovel.getRelacaoPosse().getTipo())) {
                boolean temProcurador = false;
				for (int j = 0; j < this.model.getPessoaCadastrante().getRelacaoPessoas().size(); j++) {
					if (TipoRelacaoPessoa.PROCURADOR.getValor().equals(this.model.getPessoaCadastrante().getRelacaoPessoas().get(j).getTipoRelacaoPessoa().getValor())) {
						temProcurador = true;
					}
				}

				if ((listParticipantes.size() < 1) && (temProcurador)) {
					this.facesUtil.addWarningMessage(null, "É necessário no mínimo um partícipe para este cadastro.");
					return null;
				}
			}*/

            this.model = carBO.saveDocumentacao(this.model, tituloCotaReservaLegal, documentosReservaLegalAprovada, processaDocumentoReservalegal, dispensaDocumento, listComprovanteDispensaDocumentos);
            processaDocumentoReservalegal = false;
            return toPassoAtual();

        } catch (SGIException e) {
            this.facesUtil.addWarningMessage(null, e.getMessage());
        } catch (Exception e) {
            this.facesUtil.addWarningMessage(null, e.getMessage());
        }
        return null;
    }

    public String saveAreasDoImovel() {
        if (!validarAnexos()) {
            return null;
        }

        if (!validaZipEProjecao()) {
            return null;
        }

        try {
            // 1) coleta entradas válidas
            List<byte[]> entradas = coletarZipsNormalizados();

            if (entradas.isEmpty()) {
                facesUtil.addErrorMessage(null, "Nenhum arquivo ZIP válido foi encontrado nos anexos.");
                return null;
            }

            // 2) constrói o ZIP, grava e espelha se preciso
            ZipContext ctx = construirZipEGerarCaminhos(entradas);

            // 3) informa a URL que o FileSystemUtil entende
            model.setArquivoGeorreferenciamento(ctx.urlParaModel);

            // 5) processa no fluxo legado (relanÃ§a SGIException em erro)
            processaGeorreferenciamento();

            facesUtil.addInfoMessage(null, "ZIP gerado com sucesso para processamento.");
            return toPassoAtual();

        } catch (IOException e) {
            facesUtil.addErrorMessage(null, "Erro ao processar shapefile: " + e.getMessage());
            return null;

        } catch (SGIException e) {
            if (model.getPassoAtual() > 0) model.setPassoAtual(model.getPassoAtual() - 1);
            else model.setPassoAtual(0);
            facesUtil.addMessage(e);
            return null;
        }
    }

    /**
     * Valida se existem anexos na tela.
     */
    private boolean validarAnexos() {
        if (this.listaShapesAreaImovel == null || this.listaShapesAreaImovel.isEmpty()) {
            facesUtil.addErrorMessage(null, "Anexos - Preenchimento Obrigatório");
            return false;
        }
        return true;
    }

    /**
     * Coleta somente os byte[] (ZIP) válidos dos anexos.
     */
    private List<byte[]> coletarZipsNormalizados() {
        List<byte[]> entradas = new ArrayList<byte[]>();
        Charset dbfCharset = Charset.forName("Cp1252"); // ajuste se necessário

        // >>> pega o SRID da tela
        int sridDestino = Integer.parseInt(model.getProjecaoGeorreferenciamento().getCodigo());

        for (ArquivoShapeCar arq : this.listaShapesAreaImovel) {
            if (arq == null || arq.getConteudoZip() == null || arq.getConteudoZip().length == 0) continue;
            if (arq.getClasse() == null) {
                facesUtil.addErrorMessage(null, "Classe não informada para um dos anexos.");
                continue;
            }

            int codigoClasse = arq.getClasse().getCodigo();
            double largura = arq.getLargura();

            try {
                byte[] zipNormalizado = ArquivoShapeHelper
                        .normalizarZipComClasse(arq.getConteudoZip(), codigoClasse, largura, dbfCharset, sridDestino);
                if (zipNormalizado != null && zipNormalizado.length > 0) {
                    entradas.add(zipNormalizado);
                }
            } catch (IOException e) {
                facesUtil.addErrorMessage(null, "Falha ao normalizar shapefile: " + e.getMessage());
            }
        }
        return entradas;
    }


    /**
     * Constrói o ZIP final a partir das entradas e prepara caminhos/URL.
     */
    private ZipContext construirZipEGerarCaminhos(List<byte[]> entradas) throws IOException {
        // 1) Gera o ZIP unificado (arquivos na raiz)
        byte[] zipSomenteShp = ArquivoShapeHelper.mesclarComponentesShape(
                entradas, ArquivoShapeHelper.ModoDestino.RAIZ);

        // 2) Nome único
        String fileName = "georef_" + UUID.randomUUID() + ".zip";

        // 3) Caminhos (FS e URL) **persistentes** fora do WAR
        Path absPersistDir = resolverAbsDirPersistente(REL_DIR);                  // /usr/local/www/data/uploads/tmp
        String urlParaModel = montarUrlParaModel(fileName);                       // /uploads/tmp/<fileName>

        // 4) Grava no FS persistente
        Path fsZip = gravarNoPersistente(zipSomenteShp, absPersistDir, fileName);

        // 5) Retorna contexto (sem mais espelhamento para fontes/WAR)
        return new ZipContext(fileName, urlParaModel, absPersistDir.toString(), fsZip);
    }

    /**
     * Monta a URL que o FileSystemUtil.getFileFromURL() sabe resolver (prefixada com /).
     */
    private String montarUrlParaModel(String fileName) {
        // Ex.: URL_BASE_PREFIX=/uploads  REL_DIR=uploads/tmp  => /uploads/tmp/<file>
        String relUrl = "/" + REL_DIR + "/" + fileName;
        // Se seu proxy/public path já é /uploads, relUrl já serve.
        // Caso use /data no lugar de /uploads, troque URL_BASE_PREFIX acima.
        return relUrl.replaceFirst("^/uploads", URL_BASE_PREFIX);
    }

    /**
     * Resolve o caminho físico do WAR para /data/<relDir>.
     */
    private Path resolverAbsDirPersistente(String relDir) throws IOException {
        Path dir = FS_BASE_DIR.resolve(relDir).normalize();
        if (!dir.startsWith(FS_BASE_DIR)) {
            throw new IOException("Diretório resolvido saiu da raiz configurada: " + dir);
        }
        return dir;
    }

    /**
     * Grava no FS persistente e garante a estrutura de diretórios.
     */
    private Path gravarNoPersistente(byte[] conteudo, Path absDir, String fileName) throws IOException {
        Files.createDirectories(absDir);
        Path destino = absDir.resolve(fileName);
        Files.write(destino, conteudo);
        return destino;
    }

/* ============================= SUPORTE ============================= */

    /**
     * Contexto do ZIP gerado (dados relevantes para o fluxo).
     */
    private static class ZipContext {
        final String fileName;
        final String urlParaModel;
        final String absDirWar;
        final Path warZip;

        ZipContext(String fileName, String urlParaModel, String absDirWar, Path warZip) {
            this.fileName = fileName;
            this.urlParaModel = urlParaModel;
            this.absDirWar = absDirWar;
            this.warZip = warZip;
        }
    }


    public String saveGeorreferenciamento() {
        try {

            if (responsavelTecnico != null && responsavelTecnico.getPessoa() != null && responsavelTecnico.getArquivoComprovante() != null) {
                addParticipe(responsavelTecnico);
            } else if (responsavelTecnico == null || responsavelTecnico.getPessoa() == null || responsavelTecnico.getArquivoComprovante() == null) {
                responsavelTecnico = new ProcessoAdministrativoParticipe();
                Iterator<ProcessoAdministrativoParticipe> iterator = listParticipantes.iterator();
                while (iterator.hasNext()) {
                    if (papelBO.getResponsavelTecnico().equals(iterator.next().getPapel())) {
                        iterator.remove();
                    }
                }
            }

            this.model = carBO.saveGeorreferenciamento(model, responsavelTecnico, model.getProjecaoGeorreferenciamento());
            this.regularizacaoPassivoApp = model.getRegularizacaoPassivoApp() != null ? model.getRegularizacaoPassivoApp() : new RegularizacaoPassivoApp();
            this.regularizacaoPassivoRL = model.getRegularizacaoPassivoRL() != null ? model.getRegularizacaoPassivoRL() : new RegularizacaoPassivoRL();
            alterarLimiteDeAdesaoPRA();

            return toPassoAtual();
        } catch (SGIException e) {

            if (model.getPassoAtual() > 0) {
                model.setPassoAtual(model.getPassoAtual() - 1);
            } else {
                model.setPassoAtual(0);
            }
            facesUtil.addMessage(e);
        }
        return null;
    }

    public String saveRegularizacaoPassivo() {
        try {
            if (termoAjusteConduta.getDataAssinatura() != null && termoAjusteConduta.getDataEncerramento() != null) {
                if (termoAjusteConduta.getDataEncerramento().before(termoAjusteConduta.getDataAssinatura())) {
                    facesUtil.addErrorMessage(null, "Data de Encerramento não pode ser anterior a Data de Assinatura");
                    return null;
                } else if (termoAjusteConduta.getDataEncerramento().equals(termoAjusteConduta.getDataAssinatura())) {
                    facesUtil.addErrorMessage(null, "Data de Assinatura deve ser menor que a Data de Encerramento");
                    return null;
                }
            }
            this.model.setRegularizacaoPassivoApp(this.regularizacaoPassivoApp);
            this.model.setRegularizacaoPassivoRL(this.regularizacaoPassivoRL);

            this.model = carBO.saveRegularizacaoPassivo(model, this.termoAjusteConduta, this.listPradeCar,
                    this.alternativasCompensacaoCar);
            resetPassivoInfracaoCar();
            setupTermoAjusteConduta();

            if (this.model.getExisteTermoAjusteConduta() != null && !this.model.getExisteTermoAjusteConduta()) {
                this.termoAjusteConduta = new TermoAjusteConduta();
            }

            if (validaAlternativaCompensacaoCar() == false) {
                facesUtil.addErrorMessage(null, "Informe uma Alternativa de Compensação");
                return null;
            }

            if (validaRegulaizacaoPassivoRL() == false) {
                facesUtil.addErrorMessage(null, "Informe uma Alternativas pretendida para regularização do Passivo de Reserva Legal");
                return null;
            }

            return toPassoAtual();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return null;
    }

    public void reprocessarTodos() {
        try {
            List<CAR> carsEmProcessamento = carBO.findAllCarsEmProcessamento();

            for (CAR car : carsEmProcessamento) {
                this.model = car;
                viewDetail();
                carBO.reprocessarTodos(buildCarConcluido());
                //JMSCarProducer.sendMessage(model.getId());
            }
            facesUtil.addInfoMessage(null,
                    "A inscrições foram submetidas para análise automática.");

        } catch (SGIException e) {
            facesUtil.addMessage(e, System.getProperty("line.separator"));
            return;
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public boolean validaAlternativaCompensacaoCar(){
        boolean result = true;
        if (possuiCompensacoes()) {
             if ((tipoAlternativaCompensacaoCar == null) ||
                   (!tipoAlternativaCompensacaoCar.equals(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE) &&
                    !tipoAlternativaCompensacaoCar.equals(TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO))) {
                return false;
            }
        }
        return result;
    }



    public boolean validaRegulaizacaoPassivoRL() {
        boolean result = true;

        if ((this.model.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa() == false) &&
            (this.model.getRegularizacaoPassivoRL().getRecomposicao() == false) &&
            (this.model.getRegularizacaoPassivoRL().getCompensacao() == false)) {
            result = false;
        }
        return result;
    }



    public String concluir() {
        try {
            addRepresentantesLegaisRequerenteJuridico();

           this.model = carBO.concluir(buildCarConcluido(), model,validaAlternativaCompensacaoCar(), validaRegulaizacaoPassivoRL());

            carBO.enviaEmails(model, listParticipantes, alternativasCompensacaoCar);

        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        } catch (SGIException e) {
            e.printStackTrace();
            this.model.setAceitoTermoAdesaoPRA(null);
            //facesUtil.addMessage(e, System.getProperty("line.separator"));
            facesUtil.addWarningMessage(null, e.getMessage());
            return null;
        } catch (Exception e) {
            log.error("Erro ao concluir o Car : " + model.getId());
            e.printStackTrace();
            facesUtil.addWarningMessage(null, e.getMessage());
        }
        return "finalizacao?faces-redirect=true";
    }

    public CarConcluido buildCarConcluido() {
        this.model.setRegularizacaoPassivoApp(this.regularizacaoPassivoApp);
        this.model.setRegularizacaoPassivoRL(this.regularizacaoPassivoRL);

        CarConcluido carConcluido = new CarConcluido(
                this.model,
                this.listParticipantes,
                this.listDocumentoPropriedadeImovel,
                this.alternativasCompensacaoCar,
                this.listDocumentoComprobatorioCar,
                this.listPassivoInfracaoCar,
                this.listPradeCar,
                this.documentosReservaLegalAprovada,
                this.tituloCotaReservaLegal);

        return carConcluido;
    }

    private void addRepresentantesLegaisRequerenteJuridico() {
        List<ProcessoAdministrativoParticipe> copiaParticipes = new ArrayList<>();
        copiaParticipes.addAll(listParticipantes);
        for (ProcessoAdministrativoParticipe participe : copiaParticipes) {
            if (TipoPessoa.JURIDICA.equals(participe.getPessoa().getTipoPessoa()) && Papel.REQUERENTE.equals(participe.getPapel().getNome())) {
                listParticipantes.addAll(addRepresentantesPessoaJuridicaComoParticipes(participe.getPessoa()));
            }
        }

        try {
            processoAdministrativoParticipeBO.save(listParticipantes);
            listParticipantes.clear();
            listParticipantes.addAll(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model));
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }

    }

    public List<ProcessoAdministrativoParticipe> addRepresentantesPessoaJuridicaComoParticipes(Pessoa pessoa) {
        List<Pessoa> representantes = new ArrayList<>();
        representantes.addAll(pessoaBO.getRepresentantesByTiposRelacao(pessoa, EnumSet.of(TipoRelacaoPessoa.REPRESENTANTE_LEGAL, TipoRelacaoPessoa.PROCURADOR)));

        ProcessoAdministrativoParticipe.CollectionBuilder cbr = new ProcessoAdministrativoParticipe.CollectionBuilder();
        cbr.owner(model).members(representantes).type(papelBO.getProcurador());

        List<ProcessoAdministrativoParticipe> participesRepresentantesDocumento = cbr.build();
        List<ProcessoAdministrativoParticipe> participesCAR = new ArrayList<>();

        participesCAR.addAll(listParticipantes);
        participesCAR.removeAll(participesRepresentantesDocumento);
        participesRepresentantesDocumento.removeAll(listParticipantes);
        participesCAR.addAll(participesRepresentantesDocumento);

        return participesCAR;
    }

    public void reprocessar() {
        if (!EnumSet.of(SituacaoCar.INSCRITO, SituacaoCar.EM_PROCESSAMENTO).contains(model.getSituacaoCar())
                && !model.getSituacaoProcesso().equals(SituacaoProcesso.PRE_PROCESSO)) {
            facesUtil.addWarningMessage(null, "Não é possível reprocessar este CAR.");
            return;
        }
        this.areasImovel.clear();
        try {
            carBO.reprocessar(buildCarConcluido(), model.getProjecaoGeorreferenciamento());
            //JMSCarProducer.sendMessage(model.getId());
            facesUtil.addInfoMessage(null, "A sua inscrição foi submetida para análise automática.");
        } catch (SGIException e) {
            facesUtil.addMessage(e, System.getProperty("line.separator"));
            return;
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public boolean validateDocumentoPropriedadePessoa() {
        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.PROPRIEDADE)) {
            validacaoUtil.assertRequired(documentoPropriedadePessoa.getPessoa(), "Proprietário - Preenchimento obrigatório");
        }
        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.POSSE)) {
            validacaoUtil.assertRequired(documentoPropriedadePessoa.getPessoa(), "Posseiros - Preenchimento obrigatório");
        }
        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.CONCESSAO)) {
            validacaoUtil.assertRequired(documentoPropriedadePessoa.getPessoa(), "Concessionários - Preenchimento obrigatório");
        }

        if (!validacaoUtil.isValid())
            return false;
        try {
            this.setNomePessoa(null);
            if (carBO.validateAddDocumentoPropriedadePessoa(documentoPropriedadePessoa, listDocumentoPropriedadePessoa, listParticipantes)) {
                listDocumentoPropriedadePessoa.add(new DocumentoPropriedadePessoa(documentoPropriedadePessoa));
                if (!TipoRelacaoPosse.PROPRIEDADE.equals(documentoPropriedadeImovel.getRelacaoPosse().getTipo())) {
                    addDocumentoPropriedadeImovel();
                }

                documentoPropriedadePessoa = new DocumentoPropriedadePessoa();
            }
            return true;
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), Level.WARNING);
        }
    }

    public void addDocumentoPropriedadePessoa() {
        try {
            if (validateDocumentoPropriedadePessoa()) {
                this.setNumeroDocumentoPessoa(null);
                searchPessoaMB.setAutoCompleteSelected(null);
            }
        } catch (SGIException e) {
            facesUtil.addWarningMessage(null, e.getMessage());
        }
    }

    public Boolean documentoIsPersistent() {
        if (documentoPropriedadeImovel.isPersistent()) {
            return true;
        } else {
            return false;
        }
    }

    public void deleteDocumentoPropriedadePessoa(DocumentoPropriedadePessoa documentoPropriedadePessoa) {
        listDocumentoPropriedadePessoa.remove(documentoPropriedadePessoa);
        resetDocumentoPropriedadePessoa();
    }

    public void addRepresentantesComoParticipes(Pessoa pessoa) {
        List<Pessoa> representantes = new ArrayList<Pessoa>();
        representantes.addAll(pessoaBO.getRepresentantesByTipoRelacao(pessoa, TipoRelacaoPessoa.REPRESENTANTE_LEGAL));
        representantes.remove(model.getPessoaCadastrante());

        ProcessoAdministrativoParticipe.CollectionBuilder cbr = new ProcessoAdministrativoParticipe.CollectionBuilder();
        cbr.owner(model).members(representantes).type(papelBO.getProcurador());

        List<ProcessoAdministrativoParticipe> participesRepresentantesDocumento = cbr.build();
        List<ProcessoAdministrativoParticipe> participesCAR = new ArrayList<ProcessoAdministrativoParticipe>();

        participesCAR.addAll(listParticipantes);
        participesCAR.removeAll(participesRepresentantesDocumento);
        participesRepresentantesDocumento.removeAll(listParticipantes);
        participesCAR.addAll(participesRepresentantesDocumento);

        try {
            participesCAR = processoAdministrativoParticipeBO.save(participesCAR);
            listParticipantes.clear();
            listParticipantes.addAll(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model));
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    private void addParticipesDocumento(DocumentoPropriedadeImovel documentoPropriedadeImovel) {
        List<Pessoa> pessoasDocumento = new ArrayList<Pessoa>();
        for (DocumentoPropriedadePessoa obj : documentoPropriedadeImovel.getDocumentoPropriedadePessoas()) {
            if (!pessoasDocumento.contains(obj.getPessoa())) {
                pessoasDocumento.add(obj.getPessoa());
            }

            if (obj.getPessoa().getTipoPessoa().equals(TipoPessoa.JURIDICA)) {
                addRepresentantesComoParticipes(obj.getPessoa());
            }
        }

        ProcessoAdministrativoParticipe.CollectionBuilder cb = new ProcessoAdministrativoParticipe.CollectionBuilder();
        cb.owner(model).members(pessoasDocumento).type(papelBO.getRequerente());

        List<ProcessoAdministrativoParticipe> participesDocumento = cb.build();
        List<ProcessoAdministrativoParticipe> participesCAR = new ArrayList<ProcessoAdministrativoParticipe>();

        participesCAR.addAll(listParticipantes);
        participesDocumento.removeAll(participesCAR);
        participesCAR.addAll(participesDocumento);

        try {
            processoAdministrativoParticipeBO.save(participesCAR);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }

        listParticipantes.clear();
        listParticipantes.addAll(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model));
    }

    private void delParticipesDocumento(DocumentoPropriedadeImovel documentoPropriedadeImovel) {
        List<Pessoa> pessoasDocumento = new ArrayList<Pessoa>();

        //Constroi uma lista de pessoas do documento que esta sendo adicionado.
        for (DocumentoPropriedadePessoa obj : documentoPropriedadeImovel.getDocumentoPropriedadePessoas()) {
            pessoasDocumento.add(obj.getPessoa());
        }

        //Constroi uma lista com todos os Documentos adicionados ao CAR, retirando o que esta sendo adicionado agora.
        List<DocumentoPropriedadeImovel> documentosRestantes = new ArrayList<DocumentoPropriedadeImovel>();
        documentosRestantes.addAll(listDocumentoPropriedadeImovel);
        documentosRestantes.remove(documentoPropriedadeImovel);

        //Removendo as pessoas que ja estão adicionadas em outros documentos da lista de Pessoas do documento que esta sendo adicionado.
        for (DocumentoPropriedadeImovel objImovel : documentosRestantes) {
            for (DocumentoPropriedadePessoa objPessoa : objImovel.getDocumentoPropriedadePessoas()) {
                pessoasDocumento.remove(objPessoa.getPessoa());
            }
        }

        //Se algumas das pessoas adicionadas ao documento for uma Pessoa Juridica, é contruída uma lista com os seus responsaveis legais.
        List<Pessoa> listRepresentantesLegais = new ArrayList<Pessoa>();
        for (DocumentoPropriedadePessoa objPessoa : documentoPropriedadeImovel.getDocumentoPropriedadePessoas()) {
            for (RelacaoPessoa relacaoPessoa : pessoaBO.getRelacaoPessoaByPessoaAndTiposRelacao(objPessoa.getPessoa(), EnumSet.of(TipoRelacaoPessoa.REPRESENTANTE_LEGAL, TipoRelacaoPessoa.PROCURADOR))) {
                if (!listRepresentantesLegais.contains(relacaoPessoa.getRepresentante()))
                    listRepresentantesLegais.add(relacaoPessoa.getRepresentante());
            }
        }

        //Remove da lista de Responsaveis Legais construída anteriormente os responsaveis legais ja adicionados em outros Documentos.
        for (DocumentoPropriedadeImovel objImovel : documentosRestantes) {
            for (DocumentoPropriedadePessoa objPessoa : objImovel.getDocumentoPropriedadePessoas()) {
                for (RelacaoPessoa relacaoPessoa : pessoaBO.getRelacaoPessoaByPessoaAndTiposRelacao(objPessoa.getPessoa(), EnumSet.of(TipoRelacaoPessoa.REPRESENTANTE_LEGAL, TipoRelacaoPessoa.PROCURADOR))) {
                    listRepresentantesLegais.remove(relacaoPessoa.getRepresentante());
                }
            }
        }

        listRepresentantesLegais.removeAll(pessoasDocumento);
        listRepresentantesLegais.remove(security.getLoggedIn());
        ProcessoAdministrativoParticipe.CollectionBuilder cb = new ProcessoAdministrativoParticipe.CollectionBuilder();
        cb.owner(model).members(listRepresentantesLegais).type(papelBO.getProcurador());
        List<ProcessoAdministrativoParticipe> responsaveisLegais = cb.build();

        pessoasDocumento.remove(security.getLoggedIn());
        ProcessoAdministrativoParticipe.CollectionBuilder cb2 = new ProcessoAdministrativoParticipe.CollectionBuilder();
        cb2.owner(model).members(pessoasDocumento).type(papelBO.getRequerente());

        List<ProcessoAdministrativoParticipe> participesDocumento = cb2.build();

        try {
            participesDocumento.addAll(responsaveisLegais);

            List<ProcessoAdministrativoParticipe> listParticipesRemover = new ArrayList<ProcessoAdministrativoParticipe>();
            for (ProcessoAdministrativoParticipe pap : this.listParticipantes) {
                for (ProcessoAdministrativoParticipe papRemover : participesDocumento) {
                    if (papRemover.getPessoa().equals(pap.getPessoa())
                            && papRemover.getPapel().equals(pap.getPapel())
                            && papRemover.getProcessoAdministrativo().equals(pap.getProcessoAdministrativo())) {
                        if (!listParticipesRemover.contains(pap)) {
                            listParticipesRemover.add(pap);
                        }
                    }
                }
            }

            processoAdministrativoParticipeBO.deleteProcessoAdministrativoParticipes(listParticipesRemover);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }

        listParticipantes.clear();
        listParticipantes.addAll(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model));
    }

    public void resetDocumentoPropriedadeImovel() {
        documentoPropriedadeImovel = new DocumentoPropriedadeImovel();
        listDocumentoPropriedadePessoa.clear();
        documentoPropriedadePessoa = new DocumentoPropriedadePessoa();
        cartorioEstado = null;
    }

    public void deleteDocumentoPropriedadeImovel(DocumentoPropriedadeImovel documento) {
        try {
            delParticipesDocumento(documento);
            documentoPropriedadeImovelBO.delete(documento);
            listDocumentoPropriedadeImovel.remove(documento);
            this.getImovel().setAreaTotal(this.getImovel().getAreaTotal() - documento.getAreaTotal());
            imovelBO.save(this.getImovel());

            this.documentoPropriedadeImovel = new DocumentoPropriedadeImovel();
            this.documentoPropriedadePessoa = new DocumentoPropriedadePessoa();
            this.setCartorioEstado(null);
            this.listDocumentoPropriedadePessoa = new ArrayList<DocumentoPropriedadePessoa>();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void atualizarDocumentoPropriedadeImovel(DocumentoPropriedadeImovel documentoPropriedadeImovel) {
        this.documentoPropriedadeImovel = documentoPropriedadeImovel;
        listDocumentoPropriedadePessoa.clear();
        listDocumentoPropriedadePessoa.addAll(this.documentoPropriedadeImovel.getDocumentoPropriedadePessoas());
        this.setTipoRelacaoPosse(this.documentoPropriedadeImovel.getRelacaoPosse().getTipo());
        if (TipoRelacaoPosse.PROPRIEDADE.equals(documentoPropriedadeImovel.getRelacaoPosse().getTipo())) {
            this.setCartorioEstado(documentoPropriedadeImovel.getMunicipioCartorio().getEstado());
        }
    }

    public void addDocumentoPropriedadeImovel() {

        if (!validaDocumentoProprieadaImovel()) {
            return;
        }

        try {
            if (documentoPropriedadeImovel.isPersistent()) {
                listDocumentoPropriedadeImovel.remove(documentoPropriedadeImovel);
                delParticipesDocumento(documentoPropriedadeImovel);
            }

            for (DocumentoPropriedadePessoa propriedadePessoa : listDocumentoPropriedadePessoa) {
                Pessoa pessoa = propriedadePessoa.getPessoa();
                if (!pessoa.isPersistent()) {
                    pessoaBaseBO.save(pessoa);
                }
            }

            documentoPropriedadeImovel.setCAR(model);
            documentoPropriedadeImovel = documentoPropriedadeImovelBO.save(documentoPropriedadeImovel, listDocumentoPropriedadePessoa);
            listDocumentoPropriedadeImovel.add(documentoPropriedadeImovel);
            addAreaTotalDoDocumentoNoImovel();


            if (getImovel().getLoteReformaAgraria() && TipoRelacaoPosse.PROPRIEDADE.equals(documentoPropriedadeImovel.getRelacaoPosse().getTipo())) {
                addParticipesDocumento(documentoPropriedadeImovel);
            } else if (!getImovel().getLoteReformaAgraria()) {
                addParticipesDocumento(documentoPropriedadeImovel);
            }

            resetDocumentoPropriedadeImovel();

            Collections.sort(listDocumentoPropriedadeImovel, new Comparator<DocumentoPropriedadeImovel>() {
                public int compare(DocumentoPropriedadeImovel o1, DocumentoPropriedadeImovel o2) {
                    return o1.getRelacaoPosse().getNome().compareTo(o2.getRelacaoPosse().getNome());
                }
            });

            model.getDocumentoPropriedadeImoveis().clear();
            model.getDocumentoPropriedadeImoveis().addAll(listDocumentoPropriedadeImovel);

        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    private boolean validaDocumentoProprieadaImovel() {
        if (EnumSet.of(TipoRelacaoPosse.PROPRIEDADE, TipoRelacaoPosse.POSSE, TipoRelacaoPosse.CONCESSAO).contains(tipoRelacaoPosse)) {
            validacaoUtil.assertRequired(documentoPropriedadeImovel.getRelacaoPosse(), "Tipo de Documento - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getData(), "Data do Documento - Preenchimento obrigatório");
        }

        if (this.tipoRelacaoPosse == TipoRelacaoPosse.PROPRIEDADE
                || ((this.tipoRelacaoPosse == TipoRelacaoPosse.POSSE
                || this.tipoRelacaoPosse == TipoRelacaoPosse.CONCESSAO)
                && !this.model.getImovel().getLoteReformaAgraria())) {
            validacaoUtil.assertRequired(documentoPropriedadeImovel.getArquivo(), "Documento Digitalizado - Preenchimento obrigatório");
        }

        if (EnumSet.of(TipoRelacaoPosse.POSSE, TipoRelacaoPosse.CONCESSAO).contains(tipoRelacaoPosse)) {
            validacaoUtil.assertRequired(documentoPropriedadeImovel.getOrgao(), "Orgão Emissor - Preenchimento obrigatório");
        }

        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.PROPRIEDADE)) {
            validacaoUtil.assertRequired(documentoPropriedadeImovel.getTipoCartorio(), "Tipo de Cartório - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getNomeCartorio(), "Nome do Cartório - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getMunicipioCartorio(), "Município - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getMatriculaCartorio(), "Matrícula/Registro - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getLivroCartorio(), "Livro - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getFolhaCartorio(), "Folha - Preenchimento obrigatório")
                    .assertRequired(listDocumentoPropriedadePessoa, "Proprietários - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getAreaTotal(), "Área Total Matriculada (ha) - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getPerimetroCertificado(), "O perímetro do Imóvel é certificado pelo INCRA? - Preenchimento obrigatório");

            if (documentoPropriedadeImovel.getPerimetroCertificado() != null && documentoPropriedadeImovel.getPerimetroCertificado()) {
                validacaoUtil.assertRequired(documentoPropriedadeImovel.getNumeroCCIR(), "CCIR/INCRA - Preenchimento obrigatório");
            }
        }

        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.POSSE)) {
            validacaoUtil.assertRequired(listDocumentoPropriedadePessoa, "Posseiros - Preenchimento obrigatório").assertRequired(
                    documentoPropriedadeImovel.getAreaTotal(), "Área Total da Posse (ha) - Preenchimento obrigatório");
        }

        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.CONCESSAO)) {
            validacaoUtil.assertRequired(listDocumentoPropriedadePessoa, "Concessionários - Preenchimento obrigatório").assertRequired(
                    documentoPropriedadeImovel.getAreaTotal(), "Área Total da Concessão (ha) - Preenchimento obrigatório");
        }

        return validacaoUtil.isValid();
    }

    public void resetDocumentoPropriedadeImovelTrocaParticipes() {
        int index = listDocumentoPropriedadeImovel.indexOf(this.documentoPropriedadeImovel);
        if (index >= 0) {
            listDocumentoPropriedadeImovel.set(index, documentoPropriedadeImovelBO.findById(DocumentoPropriedadeImovel.class, this.documentoPropriedadeImovel.getId()));
            this.documentoPropriedadeImovel = listDocumentoPropriedadeImovel.get(index);
        }

        documentoPropriedadeImovel = new DocumentoPropriedadeImovel();
    }

    private void resetDocumentoPropriedadePessoa() {
        if (documentoPropriedadePessoa == null) {
            documentoPropriedadePessoa = new DocumentoPropriedadePessoa();
        }
    }

    public void changeDocumentoReservaLegalAprovada() {
        if (documentosReservaLegalAprovada.size() > 0) {
            if (this.orgaoExpeditor.equals(ORGAO_IMASUL)) {
                this.orgaoExpeditor = ORGAO_OUTRO;
            } else {
                this.orgaoExpeditor = ORGAO_IMASUL;
            }
            facesUtil.addWarningMessage(null, "Não são permitidos para um mesmo CAR documentos de Aprovação de Reserva Legal emitidos pelo ÓRGÃO AMBIENTAL e por outros órgãos.");
            return;
        }
        documentoReservaLegalAprovada = new DocumentoReservaLegalAprovada();
    }

    public void addDocumentoImasul() {
        validacaoUtil.assertRequired(documentoReservaLegalAprovada.getTipoDocumentoReservaLegal(), "Tipo de Documento Expedido pelo ÓRGÃO AMBIENTAL - Preenchimento obrigatório")
                .assertRequired(documentoReservaLegalAprovada.getNumero(), "Número do Documento Expedido pelo ÓRGÃO AMBIENTAL - Preenchimento obrigatório");
        if (documentoReservaLegalAprovada.getTipoDocumentoReservaLegal() != null
                && (documentoReservaLegalAprovada.getTipoDocumentoReservaLegal().equals(TipoDocumentoReservaLegal.TCTC) || documentoReservaLegalAprovada
                .getTipoDocumentoReservaLegal().equals(TipoDocumentoReservaLegal.TCUC))) {
            validacaoUtil.assertRequired(documentoReservaLegalAprovada.getAreaCompensada(), "Área compensada em hectare (ha) - Preenchimento obrigatório");
        }
        if (!validacaoUtil.isValid())
            return;

        try {
            documentoReservaLegalAprovadaBO.validateAddDocumentoReservaLegalAprovada(documentoReservaLegalAprovada, documentosReservaLegalAprovada);
            Processo processo = buscaProcessoPorNumeroDocumento(documentoReservaLegalAprovada.getNumero());
            documentoReservaLegalAprovada.setCAR(this.model);
            documentoReservaLegalAprovadaBO.save(documentoReservaLegalAprovada, processo);
            documentosReservaLegalAprovada.add(documentoReservaLegalAprovada);
            documentoReservaLegalAprovada = new DocumentoReservaLegalAprovada();
            processaDocumentoReservalegal = true;
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void deleteDocumentoImasul(DocumentoReservaLegalAprovada documentoReservaLegalAprovada) {
        if (documentosReservaLegalAprovada.contains(documentoReservaLegalAprovada)) {
            documentoReservaLegalAprovadaBO.deleteDocumentoReservaLegalAprovadas(model, documentoReservaLegalAprovada);
            documentosReservaLegalAprovada.remove(documentoReservaLegalAprovada);
            this.areasImovel = new HashMap<ClasseAreaImovel, Double>();
            processaDocumentoReservalegal = true;
        }
    }

    public void addDocumentoOutroOrgao() {
        validacaoUtil.assertRequired(documentoReservaLegalAprovada.getOrgao(), "Órgão Expedidor - Preenchimento obrigatório")
                .assertRequired(documentoReservaLegalAprovada.getTipoDocumentoOrgao(), "Tipo do Documento - Preenchimento obrigatório")
                .assertRequired(documentoReservaLegalAprovada.getArquivo(), "Documento que comprova a aprovação - Preenchimento obrigatório");

        if (!validacaoUtil.isValid())
            return;

        documentoReservaLegalAprovada.setCAR(this.model);
        documentoReservaLegalAprovadaBO.save(documentoReservaLegalAprovada);
        documentosReservaLegalAprovada.add(documentoReservaLegalAprovada);
        documentoReservaLegalAprovada = new DocumentoReservaLegalAprovada();
    }

    public void deleteDocumentoOutroOrgao(DocumentoReservaLegalAprovada documentoReservaLegalAprovada) {
        if (documentosReservaLegalAprovada.contains(documentoReservaLegalAprovada))
            documentoReservaLegalAprovadaBO.deleteDocumentoReservaLegalAprovadas(model, documentoReservaLegalAprovada);
        documentosReservaLegalAprovada.remove(documentoReservaLegalAprovada);
    }

    public void uploadDocumentoPropriedadeImovel(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.documentoPropriedadeImovel != null) {
                String path = documentoPropriedadeImovel.getArquivo();
                path = getPathFromUpload(event, path);
                documentoPropriedadeImovel.setArquivo(path);
            }
        }
    }

    public void uploadDocumentoComprobatorio(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.documentoComprobatorioCar != null) {
                String path = documentoComprobatorioCar.getArquivo();
                path = getPathFromUpload(event, path);
                documentoComprobatorioCar.setArquivo(path);
            }
        }

    }

    private String getPathFromUpload(FileUploadEvent event, String path) {
        if (path != null) {
            path = model.isEmRetificacao() ? uploadUtil.save(event.getFile()) : uploadMB.doUploadWithReplace(event, path);
        } else {
            path = uploadMB.doUpload(event);
        }
        return path;
    }

    public void uploadPradeDocumento(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.pradeCar != null) {
                String path = pradeCar.getDocumento();
                path = getPathFromUpload(event, path);
                pradeCar.setDocumento(path);
            }
        }
    }

    public void uploadDocumentoReservaLegalAprovada(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.documentoReservaLegalAprovada != null) {
                String path = documentoReservaLegalAprovada.getArquivo();
                path = getPathFromUpload(event, path);
                documentoReservaLegalAprovada.setArquivo(path);
            }
        }
    }

    public void uploadCertidaoHabilitacao(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.documentoReservaLegalAprovada != null) {
                String path = alternativaCompensacaoCar.getCertidaoHabilitacao();
                path = getPathFromUpload(event, path);
                alternativaCompensacaoCar.setCertidaoHabilitacao(path);
            }
        }
    }

    public void uploadArquivoGeorreferenciamento(FileUploadEvent event, boolean saveModel) throws SGIException, FileNotFoundException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            String url = model.getArquivoGeorreferenciamento();

            url = getPathFromUpload(event, url);

            // cuida de renomear o arquivo pra evitar sobrescrita.
            String newFileName = String.valueOf(new Date().getTime());
            File file = FileSystemUtil.getFileFromURL(url);
            String fileName = file.getName();
            String extension = fileName.substring(fileName.lastIndexOf("."), fileName.length());
            file.renameTo(new File(file.getParentFile(), newFileName + extension));
            file = new File(file.getParentFile(), newFileName + extension);
            String newURL = uploadUtil.getURLFromPath(file);
            this.model.setArquivoGeorreferenciamento(newURL);
            if (saveModel) {
                this.model = bo.save(model);
            }
            facesUtil.addInfoMessage(null, "O arquivo foi anexado com sucesso. Utilize o botão <em>Processar</em> para recuperação dos dados do arquivo do projeto.");
        }
    }

    public void uploadArquivoGeorreferenciamento(FileUploadEvent event) throws SGIException, FileNotFoundException {
        if (validarShapeFile) {
            this.uploadArquivoGeorreferenciamento(event, false);
        } else {
            this.uploadArquivoGeorreferenciamento(event, true);
        }
    }


    /**
     * Metodo para processar o georreferenciamento
     *
     * @throws SGIException
     */
    public void processaGeorreferenciamento() throws SGIException {
        if (!validaZipEProjecao()) {
            return;
        }

        try {
            this.areasImovel.clear();

            carBO.preProcessamentoRegularizacaoPassivo(model);

            carBO.preProcessamentoArquivoGeorreferenciamento(model);

            Map<ClasseAreaImovel, AreaImovel> feicoes = carBO.processaArquivoGeorreferenciamento(model);

            carBO.processaDetalhesImovel(model, feicoes, model.getProjecaoGeorreferenciamento());

            carBO.processaSobreposicoesImovel(model, feicoes, model.getProjecaoGeorreferenciamento());

            criaContaTCRLC(feicoes);

            facesUtil.addInfoMessage(null, "O arquivo do projeto foi processado com sucesso.");

        } catch (SGIErrorException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            throw e;

        } catch (SGIException e) {
            facesUtil.addMessage(e, System.getProperty("line.separator"));
            throw e;

        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            // Encapsula em SGIException para o chamador capturar
            throw new SGIException(e.getMessage());
        }
    }


    private void criaContaTCRLC(Map<ClasseAreaImovel, AreaImovel> feicoes) throws Exception {
        try {
            carBO.criaContasCorrentes(feicoes, TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO, model);
        } catch (SaldoMovimentacaoInvalidoException e) {
            setContaCorrenteToRemoveMovimentacoesPendente(null);
        } catch (Exception e) {
            throw e;
        }
    }

    private boolean validaZipEProjecao() {
        validacaoUtil
                .assertRequired(model.getProjecaoGeorreferenciamento(), "Projeção - Preenchimento obrigatório.");

        if (!validacaoUtil.isValid()) {
            return false;
        }
        return true;

    }

    public void validaGeorreferenciamento() throws SGIException {
        if (!validaZipEProjecao()) {
            return;
        }
        try {
            Imovel imovel = new Imovel();
            imovel.setTipo(validaTipoImovel);
            this.model.setImovel(imovel);
            this.areasImovel.clear();
            Map<CAR, Map<ClasseAreaImovel, Double>> map = carBO.validaGeorreferenciamento(model);
            for (Map.Entry<CAR, Map<ClasseAreaImovel, Double>> entry : map.entrySet()) {
                model = entry.getKey();
                areasImovel = entry.getValue();
            }
            facesUtil.addInfoMessage(null, "O arquivo do projeto foi validado com sucesso.");
        } catch (SGIErrorException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        } catch (SGIException e) {
            facesUtil.addMessage(e, System.getProperty("line.separator"));
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public String viewValidacaoGeorreferenciamento() {
        beginConversation(CONVERSATION_TIMEOUT);
        validarShapeFile = true;
        model = null;
        return "validacaoshapefile?faces-redirect=true";
    }

    public String fecharValidacaoGeorreferenciamento() {
        endConversation();
        return "welcome?faces-redirect=true";
    }

    private void addParticipeCadastrante() throws SGIException {
        Papel papel = papelBO.findByCodigo(posse);
        ProcessoAdministrativoParticipe participe = new ProcessoAdministrativoParticipe(model, security.getLoggedIn(), papel);
        addParticipe(participe);
    }

    private void addParticipe(ProcessoAdministrativoParticipe participe) {
        if (participe != null && participe.isValid()) {
            if (!listParticipantes.contains(participe)) {
                listParticipantes.add(participe);
            }
        }
    }

    /**
     * Método para recuperar o processo pelo número da licença
     *
     * @param numero
     * @return List<Processo>
     */
    public Processo buscaProcessoPorNumeroDocumento(String numero) {
        Processo processo = null;
        try {
            if (numero.replaceAll(" ", "").length() > 0) {
                processo = processoBO.findAllByNumeroLicenca(this.documentoReservaLegalAprovada.getNumero());
            }
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
        }
        return processo;
    }

    public void addDocumentoComprobatorioCar() {
        validacaoUtil.assertRequired(documentoComprobatorioCar.getTipoArea(), "Tipo de área - Preenchimento obrigatório").assertRequired(
                documentoComprobatorioCar.getArquivo(), "Documento - Preenchimento obrigatório");

		/*if (documentoComprobatorioCar.getTipoArea().equals(TipoAreaDocumentoComprobatorio.RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL_RPPN)) {
			validacaoUtil.assertRequired(documentoComprobatorioCar.getDataPublicacaoRPPN(), "Data de Publicação da RPPN - Preenchimento obrigatório").assertRequired(
					documentoComprobatorioCar.getNumeroDecretoPortariaRPPN(), "Número do Decreto/Portaria de Publicação da RPPN - Preenchimento obrigatório");
		}*/

        if (!validacaoUtil.isValid()) {
            return;
        }

        try {
            documentoComprobatorioCar.setCAR(model);
            documentoComprobatorioCar = documentoComprobatorioCarBO.save(documentoComprobatorioCar);
            listDocumentoComprobatorioCar.add(documentoComprobatorioCar);
            documentoComprobatorioCar = new DocumentoComprobatorioCar();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void deleteDocumentoComprobatorioCar(DocumentoComprobatorioCar documento) {
        try {
            documentoComprobatorioCarBO.delete(documento);
            listDocumentoComprobatorioCar.remove(documento);
            this.documentoComprobatorioCar = new DocumentoComprobatorioCar();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void addPassivoInfracaoCar() {
        validacaoUtil.assertRequired(passivoInfracaoCar.getOrgao(), "Órgão Emissor do Auto de Infração - Preenchimento obrigatório")
                .assertRequired(passivoInfracaoCar.getNumero(), "Número do Auto de Infração - Preenchimento obrigatório")
                .assertRequired(passivoInfracaoCar.getAnoEmissao(), "Ano de Emissão - Preenchimento obrigatório");

        if (!validacaoUtil.isValid()) {
            return;
        }

        try {
            passivoInfracaoCar.setCAR(model);
            passivoInfracaoCar = passivoInfracaoCarBO.save(passivoInfracaoCar);
            listPassivoInfracaoCar.add(passivoInfracaoCar);
            passivoInfracaoCar = new PassivoInfracaoCar();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void deletePassivoInfracaoCar(PassivoInfracaoCar infracaoCar) {
        try {
            passivoInfracaoCarBO.delete(infracaoCar);
            listPassivoInfracaoCar.remove(infracaoCar);
            this.passivoInfracaoCar = new PassivoInfracaoCar();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    private void resetPassivoInfracaoCar() {
        try {
            if (model.getPossuiMultasEmAberto() != null && !model.getPossuiMultasEmAberto()) {
                carBO.deletePassivoInfracaoByCar(model);
                this.passivoInfracaoCar = new PassivoInfracaoCar();
                this.listPassivoInfracaoCar = new ArrayList<PassivoInfracaoCar>();
            }
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void addPradeCar() {
        validacaoUtil.assertRequired(pradeCar.getDocumento(), "Documento digitalizado - Preenchimento obrigatório");

        if (!validacaoUtil.isValid()) {
            return;
        }

        pradeCar.setApp(pradeCar.getApp() != null && pradeCar.getApp());

        if (pradeCar.getApp() == false && pradeCar.getReservaLegal() == false) {
            facesUtil.addErrorMessage(null, "Área a ser recuperada - Preenchimento obrigatório");
            return;
        }

        try {
            pradeCar.setCAR(model);
            pradeCar = pradeCarBO.save(pradeCar);
            listPradeCar.add(pradeCar);
            pradeCar = new PradeCar();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void deletePradeCar(PradeCar prade) {
        try {
            pradeCarBO.delete(prade);
            uploadUtil.remove(prade.getDocumento());
            listPradeCar.remove(prade);
            this.pradeCar = new PradeCar();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    private boolean validarAddAlternativaCompensacao(CAR carCompensacao) throws SGIException {
        switch (this.tipoAlternativaCompensacaoCar) {
            case DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO:
                return validarAlternativaDoacaoUnidadeConservacao();
            case TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO:
                return validarAlternativaTCRLC(carCompensacao);
        }
        return true;
    }

    private boolean validarPreencimentoAlternativaCompensacao() {
        if (this.tipoAlternativaCompensacaoCar == null) {
            if (imovelPossuiRLEmOutroImovelCondominio()) {
                validacaoUtil.assertRequired(this.tipoAlternativaCompensacaoCar, "Alternativa de Compensasão ou Condomínio - Preenchimento obrigatório");
            } else {
                validacaoUtil.assertRequired(this.tipoAlternativaCompensacaoCar, "Alternativa de Compensasão - Preenchimento obrigatório");
            }
            return false;
        }
        return true;
    }

    private boolean validarAlternativaCompensacaoTCRAE() throws SGIException {
        validacaoUtil.assertRequired(this.alternativaCompensacaoCar.getQuantidadeCotas(), "Quantidade de Cotas - Preenchimento obrigatório")
                .assertRequired(this.numeroTermoTransferenciaOuTituloCotas, isTituloDeCotas ? "Título de Cotas - Preenchimento obrigatório" : "Termo de Transferência - Preenchimento obrigatório")
                .assertRequired(this.alternativaCompensacaoCar.getBioma(), "Bioma - Preenchimento obrigatório.");
        validacaoUtil.assertRequired(temporariedadeCarCompesadoTCRAE, "Prazo de Vigência da Compensasão - Preenchimento obrigatório.");

        if (TipoTemporariedadeTCRAE.TEMPORARIA.equals(temporariedadeCarCompesadoTCRAE)) {
            validacaoUtil.assertRequired(this.duracaoTemporariedadeCarCompensadoTCRAE, "Para Compensasão por Título de cotas com prazo de vigência temporário é necessário informar a duração(anos).");
        }

        if (!validacaoUtil.isValid()) {
            return false;
        }

        if (!ObjectUtil.allNotNull(numeroTermoTransferenciaOuTituloCotas) || (numeroTermoTransferenciaOuTituloCotas.trim()).isEmpty()) {
            facesUtil.addWarningMessage(null, "Esse número de Título de Cotas Não existe ou Não está apto para Compensasão.");
            return false;
        }
        if (isTituloDeCotas) {
            tcraeCar = tcraeCarBO.findTcraeCarByNumeroRelatorio(numeroTermoTransferenciaOuTituloCotas);

            if (!ObjectUtil.allNotNull(tcraeCar)) {

                facesUtil.addWarningMessage(null, "Este número Não pertence a um Título de Cotas válido.");
                return false;
            }

            if (EnumSet.of(SituacaoTcraeCar.CANCELADO, SituacaoTcraeCar.VENCIDO, SituacaoTcraeCar.EXCLUIDO, SituacaoTcraeCar.RECUSADO)
                    .contains(tcraeCar.getSituacaoTcraeCar())) {
                facesUtil.addWarningMessage(null, "Não é possível solicitar Compensasão para TCRAEs Cancelados, Vencidos, Excluídos ou Recusados. Em caso de dúvidas, entre em contato com ÓRGÃO AMBIENTAL.");
                return false;
            }

            if ((SituacaoCar.CANCELADO).equals(tcraeCar.getCar().getSituacaoCar())) {
                facesUtil.addWarningMessage(null, "Não é possível solicitar Compensasão de Reserva Legal para CARs na situação Cancelado.");
                return false;
            }

            if (validaSePossuiPedidoParaMesmoTituloDeCotasEBioma(tcraeCar, this.alternativaCompensacaoCar.getBioma())) {
                facesUtil.addWarningMessage(null, "Não é permitido informar mais uma alternativa de Compensasão para um mesmo Título detentor das cotas com o mesmo bioma. "
                        + "Para realizar essa ação você deve remover a alternativa de Compensasão já adicionada para esse detentor das cotas "
                        + "e adicionar uma nova com a quantidade de cotas desejada.");
                return false;
            }

            if (tcraeCar.getCaminhoRelatorioSolicitacaoTituloCotas() == null) {
                facesUtil.addWarningMessage(null,
                        "Não é possível solicitar Compensasão de Reserva Legal para um CAR que Não possui Termo de Compromisso de Instituição de Cota de Reserva Ambiental Estadual. " +
                                "Entre em contato com o CAR detentor das Cotas para solicitar a inserção do documento no sistema.");
                return false;
            }
//			if(ObjectUtil.allNotNull(tcraeCar.getCar(), tcraeCar.getCar().getNumero()) && tcraeCar.getCar().getNumero().equalsIgnoreCase("CARMS0000633")){
//				facesUtil.addWarningMessage(null, "A ação encontra-se bloqueada por \"DETERMINação JUDICIAL\".");
//				return false;
//			}
        } else {
            transferenciaCotasTCRAE = transferenciaCotasBO.findByNumeroTermo(numeroTermoTransferenciaOuTituloCotas);

            if (!ObjectUtil.allNotNull(transferenciaCotasTCRAE)) {
                throw new SGIWarnException("Este número Não pertence a um Termo de Transferência de Cotas válido.");

            } else if (!SituacaoTransferencia.APROVADA.equals(transferenciaCotasTCRAE.getSituacaoTransferencia())) {
                throw new SGIWarnException("Só é possível solicitar Compensasão para Termos de Transferência de Cotas aprovados.");
            }
        }
        return true;
    }

    private boolean validarAlternativaDoacaoUnidadeConservacao() {
        validacaoUtil.assertRequired(this.alternativaCompensacaoCar.getUnidadeConservacao(), "Unidade de Conservação - Preenchimento obrigatório")
                .assertRequired(this.alternativaCompensacaoCar.getTamanhoArea(), "Tamanho da área(ha) - Preenchimento obrigatório")
                .assertRequired(this.alternativaCompensacaoCar.getCertidaoHabilitacao(), "Certidão de Habilitação "
                        + "de imóvel para Compensasão de Reserva Legal - Preenchimento obrigatório");

        if (!validacaoUtil.isValid()) {
            return false;
        }


        return true;
    }

    private boolean validarAlternativaTCRLC(CAR carCompensacao) {
        validacaoUtil.assertRequired(this.numeroCar, "CAR detentor - Preenchimento obrigatório")
                .assertRequired(this.alternativaCompensacaoCar.getQuantidadeCotas(), "Quantidade de hectares - Preenchimento obrigatório");
        if (!validacaoUtil.isValid()) {
            return false;
        }
        if (carCompensacao == null) {
            facesUtil.addErrorMessage(null, "Este CAR Não existe.");
            return false;
        }
        if (!validaAlternativaCompensacaoTCRLC(carCompensacao)) {
            return false;
        }
        return true;
    }

    private boolean validaSePossuiPedidoParaMesmoTituloDeCotasEBioma(TcraeCar tcraeCar, Bioma bioma) {
        MovimentacaoCompensacao movimentacaoCompensacao =
                movimentacaoCompensacaoBO.findMovimentacaoPedidoPendenteByTcraeCARAndCarDestinoAndTipoAndBiomaAndSituacaoAndRazao(
                        tcraeCar,
                        model,
                        bioma,
                        TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);

        return movimentacaoCompensacao != null;
    }

    private void criarAlternativaCompensacao(CAR carCompensacao) {
        alternativaCompensacaoCar.setCarCompensacao(carCompensacao);
        alternativaCompensacaoCar.setCAR(this.model);
        alternativaCompensacaoCar.setTipoAlternativaCompensacaoCar(tipoAlternativaCompensacaoCar);
        alternativaCompensacaoCar.setTipoTemporariedadeTCRAE(temporariedadeCarCompesadoTCRAE);
        alternativaCompensacaoCar.setDuracao(getDuracaoTemporariedadeCarCompensadoTCRAE());
    }

    private void resetarCamposCompensacao() {
        alternativaCompensacaoCar = new AlternativaCompensacaoCar();
        numeroCar = "";
        temporariedadeCarCompesadoTCRAE = null;
        duracaoTemporariedadeCarCompensadoTCRAE = null;
        numeroTermoTransferenciaOuTituloCotas = null;
    }

    public void addAlternativaCompensacao() {
        try {
            if (!validarPreencimentoAlternativaCompensacao()) return;

            if (!TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE.
                    equals(tipoAlternativaCompensacaoCar)) {
                CAR carCompensacao = null;

                carCompensacao = carBO.findByNumero(numeroCar);

                if (!validarAddAlternativaCompensacao(carCompensacao)) return;

                criarAlternativaCompensacao(carCompensacao);

                alternativaCompensacaoCar = alternativaCompensacaoCarBO.save(alternativaCompensacaoCar);
                criaMovimentacaoAlternativaCompensacao(alternativaCompensacaoCar);
                alternativasCompensacaoCar.add(alternativaCompensacaoCar);
            } else {
                addAlternativaCompensacaoCRAE();
            }
            resetarCamposCompensacao();
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addMessage(e);
        }
    }

    public void addAlternativaCompensacaoCRAE() {
        try {
            if (!validarAlternativaCompensacaoTCRAE()) return;

            if (isTituloDeCotas) {
                carregaTituloCotas(numeroTermoTransferenciaOuTituloCotas);
                criarAlternativaCompensacao(tcraeCarCompensacao.getCar());
                alternativasCompensacaoCar.add(
                        carBO.criarMovimentacoesCompensacaoTCRAE(numeroTermoTransferenciaOuTituloCotas, this.alternativaCompensacaoCar));
            } else {
                carregaTransferencia(numeroTermoTransferenciaOuTituloCotas);
                criarAlternativaCompensacao(transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getTcraeCar().getCar());
                alternativasCompensacaoCar.add(
                        carBO.criarMovimentacoesCompensacaoTransferencia(transferenciaCotasTCRAE, this.alternativaCompensacaoCar));
            }
        } catch (MovimentacaoCompensacaoException e) {
            e.printStackTrace();
            facesUtil.addWarningMessage(null, e.getMessage());
            if (e.getCause() instanceof SGIWarnException) {
                facesUtil.addWarningMessage(null, e.getCause().getMessage());
            }
        }
    }

    private void carregaTituloCotas(String numeroTermoTransferenciaOuTituloCotas) {
        if (numeroTermoTransferenciaOuTituloCotas != null) {
            tcraeCarCompensacao = tcraeCarBO.findTcraeCarByNumeroRelatorio(numeroTermoTransferenciaOuTituloCotas);
        }
    }

    private void carregaTransferencia(String numero) {
        if (numero != null) {
            transferenciaCotasTCRAE = transferenciaCotasBO.findByNumeroTermo(numero);
        }
    }

    private boolean validaSePedidoEhTCRAE() {
        return !StringUtils.isEmpty(numeroTermoTransferenciaOuTituloCotas) && StringUtils.isEmpty(numeroCar);
    }

    private boolean validaAlternativaCompensacaoTCRLC(CAR carDoador) {
        try {
            return movimentacaoCompensacaoBO.validaAlternativaCompensacaoTCRLC(model, carDoador, alternativaCompensacaoCar.getQuantidadeCotas());
        } catch (AlternativaCompensacaoInvalidaException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private boolean validaAdicionarAlternativaCompensacao(TcraeCar tcraeCar) {
        try {
            carBO.validaAdicionarAlternativaCompensacao(new ValidacaoCompensacao(tcraeCar, tipoAlternativaCompensacaoCar,
                    alternativaCompensacaoCar, alternativasCompensacaoCar, temporariedadeCarCompesadoTCRAE));
            return true;
        } catch (SGIWarnException e) {
            facesUtil.addWarningMessage(null, e.getMessage());
            e.printStackTrace();
            return false;
        } catch (SGIErrorException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private void criaMovimentacaoAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        carBO.criaMovimentacaoAlternativaCompensacao(alternativaCompensacaoCar);
    }

    public void deleteAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) throws Exception {
        if (alternativaCompensacaoCar != null && alternativasCompensacaoCar.contains(alternativaCompensacaoCar)) {
            try {
                MovimentacaoCompensacao movimentacaopedido = carBO.validaRemocaoAlternativaCompensacao(alternativaCompensacaoCar);
                switch (alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar()) {
                    case TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO:
                    case DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO:
                        carBO.removeMovimentacao(movimentacaopedido);
                        break;
                    case AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE:
                        removeMovimentacaoAlternativaTipoCRAE(movimentacaopedido);
                        break;
                }
                alternativasCompensacaoCar.remove(alternativaCompensacaoCar);
                carBO.removeAlternativaCompensacao(alternativaCompensacaoCar);


            } catch (SGIException e) {
                e.printStackTrace();
                facesUtil.addMessage(e);
            }
        }
    }

    private void removeMovimentacaoAlternativaTipoCRAE(MovimentacaoCompensacao movimentacaopedido) throws Exception {
        TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao = null;
        if (ObjectUtil.allNotNull(movimentacaopedido)) {
            transacaoMovimentacaoCompensacao = movimentacaopedido.getTransacaoMovimentacaoCompensacao();
        }

        if (ObjectUtil.allNotNull(transacaoMovimentacaoCompensacao)) {
            for (MovimentacaoCompensacao movimentacaoCompensacao : carBO.getMovimentacoesCompensacoesByTransacao(transacaoMovimentacaoCompensacao)) {
                movimentacoesDoacaoTCRAE.remove(movimentacaoCompensacao);
            }
        }
        carBO.removeMovimentacoesByTransacao(transacaoMovimentacaoCompensacao);
        carBO.removeTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);
    }

    public void validaCertificadoCar() {
        try {
            if (model == null) {
                this.facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
                return;
            }

            if (!SituacaoCar.INSCRITO.equals(model.getSituacaoCar())) {
                this.facesUtil.addErrorMessage(null, "Somente cadastros com situação Inscrito podem imprimir o certificado de inscrição.");
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void imprimirCertificadoCar(Integer id) {
        this.model = carBO.findById(CAR.class, id);
        setupModel();
        imprimirCertificadoRegularidadeCar();
    }

    public void imprimirCertificadoCar() {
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
            params.put("MSG_PENDENCIA_PRADA_APP", this.getMsgPendenciaPradaApp());
            params.put("MSG_PENDENCIA_PRADA_RL", this.getMsgPendenciaPradaRl());
            params.put("MSG_PENDENCIA_COMPENSACAO", this.getMsgPendenciaAlternativaCompensacaoRL());
            params.put("MSG_EXCEDENTE_VEGETACAO_NATIVA", this.getMsgExcedenteVegetacaoRemanescente());
            params.put("secretaria", secretariaBO.getSecretaria());

            String report = reportUtil.getCaminhoArquivo() + "/" + "certificadoInscricaoCARMS.jasper";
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


    public void validaCertificadoRegularidadeCar() {
        try {
            if (model == null) {
                this.facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
                return;
            }

            if (!SituacaoCar.APROVADO.equals(model.getSituacaoCar())) {
                this.facesUtil.addErrorMessage(null, "Somente cadastros com situação Aprovado podem imprimir o certificado de Regularidade.");
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void imprimirCertificadoRegularidadeCar() {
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
            params.put("POSSUI_PRADA", this.possuiPrada());
            params.put("POSSUI_AREA_CRAE", this.possuiTCRAE());
            params.put("POSSUI_ALTERNATIVA_COTAS", this.possuiAlternativaCompensacaoCotas());
            params.put("POSSUI_ALTERNATIVA_DOACAO", this.possuiAlternativaCompensacaoDoacao());
            params.put("secretaria", secretariaBO.getSecretaria());

            String report = reportUtil.getCaminhoArquivo() + "/" + "certificadoRegularidadeCARMS.jasper";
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

    public Boolean possuiPrada() {
        return !carBO.findPradeCarByCar(this.model).isEmpty();
    }

    public Boolean possuiTCRAE() {
//		return areaImovelBO.findByCarEClasse(this.model, EnumSet.of(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE)).isEmpty();
        return false;
    }

    public boolean possuiCompensacoes() {
        return !CollectionUtils.isEmpty(this.model.getAlternativasCompensacaoCar()) || (ObjectUtil.allNotNull(this.regularizacaoPassivoRL, this.regularizacaoPassivoRL.getCompensacao()) && this.regularizacaoPassivoRL.getCompensacao());
    }

    public Boolean possuiAlternativaCompensacaoCotas() {
        return !carBO.findAlternativaCompensacaoByCarAndTipo(this.model,
                TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE).isEmpty();
    }

    public Boolean possuiAlternativaCompensacaoDoacao() {
        return !carBO.findAlternativaCompensacaoByCarAndTipo(this.model,
                TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO).isEmpty();
    }

    public String getMsgPendenciaPradaApp() {
        if (model.getRegularizacaoPassivoApp() != null) {
            if (verificaPossuiPendenciaPradaAPP()) {
                if (model.getRegularizacaoPassivoApp().getPendenciaPradaAPP()) {
                    if (regeneracaoVegetacaoNativaIsTrue() && !recomposicaoIsTrue()) {
                        return "Apresentar PRADA para recuperação de Passivos de área de Preservação Permanente em até "
                                + XContext.VariableModule.getVariableByName("PRAZO.PRADA.REGENERACAO") + " meses, contados a partir da data de inscrição.";
                    }

                    if (recomposicaoIsTrue()) {
                        return "Apresentar PRADA para recuperação de Passivos de área de Preservação Permanente em até "
                                + XContext.VariableModule.getVariableByName("PRAZO.PRADA.RECOMPOSICAO") + " meses, contados a partir da data de inscrição.";
                    }
                }
            }
        }
        return "";
    }

    private Boolean recomposicaoIsTrue() {
        return model.getRegularizacaoPassivoApp().getRecomposicao() != null
                && model.getRegularizacaoPassivoApp().getRecomposicao();
    }

    private Boolean regeneracaoVegetacaoNativaIsTrue() {
        return model.getRegularizacaoPassivoApp().getRegeracaoVegetacaoNativa() != null
                && model.getRegularizacaoPassivoApp().getRegeracaoVegetacaoNativa();
    }

    private boolean verificaPossuiPendenciaPradaAPP() {
        return model.getRegularizacaoPassivoApp() != null
                && model.getRegularizacaoPassivoApp().getPendenciaPradaAPP() != null;
    }

    public String getMsgPendenciaPradaRl() {
        if (model.getRegularizacaoPassivoRL() != null) {
            if (possuiPendenciaPradaReservaLegal()
                    && !pendenciaAlternativaCompensacaoRL()) {
                if (reservaLegalRegeneracaoVegetacaoNativaIsTrue()
                        && !passivoRLRecomposicaoIsTrue()) {
                    return "Apresentar PRADA para regularização de Passivos de Reserva Legal em até "
                            + XContext.VariableModule
                            .getVariableByName("PRAZO.PRADA.REGENERACAO")
                            + " meses, contados a partir da data de inscrição.";
                }

                if (passivoRLRecomposicaoIsTrue()) {
                    return "Apresentar PRADA para regularização de Passivos de Reserva Legal em até "
                            + XContext.VariableModule
                            .getVariableByName("PRAZO.PRADA.RECOMPOSICAO")
                            + " meses, contados a partir da data de inscrição.";
                }
            }
        }
        return "";
    }

    private Boolean passivoRLRecomposicaoIsTrue() {
        return model.getRegularizacaoPassivoRL().getRecomposicao() != null
                && model.getRegularizacaoPassivoRL().getRecomposicao();
    }

    private Boolean reservaLegalRegeneracaoVegetacaoNativaIsTrue() {
        return model.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa() != null
                && model.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa();
    }

    private Boolean pendenciaAlternativaCompensacaoRL() {
        return model.getRegularizacaoPassivoRL().getPendenciaAlternativaCompensacaoRL() != null
                && model.getRegularizacaoPassivoRL().getPendenciaAlternativaCompensacaoRL();
    }

    private boolean possuiPendenciaPradaReservaLegal() {
        return model.getRegularizacaoPassivoRL().getPendenciaPradaRL() != null
                && model.getRegularizacaoPassivoRL().getPendenciaPradaRL();
    }

    public String getMsgPendenciaAlternativaCompensacaoRL() {
        if (model.getRegularizacaoPassivoRL() != null) {
            if (possuiPendenciaPradaReservaLegal()
                    && pendenciaAlternativaCompensacaoRL()) {
                return "Apresentar PRADA e proposta de Compensasão para regularização de Passivos de Reserva Legal em até "
                        + XContext.VariableModule
                        .getVariableByName("PRAZO.COMPENSACAO")
                        + " meses, contados a partir da data de inscrição.";
            }
            if (!possuiPendenciaPradaReservaLegal()
                    && pendenciaAlternativaCompensacaoRL()) {
                return "Apresentar a proposta de Compensasão para regularização de Passivos de Reserva Legal em até "
                        + XContext.VariableModule
                        .getVariableByName("PRAZO.COMPENSACAO")
                        + " meses, contados a partir da data de inscrição";
            }
        }
        return "";
    }

    public String getMsgExcedenteVegetacaoRemanescente() {
        ArrayList<AreaImovel> areasCRAE = new ArrayList<AreaImovel>(); //this.areaImovelBO.findByCarEClasse(this.model, EnumSet.of(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE)));
        if (!areasCRAE.isEmpty()) {
            Double cotas = 0d;
            for (AreaImovel ae : areasCRAE) {
                cotas += ae.getArea();
            }
            String cotasFormatadas = new DecimalFormat("#.0000").format(cotas);
            return "Este imóvel solicitou a constituição de um Título de Cotas de Reserva Ambiental Estadual contemplando " + cotasFormatadas + " cotas";
        }

        return "";
    }

    public String getPrazoAlternativaAPP() {
        try {
            return carBO.getPrazoAlternativaAPP(model);
        } catch (Exception e) {
            log.debug(e);
        }
        return "";
    }

    public String getPrazoAlternativaRL() {
        try {
            return carBO.getPrazoAlternativaRL(model);
        } catch (Exception e) {
            log.debug(e);
        }
        return "";
    }

    public String getDescricaoAlternativaRL() {
        if (this.model.getRegularizacaoPassivoRL() != null) {
            if (this.model.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa() && !this.model.getRegularizacaoPassivoRL().getRecomposicao()
                    && !this.model.getRegularizacaoPassivoRL().getCompensacao()) {
                return "o PROJETO DE RECUPERação DE área DEGRADADA OU ALTERADA (PRADA)";
            }

            if (this.model.getRegularizacaoPassivoRL().getRecomposicao() && !this.model.getRegularizacaoPassivoRL().getCompensacao()) {
                return "o PROJETO DE RECUPERação DE área DEGRADADA OU ALTERADA (PRADA)";
            }

            if (this.model.getRegularizacaoPassivoRL().getCompensacao()) {
                if (!this.model.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa() && !this.model.getRegularizacaoPassivoRL().getRecomposicao()) {
                    return "a PROPOSTA DE Compensasão DE RESERVA LEGAL";
                } else {
                    return "o PROJETO DE RECUPERação DE área DEGRADADA OU ALTERADA (PRADA) e a PROPOSTA DE Compensasão DE RESERVA LEGAL";
                }
            }

        }

        return "";
    }

    public void reseteNumeroCar() {
        numeroCar = null;
        alternativaCompensacaoCar = new AlternativaCompensacaoCar();
    }

    public void uploadArquivoResponsavelTecnico(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.responsavelTecnico != null) {
                String path = uploadMB.doUpload(event);
                responsavelTecnico.setArquivoComprovante(path);
            }
        }
    }

    public String getPosse() {
        return posse;
    }

    public void setPosse(String posse) {
        this.posse = posse;
    }

    public Imovel getImovel() {
        return model.getImovel();
    }

    public void setImovel(Imovel imovel) {
        model.setImovel(imovel);
    }

    public ProcessoAdministrativoParticipe getResponsavelTecnico() {
        return responsavelTecnico;
    }

    public void setResponsavelTecnico(ProcessoAdministrativoParticipe responsavelTecnico) {
        this.responsavelTecnico = responsavelTecnico;
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public String getOrgaoExpeditor() {
        return orgaoExpeditor;
    }

    public void setOrgaoExpeditor(String orgaoExpeditor) {
        this.orgaoExpeditor = orgaoExpeditor;
    }

    public DocumentoReservaLegalAprovada getDocumentoReservaLegalAprovada() {
        return documentoReservaLegalAprovada;
    }

    public void setDocumentoReservaLegalAprovada(DocumentoReservaLegalAprovada documentoReservaLegalAprovada) {
        this.documentoReservaLegalAprovada = documentoReservaLegalAprovada;
    }

    public List<DocumentoReservaLegalAprovada> getDocumentosReservaLegalAprovada() {
        return documentosReservaLegalAprovada;
    }

    public void setDocumentosReservaLegalAprovada(List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovada) {
        this.documentosReservaLegalAprovada = documentosReservaLegalAprovada;
    }

    public String getPROP() {
        return PERFIL_REQUERENTE;
    }

    public String getPROC() {
        return PERFIL_PROCURADOR;
    }

    public String getIMASUL() {
        return ORGAO_IMASUL;
    }

    public String getOUTRO() {
        return ORGAO_OUTRO;
    }

    public DocumentoPropriedadeImovel getDocumentoPropriedadeImovel() {
        return documentoPropriedadeImovel;
    }

    public void setDocumentoPropriedadeImovel(DocumentoPropriedadeImovel documentoPropriedadeImovel) {
        this.documentoPropriedadeImovel = documentoPropriedadeImovel;
    }

    public TipoRelacaoPosse getTipoRelacaoPosse() {
        return tipoRelacaoPosse;
    }

    public void setTipoRelacaoPosse(TipoRelacaoPosse tipoRelacaoPosse) {
        this.tipoRelacaoPosse = tipoRelacaoPosse;
    }

    public DocumentoPropriedadePessoa getDocumentoPropriedadePessoa() {
        return documentoPropriedadePessoa;
    }

    public void setDocumentoPropriedadePessoa(DocumentoPropriedadePessoa documentoPropriedadePessoa) {
        this.documentoPropriedadePessoa = documentoPropriedadePessoa;
    }

    public List<DocumentoPropriedadePessoa> getListDocumentoPropriedadePessoa() {
        return listDocumentoPropriedadePessoa;
    }

    public void setListDocumentoPropriedadePessoa(List<DocumentoPropriedadePessoa> listDocumentoPropriedadePessoa) {
        this.listDocumentoPropriedadePessoa = listDocumentoPropriedadePessoa;
    }

    public List<DocumentoPropriedadeImovel> getListDocumentoPropriedadeImovel() {
        return listDocumentoPropriedadeImovel;
    }

    public void setListDocumentoPropriedadeImovel(List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel) {
        this.listDocumentoPropriedadeImovel = listDocumentoPropriedadeImovel;
    }

    public Estado getCartorioEstado() {
        return cartorioEstado;
    }

    public void setCartorioEstado(Estado cartorioEstado) {
        this.cartorioEstado = cartorioEstado;
    }

    @Override
    public void loadLazyList() throws Exception {
        lazyList = new BaseLazyDataModel<CAR>() {
            /**
             *
             */
            private static final long serialVersionUID = 1L;

            @Override
            public List<CAR> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
                if (!security.getProfile().equals(TipoPessoa.TECNICO)) {
                    datasource = list = carBO.findByPessoa(security.getLoggedIn(),
                            new DefaultPaging(startingAt, maxPerPage));
                    if (getRowCount() == 0) {
                        setRowCount(Integer.valueOf(carBO.countByPessoa(security.getLoggedIn())));
                    }
                } else {
                    datasource = null;
                }

                setPageSize(maxPerPage);
                return datasource;
            }
        };
    }

    public List<CAR> getListDiferenteDeSituacaoIncompleto() {
        try {
            if (list == null) {
                list = carBO.findAllDiferenteDeSituacao(EnumSet.of(SituacaoCar.INCOMPLETO, SituacaoCar.EM_RETIFICACAO));
            }
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return list;
    }

    public int getTabDadosGerais() {
        return TAB_DADOSGERAIS;
    }

    public int getTabDocumentacao() {
        return TAB_DOCUMENTACAO;
    }

    public int getTabGeorreferenciamento() {
        return TAB_GEORREFERENCIAMENTO;
    }

    public int getTabRegularizacaopassivo() {
        return TAB_REGULARIZACAOPASSIVO;
    }

    public int getTabAreasDoImovel() {
        return TAB_AREASDOIMOVEL;
    }


    public int getTabResumo() {
        return TAB_RESUMO;
    }

    public DocumentoPropriedadeImovel getSelectedDocumentoPropriedadeImovel() {
        return selectedDocumentoPropriedadeImovel;
    }

    public void setSelectedDocumentoPropriedadeImovel(DocumentoPropriedadeImovel selectedDocumentoPropriedadeImovel) {
        this.selectedDocumentoPropriedadeImovel = selectedDocumentoPropriedadeImovel;
    }

    public UploadedFile getArquivoGeorreferenciamento() {
        return arquivoGeorreferenciamento;
    }

    public void setArquivoGeorreferenciamento(UploadedFile arquivoGeorreferenciamento) {
        this.arquivoGeorreferenciamento = arquivoGeorreferenciamento;
    }

    @Override
    public String delete() {
        try {
            model.setPessoaExclusao(security.getLoggedIn());
            model.setDataExclusao(new Date());
            carBO.delete(model);
        } catch (SGIException e) {
            this.facesUtil.addErrorMessage(null, e.getMessage());
            return viewDefault();
        } catch (EJBException e) {
            RollbackException re = (RollbackException) e.getCause();
            if (re != null) {
                this.facesUtil.addErrorMessage(null, "Não foi possível excluir o registro selecionado. A associação com algum outro cadastro pode estar impedindo a realização desta ação.");
            } else {
                this.facesUtil.addErrorMessage(null, e.getMessage());
            }
            return viewDefault();
        }

        model = null;

        FacesUtil.getFlash().setKeepMessages(true);
        this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
        return viewDefaultRedirect();
    }

    public TituloCotaReservaLegal getTituloCotaReservaLegal() {
        return tituloCotaReservaLegal;
    }

    public void setTituloCotaReservaLegal(TituloCotaReservaLegal tituloCotaReservaLegal) {
        this.tituloCotaReservaLegal = tituloCotaReservaLegal;
    }

    public DocumentoComprobatorioCar getDocumentoComprobatorioCar() {
        return documentoComprobatorioCar;
    }

    public void setDocumentoComprobatorioCar(DocumentoComprobatorioCar documentoComprobatorioCar) {
        this.documentoComprobatorioCar = documentoComprobatorioCar;
    }

    public List<DocumentoComprobatorioCar> getListDocumentoComprobatorioCar() {
        return listDocumentoComprobatorioCar;
    }

    public void setListDocumentoComprobatorioCar(List<DocumentoComprobatorioCar> listDocumentoComprobatorioCar) {
        this.listDocumentoComprobatorioCar = listDocumentoComprobatorioCar;
    }

    public AlternativaCompensacaoCar getAlternativaCompensacaoCar() {
        return alternativaCompensacaoCar;
    }

    public void setAlternativaCompensacaoCar(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        this.alternativaCompensacaoCar = alternativaCompensacaoCar;
    }

    public PassivoInfracaoCar getPassivoInfracaoCar() {
        return passivoInfracaoCar;
    }

    public void setPassivoInfracaoCar(PassivoInfracaoCar passivoInfracaoCar) {
        this.passivoInfracaoCar = passivoInfracaoCar;
    }

    public List<PassivoInfracaoCar> getListPassivoInfracaoCar() {
        return listPassivoInfracaoCar;
    }

    public void setListPassivoInfracaoCar(List<PassivoInfracaoCar> listPassivoInfracaoCar) {
        this.listPassivoInfracaoCar = listPassivoInfracaoCar;
    }

    public PradeCar getPradeCar() {
        return pradeCar;
    }

    public void setPradeCar(PradeCar pradeCar) {
        this.pradeCar = pradeCar;
    }

    public List<PradeCar> getListPradeCar() {
        return listPradeCar;
    }

    public void setListPradeCar(List<PradeCar> listPradeCar) {
        this.listPradeCar = listPradeCar;
    }

    public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCar() {
        return alternativasCompensacaoCar;
    }

    public void setAlternativasCompensacaoCar(List<AlternativaCompensacaoCar> alternativasCompensacaoCar) {
        this.alternativasCompensacaoCar = alternativasCompensacaoCar;
    }

    public String getNumeroCar() {
        return numeroCar;
    }

    public void setNumeroCar(String numeroCar) {
        this.numeroCar = numeroCar;
    }

    public String getNumeroTermoTransferenciaOuTituloCotas() {
        return numeroTermoTransferenciaOuTituloCotas;
    }

    public void setNumeroTermoTransferenciaOuTituloCotas(String numeroTermoTransferenciaOuTituloCotas) {
        this.numeroTermoTransferenciaOuTituloCotas = numeroTermoTransferenciaOuTituloCotas;
    }

    public boolean deveInformarCarCompensacao() {
        return this.tipoAlternativaCompensacaoCar != null
                && (this.tipoAlternativaCompensacaoCar.equals(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE)
                || (this.tipoAlternativaCompensacaoCar.equals(TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO)));
    }

    public boolean getTamanhoArea() {
        if (this.tipoAlternativaCompensacaoCar != null
                && this.tipoAlternativaCompensacaoCar.equals(TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO))
            return true;
        else
            return false;
    }

    public boolean getUnidadeConservacaoCompensacao() {
        if (this.tipoAlternativaCompensacaoCar != null
                && this.tipoAlternativaCompensacaoCar.equals(TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO))
            return true;
        else
            return false;
    }

    public boolean getCertidaoHabilitacao() {
        if (this.tipoAlternativaCompensacaoCar != null
                && this.tipoAlternativaCompensacaoCar.equals(TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO))
            return true;
        else
            return false;
    }

    public Double getAreaReservaLegalExigidaLei() {
        return carBO.getAreaReservaLegalExigidaLei(this.model.getImovel());
    }

    public Double getTotalAreaReservaLegalAprovada() {
        return carBO.getTotalAreaReservaLegalAprovada(this.model);
    }

    public Double getTotalAreaReservaLegalPosposta() {
        return carBO.getTotalAreaReservaLegalPosposta(this.model);
    }

    public Boolean getDeveCalcularDeficitReservaLegal() {
        return ObjectUtil.containsValue(model.getRegularizacaoPassivoRL(), "possuiPassivoRL", true);
    }

    public Double getDeficitReservaLegal() {
        return carBO.getDeficitReservaLegal(this.model);
    }

    @Override
    public String viewDetail() {
        String retorno = super.viewDetail();
        if (retorno == null) {
            return null;
        }
        carSchedule.atualizaSituacaoPendenciaCompensacao();

        setListHistoricoBlockchainCarInscricao(carBO.recuperaHistoricoBlockchainCarInscricao(model.getId()));
        setListHistoricoBlockchainCarAnaliseTecnica(carBO.recuperaHistoricoBlockchainCarAnaliseTecnica(model.getId()));
        setUrlBlockchainQRCode(HostClient.HOST_URL_BLOCKCHAIN + "qrcode?offchain_hash=");

        model = carBO.findById(CAR.class, model.getId());
        montaIdsEmpreendimento();

        Boolean ehParticipe = false;

        if (StringUtils.isEmpty(retorno)) {
            return null;
        }

        try {

            listDocumentoTecnicoCars.clear();
            listDocumentoTecnicoCars = carBO.getDocumentoTecnicoCars(model);

            areasImovel.clear();

            listDocumentoPropriedadeImovel.clear();
            listDocumentoPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis(model);

            listTcraeCar = tcraeCarBO.findAllByCARAndDiferenteDeSituacoes(model, EnumSet.of(SituacaoTcraeCar.CANCELADO, SituacaoTcraeCar.RECUSADO, SituacaoTcraeCar.EXCLUIDO));

            if (this.model.getPossuiTituloCotaReservaLegal() != null && this.model.getPossuiTituloCotaReservaLegal()) {
                this.tituloCotaReservaLegal = carBO.getTituloCotaReservaLegal(this.model);
            }

            viewParticipesDetail();
            responsavelTecnico = new ProcessoAdministrativoParticipe();

            for (ProcessoAdministrativoParticipe pap : listParticipantes) {
                if (pap.isResponsavelTecnico()) {
                    responsavelTecnico = pap;
                }

                if (pap.getPapel().getNome().toLowerCase().contains("requerente")) {
                    if (model.getPessoaCadastrante().equals(pap.getPessoa())) {
                        setPosse(PERFIL_REQUERENTE);
                        ehParticipe = true;
                    }
                }

                if (pap.getPapel().getNome().toLowerCase().contains("procurador")) {
                    if (model.getPessoaCadastrante().equals(pap.getPessoa())) {
                        setPosse(PERFIL_PROCURADOR);
                        ehParticipe = true;
                    }
                }
            }

            //o cadastrante Não esta na lista de participe
            if (!ehParticipe) {
                setPosse(PERFIL_PROCURADOR);
            }

            listDocumentoComprobatorioCar.clear();
            listDocumentoComprobatorioCar = carBO.getDocumentosComprobatoriosCar(model);

            listPassivoInfracaoCar.clear();
            listPassivoInfracaoCar = carBO.getPassivoInfracoesCar(model);

            documentosReservaLegalAprovada.clear();
            documentosReservaLegalAprovada = carBO.getDocumentoReservaLegalAprovadas(model);

            if (alternativasCompensacaoCar != null) {
                alternativasCompensacaoCar.clear();
            }

            listPradeCar.clear();
            listPradeCar = carBO.getPradesCar(model);

            listProcessoReservaLegalAndamento.clear();
            listProcessoReservaLegalAndamento = carBO.getProcessosReservaLegalAndamentoCAR(this.model);

            this.boleto = carBO.getBoleto(this.model);

            listProcessoAdministrativoDocumentos.clear();
            listProcessoAdministrativoDocumentos = processoAdministrativoBO.getProcessoAdministrativoDocumentos(model);

            carregaMovimentacoes();

            mapParticipesDocumento.clear();

            setupMapParticipesDocumento();

            this.listProcessoAdministrativoAnaliseTecnica = getListProcessoAdministrativoDocumentoAnaliseTecnica();

            listProcessoAdministrativoDocumentos.removeAll(listProcessoAdministrativoAnaliseTecnica);

            listProcessoAdministrativoDocumentos = filterDocumentosRepetidos();

            verificaSeExisteDocumentacaoPendente();

            alternativasCompensacaoCar = carBO.getAlternativasCompensacaoCarComTransacao(this.model);

            listOficioPendencia.clear();
            setListOficioPendencia(oficioPendenciaBO.
                    findAllByProcessoAdministrativoDiferenteSituacao(this.model, EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.CANCELADO)));

            notificacoesPendencia.clear();
            for (ProcessoAdministrativoPendencia pendencia : processoAdministrativoBO.getPendenciasByProcesso(model)) {
                if (pendencia.getOficio() == null) {
                    notificacoesPendencia.add(pendencia);
                }
            }

            notificacoesPendenciaResolvidas.clear();
            for (ProcessoAdministrativoPendencia pendencia : processoAdministrativoBO.getPendenciasByProcessoResolvidas(model)) {
                if (pendencia.getOficio() == null) {
                    notificacoesPendenciaResolvidas.add(pendencia);
                }
            }

            this.dispensaDocumento = carBO.getDispensaDocumentos(model);
            setListComprovanteDispensaDocumentos(new ArrayList<ComprovanteDispensaDocumento>());
            if (dispensaDocumento != null) {
                setListComprovanteDispensaDocumentos(dispensaDocumentoBO.getComprovanteDispensaDocumentos(dispensaDocumento));
            }

            listPareceres.clear();
            listPareceres = processoAdministrativoBO.getParecerProcessoAdministrativos(model);

            carsRetificados = carBO.getCarsRetificado(model);
            if (model.getReciboCarNacional() != null && model.getId() != null) {
                retornoSicar = carBO.getCodigoMascaraImovel(model);

            }
            retornoSicar = carBO.getRetornoSicar(model);

            processosViewDetail = findListProcessoLicenciamentoByCar();

            atualizarListaShapes();

        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return retorno;
    }

    public void verificaSeExisteDocumentacaoPendente() {
        this.existeDocumentacaoPendenteParticipe = !processoAdministrativoParticipeBO.getParticipesDocumentacaoPendenteByProcessoAdministrativo(
                listParticipantes,
                model.getPessoaCadastrante())
                .isEmpty();
    }

    public String viewParticipesDetail() {
        listParticipantes.clear();
        listParticipantes = processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model);

        return "opcoes/participes?faces-redirect=true";
    }

    public Papel getPapelCadastrante() {
        return papelBO.getProcurador();
    }

    public Double getValorAreaCar(ClasseAreaImovel classe) {
        if (classe != null) {
            Double areaClasse = areaImovelBO.getAreaByCar(this.model, EnumSet.of(classe));
            if (areaClasse != null) {
                areasImovel.put(classe, areaClasse);
            } else {
                return 0.0;
            }
        }
        return areasImovel.get(classe);

    }

    public Double getAreaImovel(ClasseAreaImovel classe) {
        if (classe != null) {
            if (!areasImovel.containsKey(classe)) {
                Double area = areaImovelBO.getSomaAreaByCarEClasse(this.model, EnumSet.of(classe));
                if (area != null && area > 0.0d) {
                    areasImovel.put(classe, area);
                } else {
                    return 0.0d;
                }
            }
            return areasImovel.get(classe);
        } else {
            return 0.0d;
        }
    }

    public Double getAreaTotalApp() {
        return this.model.getAreaTotalApp();
    }

    public String getValorFromClasse(Integer codigo) {
        return ClasseAreaImovel.findByCodigo(codigo).getValor();
    }

    public boolean hasShape() {
        try {
            if (model.getArquivoGeorreferenciamento() != null) {
                FileSystemUtil.getFileFromURL(model.getArquivoGeorreferenciamento());
                return true;
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Não foi possível carregar seu arquivo shape, ele pode ter sido substituído e Não ter sido processado. "
                    + "é necessário anexá-lo novamente antes de um novo processamento.");
        }
        return false;
    }

    public boolean isShapeProcessado() {

        if (model == null) {
            return false;
        }

        if (!model.isPersistent() && validarShapeFile) {
            return !StringUtils.isEmpty(model.getArquivoGeorreferenciamento());
        }

        EtapaGeorreferenciamentoCAR etapaGeo = carBO.getEtapaGeorreferenciamento(model);
        return etapaGeo != null
                && etapaGeo.getProcessouPre()
                && etapaGeo.getProcessouAreas();
    }

    public boolean getAreaRestauracaoPropostaReservaLegal() {
        List<AreaImovel> list = areaImovelBO.findByCarEClasse(this.model,
                EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR));
        return list.isEmpty() ? false : true;
    }

    public String getBiomas() {
        StringBuffer biomas = new StringBuffer();
        List<ImovelBioma> listBiomas = imovelBO.getImovelBiomas(getImovel());

        if (CollectionUtils.isEmpty(listBiomas)) {
            listBiomas = getImovel().getImovelBiomas();
        }
        int index = listBiomas.size() - 1;
        for (int i = 0; i <= index; i++) {
            biomas.append(listBiomas.get(i).getBioma().getDescricao());
            if (i < index) {
                biomas.append(", ");
            }
        }
        if (biomas.toString().isEmpty()) {
            return "--";
        } else {
            return biomas.toString();
        }
    }

    public String getMunicipios() {
        StringBuffer municipios = new StringBuffer();

        List<ImovelMunicipio> listMuncipios = new ArrayList<ImovelMunicipio>();
        if (getImovel().isPersistent()) {
            listMuncipios = imovelBO.getImovelMunicipios(getImovel());
        } else {
            listMuncipios = getImovel().getImovelMunicipios();
        }

        int index = listMuncipios.size() - 1;
        for (int i = 0; i <= index; i++) {
            municipios.append(listMuncipios.get(i).getNomeEModulosFiscais());
            if (i < index) {
                municipios.append(", ");
            }
        }
        if (municipios.toString().isEmpty()) {
            return "--";
        } else {
            return municipios.toString();
        }
    }

    public TermoAjusteConduta getTermoAjusteConduta() {
        return termoAjusteConduta;
    }

    public void setTermoAjusteConduta(TermoAjusteConduta termoAjusteConduta) {
        this.termoAjusteConduta = termoAjusteConduta;
    }

    @Override
    public String lazySearch() {
        filters.put("ativo", true);
        if (!security.getProfile().equals(TipoPessoa.TECNICO)) {
            filters.put("participe", security.getLoggedIn());
        }
        return super.lazySearch();
    }

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void lazySearchList() throws Exception {
        if (!filters.isEmpty()) {
            filters.put("ativo", true);
            lazyList = new FilteredLazyDataModel(CAR.class, carBO, filters);
        }
    }

    public void addPessoa() {
        try {
            if (pessoaFisicaCadastro != null) {
                validacaoUtil.assertRequired(pessoaFisicaCadastro.getNome(), "Nome - Preenchimento obrigatório.", "dialogCadastroPessoa");
                validacaoUtil.assertRequired(pessoaFisicaCadastro.getCpf(), "CPF - Preenchimento obrigatório.", "dialogCadastroPessoa");
                validacaoUtil.assertRequired(pessoaFisicaCadastro.getEmail(), "E-mail - Preenchimento obrigatório.", "dialogCadastroPessoa");
                if (!validacaoUtil.isValid()) {
                    return;
                }
                this.getDocumentoPropriedadePessoa().setPessoa(pessoaFisicaCadastro);
                this.setPessoaFisicaCadastro(new PessoaFisica());
            }
        } catch (SGIException e) {
            facesUtil.addErrorMessage("dialogCadastroPessoa", e.getMessage());
        }
    }

    public void autoCompletePessoa() {
        if (this.getNumeroDocumentoPessoa() != null) {
            if (this.getNumeroDocumentoPessoa().length() == 14) {
                Pessoa pessoa = pessoaBO.findByDocumento(this.getNumeroDocumentoPessoa());
                if (pessoa == null) {
                    PrimefacesUtil.addCallbackParam("pessoanaoencontrada", true);
                    this.pessoaFisicaCadastro.setCpf(this.getNumeroDocumentoPessoa());
                    facesUtil.addWarningMessage("dialogCadastroPessoa", "Nenhum cadastro encontrado para o CPF informado.");
                } else if (pessoa instanceof PessoaFisica && !(pessoa.isTecnico())) {
                    this.getDocumentoPropriedadePessoa().setPessoa(pessoa);
                } else {
                    this.facesUtil.addWarningMessage(null, "A pessoa encontrada Não é válida.");
                }
            }
        } else {
            this.facesUtil.addWarningMessage(null, "Número do documento Não foi informado.");
        }
    }

    public void addProcessoReservaLegalAndamento() {
        validacaoUtil.assertRequired(processoReservaLegalAndamento.getTipoProcesso(), "Tipo do Processo - Preenchimento obrigatório.");
        validacaoUtil.assertRequired(processoReservaLegalAndamento.getNumero(), "Número do Processo - Preenchimento obrigatório.");
        if (!validacaoUtil.isValid()) {
            return;
        }

        processoReservaLegalAndamento.setCAR(model);
        processoReservaLegalAndamento = processoReservaLegalAprovadaBO.save(processoReservaLegalAndamento);
        listProcessoReservaLegalAndamento.add(processoReservaLegalAndamento);
        processoReservaLegalAndamento = new ProcessoReservaLegalAndamentoCAR();
    }

    public void deleteProcessoReservaLegal(ProcessoReservaLegalAndamentoCAR processoReservaLegalAprovada) {
        this.listProcessoReservaLegalAndamento.remove(processoReservaLegalAprovada);
        processoReservaLegalAprovadaBO.delete(processoReservaLegalAprovada);
    }

    public TipoAlternativaCompensacaoCar getTipoAlternativaCompensacaoCar() {
        return tipoAlternativaCompensacaoCar;
    }

    public void setTipoAlternativaCompensacaoCar(TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
        this.tipoAlternativaCompensacaoCar = tipoAlternativaCompensacaoCar;
    }

    public List<ProcessoAdministrativoParticipe> getListParticipantes() {
        return listParticipantes;
    }

    public void setListParticipantes(List<ProcessoAdministrativoParticipe> listParticipantes) {
        this.listParticipantes = listParticipantes;
    }

    public Double getAreaTotalReservaLegal() {
        return getAreaImovel(ClasseAreaImovel.RESERVA_LEGAL_AVERBADA)
                + getAreaImovel(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA)
                + getAreaImovel(ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR) + getSomaAlternativasCompensacao();
    }

    public Double getSomaAlternativasCompensacao() {
        return getAreaCompensadaUnidadeConservacao()
                // + getAreaCompensadaImovelMesmaTitularidade()
                // + getAreaCompensadaRegimeCondominio()
                // + getAreaArredondadaServidaoAmbientalReservaLegal()
                + getAreaCompensadaCRA();
    }

    public Double getAreaCompensadaUnidadeConservacao() {
        try {
            List<AlternativaCompensacaoCar> alternativasCompensacaoCar = carBO.findAreaCompensacaoByTipo(model,
                    TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO);
            Double area = 0.0000;

            if (!alternativasCompensacaoCar.isEmpty()) {
                for (AlternativaCompensacaoCar alternativa : alternativasCompensacaoCar) {
                    if (alternativa.getTamanhoArea() != null) {
                        area += alternativa.getTamanhoArea();
                    }
                }
            }

            return area;
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return null;
    }

    public Double getAreaCompensadaCRA() {
        try {
            List<AlternativaCompensacaoCar> alternativasCompensacaoCar = carBO.findAreaCompensacaoByTipo(model,
                    TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);

            carBO.carregaTransacoesByAlternativasCompensacoes(alternativasCompensacaoCar);

            Double area = 0.0000;

            if (!alternativasCompensacaoCar.isEmpty()) {
                for (AlternativaCompensacaoCar alternativa : alternativasCompensacaoCar) {
                    if ((alternativa.getTransacaoMovimentacaoCompensacao() == null || !SituacaoTransacaoMovimentacaoCompensacao.CANCELADA
                            .equals(alternativa.getTransacaoMovimentacaoCompensacao().getSituacaoTransacaoMovimentacaoCompensacao()))
                            && alternativa.getQuantidadeCotas() != null) {
                        area += (double) alternativa.getQuantidadeCotas();
                    }
                }
            }

            return area;
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return null;
    }

    public Double getCalculoReservaLegal() {
        try {
            double somaARL = areaImovelBO.getSomaAreaByCarEClasse(model, EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_AVERBADA));
            double aRLShapeSobreARLDocumento = model.getSobreposicaoAreaImovel() == null ? 0.0 : model.getSobreposicaoAreaImovel().getARLShapeSobreARLDocumento();

            if (aRLShapeSobreARLDocumento > 0.0) {
                facesUtil.addInfoMessage(null, "Foi identificado que o seu shape está " + "informando áreas de Reserva Legal aprovada que já constam no "
                        + "banco de dados do SISAMA. Para garantirmos a consistância de " + "dados, essas áreas foram substituídas pelas áreas recuperadas "
                        + "automaticamente da nossa base de dados. Confirme as áreas de " + "Reserva Legal recuperadas em Visualizar Mapa do imóvel.");

                somaARL -= aRLShapeSobreARLDocumento;
            }
            return somaARL;
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addMessage(e);
        }
        return null;
    }

    public Double getAreaPrpopostaReservaLegal() {
        try {
            Double areaRemanescente = 0.0d;
            Double areaRestauracao = 0.0d;
            if (model.isPersistent()) {
                areaRemanescente = areaImovelBO.getSomaAreaByCarEClasse(model, EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA));
                areaRestauracao = areaImovelBO.getSomaAreaByCarEClasse(model, EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR));
            } else {
                areaRemanescente = areasImovel.get(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA);
                areaRestauracao = areasImovel.get(ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR);
            }

            areaRemanescente = areaRemanescente != null ? areaRemanescente : 0.0;
            areaRestauracao = areaRestauracao != null ? areaRestauracao : 0.0;
            return (NumberUtil.format(areaRestauracao, 4) + NumberUtil.format(areaRemanescente, 4));
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addMessage(e);
        }
        return null;
    }

    public void addAreaTotalDoDocumentoNoImovel() {
        Double areaTotal = 0.0d;
        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : listDocumentoPropriedadeImovel) {
            areaTotal += documentoPropriedadeImovel.getAreaTotal();
        }
        this.getImovel().setAreaTotal(areaTotal);
        imovelBO.save(this.getImovel());
    }

    public Boolean getProcessaDocumentoReservalegal() {
        return processaDocumentoReservalegal;
    }

    public void setProcessaDocumentoReservalegal(Boolean processaDocumentoReservalegal) {
        this.processaDocumentoReservalegal = processaDocumentoReservalegal;
    }

    public Boolean getTituloDeCotas() {
        return isTituloDeCotas;
    }

    public void setTituloDeCotas(Boolean tituloDeCotas) {
        this.isTituloDeCotas = tituloDeCotas;
    }

    /**
     *
     */
    public void autoCompleteResponsavelTecnico() {
        if (cpfTecnico == null) {
            responsavelTecnico.setPessoa(null);
        } else {
            try {
                PessoaFisica pessoa = pessoaFisicaBO.findByCPF(cpfTecnico);
                if (pessoa != null) {
                    if (pessoa.getUser().getBloqueado().equals(1)) {
                        facesUtil.addErrorMessage(null, "Essa pessoa Não pode ser adicionada como responsável técnico pelo mapa "
                                + "do projeto do imóvel pois ela encontra-se bloqueada frente ao ÓRGÃO AMBIENTAL.");
                        return;
                    }

                    responsavelTecnico = new ProcessoAdministrativoParticipe(model, pessoa, papelBO.getResponsavelTecnico());
                    cpfTecnico = null;
                } else {
                    facesUtil.addWarningMessage(null, "Nenhum cadastro encontrado para o CPF informado.");
                }
            } catch (SGIException e) {
                facesUtil.addMessage(e);
            }
        }
    }

    public Boolean isPassivoDeApp() {
        return carBO.isPassivoDeApp(this.model);
    }

    public Double getAreaDeRecomposicaoDeApp() {
        return carBO.getAreaDeRecomposicaoDeApp(model);
    }

    public String getCpfTecnico() {
        return cpfTecnico;
    }

    public void setCpfTecnico(String cpfTecnico) {
        this.cpfTecnico = cpfTecnico;
    }

    public void uploadDocumentoConcessionarios(FileUploadEvent event) throws SGIException {
        try {
            if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
                event.setPhaseId(PhaseId.INVOKE_APPLICATION);
                event.queue();
            } else {
                InputStream inputStream = event.getFile().getInputstream();
                String extensao = event.getFile().getFileName().substring(event.getFile().getFileName().lastIndexOf("."), event.getFile().getFileName().length());
                List<PessoaFisica> listPF = null;
                if (extensao.equals(".xlsx")) {
                    listPF = carBO.processaArquivoConcessionarios(inputStream);
                } else if (extensao.equals(".csv")) {
                    listPF = carBO.processaCSVConcessionarios(inputStream);
                } else {
                    facesUtil.addErrorMessage(null, "Formato de arquivo Não suportado.");
                    return;
                }
                List<PessoaFisica> listFinal = carBO.saveListaConcessionarios(this.model, listPF);
                if (validaAddConcecionarioExcel(listFinal)) {
                    facesUtil.addInfoMessage(null, "Importação realizada com sucesso.");
                }
            }
        } catch (IOException e) {
            log.error("Erro ao realizar o upload do arquivo", e);
            facesUtil.addErrorMessage(null, "Erro ao realizar o upload do arquivo.");
        } catch (SGIException e) {
            log.error(e);
            facesUtil.addMessage(e);
        }
    }

    private boolean validaAddConcecionarioExcel(List<PessoaFisica> listPF) {

        for (PessoaFisica pf : listPF) {
            try {
                this.getDocumentoPropriedadePessoa().setPessoa(pf);
                addDocumentoPropriedadePessoa();
            } catch (SGIException e) {
                facesUtil.addMessage(e);
                return false;
            }

        }
        return true;
    }

    public String geraAreaPrada(PradeCar pradeCar) {
        if (pradeCar != null) {
            if (pradeCar.getApp() == true && pradeCar.getReservaLegal() == true) {
                return "APP, Reserva Legal";
            }
            if (pradeCar.getApp() == true && pradeCar.getReservaLegal() == false) {
                return "APP";
            }
            if (pradeCar.getApp() == false && pradeCar.getReservaLegal() == true) {
                return "Reserva Legal";
            }
        }
        return null;
    }

    public String getMensagemPrazoPradaRegeneracao() {
        SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yyyy");
        Date data = DateUtil.add(model.getDataInicio() == null ? new Date() : model.getDataInicio(),
                Integer.parseInt(this.getPrazoPradaRegeneracao()), Calendar.MONTH);
        return sd.format(data);
    }

    public String getMensagemPrazoPradaRecomposicao() {
        SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yyyy");
        Date data = DateUtil.add(model.getDataInicio() == null ? new Date() : model.getDataInicio(),
                Integer.parseInt(this.getPrazoPradaRecomposicao()), Calendar.MONTH);
        return sd.format(data);
    }

    public String getMensagemPrazoCompensacao() {
        SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yyyy");
        Date data = DateUtil.add(model.getDataInicio() == null ? new Date() : model.getDataInicio(),
                Integer.parseInt(this.getPrazoCompensacao()), Calendar.MONTH);
        return sd.format(data);
    }

    public RegularizacaoPassivoApp getRegularizacaoPassivoApp() {
        return regularizacaoPassivoApp;
    }

    public void setRegularizacaoPassivoApp(RegularizacaoPassivoApp regularizacaoPassivoApp) {
        this.regularizacaoPassivoApp = regularizacaoPassivoApp;
    }

    public RegularizacaoPassivoRL getRegularizacaoPassivoRL() {
        return regularizacaoPassivoRL;
    }

    public void setRegularizacaoPassivoRL(RegularizacaoPassivoRL regularizacaoPassivoRL) {
        this.regularizacaoPassivoRL = regularizacaoPassivoRL;
    }

    public void validarEmissaoBoleto() {
        beginConversation();

        try {
            if (this.model != null && this.model.isPersistent()) {
                boletosEmitidos = processoAdministrativoBO.getProcessoAdministrativoBoletoBySituacaoBoleto(model, SituacaoBoleto.EMITIDO);
                if (boletosEmitidos.isEmpty()) {
                    Boleto boleto = carBO.getBoleto(model);
                    if (boleto != null && (SituacaoBoleto.DUPLICADO.equals(boleto.getSituacaoBoleto()) || SituacaoBoleto.PAGO.equals(boleto.getSituacaoBoleto()))) {
                        throw new SGIWarnException("Não foi possível emitir o boleto, já existe um boleto pago para esse CAR.");
                    }
                }
                if (this.model.getSituacaoPagamento() == null || !SituacaoPagamentoCar.PENDENTE.equals(this.model.getSituacaoPagamento())) {
                    this.facesUtil.addWarningMessage(null, "O Boleto só pode ser emitido para o CAR que possua situação de pagamento \"Pendente\","
                            + " favor verificar a situação de pagamento do seu CAR antes de solicitar a emissão do Boleto.");
                }
            } else {
                this.facesUtil.addWarningMessage(null, "Favor selecionar um CAR na listagem abaixo.");
            }
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void emitirBoleto(Boleto boleto, boolean boletoReativacao) throws SGIException {
        try {
            if (this.model != null && this.model.isPersistent()) {
                if (participeBoleto == null) {
                    this.participeBoleto = selecionarUmRequerenteDoCar();
                }

                Pessoa pessoa = participeBoleto.getPessoa();
                Boleto boletoImprimir = (boletoReativacao ? carBO.emitirBoletoReativacao(this.model, boleto, pessoa) : carBO.emitirBoleto(this.model, boleto, pessoa));
                carBO.save(model);
                imprimirBoleto(boletoImprimir, "/servlet/xcontroller?XFWEB_FACADE=FacadeImprimirBoleto&XFWEB_OID=");
            }
        } catch (SGIException e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    private ProcessoAdministrativoParticipe selecionarUmRequerenteDoCar() {
        List<ProcessoAdministrativoParticipe> requerentes = filtrarParticipesRequerentes();
        return requerentes.get(0);
    }

    private List<ProcessoAdministrativoParticipe> filtrarParticipesRequerentes() {
        List<ProcessoAdministrativoParticipe> requerentes = new ArrayList<>();
        List<ProcessoAdministrativoParticipe> participesCar = this.model.getProcessoAdministrativoParticipes();

        for (ProcessoAdministrativoParticipe participe : participesCar) {
            if (Papel.REQUERENTE.equals(participe.getPapel().getNome())) {
                requerentes.add(participe);
            }
        }

        return requerentes;
    }

    private void imprimirBoleto(Boleto boleto, String url) throws SGIException {
        try {
            String redirect = url + boleto.getId();
            FacesUtil.getHttpServletResponse().sendRedirect(redirect);
        } catch (Exception e) {
            throw new SGIErrorException("Não foi possível solicitar a impressão do boleto.");
        }
    }

    public void validaEmissaoBoletoViaEmail() {
        if (codigoSeguranca != null && !codigoSeguranca.equals("")) {
            try {
                this.setModel(carBO.findByCodigoSeguranca(codigoSeguranca));
                if (this.model == null) {
                    this.facesUtil.addErrorMessage(null, "O código informado Não pertence a um Certificado de Inscrição CAR.");
                } else {
                    if (!this.model.getSituacaoPagamento().equals(SituacaoPagamentoCar.PENDENTE)) {
                        this.facesUtil.addErrorMessage(null, "O Boleto só pode ser emitido para o CAR que possua situação de pagamento 'Pendente',"
                                + " favor verificar a situação de pagamento do seu CAR antes de solicitar a emissão do Boleto.");
                        return;
                    }
                    emitirBoletoViaEmail();
                }
            } catch (SGIException e) {
                this.facesUtil.addMessage(e);
            }
        } else {
            this.facesUtil.addErrorMessage(null, "código Segurança inválido.");
        }
    }

    public void emitirBoletoViaEmail() {
        try {
            if (this.model != null && this.model.isPersistent()) {
                Boleto boleto = carBO.emitirBoleto(this.model, null, this.model.getPessoaCadastrante());
                imprimirBoleto(boleto, "/servlet/xpubliccontroller?XFWEB_FACADE=FacadeImprimirBoleto&XFWEB_OID=");
            }
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public Boleto getBoleto() {
        return boleto;
    }

    public void setBoleto(Boleto boleto) {
        this.boleto = boleto;
    }

    public void validacaoCodigoSeguranca() {
        if (StringUtils.isNotEmpty(codigoSeguranca)) {
            try {
                this.setModel(carBO.findByCodigoSeguranca(codigoSeguranca));
                if (this.model == null) {
                    this.facesUtil.addErrorMessage(null, "O código de segurança informado Não pertence a um Certificado de Inscrição CAR.");
                    return;
                }
                switch (model.getSituacaoCar()) {

                    case INCOMPLETO:
                        this.facesUtil.addErrorMessage(null, "O código de segurança informado pertence a uma inscrição Não concluída, ou seja, a um CAR com situação INCOMPLETO.");
                        break;
                    case PENDENTE:
                        this.facesUtil.addErrorMessage(null, "O código de segurança informado pertence a uma inscrição com pendências, ou seja, a um CAR com situação PENDENTE.");
                        break;
                    case EM_RETIFICACAO:
                        this.facesUtil.addErrorMessage(null, "O código de segurança informado pertence a uma inscrição em retificação, ou seja, a um CAR com situação EM RETIFICação.");
                        break;
                    case INSCRITO:
                        imprimirCertificadoCar();
                        break;
                    case APROVADO:
                        imprimirCertificadoRegularidadeCar();
                        break;
                    default:
                        this.facesUtil.addErrorMessage(null, "O código de segurança informado Não pertence a um Certificado de Inscrição CAR.");
                        break;
                }

            } catch (SGIException e) {
                this.facesUtil.addMessage(e);
            }
        } else {
            this.facesUtil.addErrorMessage(null, "código Segurança - Preenchimento obrigatório.");
        }
    }

    public String getUnidadesConservacao() {
        StringBuffer unidadesConservacao = new StringBuffer();

        List<ImovelUnidadeConservacao> listUnidadeConservacao = null;

        if (getImovel().isPersistent()) {
            listUnidadeConservacao = imovelBO.findAllImovelUnidadeConservacaoByImovel(model.getImovel());
        } else {
            listUnidadeConservacao = getImovel().getImovelUnidadeConservacoes();
        }

        int index = listUnidadeConservacao.size() - 1;
        for (int i = 0; i <= index; i++) {
            if (listUnidadeConservacao.get(i).getUnidadeConservacao() != null) {
                unidadesConservacao.append(listUnidadeConservacao.get(i).getNomeEArea());
                if (i < index) {
                    unidadesConservacao.append(", ");
                }
            }
        }
        if (unidadesConservacao.toString().isEmpty()) {
            return "---";
        } else {
            return unidadesConservacao.toString();
        }
    }

    public String getPrazoPradaRegeneracao() {
        return carBO.getPrazoPradaRegeneracao();
    }

    public String getPrazoPradaRecomposicao() {
        return carBO.getPrazoPradaRecomposicao();
    }

    public String getPrazoCompensacao() {
        return carBO.getPrazoCompensacao();
    }

    public String getCodigoSeguranca() {
        return codigoSeguranca;
    }

    public void setCodigoSeguranca(String codigoSeguranca) {
        this.codigoSeguranca = codigoSeguranca;
    }

    public String downloadArquivoShape() {
        return model.getArquivoGeorreferenciamento();
    }

    public void carregaDocumentosPessoaisPendentes(ProcessoAdministrativoParticipe processoAdministrativoParticipe) {
        this.atualizandoDocumentosPessoais = true;
        listDocumentosPessoais.clear();
        listDocumentosPessoais
                .addAll(pessoaDocumentoBO
                        .findDocumentosPendentesByPessoa(processoAdministrativoParticipe
                                .getPessoa()));
    }

    public List<ProcessoAdministrativoParticipe> getParticipesDocumentoPendente() {
        if (model.getImovel() != null && model.getImovel().getLoteReformaAgraria() != null
                && model.getImovel().getLoteReformaAgraria()) {
            return new ArrayList<ProcessoAdministrativoParticipe>();
        } else {
            return processoAdministrativoParticipeBO
                    .getParticipesDocumentacaoPendenteByProcessoAdministrativo(listParticipantes, model.getPessoaCadastrante());
        }
    }

    public void uploadArquivoDocumentosPessoais(FileUploadEvent event) throws SGIException {
        String stringID = event.getComponent().getId();
        stringID = stringID.replaceAll("id-", "").trim();
        Integer idDocumento = Integer.parseInt(stringID);

        Documento documento = documentoBO.findById(Documento.class, idDocumento);

        for (PessoaDocumento pessoaDocumento : listDocumentosPessoais) {
            if (documento.equals(pessoaDocumento.getDocumento())) {
                if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
                    event.setPhaseId(PhaseId.INVOKE_APPLICATION);
                    event.queue();
                } else {
                    String path = pessoaDocumento.getArquivo();
                    path = getPathFromUpload(event, path);
                    pessoaDocumento.setArquivo(path);
                }
                break;
            }
        }
    }

    public void salvarDocumentosPessoaisPendentes() {
        try {
            for (PessoaDocumento pessoaDocumento : listDocumentosPessoais) {
                if (pessoaDocumento.getArquivo() == null) {
                    this.facesUtil.addErrorMessage("dialogPendenciaDocumento", "Necessario anexar todos os Documentos.");
                    return;
                }
            }

            for (PessoaDocumento pessoaDocumento : listDocumentosPessoais) {
                pessoaDocumentoBO.save(pessoaDocumento);
                carBO.resolvePendenciaDocumentalDosParticipes(listDocumentosPessoais);
            }

            this.atualizandoDocumentosPessoais = false;
            this.listDocumentosPessoais = new ArrayList<PessoaDocumento>();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao salvar os documentos. Favor entrar em contato com nosso suporte.");
        }
    }

    public void resetAtualizandoDadosPessoais() {
        this.atualizandoDocumentosPessoais = false;
        this.listDocumentosPessoais = new ArrayList<PessoaDocumento>();
        verificaSeExisteDocumentacaoPendente();
    }

    public boolean exigeDocumentosComprobatorios() {
        return (areasImovel.containsKey(ClasseAreaImovel.RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA)
                || areasImovel.containsKey(ClasseAreaImovel.UTILIDADE_PUBLICA)
                || areasImovel.containsKey(ClasseAreaImovel.SERVIDAO_AMBIENTAL));
//				|| areasImovel.containsKey(ClasseAreaImovel.AREA_DE_RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL));
    }

    public void setupMapParticipesDocumento() {
        listParticipantes = processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model);

        for (ProcessoAdministrativoParticipe pap : listParticipantes) {
            List<Pessoa> listPessoas = processoAdministrativoParticipeBO.getPessoasByListProcessoAdministrativoParticipe(new ArrayList<ProcessoAdministrativoParticipe>(mapParticipesDocumento.keySet()));
            if (!listPessoas.contains(pap.getPessoa())) {
                List<ProcessoAdministrativoDocumento> list = getProcessoAdministrativoDocumentoByPessoa(pap.getPessoa());
                if (list != null && !list.isEmpty()) {
                    mapParticipesDocumento.put(pap, list);
                }
            }
        }
    }

    public List<ProcessoAdministrativoDocumento> filterDocumentosRepetidos() {
        List<ProcessoAdministrativoDocumento> documentos = new ArrayList<ProcessoAdministrativoDocumento>();
        Iterator<ProcessoAdministrativoDocumento> iterator = listProcessoAdministrativoDocumentos.iterator();
        List<Integer> listIds = new ArrayList<Integer>();
        while (iterator.hasNext()) {
            ProcessoAdministrativoDocumento documento = iterator.next();
            if (!listIds.contains(documento.getId())) {
                listIds.add(documento.getId());
                documentos.add(documento);
                iterator.remove();
            }
        }
        return documentos;
    }

    public List<ProcessoAdministrativoDocumento> getProcessoAdministrativoDocumentoByPessoa(Pessoa pessoa) {
        List<ProcessoAdministrativoDocumento> documentos = new ArrayList<ProcessoAdministrativoDocumento>();

        Iterator<ProcessoAdministrativoDocumento> iterator = listProcessoAdministrativoDocumentos.iterator();

        while (iterator.hasNext()) {
            ProcessoAdministrativoDocumento pad = iterator.next();
            if (pessoa.equals(pad.getPessoa())) {
                documentos.add(pad);
                iterator.remove();
            }
        }

        return documentos;
    }

    public String getPapeisFromListParticipes(Pessoa participe) {
        return processoAdministrativoParticipeBO.getPapeisOfPessoaFromProcesso(participe, model);
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoAdministrativoDocumentoAnaliseTecnica() {
        List<ProcessoAdministrativoDocumento> documentos = new ArrayList<ProcessoAdministrativoDocumento>();

        for (ProcessoAdministrativoDocumento pad : listProcessoAdministrativoDocumentos) {
            if (pad.getAnexoAnalise() != null && pad.getAnexoAnalise()) {
                documentos.add(pad);
            }
        }

        return documentos;
    }

    public PessoaFisica getTecnico() {
        return (PessoaFisica) security.getLoggedIn();
    }

    public String getNomeCompletoDoRequerente() {
        ProcessoAdministrativoParticipe administrativoParticipe = processoAdministrativoBO.getProcessoByPapelRequerente(model);
        return administrativoParticipe != null ? administrativoParticipe.getPessoa().getNomeCompleto() : "";
    }

    public DefaultStreamedContent getMapaCompletoDoImovel() {
        try {
            CAR2ShapeFileUtil car2ShapeFileUtil = new CAR2ShapeFileUtil(model, pathTemp);
            return new DefaultStreamedContent(new FileInputStream(
                    car2ShapeFileUtil.getZipFile()), "application/zip",
                    car2ShapeFileUtil.getZipName());
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro na geração do arqivo .zip. Tente novamente ou entre em contato com nosso suporte.");
            return null;
        }
    }

    public List<ProcessoAdministrativoParticipe> getParticipes() {
        return processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model);
    }

    public ProcessoAdministrativoParticipe getParticipeBoleto() {
        return participeBoleto;
    }

    public void setParticipeBoleto(ProcessoAdministrativoParticipe participeBoleto) {
        this.participeBoleto = participeBoleto;
    }

    public List<CAR> getListVisaoConsulta() {
        try {
            list = carBO.getAllCarInscrito();
            return list;
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao recuperar a listagem de CAR.");
            return new ArrayList<CAR>();
        }
    }

    public String encondeIdToStringBase64() {
        int id = model.getId() + ((1024 * 11) * 3);
        return Base64.encodeBytes(String.valueOf(id).getBytes());
    }

    public boolean hasConflito(CAR car) {
        try {
            return carBO.hasConflito(car);
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Ocorreu ao verificar se o imóvel possui conflitos.");
            return false;
        }
    }

    public boolean hasNotificacao(CAR car) {
        try {
            if (car != null) {
                return carBO.hasNotificacao(car);
            }

        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Ocorreu ao verificar se o imóvel possui conflitos.");
            return false;
        }
        return false;
    }

    public TipoImovel getValidaTipoImovel() {
        return validaTipoImovel;
    }

    public void setValidaTipoImovel(TipoImovel validaTipoImovel) {
        this.validaTipoImovel = validaTipoImovel;
    }

    public List<Tramitacao> getListTramitacoes() {
        return processoAdministrativoBO.getTramitacoes(model);
    }

    public Boolean getRequiredDocumentoDigitalizado() {
        if (this.tipoRelacaoPosse == TipoRelacaoPosse.PROPRIEDADE
                || (this.model.getImovel().getLoteReformaAgraria() == null) || ((this.tipoRelacaoPosse == TipoRelacaoPosse.POSSE
                || this.tipoRelacaoPosse == TipoRelacaoPosse.CONCESSAO)
                && !this.model.getImovel().getLoteReformaAgraria())) {
            return true;
        }

        return false;
    }

    public List<ProcessoAdministrativoPendencia> getNotificacoesPendencia() {
        return notificacoesPendencia;
    }

    public void setNotificacoesPendencia(List<ProcessoAdministrativoPendencia> notificacoesPendencia) {
        this.notificacoesPendencia = notificacoesPendencia;
    }

    public List<ProcessoAdministrativoPendencia> getNotificacoesPendenciaResolvidas() {
        return notificacoesPendenciaResolvidas;
    }

    public void setNotificacoesPendencias(List<ProcessoAdministrativoPendencia> notificacoesPendenciaResolvidas) {
        this.notificacoesPendenciaResolvidas = notificacoesPendenciaResolvidas;
    }

    public ProcessoAdministrativoPendencia getPendenciaSelected() {
        return pendenciaSelected;
    }

    public void setPendenciaSelected(ProcessoAdministrativoPendencia pendenciaSelected) {
        this.pendenciaSelected = pendenciaSelected;
    }

    public ProcessoAdministrativoPendencia getPendenciaResolvidasSelected() {
        return pendenciaResolvidasSelected;
    }

    public void setPendenciaResolvidasSelected(ProcessoAdministrativoPendencia pendenciaResolvidasSelected) {
        this.pendenciaResolvidasSelected = pendenciaResolvidasSelected;
    }

    public List<OficioPendencia> getListOficioPendencia() {
        return listOficioPendencia;
    }

    public void setListOficioPendencia(List<OficioPendencia> listOficioPendencia) {
        this.listOficioPendencia = listOficioPendencia;
    }

    public Double getSomaDasAreas(GrupoAreaImovel grupoAreaImovel) {
        try {
            if (model.isPersistent()) {
                return areaImovelBO.getSomaAreaByCarEGrupo(model, EnumSet.of(grupoAreaImovel));
            } else {
                double area = 0.0;
                for (Map.Entry<ClasseAreaImovel, Double> entry : areasImovel.entrySet()) {
                    if (entry.getKey().getGrupo().equals(grupoAreaImovel)) {
                        area += entry.getValue();
                    }
                }
                return area;
            }
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            return null;
        }
    }

    public boolean hasAreas(GrupoAreaImovel grupoAreaImovel) {
        return getSomaDasAreas(grupoAreaImovel) > 0.0;
    }

    public List<UnidadeConservacao> getListUnidadesConservacaoByBiomas() {
        try {
            return carBO.unidadeConservacao();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            return null;
        }
    }

    public ProcessoAdministrativoDocumento getProcessoAdministrativoDocumento() {
        return processoAdministrativoDocumento;
    }

    public void setProcessoAdministrativoDocumento(
            ProcessoAdministrativoDocumento processoAdministrativoDocumento) {
        this.processoAdministrativoDocumento = processoAdministrativoDocumento;
    }

    public boolean isExisteDocumentacaoPendenteParticipe() {
        return existeDocumentacaoPendenteParticipe;
    }

    public void setExisteDocumentacaoPendenteParticipe(
            boolean existeDocumentacaoPendenteParticipe) {
        this.existeDocumentacaoPendenteParticipe = existeDocumentacaoPendenteParticipe;
    }

    public List<Entry<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>>> getMapParticipesDocumento() {
        return new ArrayList<Entry<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>>>(this.mapParticipesDocumento.entrySet());
    }

    public void setMapParticipesDocumento(Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapParticipesDocumento) {
        this.mapParticipesDocumento = mapParticipesDocumento;
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoAdministrativoAnaliseTecnica() {
        return listProcessoAdministrativoAnaliseTecnica;
    }

    public void setListProcessoAdministrativoAnaliseTecnica(
            List<ProcessoAdministrativoDocumento> listProcessoAdministrativoAnaliseTecnica) {
        this.listProcessoAdministrativoAnaliseTecnica = listProcessoAdministrativoAnaliseTecnica;
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoAdministrativoDocumentos() {
        return listProcessoAdministrativoDocumentos;
    }

    public void setListProcessoAdministrativoDocumentos(
            List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumentos) {
        this.listProcessoAdministrativoDocumentos = listProcessoAdministrativoDocumentos;
    }

    private String getPage(int index) {
        switch (index) {
            case TAB_DADOSGERAIS:
                return PAGE_DADOSGERAIS;
            case TAB_DOCUMENTACAO:
                return PAGE_DOCUMENTACAO;
            case TAB_AREASDOIMOVEL:
                if (classeSelecionadaPorSecao == null) {
                    classeSelecionadaPorSecao = new HashMap<>();
                }
                atualizarListaShapes();
                return PAGE_AREASDOIMOVEL;
            case TAB_GEORREFERENCIAMENTO:
                return PAGE_GEORREFERENCIAMENTO;
            case TAB_REGULARIZACAOPASSIVO:
                return PAGE_REGULARIZACAOPASSIVO;
            case TAB_RESUMO:
                return PAGE_RESUMO;
            default:
                return "";
        }
    }

    public String toPassoAtual() {
        return getPage(model.getPassoAtual()).concat("?faces-redirect=true");
    }

    public boolean getIsNew() {
        return isNew;
    }

    public void setIsNew(boolean isNew) {
        this.isNew = isNew;
    }

    public String getRegraAtual() {
        if (getIsNew()) {
            return REGRA_INSERT;
        } else {
            return REGRA_UPDATE;
        }
    }

    public List<Projecao> getProjecoes() {
        try {
            List<Projecao> projecoes = projecaoBO.getAllNonDeprecate();
            if (model.isPersistent()
                    && model.getProjecaoGeorreferenciamento() != null
                    && !projecoes.contains(model.getProjecaoGeorreferenciamento())) {
                projecoes.add(model.getProjecaoGeorreferenciamento());
            }

            return projecoes;
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Não foi possível carregar a listagem de projeção.");
            return null;
        }

    }

    public void uploadComprovanteReservaLegal(FileUploadEvent event) {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            this.listComprovanteDispensaDocumentos.add(new ComprovanteDispensaDocumento(dispensaDocumento, uploadMB.doUpload(event)));
        }
    }

    public void removeComprovanteDispensaDocumento(ComprovanteDispensaDocumento comprovante) {
        if (!model.isEmRetificacao()) {
            uploadMB.removeFile(comprovante.getArquivo());
        }
        this.listComprovanteDispensaDocumentos.remove(comprovante);
    }

    public void resetListComprovantes() {
        if (!model.isEmRetificacao()) {
            for (ComprovanteDispensaDocumento documento : listComprovanteDispensaDocumentos) {
                uploadMB.removeFile(documento.getArquivo());
            }
        }

        if (dispensaDocumento != null) {
            if (!dispensaDocumento.getComprovanteDispensaDocumentos().isEmpty()) {
                dispensaDocumento.getComprovanteDispensaDocumentos().clear();
            }
            dispensaDocumento.getComprovanteDispensaDocumentos().addAll(listComprovanteDispensaDocumentos);
            if (dispensaDocumento.isPersistent()) {
                dispensaDocumentoBO.delete(dispensaDocumento);
            }
        }

        listComprovanteDispensaDocumentos.clear();
        this.dispensaDocumento = new DispensaDocumento();
    }

    public DispensaDocumento getDispensaDocumento() {
        return dispensaDocumento;
    }

    public void setDispensaDocumento(DispensaDocumento dispensaDocumento) {
        this.dispensaDocumento = dispensaDocumento;
    }

    public List<ComprovanteDispensaDocumento> getListComprovanteDispensaDocumentos() {
        return listComprovanteDispensaDocumentos;
    }

    public void setListComprovanteDispensaDocumentos(
            List<ComprovanteDispensaDocumento> listComprovanteDispensaDocumentos) {
        this.listComprovanteDispensaDocumentos = listComprovanteDispensaDocumentos;
    }

    public String retificar() {
        try {
            if (model == null) {
                facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }

            if (model.getBloqueadoEdicao()) {
                facesUtil.addWarningMessage(null,
                        "Não é possível retificar o CAR temporariamente devido ao vínculo dele com um processo de licenciamento ambiental em análise técnica. Em casos de dúvidas, entre em contato com a Gerência de Recursos Florestais do órgão Ambiental.");
                return null;
            }

            if (SituacaoCar.CANCELADO.equals(model.getSituacaoCar())) {
                this.facesUtil.addWarningMessage(null, "Não é possível retificar CAR CANCELADO.");
                return null;
            }

            if (model.getTramitacaoAtual() != null && model.getTramitacaoAtual().getEtapa() != null
                    && TipoEtapa.CONCLUIDO.equals(model.getTramitacaoAtual().getEtapa().getTipo())) {
                this.facesUtil.addWarningMessage(null, "Não é possível retificar um CAR na etapa concluído, solicite a liberação da retificação é Gerência de Recursos Florestais");
                return null;
            }

            if (!SituacaoCar.EM_RETIFICACAO.equals(model.getSituacaoCar()) && !model.isEmRetificacao()) {
                if (!SituacaoProcesso.ATIVO.equals(model.getSituacaoProcesso())) {
                    facesUtil.addWarningMessage(null, "O Processo somente poderá ser retificado após sua formação.");
                    return null;
                }

                if (model.getAbertoRetificacao() == null || !model.getAbertoRetificacao()) {
                    if (SituacaoCar.APROVADO.equals(model.getSituacaoCar())) {
                        facesUtil.addWarningMessage(null, "Não é permitido retificar um CAR cuja situação é igual a Regular, para efetuar essa ação entre em contato com ÓRGÃO AMBIENTAL.");
                        return null;
                    }

                    if (!SituacaoCar.PENDENTE.equals(model.getSituacaoCar())) {
                        facesUtil.addWarningMessage(null, "Somente Processos de CAR com situação igual a Pendente podem ser retificados.");
                        return null;
                    }
                }
                model = retificacaoCARBO.snapshot(model, (PessoaFisica) security.getLoggedIn());
                model.setPassoAtual(TAB_DADOSGERAIS);
                model.setAceitoTermoAdesaoPRA(false);
                model.setSituacaoCar(SituacaoCar.EM_RETIFICACAO);
                model.setEmRetificacao(true);
                model = bo.save(model);
            }

            alterarLimiteDeAdesaoPRA();
            setIsNew(false);
            carregaMovimentacoes();
            setupModel();
            beginConversation(CONVERSATION_TIMEOUT);
            return toPassoAtual();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            return null;
        }
    }

    public Boolean getCarMenorQueQuatroModulosOuAnteriorDataLimite() {
        return carBO.carMenorQueQuatroModulosOuAnteriorDataLimite(model);
    }

    public Boolean carMenorQueQuatroModulosOuAnteriorDataLimite() {
        return carBO.carMenorQueQuatroModulosOuAnteriorDataLimite(model);
    }


    public List<CAR> getCarsRetificados() {
        return carsRetificados;
    }

    public void setCarsRetificados(List<CAR> carsRetificados) {
        this.carsRetificados = carsRetificados;
    }

    public Integer getIdDetail() {
        return idDetail;
    }

    public void setIdDetail(Integer idDetail) {
        if (idDetail != null) {
            model = bo.findById(CAR.class, idDetail);
            viewDetail();
        }
        this.idDetail = idDetail;
    }

    public String viewDesenho() {
        return "/car/draw/mapa_ambiental.xhtml?faces-redirect=true"
                + "&recomposicao=" + 0
                + "&carId=" + model.getId()
                + "&munId=" + getImovel().getMunicipio().getCodigoIBGE()
                + "&token=" + model.hashMD5();
    }

    public void viewDesenhoCar() {

        model.setRecomposicao(0);
        String carId = model.getId().toString();
        String munId = model.getImovel().getMunicipio().getPkMunicipio().toString();

        String url = consumerAmbientalMapa.verMapaByCar(model.getId());

        redirectJsfExternal(url);
    }

    public void viewDesenhoCarEdite() {

        model.setRecomposicao(0);
        String carId = model.getId().toString();
        String munId = model.getImovel().getMunicipio().getPkMunicipio().toString();

        String url = consumerAmbientalMapa.verMapaByCarEdit(model.getId());

        redirectJsfExternal(url);
    }

    public void viewDesenhoCar(CAR model) {

        model.setRecomposicao(0);
        String carId = model.getId().toString();
        String munId = model.getImovel().getMunicipio().getPkMunicipio().toString();

        String url = consumerAmbientalMapa.verMapaByCar(model.getId());

        redirectJsfExternal(url);
    }

    public void viewDesenhoCarConflito(CAR model, CAR conflito) {

        model.setRecomposicao(0);
        String carId = model.getId().toString();
        String munId = model.getImovel().getMunicipio().getPkMunicipio().toString();

        String url = consumerAmbientalMapa.verMapaByConflito(model.getId(),conflito.getId());

        redirectJsfExternal(url);
    }

    public void redirectJsfExternal(String url) {
        try {
            FacesContext.getCurrentInstance().getExternalContext().redirect(url);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void viewDesenhoCarRecomposicao() {
        model.setRecomposicao(1);
        redirectJsf("/mapa/draw/mapCarRecomposicao.xhtml?"
                + "&recomposicao=" + 1
                + "&carId=" + model.getId()
                + "&munId=" + model.getImovel().getMunicipio().getPkMunicipio());
    }

    private void redirectJsf(String page) {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            ec.redirect(ec.getRequestContextPath() + "/" + page);
        } catch (IOException e) {
            log.error("Não foi possível redirecionar o CAR " + model.getNumero() + " para mapa do imóvel", e);
        }
    }

    public String viewDesenhoFechar() {
        return "/car/imovel/" + toPassoAtual();
    }

    public void preRenderViewDesenho() {
        if (getConversation().isTransient()) {
            throw new ViewExpiredException("O contexto de visualização Não é válido.");
        }

        if (!FacesUtil.isPostback()) {
            Map<String, String> params = FacesUtil.getRequestParameterMap();
            if (!(params.containsKey("carId") && params.containsKey("munId") && params.containsKey("token")
                    && model.hashMD5().equals(params.get("token")))) {
                throw new IllegalArgumentException(
                        "Não é possível carregar a visualização com os parâmetros informados.");
            }
        }
    }

    public RetornoSicar getRetornoSicar() {
        return retornoSicar;
    }

    public void setRetornoSicar(RetornoSicar retornoSicar) {
        this.retornoSicar = retornoSicar;
    }

    public Map<ClasseAreaImovel, Double> getAreasImovel() {
        return areasImovel;
    }

    public boolean contemClasse(Integer codigo) {
        List<AreaImovel> areaImovels = areaImovelBO.findByCarEClasse(model, EnumSet.of(ClasseAreaImovel.findByCodigo(codigo)));
        return areaImovels != null && !areaImovels.isEmpty();
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public Boolean getIsNaturezaJuridicaPublico() {
        return isNaturezaJuridicaPublico;
    }

    public void setIsNaturezaJuridicaPublico(Boolean isNaturezaJuridicaPublico) {
        this.isNaturezaJuridicaPublico = isNaturezaJuridicaPublico;
    }

    public List<ProcessoAdministrativoBoleto> getBoletosEmitidos() {
        return boletosEmitidos;
    }

    public void setBoletosEmitidos(
            List<ProcessoAdministrativoBoleto> boletosEmitidos) {
        this.boletosEmitidos = boletosEmitidos;
    }

    public String getNumeroCarBeneficiado() {
        return numeroCarBeneficiado;
    }

    public void setNumeroCarBeneficiado(String numeroCarBeneficiado) {
        this.numeroCarBeneficiado = numeroCarBeneficiado;
    }

    public Bioma getBiomaCarBeneficiado() {
        return biomaCarBeneficiado;
    }

    public void setBiomaCarBeneficiado(Bioma biomaCarBeneficiado) {
        this.biomaCarBeneficiado = biomaCarBeneficiado;
    }

    public Double getAreaTCRAEBeneficiado() {
        return areaTCRAEBeneficiado;
    }

    public Boolean getPossuiContaCorrenteCompensacaoCRAE() {
        return carBO.possuiContaCorrenteCompensacaoCRAE(model);
    }

    public List<Bioma> getBiomasImovelBeneficiario() {
        List<ImovelBioma> imovelBiomas = null;

        if (getImovel().isPersistent()) {
            imovelBiomas = imovelBO.getImovelBiomas(getImovel());
        } else {
            imovelBiomas = getImovel().getImovelBiomas();
        }

        Set<Bioma> biomas = new HashSet<>();

        for (ImovelBioma imovelBioma : imovelBiomas) {

            biomas.add(imovelBioma.getBioma());

            if ("BIOMA CERRADO".equals(imovelBioma.getBioma().getNome())) {
                biomas.add(biomaBO.getBiomaPantanal());
            }
        }

        return new ArrayList<Bioma>(biomas);
    }

    public List<Bioma> getBiomasImovel() {
        List<ImovelBioma> imovelBiomas = null;

        if (getImovel().isPersistent()) {
            imovelBiomas = imovelBO.getImovelBiomas(getImovel());
        } else {
            imovelBiomas = getImovel().getImovelBiomas();
        }

        List<Bioma> biomas = new ArrayList<Bioma>();

        for (ImovelBioma imovelBioma : imovelBiomas) {

            biomas.add(imovelBioma.getBioma());
        }

        return biomas;
    }

    private boolean contemBiomaPantanal(Collection<Bioma> listBiomas) {
        if (listBiomas != null) {
            for (Bioma bioma : listBiomas) {
                if ("BIOMA PANTANAL".equals(bioma.getNome()))
                    return true;
            }
        }
        return false;
    }

    public boolean validaSeExisteMovimentacoesAtiva() {
        if (carBO.possuiMovimentacoesAtivasDeCRAE(model)) {
            return true;
        }
        return false;
    }

    public void addMovimentacaoDoacaoTCRLC() {
        validacaoUtil.assertRequired(this.numeroCarBeneficiado, "Número do Car Beneficiário - Preenchimento obrigatório");
        validacaoUtil.assertRequired(this.areaTCRLCBeneficiado, "Área do Condomínio - Preenchimento obrigatório");

        if (!validacaoUtil.isValid() || !validarMovimentacoesTCRLC()) {
            return;
        }

        carBO.saveMovimentacaoCompensacaoTCRLC(this.model, movimentacoesDoacaoTCRLC);

        resetaMovimentacaoDoacaoTCRLC();
    }

    private boolean validarMovimentacoesTCRLC() {
        if (this.model.getNumero() != null && this.model.getNumero().equals(this.numeroCarBeneficiado)) {
            facesUtil.addErrorMessage(null, "Não é possível transferir área de Reserva Legal em Condomínio para você mesmo. Tente novamente inserindo o número de outro CAR.");
            return false;
        }

        CAR carDestino = carBO.findByNumero(numeroCarBeneficiado);
        if (carDestino == null) {
            facesUtil.addErrorMessage(null, "Car Beneficiário de Reserva Legal em Condomínio inexistente");
            return false;
        }
        if (!EnumSet.of(SituacaoCar.INSCRITO, SituacaoCar.APROVADO, SituacaoCar.PENDENTE).contains(carDestino.getSituacaoCar())) {
            facesUtil.addErrorMessage(null, "Car Beneficiário de Reserva Legal em Condomínio Não está apto a ser indicado, verifique a situação do CAR beneficiário");
            return false;
        }

        for (MovimentacaoCompensacao movimentacaoCompensacao : carBO.getAllMovimentacoesDoacaoTCRLC(this.model)) {
            if (movimentacaoCompensacao.getCarDestino().getId().equals(carDestino.getId())) {
                facesUtil.addErrorMessage(null, "Não é permitido informar mais de uma transação para um mesmo CAR beneficiário. " +
                        "Para realizar essa ação você deve remover a transação já adicionada para esse beneficiário " +
                        "e adicionar uma nova com a quantidade de hectares desejada.");
                return false;
            }
        }

        MovimentacaoCompensacao movimentacaoCompensacao;

        try {
            movimentacaoCompensacao = carBO.geraMovimentacaoByTipo(model, carDestino, areaTCRLCBeneficiado,
                    TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO,
                    null, null, null);

            if (!carBO.existeSaldoContaCorrenteCompensacaoTCRLC(movimentacaoCompensacao.getContaCorrenteConpensacao(), movimentacoesDoacaoTCRLC, areaTCRLCBeneficiado)) {
                facesUtil.addErrorMessage(null, "Seu saldo de "
                        + TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO.getValor() + " é insuficiente para efetuar essa ação ");
                return false;
            }

            getSaldoCompensacaoCarTCRLC();

        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, e.getMessage());
            return false;
        }
        if (movimentacaoCompensacao != null) {
            movimentacoesDoacaoTCRLC.add(movimentacaoCompensacao);
            return true;
        } else {
            return false;
        }
    }

    public void resetaMovimentacaoDoacaoTCRLC() {
        this.numeroCarBeneficiado = null;
        this.areaTCRLCBeneficiado = null;
    }

    public void removeMovimentacaoDoacaoTCRLC(MovimentacaoCompensacao movimentacao) throws Exception {
        if (this.movimentacoesDoacaoTCRLC.contains(movimentacao)) {
            if (movimentacao.getSituacaoMovimentoCompensacao().equals(SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO)
                    || movimentacao.getSituacaoMovimentoCompensacao().equals(SituacaoMovimentoCompensacao.APROVADO)) {

                notificaRemocaoDeMovimentacaoTCRLCNaoPermitida(movimentacao);
            } else {
                movimentacoesDoacaoTCRLC.remove(movimentacao);
                carBO.removeMovimentacao(movimentacao);
            }
        }
    }

    private void notificaRemocaoDeMovimentacaoTCRLCNaoPermitida(MovimentacaoCompensacao movimentacao) {
        switch (movimentacao.getSituacaoMovimentoCompensacao()) {
            case AGUARDANDOAPROVACAO:
                facesUtil.addErrorMessage(null, "você Não pode realizar essa ação, pois a indicação de Reserva Legal em Condomínio ou " +
                        "Coletiva já foi encaminhada para análise do órgão responsável. " +
                        "Para solicitar o cancelamento entre em contato com ÓRGÃO AMBIENTAL");
                break;
            case APROVADO:
                facesUtil.addErrorMessage(null, "você Não pode realizar essa ação, pois a indicação de Reserva Legal em Condomínio ou " +
                        "Coletiva já foi aprovada pelo órgão responsável. Para mais informações sobre o cancelamento entre em contato com ÓRGÃO AMBIENTAL.");
                break;
        }
    }


    public Double getAreaTCRLCBeneficiado() {
        return areaTCRLCBeneficiado;
    }

    public void setAreaTCRLCBeneficiado(Double areaTCRLCBeneficiado) {
        this.areaTCRLCBeneficiado = areaTCRLCBeneficiado;
    }

    public List<MovimentacaoCompensacao> getMovimentacoesDoacaoTCRLC() {
        return movimentacoesDoacaoTCRLC;
    }

    public void setMovimentacoesDoacaoTCRLC(List<MovimentacaoCompensacao> movimentacoesDoacaoTCRLC) {
        this.movimentacoesDoacaoTCRLC = movimentacoesDoacaoTCRLC;
    }

    private void carregaMovimentacoes() {
        this.movimentacoesDoacaoTCRLC = carBO.findAllMovimentacoesDoacao(model, TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO);
        this.movimentacoesDoacaoTCRAE = carBO.findAllMovimentacoesDoacao(model, TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
    }

    public TipoTemporariedadeTCRAE getTemporariedadeCarBeneficiadoTCRAE() {
        return temporariedadeCarBeneficiadoTCRAE;
    }

    public TipoTemporariedadeTCRAE getTemporariedadeCarBeneficiadoTCRAEEscolhaCAR() {
        return temporariedadeCarBeneficiadoTCRAEEscolhaCAR;
    }

    public void setTemporariedadeCarBeneficiadoTCRAE(TipoTemporariedadeTCRAE temporariedadeCarBeneficiadoTCRAE) {
        this.temporariedadeCarBeneficiadoTCRAE = temporariedadeCarBeneficiadoTCRAE;
    }

    public Integer getDuracaoTemporariedadeCarBeneficiadoTCRAE() {
        return duracaoTemporariedadeCarBeneficiadoTCRAE;
    }

    public void setDuracaoTemporariedadeCarBeneficiadoTCRAE(Integer duracaoTemporariedadeCarBeneficiadoTCRAE) {
        this.duracaoTemporariedadeCarBeneficiadoTCRAE = duracaoTemporariedadeCarBeneficiadoTCRAE;
    }

    public boolean possuiTemporariedade() {

        if (numeroCarBeneficiado == null) {
            return false;
        }

        CAR car = carBO.findByNumero(numeroCarBeneficiado);

        List<Pessoa> proprietariosBeneficiario = processoAdministrativoBO.getRequerentes(car);

        List<Pessoa> proprietariosDetentor = processoAdministrativoBO.getRequerentes(model);

        if (proprietariosBeneficiario.equals(proprietariosDetentor)) {
            return false;
        }

        return true;
    }

    public List<Map.Entry<Bioma, Double>> getMapSaldoCompensacaoCarTCRAE() {
        Set<Map.Entry<Bioma, Double>> saldosSet
                = carBO.getMapSaldoCompensacaoCarTCRAE(this.model, this.getListMovimentacoesTCRAE()).entrySet();

        return new ArrayList<Map.Entry<Bioma, Double>>(saldosSet);
    }

    public void aceitaEditar() {
        this.model.setSituacaoCar(SituacaoCar.INCOMPLETO);
    }

    public CAR getCarDestinoTCRAE() {
        return carDestinoTCRAE;
    }

    public void setCarDestinoTCRAE(CAR carDestinoTCRAE) {
        this.carDestinoTCRAE = carDestinoTCRAE;
    }

    public Double getSaldoCompensacaoCarTCRLC() {
        ContaCorrenteCompensacao contaCorrenteCompensacao = carBO
                .getSaldoCompensacaoCarTCRLC(this.model);

        Double saldoTotalContaCorrente = null;

        //Imoveis sem registro de Conta Corrente Compensasão
        //retorna 0.0 (zero) para Saldo total da conta corrente
        if (contaCorrenteCompensacao != null) {
            saldoTotalContaCorrente = contaCorrenteCompensacao.getSaldo();

            for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesDoacaoTCRLC) {
                saldoTotalContaCorrente = saldoTotalContaCorrente - movimentacaoCompensacao.getValor();
            }
        } else {
            saldoTotalContaCorrente = 0.0;
        }

        return saldoTotalContaCorrente;
    }

    public List<MovimentacaoCompensacao> getListMovimentacoesTCRLC() {
        return carBO.getAllMovimentacoesTCRLC(model, RazaoCompensacao.DOACAO);
    }

    public List<MovimentacaoCompensacao> getListMovimentacoesTCRAE() {
        return carBO.getAllMovimentacoesTCRAE(model);
    }

    public List<MovimentacaoCompensacao> getListMovimentacoesByCarDoacaoPendenteAguardandoAprovacaoECancelado() {
        List<MovimentacaoCompensacao> movimentacoes = carBO.getCarPossuiMovimentacoesDoadorTCRAE(model);

        for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoes) {
            if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() != null) {
                solicitacaoCancelamentoTCRAE = carBO.findSolicitacaoCancelamentoByTransacao(movimentacaoCompensacao);
                if (solicitacaoCancelamentoTCRAE != null) {
                    movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setSolicitacaoCancelamentoTCRAE(solicitacaoCancelamentoTCRAE);
                }
            }
        }

        return movimentacoes;
    }

    public List<ContaCorrenteCompensacao> getListContasCorrenteComSaldoAtualTCRAE() {
        return carBO.getAllContasCorrenteComSaldoAtualTCRAE(model);
    }

    public List<ContaCorrenteCompensacao> getListContasCorrenteComSaldoAtualTCRAE(TcraeCar tcraeCar) {
        if (ObjectUtil.allNotNull(tcraeCar)) {
            return carBO.getAllContasCorrenteComSaldoAtualTCRAE(tcraeCar);
        }
        return null;
    }

    public List<ContaCorrenteCompensacao> getListContasCorrenteComSaldoAtualTCRLC() {
        return carBO.getAllContasCorrenteComSaldoAtualTCRLC(model);
    }

    public ContaCorrenteCompensacao getContaCorrenteToRemoveMovimentacoesPendente() {
        return contaCorrenteToRemoveMovimentacoesPendente;
    }

    public void setContaCorrenteToRemoveMovimentacoesPendente(
            ContaCorrenteCompensacao contaCorrenteToRemoveMovimentacoesPendente) {
        this.contaCorrenteToRemoveMovimentacoesPendente = contaCorrenteToRemoveMovimentacoesPendente;
    }

    public void removeMovimentacoesPendenteByContaCorrente() {
        try {
            carBO.deleteMovimentacoesPendente(contaCorrenteToRemoveMovimentacoesPendente);
            carBO.criaContasCorrentes(carBO.getMapFeicoes(model), contaCorrenteToRemoveMovimentacoesPendente.getTipoAlternativaCompensacaoCar(), model);
            carregaMovimentacoes();
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public TipoTemporariedadeTCRAE getTemporariedadeCRAECAR() {
        return model.getTemporariedadeTCRAE();
    }

    public void setTemporariedadeCRAECAR(TipoTemporariedadeTCRAE temporariedadeCRAECAR) {
        this.temporariedadeCRAECAR = temporariedadeCRAECAR;
    }

    public Integer getDuracaoTemporariedadeCarCompensadoTCRAE() {
        if (TipoTemporariedadeTCRAE.TEMPORARIA.equals(getTemporariedadeCarCompesadoTCRAE())) {
            return duracaoTemporariedadeCarCompensadoTCRAE;
        }
        return null;
    }

    public void setDuracaoTemporariedadeCarCompensadoTCRAE(
            Integer duracaoTemporariedadeCarCompensadoTCRAE) {
        this.duracaoTemporariedadeCarCompensadoTCRAE = duracaoTemporariedadeCarCompensadoTCRAE;
    }

    public TipoTemporariedadeTCRAE getTemporariedadeCarCompesadoTCRAE() {
        return temporariedadeCarCompesadoTCRAE;
    }

    public void setTemporariedadeCarCompesadoTCRAE(
            TipoTemporariedadeTCRAE temporariedadeCarCompesadoTCRAE) {
        this.temporariedadeCarCompesadoTCRAE = temporariedadeCarCompesadoTCRAE;
    }

    public String getSituacaoMovimentacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        MovimentacaoCompensacao movimentacaoCompensacao = carBO.getMovimentacaoByAlternavivaCompensacao(alternativaCompensacaoCar);
        if (movimentacaoCompensacao != null) {
            return movimentacaoCompensacao.getSituacaoMovimentoCompensacao().getValor();
        } else {
            return "---";
        }
    }


    public List<ConflitoPerimetroCar> getConflitos() {
        atualizaDataUltimaVerificacaoConflitoPerimetro();
        return carBO.getConflitosPerimetroByCAR(model);
    }

    public CAR getCAR(ConflitoPerimetroCar conflito) {
        if (conflito.getCAR().equals(model)) {
            return conflito.getCarConflitante();
        }

        return conflito.getCAR();
    }

    public List<DocumentoTecnicoCar> getListDocumentoTecnicoCars() {
        return listDocumentoTecnicoCars;
    }

    public void setListDocumentoTecnicoCars(List<DocumentoTecnicoCar> listDocumentoTecnicoCars) {
        this.listDocumentoTecnicoCars = listDocumentoTecnicoCars;
    }

    public List<Pessoa> getRepresentatesDisponiveis() {
        List<Pessoa> representates = pessoaBO.getRepresentantes(security.getLoggedIn());
        for (ProcessoAdministrativoParticipe participe : this.listParticipantes) {
            representates.remove(participe.getPessoa());
        }

        return representates;
    }

    public void salvarNovoProcurador() {
        try {
            carBO.trocarProcurador(model, getPessoa(), procuradorParaRemover, listParticipantes);
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public Pessoa getProcuradorParaRemover() {
        return procuradorParaRemover;
    }

    public void setProcuradorParaRemover(Pessoa procuradorParaRemover) {
        this.procuradorParaRemover = procuradorParaRemover;
    }

    public boolean renderedBioma() {
        if (tipoAlternativaCompensacaoCar != null && tipoAlternativaCompensacaoCar.equals(TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO)) {
            return false;
        } else {
            return true;
        }
    }

    public Boolean getVisualizarFerramentaDesenho() {
        return visualizarFerramentaDesenho;
    }

    public void setVisualizarFerramentaDesenho(
            Boolean visualizarFerramentaDesenho) {
        this.visualizarFerramentaDesenho = visualizarFerramentaDesenho;
    }

    public void imprimeRelatorioTransacaoTCRAEByAlternativaCompensacaoCar(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        imprimeRelatorioTransacaoTCRAE(movimentacaoCompensacaoBO.buscaMovimentacaoByAlternavivaCompensacao(alternativaCompensacaoCar));
    }

    public void imprimeRelatorioTransacaoTCRAE(MovimentacaoCompensacao movimentacaoCompensacao) {
        try {
            movimentacaoCompensacao.setTransacaoMovimentacaoCompensacao(geraNumeroQrCodeTransacaoMovimentacaoCompensacao(
                    movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao(),
                    TipoRelatorio.TERMO_COMPENSACAO_RL));
            this.downloadTermoDeCompensacaoDeReservaLegal.realizarDownloadTermoDeCompensacaoDeReservaLegal(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getCodigoSeguranca(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());
        } catch (IOException | TermoDeCompensacaoDeReservaLegalException e) {
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Não foi possível realizar o download do termo de Compensasão. Caso o erro persista entre em contato com o nosso suporte");
        }
    }

    private Integer getNumeroTCRAEDoador(MovimentacaoCompensacao movimentacaoCompensacao) {
        return tcraeCarBO.findTcraeCarByTransacaoMovimentacaoCompensacao(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao()).getNumeroRelatorio();
    }

    private TransferenciaCotasTCRAE recuperaTransferenciaAtual(MovimentacaoCompensacao movimentacaoCompensacao) {
        return transferenciaCotasBO.buscarTransferenciaOrigem(movimentacaoCompensacao);
    }

    private TransferenciaCotasTCRAE recuperaTransferenciaAnterior(MovimentacaoCompensacao movimentacaoCompensacao) {
        return transferenciaCotasBO.findTransferenciaCotasAntecessor(movimentacaoCompensacao.getContaCorrentePessoaOrigem());
    }

    private TransferenciaCotasTCRAE recuperaTransferenciaOrigem(MovimentacaoCompensacao movimentacaoCompensacao) {
        return transferenciaCotasBO.buscarTransferenciaOrigem(movimentacaoCompensacao);
    }

    public void imprimeTermoCompensacao() {
        imprimeRelatorioTransacaoTCRAE(this.movimentacaoCompensacaoTcrae);
    }

    public void uploadDocumentoCRAE(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (movimentacaoCompensacaoTcrae != null) {
                String path = movimentacaoCompensacaoTcrae.getArquivo();
                path = getPathFromUpload(event, path);
                movimentacaoCompensacaoTcrae.setArquivo(path);
            }
        }
    }

    public MovimentacaoCompensacao getMovimentacaoCompensacaoTcrae() {
        return movimentacaoCompensacaoTcrae;
    }

    public void setMovimentacaoCompensacaoTcrae(MovimentacaoCompensacao movimentacaoCompensacaoTcrae) {
        this.movimentacaoCompensacaoTcrae = movimentacaoCompensacaoTcrae;
        if (movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao() != null) {
            solicitacaoCancelamentoTCRAE = null;
            carregaSolicitacaoCancelamento(movimentacaoCompensacaoTcrae);
        }
    }

    public void saveAnexoTermoTCRAE() {
        validaAnexoDocumento(movimentacaoCompensacaoTcrae);
        carBO.saveAnexoTermoCrae(this.movimentacaoCompensacaoTcrae, security.getLoggedIn());
    }

    private void validaAnexoDocumento(MovimentacaoCompensacao movimentacaoCompensacaoTcrae) {
        if (movimentacaoCompensacaoTcrae.getArquivo() == null) {
            this.facesUtil.addErrorMessage("dialogUploadTermoCraeMessage", "É necessário anexar o termo de TCRAE.");
        }
    }

    public Integer getNumeroTermoTcrae(MovimentacaoCompensacao movimentacaoCompensacao) {
        if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getNumeroRelatorio() == null) {
            movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setNumeroRelatorio(carBO.getNumeroTermoTcrae(movimentacaoCompensacao));
        }
        return movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getNumeroRelatorio();
    }

    public void imprimirTermoCompromissoInstituicaoCota(Integer idTcraeCar) {
        TcraeCar tcraeCar = tcraeCarBO.findById(TcraeCar.class, idTcraeCar);
        if (!SituacaoTcraeCar.SUSPENSO.CANCELADO.EXCLUIDO.RECUSADO.equals(tcraeCar.getSituacaoTcraeCar())) {
            try {

                String codigoSeguranca = geraCodigodeSegurancaTermo(tcraeCar);
                iDownloadTcraeCar.realizarDownloadTermoCompromissoTcrae(TipoRelatorio.TERMO_COMPROMISSO_INSTITUICAO_DE_COTAS_DE_RESERVA_AMBIENTAL_ESTADUAL, tcraeCar.getNumeroRelatorio(), codigoSeguranca, FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());

            } catch (RelatorioTcraeWrapperException | IOException e) {
                log.error(e.getMessage(), e);
                facesUtil.addErrorMessage(null, "Não foi possível realizar o download do Termo de Compromisso de Instituição de Cota. Caso o erro persista entre em contato com o nosso suporte");
            }
        } else {
            facesUtil.addInfoMessage(null, " Não é possível emitir Termo de Compromisso de Instituição de Cotas para o TCRAE nesta situação");
        }
    }

    public void imprimeRelatorioTCRAE(TcraeCar tcraeCar) {
        try {
            String codigoSeguranca = geraCodigodeSegurancaTitulo(tcraeCar);
            iDownloadTcraeCar.realizarDownloadTermoCompromissoTcrae(TipoRelatorio.TITULO_COTAS_RESERVA_AMBIENTAL_ESTADUAL, tcraeCar.getNumeroRelatorio(), codigoSeguranca, FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());

        } catch (RelatorioTcraeWrapperException | IOException e) {
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
        }
    }

    public String geraCodigodeSegurancaTitulo(TcraeCar tcraeCar) {
        return geraNumeroQrCodeTCRAECar(TipoRelatorio.TITULO_COTAS_RESERVA_AMBIENTAL_ESTADUAL, tcraeCar);
    }

    public String geraCodigodeSegurancaTermo(TcraeCar tcraeCar) {
        return geraNumeroQrCodeTCRAECar(TipoRelatorio.TERMO_COMPROMISSO_INSTITUICAO_DE_COTAS_DE_RESERVA_AMBIENTAL_ESTADUAL, tcraeCar);

    }

    private String geraNumeroQrCodeTCRAECar(TipoRelatorio tipoRelatorio, TcraeCar tcraeCar) {
        String codigoseguranca = null;
        String codigo = String.valueOf(tcraeCar.getId());
        SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
        codigoseguranca = securityCodeCarUtil.geraCodigoDeSegurancaRelatorio(codigo, tipoRelatorio);
        tcraeCar.setCodigoSeguranca(codigoseguranca);
        tcraeCarBO.save(tcraeCar);

        return codigoseguranca;
    }

    private Integer geraNumeroRelatorio(CAR model) {
        if (model.getNumeroTituloCotas() == null) {
            model.setNumeroTituloCotas(sequenciaBO.sequenciaTituloDeCotas());
            bo.save(model);
        }
        return model.getNumeroTituloCotas();
    }

    public boolean validaImpressaoTermo(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        return carBO.validaImpressaoTermo(alternativaCompensacaoCar);
    }

    public String arquivoMovimentacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        return carBO.retornaArquivoMovimentacao(alternativaCompensacaoCar);
    }

    private String generateSecurityCodMovimentacao(MovimentacaoCompensacao movimentacaoCompensacao) {
        SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
        movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setCodigoSeguranca(securityCodeCarUtil.geraCodigoDeSegurancaRelatorio(String.valueOf(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getId()), TipoRelatorio.TERMO_COMPENSACAO_RL));
        carBO.updateMovimentacao(movimentacaoCompensacao);
        return movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getCodigoSeguranca();
    }

    private String generateSecurityCodTituloCotas() {
        SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
        model.setCodSegurancaTitulo(securityCodeCarUtil.geraCodigoSeguranca(model.getId()));
        carBO.save(model);
        return model.getCodSegurancaTitulo();
    }

    private void generateSecurityCodTermoCancelamentoCompensacao(SolicitacaoCancelamentoTCRAE cancelamentoTCRAE) {
        if (cancelamentoTCRAE != null && cancelamentoTCRAE.getCodigoSeguranca() == null) {
            SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
            cancelamentoTCRAE.setCodigoSeguranca(securityCodeCarUtil.geraCodigoDeSegurancaRelatorio(cancelamentoTCRAE.getId().toString(),
                    TipoRelatorio.TERMO_CANCELAMENTO_RL));
            carBO.updateSolicitacaoCancelamentoCompensacao(cancelamentoTCRAE);
        }
    }

    private void geraNumeroQRCode(CAR model) {
        if (model.getCodigoSeguranca() != null) {
            carBO.geraCodigoSeguranca(model);
        }
    }


    public void imprimirTermoExecucaoPrada() {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            ICarBO iCarBO = new CarBO();

            Double appRecuperarRetorno = iCarBO.getAreaDeRecomposicaoDeApp(model);
            String appRecuperar = new DecimalFormat("###,##0.0000").format(appRecuperarRetorno);

            Double deficitRLRetorno = getDeficitReservaLegal();
            String deficitRL = new DecimalFormat("###,##0.0000").format(deficitRLRetorno);

            Map<String, Object> params = new HashMap<String, Object>();
            params.put("id", model.getId());
            params.put("deficitRL", deficitRL);
            params.put("appRecuperar", appRecuperar);
            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
            params.put("IMAGE_DIR", imageDir);
            String port = String.valueOf(request.getServerPort());
            String serverName = request.getScheme() + "://" + request.getServerName();
            params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));

            String report = reportUtil.getCaminhoArquivo() + "/" + "termoExecucaoPradaCARMS.jasper";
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

    public boolean imovelPossuiRLEmOutroImovelCondominioEPossuiMenosDeQuatroModulosFiscais() {
        return carBO.isPossuiRLEmOutroImovelCondominioEPossuiMenosDeQuatroModulosFiscais(model);
    }

    public boolean imovelPossuiRLEmOutroImovelCondominio() {
        return carBO.isPossuiRLEmOutroImovelCondominio(model);
    }

    public boolean renderedMSMaisSustentavel() {
        return imovelPossuiRLEmOutroImovelCondominioEPossuiMenosDeQuatroModulosFiscais()
                && (model.getRegularizacaoPassivoApp() == null || model.getRegularizacaoPassivoApp().getPossuiPassivoApp() == null
                || !model.getRegularizacaoPassivoApp().getPossuiPassivoApp()) ? false : true;
    }

    public boolean isImovelPossuiMenosOuIgualQuatroModulosFiscais() {
        return carBO.isImovelPossuiMenosOuIgualQuatroModulosFiscais(model);
    }

    public List<ParecerProcessoAdministrativo> getListPareceres() {
        return listPareceres;
    }

    public void setListPareceres(List<ParecerProcessoAdministrativo> listPareceres) {
        this.listPareceres = listPareceres;
    }

    private boolean contemBiomaMataAtlantica(List<Bioma> biomas) {
        for (Bioma bioma : biomas) {
            if ("BIOMA MATA ATLÂNTICA".equals(bioma.getNome()))
                return true;
        }
        return false;

    }

    public String getArquivoParecer() {
        return arquivoParecer;
    }

    public void changeBiomaPantanal(ValueChangeEvent event) {
        Bioma tipoSelecionado = (Bioma) event.getNewValue();

        if (!(tipoSelecionado instanceof Bioma)) {
            return;
        }

        if (validaSeExisteMovimentacoesAtiva()) {
            this.facesUtil.addWarningMessage(null, "Não é possível alterar o bioma, pois existem movimentações ativas.");
            return;
        }

        List<Bioma> biomasImovel = new ArrayList<Bioma>();
        biomasImovel = getBiomasImovel();

        List<ContaCorrenteCompensacao> contas = carBO.getAllContasCorrenteComSaldoAtualTCRAE(this.model);
        for (ContaCorrenteCompensacao conta : contas) {
            if (BIOMA_PANTANAL.equals(conta.getBioma().getNome()) || BIOMA_PANTANAL.equals(tipoSelecionado.getNome())) {
                conta.setBioma(tipoSelecionado);
                if (Boolean.FALSE.equals(conta.getAtivo())) {
                    carBO.desfazAtualizacaoContaCorrenteTCRAE(this.model, conta);
                } else {
                    carBO.atualizaContaCorrenteTCRAE(this.model, conta);
                }
            } else if (PANTANAL_CERRADO.equals(conta.getBioma().getDescricao()) || BIOMA_CERRADO.equals(tipoSelecionado.getNome())) {
                conta.setBioma(tipoSelecionado);
                carBO.atualizaContaCorrenteTCRAE(this.model, conta);
                break;
            }
        }
        getMapSaldoCompensacaoCarTCRAE();
    }

    public double descontarAreaDoBiomaMataAtlanticaNoBiomaPantanal() {
        return areaImovelBO.descontarAreaDoBiomaMataAtlanticaNoBiomaPantanal(areasImovel, model, getMataAtlantica());
    }

    public Bioma getMataAtlantica() {
        return new BiomaBO().getBiomaMataAtlantica();
    }

    public String getAreaUsoRestritoQueNaoPossuiClasse() {
        return AreaUsoRestritoQueNaoPossuiClasse.AREA_DE_USO_RESTRITO_DA_PLANICE_INUNDAVEL_DO_PANTANAL_EM_FRAGMENTO_DE_MATA_ATLANTICA.getDescricao();
    }


    public void setArquivoParecer(String arquivoParecer) {
        this.arquivoParecer = arquivoParecer;
    }

    public String getMotivoRecusaTransacaoTCRAE() {
        return motivoRecusaTransacaoTCRAE;
    }

    public void setMotivoRecusaTransacaoTCRAE(String motivoRecusaTransacaoTCRAE) {
        this.motivoRecusaTransacaoTCRAE = motivoRecusaTransacaoTCRAE;
    }

    public MovimentacaoCompensacao getMovimentacaoCompensacao() {
        return movimentacaoCompensacao;
    }

    public void setMovimentacaoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao) {
        this.movimentacaoCompensacao = movimentacaoCompensacao;
    }

    public List<Bioma> getBiomasTCRAE() {
        List<Bioma> biomas = carBO.buscaBiomasTCRAE(model);

        if (biomas == null) {
            return null;
        }

        for (Bioma bioma : biomas) {
            if (getBiomaPantanal().equals(bioma)) {
                biomasTCRAE = new ArrayList<>();
                biomasTCRAE.add(biomaBO.getBiomaPantanal());
                biomasTCRAE.add(biomaBO.getBiomaCerrado());
                break;
            }
        }

        return biomasTCRAE;
    }

    public void setBiomasTCRAE(List<Bioma> biomasTCRAE) {
        this.biomasTCRAE = biomasTCRAE;
    }

    public Boolean getContemBiomaPantanalRenderer() {
        return contemBiomaPantanalRenderer = contemBiomaPantanal(getBiomasTCRAE());
    }

    public void geraUrlReciboSicar() {
        if (model.getReciboCarNacional() != null && model.getId() != null) {
            //urlReciboCar = "http://s1380.ms/api/integracao-sicar/sicar/gerarUrlRecibo/" + model.getId();
            urlReciboCar = HostClient.HOST_URL_RECIBO_SICAR + "/" + model.getId();
            try {
                urlReciboCar = new MicroServiceSicarClient().getUrlReciboSicar(urlReciboCar);
                FacesContext.getCurrentInstance().getExternalContext().redirect(urlReciboCar);
            } catch (Exception e) {
                e.printStackTrace();
                facesUtil.addErrorMessage(null, "O Sistema de Integração do CAR Nacional (SICAR) encontra-se inoperante no momento (o site está fora do ar!). Tente novamente mais tarde.");
            }
        }
    }

    public void retificarCar() {
        String retorno = null;

        if (getRetornoSicar() != null && getRetornoSicar().getCAR() != null
                && getRetornoSicar().getCAR().getDataRetornoSicar() != null) {
            try {
                Date dataSicar = new Date(getRetornoSicar().getCAR().getDataRetornoSicar().getYear(),
                        getRetornoSicar().getCAR().getDataRetornoSicar().getMonth(),
                        getRetornoSicar().getCAR().getDataRetornoSicar().getDate());
                Date dataAtual = new Date(new Date().getYear(), new Date().getMonth(), new Date().getDate());

                if (dataSicar.before(dataAtual)) {
                    retorno = new MicroServiceSicarClient().retificarCar(model.getId());
                    facesUtil.addInfoMessage(null, retorno);
                } else {
                    facesUtil.addInfoMessage(null, "Uma retificação do seu imóvel já foi enviada hoje. é permitido enviar somente uma retificação por dia. Tente novamente amanhã.");
                }

            } catch (Exception e) {
                e.printStackTrace();
                facesUtil.addErrorMessage(null, "O Sistema de Integração do CAR Nacional (SICAR) encontra-se inoperante no momento (o site está fora do ar!). Tente novamente mais tarde.");
            }
        }
    }

    public void setContemBiomaPantanalRenderer(Boolean contemBiomaPantanalRenderer) {
        this.contemBiomaPantanalRenderer = contemBiomaPantanalRenderer;
    }

    public Bioma getBiomaTCRAE() {
        ContaCorrenteCompensacao conta = carBO.getBiomaTCRAE(this.model);
        if (conta != null) {
            return this.biomaTCRAE = conta.getBioma();
        }
        return this.biomaTCRAE = biomaBO.getBiomaPantanal();
    }

    public void setBiomaTCRAE(Bioma biomaTCRAE) {
        this.biomaTCRAE = biomaTCRAE;
        getBiomaTCRAE();
    }


    public Bioma getBiomaPantanal() {
        if (biomaPantanal == null) {
            biomaPantanal = biomaBO.getBiomaPantanal();
        }

        return biomaPantanal;
    }

    public void setBiomaPantanal(Bioma biomaPantanal) {
        this.biomaPantanal = biomaPantanal;
    }

    public List<Processo> findListProcessoLicenciamentoByCar() {
        return processoBO.findProcessoLicenciamentoByCar(model);
    }

    public Licenca findLicencaProcesso() {
        List<Licenca> licencas = licencaBO.findAllByProcessoESituacao(getProcessoselect(), SituacaoLicenca.EMITIDA);
        licencaDetail = null;
        if (!licencas.isEmpty()) {
            licencaDetail = licencas.get(0);

        }

        return licencaDetail;
    }

    public boolean verificaSeTemLicenca(Processo processo) {
        List<Licenca> licencas = licencaBO.findAllByProcessoESituacao(processo, SituacaoLicenca.EMITIDA);
        if (!licencas.isEmpty()) {
            return true;
        }
        return false;
    }

    public void imprimirLicenca() {
        try {
            imprimirEmitida(licencaDetail);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void imprimirEmitida(Licenca licenca) throws Exception {
        byte[] pdf = geraImpressao(licenca);
        String fileprefix = "LICENCA_" + licenca.getNumeracaoAnual().replace("/", "");
        ReportUtil.view(fileprefix, pdf);
    }

    private byte[] geraImpressao(Licenca licenca) throws Exception {
        Map<String, Object> params = new HashMap<String, Object>();
        if (licenca != null) {
            if (licenca.getId() == null) {
                throw new NullPointerException("O valor do id da licença é obrigatório.");
            } else {
                params.put("pkLicenca", licenca.getId().toString());
            }
        }

        byte[] documentoLicenca = JasperUtil.export(getCaminhoRelatorio(licenca), params);

        Empreendimento empreendimento = licenca.getProcesso().getEmpreendimento();
        if (empreendimento.possuiShapefile()) {
            byte[] documentoMapa = new ShapeRenderUtil().renderShapeToPDF(licenca);
            return JasperUtil.merge(documentoLicenca, documentoMapa);
        } else {
            return documentoLicenca;
        }
    }

    private String getCaminhoRelatorio(Licenca licenca) {
        String path = null;
        if (ObjectUtil.allNotNull(licenca, licenca.getRelatorio())) {

            String uri = licenca.getRelatorio().getFileName();

            if (ObjectUtil.allNotNull(licenca.getProcesso(), licenca.getProcesso().getEmpreendimento(), licenca.getProcesso().getEmpreendimento().getCar())) {
                int indexStr = StringUtils.lastIndexOf(licenca.getRelatorio().getFileName(), ".");
                StringBuilder stringBuilder = new StringBuilder(licenca.getRelatorio().getFileName());
                uri = stringBuilder.insert(indexStr, "CAR").toString();
            }

            path = FacesUtil.getFacesContext().getExternalContext().getRealPath(uri);
        }
        return path;
    }

    public void validaReativacaoCar() {
        try {
            if (model == null) {
                this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return;
            }

            if (SituacaoCar.SUSPENSO.equals(model.getSituacaoCar())) {
                if (validarSeCarEstaBloqueadoParaReativacao(model)) {
                    facesUtil.addWarningMessage(null, "A ação encontra-se bloqueada por \"DETERMINação JUDICIAL\".");
                    return;
                }
                if (SituacaoPagamentoCar.ISENTO.equals(model.getSituacaoPagamento())) {
                    reativarCarIsento(this.model);

                    this.facesUtil.addWarningMessage(null, "O CAR foi reativado");
                    return;
                } else {
                    this.facesUtil.addInfoMessage(null, "Foi emitido um boleto para pagamento com o prazo de 90 dias a partir da primeira emissão. " +
                            "A Reativação do cadastro só será efetivada após o pagamento do boleto. Caso precise de uma segunda via do boleto clique na opção Imprimir > Boleto de Reativação.");
                }
            } else {
                this.facesUtil.addWarningMessage(null, "Somente cadastros que estejam na situação Suspenso podem ser reativados. " +
                        "Caso seu CAR esteja Pendente utilize as opções Editar ou Retificar.");
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void reativarCarIsento(CAR carIsento) {
        List<OficioPendencia> oficiosByCar = oficioPendenciaBO.findAllByProcessoAdministrativo(this.model);

        for (OficioPendencia oficio : oficiosByCar) {
            if (SituacaoOficioPendencia.ENVIADO.equals(oficio.getSituacao())) {
                alterarOficioPendencia(carIsento, oficio);

                persistirCarComoPendente(carIsento);

                enviaEmailParticipesCAR(carIsento.getProcessoAdministrativoParticipes(), carIsento);
            }
        }
    }

    private boolean validarSeCarEstaBloqueadoParaReativacao(CAR car) {
        List<String> carsBloqueados = new ArrayList<>();
        //carsBloqueados.add("CARMS0000633");
        return (car.getNumero() != null && carsBloqueados.contains(car.getNumero())) ? true : false;
    }

    private void persistirCarComoPendente(CAR carIsento) {
        carIsento.setSituacaoCar(SituacaoCar.PENDENTE);
        carBO.save(carIsento);
    }

    private void alterarOficioPendencia(CAR carIsento, OficioPendencia oficio) {
        oficio.setDataVencimento(buildDataPrazo(new Date(), carIsento.getTipoProcesso().getPrazo()));
        oficioPendenciaBO.save(oficio);
    }

    private Date buildDataPrazo(Date dataDeHoje, Integer prazo) {
        Calendar c = Calendar.getInstance();
        c.setTime(dataDeHoje);
        c.add(Calendar.DATE, +prazo);
        return c.getTime();
    }

    private void enviaEmailParticipesCAR(List<ProcessoAdministrativoParticipe> participes, CAR model) {
        boolean ocorreuErro = false;

        for (ProcessoAdministrativoParticipe participe : participes) {
            try {
                enviarEmail(participe.getPessoa(), model, "car/templates/reativacaocar.html", "CAR-Reativação");
            } catch (Exception e) {
                log.error(e.getMessage(), e);

                ocorreuErro = true;
            }
        }

        if (ocorreuErro) {
            facesUtil.addErrorMessage(null, "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }
    }

    private void enviarEmail(Pessoa pessoa, CAR model, String path, String subject) throws Exception {
        if (pessoa == null) {
            throw new Exception("Pessoa Não encontrada!");
        }

        if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
            throw new Exception("E-mail Não encontrado!");
        }
        try {
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile(path);

            Map<String, Object> map = new HashMap<String, Object>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("IMOVEL.NOME", model.getImovel().getNome());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("PESSOA.EMAIL", pessoa.getEmail());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate, map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject(subject);
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }
    }

    public void emitirBoletoReativacaoCar() {
        try {
            emitirBoleto(null, true);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void emitirBoletoCustasProcessuaisAnaliseCar(Boleto boleto) {
        try {
            emitirBoleto(boleto, false);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }


    public StreamedContent downloadArquivoTermoTCRAE() {
        try {
            InputStream stream = new FileInputStream(FacesContext.getCurrentInstance().getExternalContext().getRealPath("") + "/public/static/Termo_de_Compromisso_TCRAE.pdf");
            return new DefaultStreamedContent(stream, "application/pdf", "Termo de Compromisso TCRAE.pdf");
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Erro ao fazer o download do Termo de compromisso, arquivo Não encontrado!");
            return null;
        }
    }


    public StreamedContent downloadArquivoTermoSolicitacaoCompensacaoTCRAE() {
        try {
            InputStream stream = new FileInputStream(FacesContext.getCurrentInstance().getExternalContext().getRealPath("") + "/public/static/Termo_Solicitacao_de_Compensacao_TCRAE.pdf");
            return new DefaultStreamedContent(stream, "application/pdf", "Termo Solicitação de Compensasão TCRAE.pdf");
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Erro ao fazer o download do Termo de compromisso, arquivo Não encontrado!");
            return null;
        }
    }

    public void deletarParticipeProcessoAdministrativo(ProcessoAdministrativoParticipe processoAdministrativoParticipe) {
        try {
            if (ObjectUtil.allNotNull(processoAdministrativoParticipe)) {
                processoAdministrativoParticipeBO.delete(processoAdministrativoParticipe);
                listParticipantes.remove(processoAdministrativoParticipe);
            }
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao deletar este participe!");
        }
    }

    public Boolean isRequerente() {
        if (ObjectUtil.allNotNull(model, security.getLoggedIn())) {
            if (CodigoPapel.REQUERENTE.getValue().equals(processoAdministrativoParticipeBO.getPapeisOfPessoaFromProcesso(security.getLoggedIn(), model).toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public SecurityMB getSecurity() {
        return security;
    }

    public String verCompensacoes() {
        try {
            if (model == null) {
                this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }

            if (!carBO.validaCarComCompensacoes(model)) {
                this.facesUtil.addWarningMessage(null, "Esta área do sistema é reservada para CARs que possuem Compensações de Reserva Legal.");
                return null;
            }

            carregaListasTelaCompensacoes();
            this.requerentePrincipalTransacaoMovimentacao = buscarRequerentePrincipalParaTranscoesMovimentacao();

            return "compensacaotcrae_beneficiario?faces-redirect=true";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private void carregaListasTelaCompensacoes() {
        listDocumentoPropriedadeImovel.clear();
        listDocumentoPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis(model);
        if (CollectionUtils.isEmpty(model.getDocumentoPropriedadeImoveis())) {
            model.getDocumentoPropriedadeImoveis().addAll(listDocumentoPropriedadeImovel);
        }
        tcraeCarCompensacao = carBO.buscaTcraeCarByCar(model);
        if (tcraeCarCompensacao != null) {
            carregaListaDocumentoPropriedadeImovel();
        }
    }

    private DocumentoPropriedadeImovel getDocumentoPropriedadeImovelClonado(DocumentoPropriedadeImovel documentoPropriedadeImovelOriginal) {
        DocumentoPropriedadeImovel documentoPropriedadeImovelClone = SerializationUtil.clone(documentoPropriedadeImovelOriginal);
//		ObjectUtil.deepResetID(documentoPropriedadeImovelClone);
        return documentoPropriedadeImovelClone;
    }

    private void carregaListaDocumentoPropriedadeImovel() {
        documentoPropriedadeImovelCompensacoesList.clear();
        for (DocumentoPropriedadeImovel documentoPropriedadeImovelOriginal : model.getDocumentoPropriedadeImoveis()) {
            documentoPropriedadeImovelCompensacoesList.add(getDocumentoPropriedadeImovelClonado(documentoPropriedadeImovelOriginal));
        }
    }


    public void validaCarCompensacao() {
        try {
            if (model == null) {
                this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void baixarSolicitacaoCompensacao() {
        try {
            if (this.movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao() == null) {
                facesUtil.addWarningMessage(null, "Esta movimentação Não possui transação associada!");
                return;
            }

            if (this.movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao().getNumeroRelatorio() == null) {
                this.movimentacaoCompensacaoTcrae = carBO.geraNumeroRelatorioSolicitacaoBeneficiario(this.movimentacaoCompensacaoTcrae);
            }
            imprimirSolicitacaoCompensacaoBeneficiario(this.movimentacaoCompensacaoTcrae);

        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
        }
    }

    public void visualizarSolicitacaoCompensacaoBeneficiarioByAlternativaCompensacaoCar(AlternativaCompensacaoCar altertAlternativaCompensacaoCar) {
        visualizarSolicitacaoCompensacaoBeneficiario(movimentacaoCompensacaoBO.buscaMovimentacaoByAlternavivaCompensacao(altertAlternativaCompensacaoCar));
    }

    public void visualizarSolicitacaoCompensacaoBeneficiario(MovimentacaoCompensacao movimentacaoCompensacao) {
        try {
            if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() == null) {
                facesUtil.addWarningMessage(null, "Esta movimentação Não possui transação associada!");
                return;
            }
            imprimirSolicitacaoCompensacaoBeneficiario(movimentacaoCompensacao);

        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
        }
    }

    public void visualizarSolicitacaoCancelamentoCompensacaoByAlternativaCompensacaoCar(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        visualizarSolicitacaoCancelamentoCompensacao(movimentacaoCompensacaoBO.buscaMovimentacaoByAlternavivaCompensacao(alternativaCompensacaoCar));
    }

    public void visualizarSolicitacaoCancelamentoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao) {
        try {
            if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getSolicitacaoCancelamentoTCRAE() == null) {
                facesUtil.addWarningMessage(null, "Esta movimentação Não possui solicitação de cancelamento associada!");
                return;
            }
            movimentacaoCompensacaoTcrae = movimentacaoCompensacao;
            imprimeRelatorioSolicitacaoCancelamento();

        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar imprimir o relatório. Favor contate o suporte técnico.");
        }
    }

    public void visualizarTermoCancelamentoCompensacaoByAlternativaCompensacaoCar(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        visualizarTermoCancelamentoCompensacao(movimentacaoCompensacaoBO.buscaMovimentacaoByAlternavivaCompensacao(alternativaCompensacaoCar));
    }

    public void visualizarTermoCancelamentoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao) {
        try {
            if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getSolicitacaoCancelamentoTCRAE() == null) {
                facesUtil.addWarningMessage(null, "Esta movimentação Não possui termo de cancelamento associado!");
                return;
            }
            movimentacaoCompensacaoTcrae = movimentacaoCompensacao;
            imprimirTermoCancelamentoTcrae();

        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar imprimir o relatório. Favor contate o suporte técnico.");
        }
    }

    public void geraNumeroTermoInstituicaoCota() {
        try {
            validaCarCompensacao();
            tcraeCarCompensacao = carBO.buscaTcraeCarByCar(model);
            imprimirTermoCompromissoInstituicaoCota(tcraeCarCompensacao.getId());
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
        }
    }

    public void imprimirSolicitacaoCompensacaoBeneficiario(MovimentacaoCompensacao movimentacaoCompensacao) {
        try {
            movimentacaoCompensacao = geraNumeroQrCodeMovimentacaoCompensacao(movimentacaoCompensacao,
                    TipoRelatorio.TERMO_SOLICITACAO_COMPENSACAO_RL); // gerar codigo de segurança

            this.downloadTermoDeSolicitacaoCompensacaoDeReservaLegal.realizarDownloadTermoDeSolicitacaoCompensacaoDeReservaLegal(movimentacaoCompensacao.getCodigoSeguranca(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());

        } catch (IOException | TermoDeSolicitacaoCompensacaoDeReservaLegalException e) {
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Não foi possível realizar o download do termo de solicitação de Compensasão. Caso o erro persista entre em contato com o nosso suporte");
        }

    }

    private Map<String, Object> preencheParametrosRelatorioCompensacao(Map<String, Object> params, MovimentacaoCompensacao movimentacaoCompensacaoDoacao) throws SGIException {
        try {
            TransferenciaCotasTCRAE transferenciaCotasTCRAEOrigem = recuperaTransferenciaOrigem(movimentacaoCompensacaoDoacao);

            if (movimentacaoCompensacaoDoacao.getContaCorrenteConpensacao() != null
                    && movimentacaoCompensacaoDoacao.getContaCorrenteConpensacao().getTcraeCar() != null) {
                params.put("IdTcraeCar", movimentacaoCompensacaoDoacao.getContaCorrenteConpensacao().getTcraeCar().getId());
            } else if (movimentacaoCompensacaoDoacao.getContaCorrenteConpensacao() == null &&
                    (movimentacaoCompensacaoDoacao.getContaCorrentePessoaOrigem() != null && movimentacaoCompensacaoDoacao.getContaCorrentePessoaOrigem().getTcraeCar() != null)) {
                params.put("IdTcraeCar", movimentacaoCompensacaoDoacao.getContaCorrentePessoaOrigem().getTcraeCar().getId());
            }

            if (transferenciaCotasTCRAEOrigem != null && transferenciaCotasTCRAEOrigem.getTransferenciaOrigem() != null) {
                params.put("numeroTransferenciaOrigem", Integer.valueOf(transferenciaCotasTCRAEOrigem.getTransferenciaOrigem().getNumero()));
            } else if (transferenciaCotasTCRAEOrigem != null) {
                params.put("numeroTransferenciaOrigem", Integer.valueOf(transferenciaCotasTCRAEOrigem.getNumero()));
            }

            if (transferenciaCotasTCRAEOrigem != null) {
                params.put("numeroTransferenciaAnterior", recuperaTransferenciaAnterior(movimentacaoCompensacaoDoacao) != null ?
                        Integer.valueOf(recuperaTransferenciaAnterior(movimentacaoCompensacaoDoacao).getNumero()) : Integer.valueOf(transferenciaCotasTCRAEOrigem.getNumero()));
                params.put("idTransferencia", recuperaTransferenciaAtual(movimentacaoCompensacaoDoacao) != null ?
                        recuperaTransferenciaAtual(movimentacaoCompensacaoDoacao).getId() : transferenciaCotasTCRAEOrigem.getId());
            }
            return params;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro inesperado ao gerar relatório para impressão!");
        }
    }

    private boolean verificasePossuiCompensacaoUC() {
        return carBO.verificasePossuiCompensacaoUC(model);
    }

    public void imprimirTermoCancelamentoTcrae() {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            if (model != null) {
                Map<String, Object> params = new HashMap<>();
                params.put("idCarDoador", movimentacaoCompensacaoTcrae.getCarOrigem().getId());
                params.put("idCarBeneficiario", movimentacaoCompensacaoTcrae.getCarDestino().getId());
                params.put("numeroTermo", movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao().getNumeroRelatorio());
                params.put("secretaria", secretariaBO.getSecretaria());
                params.put("idMovimentacao", movimentacaoCompensacaoTcrae.getId());
                params.put("usuarioImpressao", security.getLoggedIn().getNomePessoa());
                generateSecurityCodTermoCancelamentoCompensacao(carBO.findSolicitacaoCancelamentoByTransacao(movimentacaoCompensacaoTcrae));

                HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
                String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
                params.put("IMAGE_DIR", imageDir);
                params.put("SERVER_NAME", consumerTransparencia.createServerName());

                String report = reportUtil.getCaminhoArquivo() + "/" + "termoCancelamentoTCRAE.jasper";
                JasperPrint print = JasperFillManager.fillReport(report, params, conn);
                reportUtil.imprimeRelatorio("application/pdf", "TermoCancelamentoCompensacao", print);
            }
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

    public List<DocumentoPropriedadeImovel> getListDocumentosPropriedadeImovel() {
        List<DocumentoPropriedadeImovel> documentosPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis(model);
        return documentosPropriedadeImovel;
    }

    public List<MovimentacaoCompensacao> getListMovimentacoesTCRAEDoBeneficiario() {

        if (listMovimentacoesTCRAEDoBeneficiario == null) {
            listMovimentacoesTCRAEDoBeneficiario = movimentacaoCompensacaoBO.findMovimentacoesByCarBeneficiarioPendentes(model);

        }
        for (MovimentacaoCompensacao movimentacaoCompensacao : listMovimentacoesTCRAEDoBeneficiario) {
            carregaSolicitacaoCancelamento(movimentacaoCompensacao);
        }

        return listMovimentacoesTCRAEDoBeneficiario;
    }

    public List<TransacaoMovimentacaoCompensacao> getListTransacoesTCRAE() {
        return carBO.getListTransacoesTCRAE(model);
    }

    public void aceitarTransacaoTCRAE(MovimentacaoCompensacao movimentacaoCompensacao) {
        try {
            CompensacaoTCRAEWrapper compensacaoTCRAEWrapper = new CompensacaoTCRAEWrapper(
                    AcaoTransacaoCompensacaoTCRAE.ACEITAR,
                    security.getLoggedIn(),
                    null,
                    movimentacaoCompensacao);
            carBO.aceitarRecusarMovimentacoesCompensacaoTCRAE(compensacaoTCRAEWrapper);
            limpaDadosTCRAE();
            facesUtil.addInfoMessage(null, "Transação realizada com sucesso! Aguardando aprovação do ÓRGÃO AMBIENTAL.");
            carBO.enviaEmailAceiteRecusaCompensacaoTCRAE(movimentacaoCompensacao, "car/templates/aceitepedidocompensacao.html");
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    public void recusarTransacaoTCRAE() {
        if (motivoRecusaTransacaoTCRAE == null || motivoRecusaTransacaoTCRAE.trim().isEmpty()) {
            facesUtil.addErrorMessage("msgRecusaTransacao", "Motivo Recusa - Preenchimento obrigatório.");
            return;
        }
        try {
            CompensacaoTCRAEWrapper compensacaoTCRAEWrapper = new CompensacaoTCRAEWrapper(
                    AcaoTransacaoCompensacaoTCRAE.RECUSAR,
                    security.getLoggedIn(),
                    this.motivoRecusaTransacaoTCRAE,
                    movimentacaoCompensacao);
            carBO.aceitarRecusarMovimentacoesCompensacaoTCRAE(compensacaoTCRAEWrapper);
            facesUtil.addInfoMessage(null, "Transação recusada com sucesso!");
            carBO.enviaEmailAceiteRecusaCompensacaoTCRAE(movimentacaoCompensacao, "car/templates/recusapedidocompensacao.html");
            limpaDadosTCRAE();
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    private void limpaDadosTCRAE() {
        this.movimentacaoCompensacao = null;
        motivoRecusaTransacaoTCRAE = null;
    }

    public boolean transacaoAtualNaoEhPendente(MovimentacaoCompensacao movimentacaoCompensacao) {
        if (!SituacaoMovimentoCompensacao.PENDENTE.equals(movimentacaoCompensacao.getSituacaoMovimentoCompensacao())) {
            return true;
        }
        return false;
    }

    public String fecharSolicitacoes() {
        return viewDefaultRedirect();
    }

    public void salvarBooleanoMostrarSaldoCar() {
        try {
            carBO.save(model);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    public void baixarRelatorioTCRAE() {
        geraNumeroTermoInstituicaoCota();
    }

    public void uploadSolicitacaoDoadorTCRAE(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.tcraeCarCompensacao != null) {
                String path = uploadMB.doUpload(event);
                tcraeCarCompensacao.setCaminhoRelatorioSolicitacaoTituloCotas(path);
            }
        }
    }

    public boolean validaSePodeAlterarTermoTCRAE() {
        return tcraeCarCompensacao != null && tcraeCarCompensacao.getCaminhoRelatorioSolicitacaoTituloCotas() != null
                && SituacaoCar.APROVADO.equals(model.getSituacaoCar());
    }

    public void baixarRelatorioTituloCotasReservaAmbientalEstatual() {
        try {
            if (!SituacaoCar.INCOMPLETO.equals(model.getSituacaoCar())) {
                imprimeRelatorioTCRAE(tcraeCarCompensacao);
            }
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
        }

    }

    private boolean validaSalvarSolicitacaoTCRAE() {
        if (tcraeCarCompensacao.getCaminhoRelatorioSolicitacaoTituloCotas() == null) {
            facesUtil.addWarningMessage(null,
                    "Termo de Compromisso de Instituição de Cota de Reserva Ambiental Estadual Assinado - Preenchimento obrigatório.");
            return false;
        }
        return true;
    }

    private void criaCopiaCAR() {
        model = retificacaoCARBO.snapshot(model, (PessoaFisica) security.getLoggedIn());
    }

    public String salvarSolicitacaoDeTituloTCRAEDoador() {
        try {
            if (validaSalvarSolicitacaoTCRAE()) {
                if (tcraeCarCompensacao.isPersistent()) {
                    carBO.validaSolicitacaoDeTituloTCRAEDoador(model, tcraeCarCompensacao, CodigoDocumentoTCRAE.DOADOR_TERMO_COMPROMISSO, pessoa);
                    return viewDefaultRedirectMessageSalvarCompensacoes();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao salvar Solicitação de Titulo de Cotas TCRAE");
        }
        return null;
    }

    private void deixaInscritoSeNaoExistirPendencia() {
        if (carBO.verificaseNaoExistemPedencias(model).isEmpty()) {
            model.setSituacaoCar(SituacaoCar.INSCRITO);
            carBO.save(model);
        }

    }

    private ProcessoAdministrativoPendencia fechaPendenciaDocumental(TcraeCar tcraeCarCompensacao) {
        ProcessoAdministrativoPendencia pendencia = carBO.
                findPendenciaDocumentalTCRAEByProcessoAdministrativo(model, TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
        List<TcraeCar> tcraeCars = tcraeCarBO.findAllByCAR(model);
        boolean podeFecharPendencia = true;
        for (TcraeCar tcraeCar : tcraeCars) {
            if (tcraeCar.getCaminhoRelatorioSolicitacaoTituloCotas() == null
                    && tcraeCarCompensacao.getId() != tcraeCar.getId()
                    && tcraeCarCompensacao != null) {
                podeFecharPendencia = false;
            }
        }
        if (pendencia != null && podeFecharPendencia) {
            pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
            return pendencia;
        }
        return null;
    }

    public boolean getPodeBaixarRelatorioTCRAE() {
        return !SituacaoCar.INCOMPLETO.equals(model.getSituacaoCar()) && temTCRAEPendente();
    }

    private boolean temTCRAEPendente() {
        return tcraeCarCompensacao != null && SituacaoTcraeCar.PENDENTE.equals(tcraeCarCompensacao.getSituacaoTcraeCar());
    }

    public boolean renderizaTituloDeCotasEMatricula() {
        return SituacaoCar.APROVADO.equals(model.getSituacaoCar()) && ValidaSituacaoTCRAEAguardandoAprovacao();
    }

    private boolean ValidaSituacaoTCRAEAguardandoAprovacao() {
        return SituacaoTcraeCar.AGUARDANDODOCUMENTACAO.equals(tcraeCarCompensacao.getSituacaoTcraeCar());
    }

    public void uploadTituloDoadorTCRAE(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.tcraeCarCompensacao != null) {
                String path = uploadMB.doUpload(event);
                tcraeCarCompensacao.setCaminhoRelatorioTituloCotas(path);
            }
        }
    }

    public boolean renderSolicitacaoDeTCRAEBySituacoesCarAndTCRAE() {
        return tcraeCarCompensacao != null && !SituacaoCar.APROVADO.equals(model.getSituacaoCar())
                && SituacaoTcraeCar.PENDENTE.equals(tcraeCarCompensacao.getSituacaoTcraeCar());
    }

    public boolean renderRelatorioDeTCRAEBySituacoesCarAndTCRAE() {
        return tcraeCarCompensacao != null && SituacaoCar.APROVADO.equals(model.getSituacaoCar())
                && SituacaoTcraeCar.AGUARDANDODOCUMENTACAO.equals(tcraeCarCompensacao.getSituacaoTcraeCar());
    }

    public boolean renderAtualizacaoDeMatriculaTCRAEBySituacaoCarAndTCRAE() {
        return SituacaoCar.APROVADO.equals(model.getSituacaoCar())
                && Sets.asSet(SituacaoTcraeCar.DOCUMENTACAORESPONDIDA, SituacaoTcraeCar.REGULAR).contains(tcraeCarCompensacao.getSituacaoTcraeCar());
    }

    private String viewDefaultRedirectMessageSalvarCompensacoes() {
        endConversation();
        return facesUtil.redirectToPageWithMessage("default?faces-redirect=true", "Compensações salvas com sucesso!", SGIException.Level.INFO);
    }

    private String viewDefaultRedirectMessageSalvarTermoCancelamentoTCRAE() {
        endConversation();
        return facesUtil.redirectToPageWithMessage("default?faces-redirect=true", "Termo de Cancelamento de Compensasão enviada com sucesso!", SGIException.Level.INFO);
    }

    public String salvarTituloTCRAEDoador() {
        carBO.salvarDocumentoTCRAEEFechaPendenciaDocumental(model, tcraeCarCompensacao, security.getLoggedIn(), documentoPropriedadeImovelCompensacoesList);

        carBO.salvarProcessoAdministrativoDocumentoTCRAE(model, tcraeCarCompensacao.getCaminhoRelatorioTituloCotas(), CodigoDocumentoTCRAE.DOADOR_TITULO_COTAS);
        carBO.salvarProcessoAdministrativoDocumentoTCRAE(model, tcraeCarCompensacao.getCaminhoCertidaoITR(), CodigoDocumentoTCRAE.DOADOR_CERTIDAO_NEGATIVA_ITR);

        addAreaTotalDoDocumentoNoImovelCompensacoes();

        return viewDefaultRedirectMessageSalvarCompensacoes();
    }

    public void validaSalvarTCRAE() {
        if (tcraeCarCompensacao.getCaminhoRelatorioTituloCotas() == null) {
            facesUtil.addWarningMessage(null,
                    "Título de Cotas de Reserva Ambiental Estadual - Preenchimento obrigatório.");
            return;
        }

        if (tcraeCarCompensacao.getSituacaoTcraeCar().equals(SituacaoTcraeCar.AGUARDANDODOCUMENTACAO) &&
                tcraeCarCompensacao.getCaminhoCertidaoITR() == null) {
            facesUtil.addWarningMessage(null,
                    "Documento Certidão Negativa de Débitos do Imposto sobre a Propriedade Territorial Rural - ITR " +
                            "- Preenchimento obrigatório");
            return;
        }

    }

    public void uploadSolicitacaoCompensacao(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao() != null) {
                int indice = getListMovimentacoesTCRAEDoBeneficiario().indexOf(movimentacaoCompensacaoTcrae);

                String path = uploadMB.doUpload(event);

                this.movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao().setCaminhoRelatorioSolicitacaoCompensacao(path);
                getListMovimentacoesTCRAEDoBeneficiario().set(indice, this.movimentacaoCompensacaoTcrae);

            }
        }
    }

    public void uploadTermoCompensacao(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao() != null) {
                int indice = getListMovimentacoesTCRAEDoBeneficiario().indexOf(movimentacaoCompensacaoTcrae);

                String path = uploadMB.doUpload(event);

                this.movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao().setCaminhoRelatorioTermoCompensacao(path);
                getListMovimentacoesTCRAEDoBeneficiario().set(indice, this.movimentacaoCompensacaoTcrae);

            }
        }
    }

    public String salvarSolicitacaoDeCompensacaoBeneficiario() {
        if (validaTransacaoBeneficiario()) {
            carBO.confirmaDocumentacaoBeneficiarioSolicitacaoCompensacaoReservaLegal(model, listMovimentacoesTCRAEDoBeneficiario);
            this.possuiTransacaoMovimentacaoCompensacaoAceita = null;

            salvaProcessoAdministrativoDocumentoTCRAE();

            this.model.setSituacaoCar(SituacaoCar.INSCRITO);

            carBO.verificaSeCarPendente(model);

            carBO.save(model);

            return viewDefaultRedirectMessageSalvarCompensacoes();
        }
        return null;
    }

    private void salvaProcessoAdministrativoDocumentoTCRAE() {
        List<MovimentacaoCompensacao> movimentacoes = getListMovimentacoesTCRAEDoBeneficiario();
        if (!movimentacoes.isEmpty()) {
            for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoes) {
                if (((movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() != null)
                        && (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getCaminhoRelatorioSolicitacaoCompensacao() != null)) ||
                        ((movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() != null)
                                && (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getCaminhoRelatorioTermoCompensacao() != null))) {
                    TcraeCar tcraeCar = tcraeCarBO.findTcraeCarByTransacaoMovimentacaoCompensacao(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao());
                    TransferenciaCotasTCRAE transferenciaCotasTCRAE = transferenciaCotasBO.findTransferenciaByTransacaoMovimentacaoCompensacao(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao());
                    if (ObjectUtil.allNotNull(tcraeCar) || ObjectUtil.allNotNull(transferenciaCotasTCRAE)) {
                        carBO.salvarProcessoAdministrativoDocumentoTCRAE(model, tcraeCar, transferenciaCotasTCRAE,
                                movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getCaminhoRelatorioSolicitacaoCompensacao(),
                                CodigoDocumentoTCRAE.BENEFICIARIO_SOLICITACAO_COMPENSACAO);
                    }
                }
            }
        }
    }

    public String salvarTermoDeCancelamentoCompensacaoBeneficiario() {
        try {
            List<SolicitacaoCancelamentoTCRAE> solicitacoesCancelamento =
                    solicitacaoCancelamentoTcraeBO.findSolicitacoesCancelamentoTcraeAndSituacaoSolictacao(model, SituacaoSolicitacaoCancelamentoTCRAE.AGUARDANDO_DOCUMENTACAO);
            if (CollectionUtils.isNotEmpty(solicitacoesCancelamento)) {
                if (!validaTermosCancelamentoTcrae(solicitacoesCancelamento)) {
                    return viewDefaultRedirectValidarTermoCancelamento();
                }
                carBO.salvarProcessoAdministrativoDocumentoTCRAE(model,
                        this.solicitacaoCancelamentoTCRAE.getCaminhoRelatorioTermoCancelamento(),
                        CodigoDocumentoTCRAE.BENEFICIARIO_TERMO_CANCELAMENTO_COMPENSACAO);

                solicitacaoCancelamentoTcraeBO.salvarTermoDeCancelamentoCompensacaoBeneficiario(model, solicitacoesCancelamento);
            }
        } catch (SGIWarnException e) {
            e.printStackTrace();
            this.facesUtil.addWarningMessage(null, e.getMessage());

        } catch (SGIException e) {
            e.printStackTrace();
            this.facesUtil.addErrorMessage(null, e.getMessage());
        }
        return viewDefaultRedirectMessageSalvarTermoCancelamentoTCRAE();
    }

    private String viewDefaultRedirectValidarTermoCancelamento() {
        return facesUtil.redirectToPageWithMessage("compensacaotcrae_beneficiario.xhtml/?faces-redirect=true", "Para que seu pedido seja enviado ao órgão Ambiental, " +
                "É necessário anexar o Termo de Cancelamento de Compensasão de Reserva Legal.", Level.WARNING);
    }

    private boolean validaTermosCancelamentoTcrae(List<SolicitacaoCancelamentoTCRAE> solicitacoesCancelamento) {

        for (SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE : solicitacoesCancelamento) {
            if (StringUtils.isEmpty(solicitacaoCancelamentoTCRAE.getCaminhoRelatorioTermoCancelamento()) &&
                    SituacaoSolicitacaoCancelamentoTCRAE.AGUARDANDO_DOCUMENTACAO.equals(
                            solicitacaoCancelamentoTCRAE.getSituacaoSolicitacaoCancelamentoTCRAE())) {
                return false;
            }
        }
        return true;
    }

    private void atualizarDocumentosPropriedadeImovelCompensacaoes() {
        model.getDocumentoPropriedadeImoveis().clear();
        model.getDocumentoPropriedadeImoveis().addAll(documentoPropriedadeImovelCompensacoesList);
    }

    public String salvarCompensacaoBeneficiario() {
        if (validaTransacaoBeneficiario()) {
            carBO.salvarCompensacaoBeneficiario(model, documentoPropriedadeImovelCompensacoesList, this.listMovimentacoesTCRAEDoBeneficiario);
            this.possuiTransacaoMovimentacaoCompensacaoAguardandoDocumentacao = null;
            return viewDefaultRedirectMessageSalvarCompensacoes();
        }
        return null;
    }

    public void validarTransacaoBeneficiario() {
        validaTransacaoBeneficiario();
    }

    private boolean validaTransacaoBeneficiario() {
        ProcessoAdministrativoPendencia pendenciaAberta = carBO.findPendenciaDocumentalTCRAEByProcessoAdministrativo(model,
                TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);

        boolean todasSolicitacoesAnexadas = true;
        boolean todosTermosAnexados = true;

        StringBuilder carsSemAnexo = new StringBuilder();
        //verifica se todas as solicitações foram anexadas.
        for (MovimentacaoCompensacao movimentacaoCompensacao : this.listMovimentacoesTCRAEDoBeneficiario) {

            if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() != null) {
                if (EnumSet.of(SituacaoTransacaoMovimentacaoCompensacao.ACEITA, SituacaoTransacaoMovimentacaoCompensacao.AGUARDANDODOCUMENTACAO)
                        .contains(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getSituacaoTransacaoMovimentacaoCompensacao())) {
                    if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getCaminhoRelatorioSolicitacaoCompensacao() == null) {
                        todasSolicitacoesAnexadas = false;
                        carsSemAnexo.append(movimentacaoCompensacao.getCarOrigem().getNumero() + ", ");
                    } else if (todasSolicitacoesAnexadas && movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getCaminhoRelatorioTermoCompensacao() == null) {
                        todosTermosAnexados = false;
                        carsSemAnexo.append(movimentacaoCompensacao.getCarOrigem().getNumero() + ", ");
                    }
                }
            }
        }

        if (pendenciaAberta != null) {
            if (SituacaoCar.PENDENTE.equals(model.getSituacaoCar()) && !todasSolicitacoesAnexadas) {
                facesUtil.addWarningMessage(null,
                        "Solicitação de Compensasão de Reserva Legal - Preenchimento obrigatório.");
                return false;
            } else if (SituacaoCar.APROVADO.equals(model.getSituacaoCar()) && !todosTermosAnexados) {
                facesUtil.addWarningMessage(null,
                        "Termo de Compensasão de Reserva Legal - Preenchimento obrigatório.");
                return false;
            }
        }
        return true;
    }

    public void addAreaTotalDoDocumentoNoImovelCompensacoes() {
        Double areaTotal = 0.0d;
        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : listDocumentoPropriedadeImovel) {
            areaTotal += documentoPropriedadeImovel.getAreaTotal();
        }
        this.getImovel().setAreaTotal(areaTotal);
        imovelBO.save(this.getImovel());
    }

    public boolean possuiTransacaoMovimentacaoCompensacaoAguardandoDocumentacao() {
        if (this.possuiTransacaoMovimentacaoCompensacaoAguardandoDocumentacao == null &&
                CollectionUtils.isNotEmpty(getListMovimentacoesTCRAEDoBeneficiario())) {
            this.possuiTransacaoMovimentacaoCompensacaoAguardandoDocumentacao = false;
            for (MovimentacaoCompensacao movimentacaoCompensacao : this.listMovimentacoesTCRAEDoBeneficiario) {
                if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() != null &&
                        SituacaoTransacaoMovimentacaoCompensacao.AGUARDANDODOCUMENTACAO.equals(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getSituacaoTransacaoMovimentacaoCompensacao())) {
                    return this.possuiTransacaoMovimentacaoCompensacaoAguardandoDocumentacao = true;
                }
            }
        }

        return this.possuiTransacaoMovimentacaoCompensacaoAguardandoDocumentacao;
    }

    public boolean possuiSolicitacaoCancelamentoTcraeAguardandoDocumentacao() {
        if (CollectionUtils.isNotEmpty(getListMovimentacoesTCRAEDoBeneficiario())) {
            this.possuiSolicitacaoCancelamentoTcraeAguardandoDocumentacao = false;
            for (MovimentacaoCompensacao movimentacaoCompensacao : this.listMovimentacoesTCRAEDoBeneficiario) {

                if (movimentacaoCompensacao != null && movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() != null && movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getSolicitacaoCancelamentoTCRAE() != null &&
                        SituacaoSolicitacaoCancelamentoTCRAE.AGUARDANDO_DOCUMENTACAO.equals(
                                movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getSolicitacaoCancelamentoTCRAE().getSituacaoSolicitacaoCancelamentoTCRAE())) {
                    return possuiSolicitacaoCancelamentoTcraeAguardandoDocumentacao = true;
                }
            }
        }
        return this.possuiSolicitacaoCancelamentoTcraeAguardandoDocumentacao;
    }


    public boolean possuiTransacaoMovimentacaoCompensacaoPendente() {
        this.possuiTransacaoMovimentacaoCompensacaoAceita = true;
        if (CollectionUtils.isNotEmpty(getListMovimentacoesTCRAEDoBeneficiario())) {
            for (MovimentacaoCompensacao movimentacaoCompensacao : this.listMovimentacoesTCRAEDoBeneficiario) {
                if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() != null) {
                    if (SituacaoTransacaoMovimentacaoCompensacao.PENDENTE.equals(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getSituacaoTransacaoMovimentacaoCompensacao())) {
                        this.possuiTransacaoMovimentacaoCompensacaoAceita = false;
                        break;
                    }
                }
            }
        }
        return this.possuiTransacaoMovimentacaoCompensacaoAceita;
    }

    public boolean possuiPendenciaAbertaTransacaoMovimentacaoCompensacao() {
        if (possuiPendenciaAbertaTransacaoMovimentacaoCompensacao == null) {
            possuiPendenciaAbertaTransacaoMovimentacaoCompensacao = carBO.findPendenciaDocumentalTCRAEByProcessoAdministrativoList(model, TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE) != null;
        }
        return possuiPendenciaAbertaTransacaoMovimentacaoCompensacao;
    }

    public void populaMovimentacoesTCRAEByAlternativaCompensacaoCar(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        populaMovimentacoesTCRAE(movimentacaoCompensacaoBO.buscaMovimentacaoByAlternavivaCompensacao(alternativaCompensacaoCar));
    }

    public void populaMovimentacoesTCRAE(MovimentacaoCompensacao movimentacaoCompensacao) {
        this.transacaoMovimentacaoCompensacao = movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao();
    }

    public void populaMovimentacoesTCRAEAbaRegularizacaoPassivo(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        transacaoMovimentacaoCompensacao = carBO.getMovimentacaoByAlternativaCompensacao(alternativaCompensacaoCar)
                .getTransacaoMovimentacaoCompensacao();
    }

    public void populaTcraeCarCompensacao() {
        tcraeCarCompensacao = carBO.buscaTcraeCarByCar(model);
    }

    public void imprimeRelatorioSolicitacaoCancelamento() {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = new HashMap<String, Object>();
            if (model != null) {
                params.put("idMovimentacao", movimentacaoCompensacaoTcrae.getId());
                params.put("idCarOrigem", movimentacaoCompensacaoTcrae.getCarOrigem().getId());
                params.put("idCarDestino", movimentacaoCompensacaoTcrae.getCarDestino().getId());

                HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
                String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
                params.put("IMAGE_DIR", imageDir);
                String port = String.valueOf(request.getServerPort());
                String serverName = request.getScheme() + "://" + request.getServerName();
                params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));
                params.put("secretaria", secretariaBO.getSecretaria());

                JasperPrint print = JasperFillManager.fillReport(reportUtil.getCaminhoArquivo() + "/"
                        + "solicitacaoCancelamentoCompensacaoTCRAE.jasper", params, conn);
                reportUtil.imprimeRelatorio("application/pdf", "SolicitacaoCancelamentoCompensacao", print);
            } else {
                this.facesUtil.addWarningMessage(null,
                        "Favor selecionar um item para essa operação.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.facesUtil.addErrorMessage(null, e.getMessage());
        } finally {
            try {
                conn.close();
            } catch (SQLException e2) {
                this.facesUtil.addErrorMessage(null, e2.getMessage());
            }
        }
    }

    public void carregaSolicitacaoCancelamento(MovimentacaoCompensacao movimentacaoCompensacao) {
        if (solicitacaoCancelamentoTCRAE == null) {
            solicitacaoCancelamentoTCRAE = carBO.findSolicitacaoCancelamentoByTransacao(movimentacaoCompensacao);
            if (solicitacaoCancelamentoTCRAE == null) {
                solicitacaoCancelamentoTCRAE = new SolicitacaoCancelamentoTCRAE();
            }
            if (CollectionUtils.isEmpty(documentoPropriedadeImovelCompensacoesList)) {
                carregaListaDocumentoPropriedadeImovel();
            }
        }
    }

    public void uploadSolicitacaoCancelamentoCompensacao(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.solicitacaoCancelamentoTCRAE != null) {
                String path = uploadMB.doUpload(event);
                solicitacaoCancelamentoTCRAE.setCaminhoRelatorioSolicitacaoCancelamento(path);
            }
        }
    }

    public void uploadTermoCancelamentoCompensacao(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.solicitacaoCancelamentoTCRAE != null) {
                String path = uploadMB.doUpload(event);
                solicitacaoCancelamentoTCRAE.setCaminhoRelatorioTermoCancelamento(path);
            }
        }
    }

    public void validarTermoCancelamentoTCRAE() {
        try {
            if (ObjectUtil.allNotNull(movimentacaoCompensacaoTcrae, movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao(), solicitacaoCancelamentoTCRAE)) {
                if (solicitacaoCancelamentoTCRAE.getCaminhoRelatorioTermoCancelamento() == null &&
                        SituacaoSolicitacaoCancelamentoTCRAE.AGUARDANDO_DOCUMENTACAO.equals(
                                solicitacaoCancelamentoTCRAE.getSituacaoSolicitacaoCancelamentoTCRAE())) {
                    facesUtil.addWarningMessage(null, "Para que seu pedido seja enviado ao órgão Ambiental," +
                            " é necessário anexar o Termo de Cancelamento de Compensasão de Reserva Legal.");
                    return;
                } else {
                    solicitacaoCancelamentoTcraeBO.save(solicitacaoCancelamentoTCRAE);
                    facesUtil.addInfoMessage(null, "Os documentos anexados foram salvos." +
                            " Anexe também a matrícula do imóvel na aba Documentação antes de enviar os documentos ao órgão Ambiental.");
                }
            }
        } catch (SGIException e) {
            e.printStackTrace();
            this.facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public void salvarSolicitacaoCancelamentoTCRAE() {
        try {
            if (ObjectUtil.allNotNull(movimentacaoCompensacaoTcrae, movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao(), solicitacaoCancelamentoTCRAE)) {
                if (this.solicitacaoCancelamentoTCRAE.getCaminhoRelatorioSolicitacaoCancelamento() == null) {
                    facesUtil.addWarningMessage(null, "Para que seu pedido seja enviado ao órgão Ambiental," +
                            " é necessário anexar a Solicitação de Cancelamento de Compensasão de Reserva Legal.");
                    return;
                } else {
                    carBO.salvarProcessoAdministrativoDocumentoTCRAE(model,
                            this.solicitacaoCancelamentoTCRAE.getCaminhoRelatorioSolicitacaoCancelamento(),
                            CodigoDocumentoTCRAE.BENEFICIARIO_SOLICITACAO_CANCELAMENTO_COMPENSACAO);

                    carBO.salvarSolicitacaoCancelamentoTCRAE(
                            movimentacaoCompensacaoTcrae.getTransacaoMovimentacaoCompensacao(), security.getLoggedIn(), solicitacaoCancelamentoTCRAE);
                    facesUtil.addInfoMessage(null, "Solicitação de Cancelamento de Compensasão enviada com sucesso!");
                }
            }
        } catch (SGIException e) {
            e.printStackTrace();
            this.facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public void validaReciboSicar() {
        try {
            if (model == null) {
                this.facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
                return;
            }

            if (model.getReciboCarNacional() == null) {
                this.facesUtil.addErrorMessage(null, "Este CAR ainda Não possui integração com o SICAR," +
                        " portanto Não é possível emitir o recibo. Entre em contato com nosso suporte.");
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void imprimirReciboSicar() {
        String url = null;

        if (model.getReciboCarNacional() != null && model.getId() != null) {
            try {
                url = consumerSicar.gerarRecibo(model.getId());
                FacesContext.getCurrentInstance().getExternalContext().redirect(url);
            } catch (Exception e) {
                e.printStackTrace();
                facesUtil.addErrorMessage(null, "O Sistema de Integração do CAR Nacional (SICAR) encontra-se inoperante no momento (o site está fora do ar!). Tente novamente mais tarde.");

            }
        }
    }

    public void addRepresentanteComoProcurador(Pessoa pessoaFisica) {
        try {
            if (validaPessoaFisicacomoProcurador(pessoaFisica)) {
                ProcessoAdministrativoParticipe processoAdministrativoParticipe = new ProcessoAdministrativoParticipe();
                processoAdministrativoParticipe.setProcessoAdministrativo(model);
                processoAdministrativoParticipe.setPapel(papelBO.getProcurador());
                processoAdministrativoParticipe.setPessoa(pessoaFisica);
                listProcuradoresImovel.add(processoAdministrativoParticipe);
                model.getProcessoAdministrativoParticipes().addAll(listProcuradoresImovel);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteRepresentantesComoProcurador(ProcessoAdministrativoParticipe procurador) {
        listProcuradoresImovel.remove(procurador);
    }

    private void deleteProcessoAdministrativoDocumento() {
        List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentosPessoa = new ArrayList<ProcessoAdministrativoDocumento>();

        List<ProcessoAdministrativoParticipe> participes = model.getProcessoAdministrativoParticipes();

        for (ProcessoAdministrativoParticipe participe : participes) {
            if (Papel.PROCURADOR.equalsIgnoreCase(participe.getPapel().getCodigo())
                    && !listProcuradoresImovel.contains(participe)) {
                processoAdministrativoDocumentosPessoa = processoAdministrativoDocumentoBO.findAllByProcessoAndPessoa(model, participe.getPessoa());

            }
        }

        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : processoAdministrativoDocumentosPessoa) {
            if (processoAdministrativoDocumento.getPessoa() != null) {
                processoAdministrativoDocumentoBO.delete(processoAdministrativoDocumento);
            }
        }
    }

    private boolean validaPessoaFisicacomoProcurador(Pessoa pessoaFisica) {
        if (pessoaFisica == null) {
            this.facesUtil.addWarningMessage(null, "Informe um CPF para adicionar como procurador.");
            return false;
        }
        if (CollectionUtils.isNotEmpty(listProcuradoresImovel)) {
            for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : listProcuradoresImovel) {
                if (processoAdministrativoParticipe.getPessoa().getId() == pessoaFisica.getId()) {
                    this.facesUtil.addWarningMessage(null, "Não é possível adicionar essa pessoa, " +
                            "pois ela já está adicionada é lista de Procuradores.");
                    return false;
                }
            }
        }
        return true;
    }

    public String alterarParticipesCar() {
        try {
            if (validaSeCarEValidoParaAlteracaoParticipes()) {
                carregaListasProprietarios();

                carregaListProcuradores();
                return facesUtil.redirectToPage("troca_participes.xhtml");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private void carregaListasProprietarios() {
        listDocumentoPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis(this.model);
        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : listDocumentoPropriedadeImovel) {
            listDocumentoPropriedadePessoa.addAll(documentoPropriedadeImovel.getDocumentoPropriedadePessoas());
        }
    }

    private boolean validaSeCarEValidoParaAlteracaoParticipes() {
        if (this.model == null) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return false;
        }
        if (SituacaoCar.CANCELADO.equals(model.getSituacaoCar())
                || SituacaoCar.IRREGULAR.equals(model.getSituacaoCar())
                || SituacaoCar.APROVADO.equals(model.getSituacaoCar())
                || (SituacaoCar.INSCRITO.equals(model.getSituacaoCar()) && SituacaoProcesso.ATIVO.equals(model.getSituacaoProcesso()))) {
            this.facesUtil.addWarningMessage(null, "Não é permitido alterar os partícipes do CAR " +
                    "para cadastros nas situações Regular, Irregular, Cancelado ou Inscrito (na etapa análise técnica).");
            return false;
        }
        return true;
    }

    public void carregaListProcuradores() {
        listProcuradoresImovel.clear();
        for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoAdministrativoParticipes()) {
            if (processoAdministrativoParticipe.getPapel().equals(papelBO.getProcurador())) {
                listProcuradoresImovel.add(processoAdministrativoParticipe);
            }
        }
    }

    public void addDocumentoPropriedadeImovelTrocaParticipes() {

        if (EnumSet.of(TipoRelacaoPosse.PROPRIEDADE, TipoRelacaoPosse.POSSE, TipoRelacaoPosse.CONCESSAO).contains(tipoRelacaoPosse)) {
            validacaoUtil.assertRequired(documentoPropriedadeImovel.getRelacaoPosse(), "Tipo de Documento - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getData(), "Data do Documento - Preenchimento obrigatório");
        }

        if (this.tipoRelacaoPosse == TipoRelacaoPosse.PROPRIEDADE
                || ((this.tipoRelacaoPosse == TipoRelacaoPosse.POSSE
                || this.tipoRelacaoPosse == TipoRelacaoPosse.CONCESSAO)
                && !this.model.getImovel().getLoteReformaAgraria())) {
            validacaoUtil.assertRequired(documentoPropriedadeImovel.getArquivo(), "Documento Digitalizado - Preenchimento obrigatório");
        }

        if (EnumSet.of(TipoRelacaoPosse.POSSE, TipoRelacaoPosse.CONCESSAO).contains(tipoRelacaoPosse)) {
            validacaoUtil.assertRequired(documentoPropriedadeImovel.getOrgao(), "Órgão Emissor - Preenchimento obrigatório");
        }

        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.PROPRIEDADE)) {
            validacaoUtil.assertRequired(documentoPropriedadeImovel.getTipoCartorio(), "Tipo de Cartório - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getNomeCartorio(), "Nome do Cartório - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getMunicipioCartorio(), "Município - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getMatriculaCartorio(), "Matrícula/Registro - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getLivroCartorio(), "Livro - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getFolhaCartorio(), "Folha - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getDocumentoPropriedadePessoas(), "Proprietários - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getAreaTotal(), "Área Total Matriculada (ha) - Preenchimento obrigatório")
                    .assertRequired(documentoPropriedadeImovel.getPerimetroCertificado(), "O perímetro do imóvel é certificado pelo INCRA? - Preenchimento obrigatório");

            if (documentoPropriedadeImovel.getPerimetroCertificado() != null && documentoPropriedadeImovel.getPerimetroCertificado()) {
                validacaoUtil.assertRequired(documentoPropriedadeImovel.getNumeroCCIR(), "CCIR/INCRA - Preenchimento obrigatório");
            }
        }

        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.POSSE)) {
            validacaoUtil.assertRequired(listDocumentoPropriedadePessoa, "Posseiros - Preenchimento obrigatório").assertRequired(
                    documentoPropriedadeImovel.getAreaTotal(), "Área Total da Posse (ha) - Preenchimento obrigatório");
        }

        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.CONCESSAO)) {
            validacaoUtil.assertRequired(listDocumentoPropriedadePessoa, "Concessionários - Preenchimento obrigatório").assertRequired(
                    documentoPropriedadeImovel.getAreaTotal(), "Área Total da Concessão (ha) - Preenchimento obrigatório");
        }

        if (!validacaoUtil.isValid()) {
            return;
        }

        try {

            int index = listDocumentoPropriedadeImovel.indexOf(this.documentoPropriedadeImovel);
            if (index >= 0) {
                listDocumentoPropriedadeImovel.set(index, this.documentoPropriedadeImovel);
            }

            documentoPropriedadeImovel = new DocumentoPropriedadeImovel();
            Collections.sort(listDocumentoPropriedadeImovel, new Comparator<DocumentoPropriedadeImovel>() {
                public int compare(DocumentoPropriedadeImovel o1, DocumentoPropriedadeImovel o2) {
                    return o1.getRelacaoPosse().getNome().compareTo(o2.getRelacaoPosse().getNome());
                }
            });

            model.getDocumentoPropriedadeImoveis().clear();
            model.getDocumentoPropriedadeImoveis().addAll(listDocumentoPropriedadeImovel);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public String salvarTrocaParticipes() {
        try {
            if (!validarProprietarioProcurador()) {
                return null;
            }
            if (!validaProcuradoresEhRepresentanteDosProprietarios()) {
                return null;
            }
            if (!validaSeRequerentePjpossuiProcurador()) {
                return null;
            }
            if (!validaSeFoiAtualizadoAListaRequerentes()) {
                return null;
            }
            if (!validaSeExisteDocumentoPropriedadeImovelAoSalvarParticipes()) {
                return null;
            }

            model.setDataEdicao(new Date());
            salvarDocumentoPropriedadePessoaTrocaParticipe();

            carBO.evictCARCacheByIdCAR(model.getId());
            model = carBO.findById(CAR.class, model.getId());

            List<ProcessoAdministrativoParticipe> participesAntigos = clonaParticipes();
            cadastraParticipesProcesso();

            carBO.evictCARCacheByIdCAR(model.getId());
            model = carBO.findById(CAR.class, model.getId());

            criarPendenciaDocumentalParticipes();
            listProcuradoresImovel.clear();
            enviarCarParaSicar();
            enviaEmailTrocaParticipes(participesAntigos);
            carBO.save(model);

            if (!validaAlteracaoMatriculaDocumentoPropriedadeImovel()) {
                enviaEmailParaParticipesComAvisoTrocaMatricula();
            }

        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return viewDefaultRedirect();
    }

    private boolean validaSeExisteDocumentoPropriedadeImovelAoSalvarParticipes() {

        if (CollectionUtils.isEmpty(listDocumentoPropriedadeImovel)) {
            facesUtil.addWarningMessage(null, "Não é possível alterar os partícipes de um CAR " +
                    "sem documentos de propriedade/matrícula. Edite ou retifique seu CAR " +
                    "antes de efetuar essa ação.");
            return false;
        }

        return true;
    }

    private void enviaEmailParaParticipesComAvisoTrocaMatricula() throws FalhaEnvioEmailException {
        try {
            carBO.enviaEmailParaParticipesComAvisoTrocaMatricula(model, security.getLoggedIn());

        } catch (FalhaEnvioEmailException e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    private void enviarCarParaSicar() throws Exception {
        if (model.getReciboCarNacional() != null) {
            new MicroServiceSicarClient().retificarCar(model.getId());
        } else {
            new MicroServiceSicarClient().integrarCar(model.getId());
        }
    }

    public boolean validaAlteracaoMatriculaDocumentoPropriedadeImovel() {
        boolean eValido = false;
        List<NumeroMatriculaCar> numeroMatriculaCars = carBO.getNumeroMatriculasCAR(model);
        if (!numeroMatriculaCars.isEmpty()) {
            List<String> matriculas = carregaMatriculas(numeroMatriculaCars);
            for (DocumentoPropriedadeImovel documentoPropriedadeImovel : listDocumentoPropriedadeImovel) {
                if (matriculas.contains(documentoPropriedadeImovel.getMatriculaCartorio())) {
                    eValido = true;
                    break;
                }
            }
        } else {
            eValido = true;
        }
        return eValido;
    }

    private List<String> carregaMatriculas(List<NumeroMatriculaCar> numeroMatriculaCars) {
        List<String> matriculas = new ArrayList<>();
        for (NumeroMatriculaCar numeroMatriculaCar : numeroMatriculaCars) {
            matriculas.add(numeroMatriculaCar.getNumeroMatricula());
        }
        return matriculas;
    }

    private List<DocumentoPropriedadeImovel> carregaElimpaDocPropImovel() {
        List<DocumentoPropriedadeImovel> listdocProImovel = carBO.getDocumentoPropriedadeImoveis(this.model);
        return listdocProImovel;
    }

    private List<ProcessoAdministrativoParticipe> clonaParticipes() throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        List<ProcessoAdministrativoParticipe> participesCopiados = new ArrayList<>();

        for (ProcessoAdministrativoParticipe participe :
                model.getProcessoAdministrativoParticipes()) {
            ProcessoAdministrativoParticipe processoAdministrativoParticipe = new ProcessoAdministrativoParticipe();
            processoAdministrativoParticipe = (ProcessoAdministrativoParticipe) BeanUtils.cloneBean(participe);
            participesCopiados.add(processoAdministrativoParticipe);
        }
        return participesCopiados;
    }

    private void enviaEmailTrocaParticipes(List<ProcessoAdministrativoParticipe> participesAntigos) throws FalhaEnvioEmailException {
        participesAntigos.removeAll(model.getProcessoAdministrativoParticipes());
        try {
            carBO.enviaEmailAtualizacaoParticipes(security.getLoggedIn(), participesAntigos, model);
        } catch (FalhaEnvioEmailException e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }

    }

    private boolean validaSeFoiAtualizadoAListaRequerentes() {
        for (DocumentoPropriedadeImovel documentoPropriedadeImovelAnterior : model.getDocumentoPropriedadeImoveis()) {
            for (DocumentoPropriedadePessoa documentoPropriedadePessoaAtual : documentoPropriedadeImovel.getDocumentoPropriedadePessoas()) {
                if (!documentoPropriedadeImovelAnterior.getDocumentoPropriedadePessoas().contains(documentoPropriedadePessoaAtual)) {
                    facesUtil.addWarningMessage(null, "Antes de salvar as alterações é necessário que " +
                            "conclua a edição das informações da(s) Matrícula(s) e/ou Proprietário(s), " +
                            "clicando em \"Atualizar Documento\", ou desconsidere as alterações " +
                            "clicando em \"Cancelar Edição\".");
                    return false;
                }
            }
        }
        return true;
    }

    private boolean validaSeRequerentePjpossuiProcurador() {
        int requerentePessoaFisica = 0, requerentePessoaJuridica = 0;
        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : listDocumentoPropriedadeImovel) {
            for (DocumentoPropriedadePessoa documentoPropriedadePessoa : documentoPropriedadeImovel.getDocumentoPropriedadePessoas()) {
                if (TipoPessoa.JURIDICA.equals(documentoPropriedadePessoa.getPessoa().getTipo())) {
                    requerentePessoaJuridica++;
                } else if (TipoPessoa.FISICA.equals(documentoPropriedadePessoa.getPessoa().getTipo())) {
                    requerentePessoaFisica++;
                }
            }
        }

        if (requerentePessoaJuridica > 0
                && requerentePessoaFisica == 0
                && CollectionUtils.isEmpty(listProcuradoresImovel)) {
            facesUtil.addWarningMessage(null, "Para proprietários do tipo Pessoa Jurídica (CNPJ)," +
                    " ao menos um procurador deve ser informado");
            return false;
        }

        return true;
    }

    private void cadastraParticipesProcesso() {
        deleteProcessoAdministrativoDocumento();
        recuperaPessoasDocumentoPropriedadeImovel();
        adicionaProprietariosEProcuradoresComoParticipesDoProcesso();
        recuperoParticipesDocumento();
    }

    private void recuperoParticipesDocumento() {
        List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes = new ArrayList<ProcessoAdministrativoParticipe>();

        for (ProcessoAdministrativoParticipe participe : model.getProcessoAdministrativoParticipes()) {
            if (Papel.PROCURADOR.equalsIgnoreCase(participe.getPapel().getCodigo())) {
                processoAdministrativoParticipes.add(participe);
            }
        }

        for (ProcessoAdministrativoParticipe pap : processoAdministrativoParticipes) {
            mapParticipesDocumento.put(pap, geraProcessoAdministrativoDocumentoByPessoa(pap.getPessoa()));
        }
        for (ProcessoAdministrativoParticipe key : mapParticipesDocumento.keySet()) {
            for (ProcessoAdministrativoDocumento pad : mapParticipesDocumento.get(key)) {
                processoAdministrativoDocumentoBO.save(pad);
            }
        }
    }

    private List<ProcessoAdministrativoDocumento> geraProcessoAdministrativoDocumentoByPessoa(Pessoa pessoa) {
        List<ProcessoAdministrativoDocumento> documentos = new ArrayList<ProcessoAdministrativoDocumento>();

        for (PessoaDocumento documento : pessoaDocumentoBO.getDocumentos(pessoa)) {
            ProcessoAdministrativoDocumento processoAdministrativoDocumento
                    = new ProcessoAdministrativoDocumento(documento.getArquivo(), true, documento.getDocumento(), this.model);
            processoAdministrativoDocumento.setSituacao(SituacaoProcessoAdministrativoDocumento.ENTREGUE);
            processoAdministrativoDocumento.setPessoa(documento.getPessoa());
            documentos.add(processoAdministrativoDocumento);
        }

        return documentos;
    }

    private void adicionaProprietariosEProcuradoresComoParticipesDoProcesso() {
        List<ProcessoAdministrativoParticipe> procuradosRemovidos = new ArrayList<>();

        atualizaParticipesComDocumentoPropriedadeImovel();

        carBO.evictCARCacheByIdCAR(model.getId());
        model = carBO.findById(CAR.class, model.getId());

        for (ProcessoAdministrativoParticipe participe : model.getProcessoAdministrativoParticipes()) {
            if (!listProcuradoresImovel.contains(participe) && Papel.PROCURADOR.equalsIgnoreCase(participe.getPapel().getCodigo())) {
                processoAdministrativoParticipeBO.delete(participe);
            }
        }
    }

    private void atualizaParticipesComDocumentoPropriedadeImovel() {
        List<DocumentoPropriedadePessoa> documentoPropriedadePessoas = new ArrayList<>();
        List<DocumentoPropriedadeImovel> documentoPropriedadeImoveis = carBO.getDocumentoPropriedadeImoveis(model);

        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : documentoPropriedadeImoveis) {
            documentoPropriedadePessoas.addAll(documentoPropriedadeImovel.getDocumentoPropriedadePessoas());
        }

        for (DocumentoPropriedadePessoa documentoPropriedadePessoa : documentoPropriedadePessoas) {

            for (ProcessoAdministrativoParticipe participe : model.getProcessoAdministrativoParticipes()) {
                if (!documentoPropriedadePessoa.getPessoa().getPkPessoa().equals(participe.getPessoa().getPkPessoa())) {
                    ProcessoAdministrativoParticipe processoAdministrativoParticipe = new ProcessoAdministrativoParticipe();
                    processoAdministrativoParticipe.setProcessoAdministrativo(model);
                    processoAdministrativoParticipe.setPessoa(documentoPropriedadePessoa.getPessoa());
                    ProcessoAdministrativoParticipe participe1 = processoAdministrativoParticipeBO.
                            findAllByProcessoAdmnistrativoAndPessoa(processoAdministrativoParticipe);
                    if (participe1 == null) {
                        ProcessoAdministrativo processoAdministrativoSalvar = new ProcessoAdministrativo();
                        processoAdministrativoSalvar.setId(model.getId());
                        ProcessoAdministrativoParticipe processoAdministrativoParticipeSalvar = new ProcessoAdministrativoParticipe();
                        processoAdministrativoParticipeSalvar.setPapel(papelBO.getRequerente());
                        processoAdministrativoParticipeSalvar.setProcessoAdministrativo(processoAdministrativoSalvar);
                        processoAdministrativoParticipeSalvar.setPessoa(documentoPropriedadePessoa.getPessoa());
                        processoAdministrativoParticipeSalvar.setArquivoComprovante(null);
                        processoAdministrativoParticipeBO.save(processoAdministrativoParticipeSalvar);
                    }
                }
            }
            if (CollectionUtils.isEmpty(model.getProcessoAdministrativoParticipes())) {
                ProcessoAdministrativo processoAdministrativoSalvar = new ProcessoAdministrativo();
                processoAdministrativoSalvar.setId(model.getId());
                ProcessoAdministrativoParticipe processoAdministrativoParticipeSalvar = new ProcessoAdministrativoParticipe();
                processoAdministrativoParticipeSalvar.setPapel(papelBO.getRequerente());
                processoAdministrativoParticipeSalvar.setProcessoAdministrativo(processoAdministrativoSalvar);
                processoAdministrativoParticipeSalvar.setPessoa(documentoPropriedadePessoa.getPessoa());
                processoAdministrativoParticipeSalvar.setArquivoComprovante(null);
                processoAdministrativoParticipeBO.save(processoAdministrativoParticipeSalvar);
            }
        }
        if (!CollectionUtils.isEmpty(listProcuradoresImovel)) {
            for (ProcessoAdministrativoParticipe participe : listProcuradoresImovel) {
                ProcessoAdministrativoParticipe participeProc = processoAdministrativoParticipeBO.
                        findAllByProcessoAdmnistrativoAndPessoa(participe);
                if (participeProc == null) {
                    ProcessoAdministrativo processoAdministrativoSalvar = new ProcessoAdministrativo();
                    processoAdministrativoSalvar.setId(model.getId());
                    ProcessoAdministrativoParticipe processoAdministrativoParticipeSalvar = new ProcessoAdministrativoParticipe();
                    processoAdministrativoParticipeSalvar.setPapel(papelBO.getProcurador());
                    processoAdministrativoParticipeSalvar.setProcessoAdministrativo(processoAdministrativoSalvar);
                    processoAdministrativoParticipeSalvar.setPessoa(participe.getPessoa());
                    processoAdministrativoParticipeSalvar.setArquivoComprovante(null);
                    processoAdministrativoParticipeBO.save(processoAdministrativoParticipeSalvar);
                }
            }
        }
    }

    private void recuperaPessoasDocumentoPropriedadeImovel() {
        listDocumentoPropriedadePessoa.clear();
        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : model.getDocumentoPropriedadeImoveis()) {
            listDocumentoPropriedadePessoa.addAll(documentoPropriedadeImovel.getDocumentoPropriedadePessoas());
        }
    }

    private boolean validaProcuradoresEhRepresentanteDosProprietarios() {
        List<Pessoa> procuradores = new ArrayList<Pessoa>();

        for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : listProcuradoresImovel) {
            if (!procuradores.contains(processoAdministrativoParticipe.getPessoa())) {
                procuradores.add(processoAdministrativoParticipe.getPessoa());
            }
        }

        List<Pessoa> pessoas = invalidProcuradores(model, procuradores);

        if (CollectionUtils.isNotEmpty(pessoas)) {
            StringBuffer msgProcuradores = new StringBuffer();

            for (Pessoa procurador : pessoas) {
                msgProcuradores.append("</br>" + procurador.getNomePessoa());
            }

            facesUtil.addWarningMessage(null, "O(s) procurador(es) abaixo Não está(ão) identificado(s) " +
                    "como <em>Procurador/Designado/Representante Legal</em> de pelo menos um dos requerentes deste processo.<em> "
                    + msgProcuradores.toString()
                    + "</em>");
            pessoas.clear();
            procuradores.clear();
            return false;

        }
        procuradores.clear();
        return true;
    }

    public List<Pessoa> invalidProcuradores(CAR model, List<Pessoa> procuradores) {
        boolean isValid = false;
        List<Pessoa> missing = new ArrayList<Pessoa>();

        NaturezaJuridica nj = pessoaJuridicaBO
                .findNaturezaJuridicaBySigla("DIPU");/*
													 * De Direito Público
													 */

        for (Pessoa procurador : procuradores) {
            for (Pessoa requerente : buscaParticipesImovelAtual()) {

                for (Pessoa pessoa : pessoaBO
                        .findAllPessoaByProcurador(procurador)) {
                    if (pessoa.isJuridica()
                            && pessoa.<PessoaJuridica>self()
                            .getNaturezaJuridica().equals(nj)) {
                        return new ArrayList<Pessoa>();
                    }
                }

                isValid = pessoaBO.getRepresentantes(requerente).contains(
                        procurador);
                if (isValid) {
                    break;
                }
            }

            if (!isValid) {
                missing.add(procurador);
            }
        }
        return missing;
    }

    private List<Pessoa> buscaParticipesImovelAtual() {
        List<Pessoa> pessoas = new ArrayList<Pessoa>();
        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : listDocumentoPropriedadeImovel) {
            for (DocumentoPropriedadePessoa documentoPropriedadePessoa : documentoPropriedadeImovel.getDocumentoPropriedadePessoas()) {
                pessoas.add(documentoPropriedadePessoa.getPessoa());
            }
        }

        return pessoas;
    }

    private void criarPendenciaDocumentalParticipes() {
        carBO.criarPendenciaDocumental(model);
    }

    private void salvarDocumentoPropriedadePessoaTrocaParticipe() {
        Iterator<DocumentoPropriedadeImovel> iterator = listDocumentoPropriedadeImovel.iterator();
        while (iterator.hasNext()) {
            DocumentoPropriedadeImovel docPropriedadeImovel = iterator.next();

            docPropriedadeImovel.setCAR(model);

            deletaParticipe();

            documentoPropriedadeImovelBO.saveDocumentoPropriedadePessoas(docPropriedadeImovel, documentoPropriedadePessoas);

            addAreaTotalDoDocumentoNoImovel();
        }
    }

    private void deletaParticipe() {
        for (DocumentoPropriedadePessoa propriedadePessoa : documentoPropriedadePessoas) {
            ProcessoAdministrativo processoAdministrativo = processoAdministrativoBO.findById(ProcessoAdministrativo.class, model.getId());
            if (processoAdministrativo != null && !processoAdministrativo.getProcessoAdministrativoParticipes().isEmpty()) {
                for (ProcessoAdministrativoParticipe participe : processoAdministrativo.getProcessoAdministrativoParticipes()) {
                    if (participe.getPessoa().getPkPessoa().equals(propriedadePessoa.getPessoa().getPkPessoa())) {
                        processoAdministrativoParticipeBO.delete(participe);
                    }
                }
            }
        }
    }

    private boolean validarProprietarioProcurador() {
        for (ProcessoAdministrativoParticipe processoAdministrativoParticipeValidacao : listProcuradoresImovel) {
            for (DocumentoPropriedadeImovel documentoPropriedadeImovelValidacao : model.getDocumentoPropriedadeImoveis()) {
                for (DocumentoPropriedadePessoa documentoPropriedadePessoa : documentoPropriedadeImovelValidacao.getDocumentoPropriedadePessoas()) {
                    if (processoAdministrativoParticipeValidacao.getPessoa().equals(documentoPropriedadePessoa.getPessoa())) {
                        facesUtil.addWarningMessage(null, "Não é possível inserir um Proprietário como " +
                                "Procurador, remova essa pessoa de alguns dos papéis antes de continuar.");
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void removerDocumentoPropriedadePessoa(int index) {
        documentoPropriedadePessoas.add(documentoPropriedadeImovel.getDocumentoPropriedadePessoas().get(index));
        documentoPropriedadeImovel.getDocumentoPropriedadePessoas().remove(index);
    }


    public boolean validateDocumentoPropriedadePessoaTrocaParticipe() {
        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.PROPRIEDADE)) {
            validacaoUtil.assertRequired(documentoPropriedadePessoa.getPessoa(), "Proprietário - Preenchimento obrigatório");
        }
        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.POSSE)) {
            validacaoUtil.assertRequired(documentoPropriedadePessoa.getPessoa(), "Posseiros - Preenchimento obrigatório");
        }
        if (tipoRelacaoPosse.equals(TipoRelacaoPosse.CONCESSAO)) {
            validacaoUtil.assertRequired(documentoPropriedadePessoa.getPessoa(), "Concessionários - Preenchimento obrigatório");
        }

        if (!validacaoUtil.isValid())
            return false;
        try {
            this.setNomePessoa(null);
            carBO.validateAddDocumentoPropriedadePessoa(documentoPropriedadePessoa, documentoPropriedadeImovel.getDocumentoPropriedadePessoas(), listParticipantes);
            documentoPropriedadeImovel.getDocumentoPropriedadePessoas().add(documentoPropriedadePessoa);
            documentoPropriedadePessoa = new DocumentoPropriedadePessoa();
            return true;
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return false;
    }

    public void addDocumentoPropriedadePessoaTrocaParticipe() {
        if (validateDocumentoPropriedadePessoaTrocaParticipe()) {
            this.setNumeroDocumentoPessoa(null);
            searchPessoaMB.setAutoCompleteSelected(null);
        }
    }

    public void uploadITR(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.tcraeCarCompensacao != null) {
                String path = uploadMB.doUpload(event);
                tcraeCarCompensacao.setCaminhoCertidaoITR(path);
            }
        }
    }

    public boolean carregaFildsetOutrosDocumentos() {
        if (!SituacaoTcraeCar.AGUARDANDODOCUMENTACAO.equals(tcraeCarCompensacao.getSituacaoTcraeCar())
                && tcraeCarCompensacao.getCaminhoCertidaoITR() == null) {
            return false;

        }
        return true;
    }

    public String getNumeroTituloCotas(Integer numeroTituloCotas) {
        try {
            if (ObjectUtil.allNotNull(numeroTituloCotas)) {
                return retornaNumeroTituloCotasFormatado(numeroTituloCotas);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public String getNumeroTituloCotasByTransacao(TransacaoMovimentacaoCompensacao transacao) {
        try {
            if (ObjectUtil.allNotNull(transacao)) {
                Integer numeroTituloCotas = carBO.findNumeroTermoTcraeCarByTransacao(transacao);
                if (ObjectUtil.allNotNull(numeroTituloCotas)) {
                    carregaTituloCotas(String.valueOf(numeroTituloCotas));
                    return retornaNumeroTituloCotasFormatado(numeroTituloCotas);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public String getNumeroTransferencia(TransacaoMovimentacaoCompensacao transacao) {
        try {
            if (ObjectUtil.allNotNull(transacao)) {
                String numero = transferenciaCotasBO.findNumeroTransferenciaByTransacaoMovimentacaoCompensacao(transacao);
                carregaTransferencia(numero);
                if (numero != null) {
                    return retornaNumeroTransferenciaFormatado(numero) + " - " +
                            transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getNomePessoa() + " - " +
                            transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getNumeroIdentificacao();
                } else {
                    return null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public String retornaNumeroTransferenciaFormatado(String numeroTransferencia) {
        return String.format("%07d", Integer.valueOf(numeroTransferencia));
    }

    public String retornaNumeroTituloCotasFormatado(Integer numeroTituloCotas) {
        return String.format("%07d", numeroTituloCotas);
    }

    public String getMotivoRecusaTCRAEEtapaAnalise() {
        return motivoRecusaTCRAEEtapaAnalise;
    }

    public void setMotivoRecusaTCRAEEtapaAnalise(String motivoRecusaTCRAEEtapaAnalise) {
        this.motivoRecusaTCRAEEtapaAnalise = motivoRecusaTCRAEEtapaAnalise;
    }


    public Boolean possuiSolicitacaoCancelamento() {
        return carBO.possuiSolicitacaoCancelamentoCARDeferida(model);
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoAdministrativoCancelamentoCAR() {
        return processoAdministrativoBO.getDocumentosCancelamentoCAR(model);
    }

    public void validaCancelamentoCAR() {
        carBO.evictCARCacheByIdCAR(this.model.getId());
        if (validaSeCARJaEstaCancelado()) {
            facesUtil.addWarningMessage(null, "O CAR selecionado já está CANCELADO!");
            return;
        }
        if (this.model.getNumero() == null) {
            model.setPessoaExclusao(security.getLoggedIn());
            model.setDataExclusao(new Date());
            carBO.cancelaCARSemNumero(model);
            facesUtil.addInfoMessage(null, "CAR cancelado com sucesso.");
        } else {
            cancelaCARComNumero(this.model);
        }
    }

    private void cancelaCARComNumero(CAR model) {
        if (verificaSeCARPossuiMovimentacoesTCRAE()) {
            facesUtil.addWarningMessage(null, "Esta ação Não pode ser feita para CAR que possui transações de Compensasão de Reserva Legal, antes de solicitar o cancelamento do CAR, cancele ou solicite o cancelamento das transações.");
            return;
        }
        if (Boolean.FALSE.equals(model.getSolicitacaoDeCancelamentoDeferida())) {
            facesUtil.addWarningMessage(null, "Para Cancelar o CAR, solicite uma \"Autorização para Cancelamento de CAR\" no módulo Serviãos, dentro do menu Solicitação ao ÓRGÃO AMBIENTAL.");
            return;
        } else {
            model.setAtivo(Boolean.TRUE);
            model.setSituacaoCar(SituacaoCar.CANCELADO);
            model.setPessoaExclusao(security.getLoggedIn());
            model.setDataExclusao(new Date());
            carBO.save(model);
            carBO.resolveConflitoPerimetro(model);
            facesUtil.addInfoMessage(null, "O CAR foi cancelado com sucesso no SIRIEMA!");
            facesUtil.addInfoMessage(null, "O CAR foi enviado para cancelamento junto ao Sicar, acompanhe o processamento na aba \"Sicar\".");
        }
    }

    private Boolean verificaSeCARPossuiMovimentacoesTCRAE() {
        return !movimentacaoCompensacaoBO.getMovimentacoesByCARAndSituacaoMovimentacaoCompensacaoCanceladoCAR(this.model).isEmpty();
    }

    public Boolean validaSeCARJaEstaCancelado() {
        return (SituacaoCar.CANCELADO).equals(this.model.getSituacaoCar());
    }

    public boolean temSolicitacaoServicoByCARAndSituacoesProcessoValidas() throws Exception {
        return carBO.temSolicitacaoServicoByCARAndSituacoesProcesso(model,
                Lists.asList(SituacaoSolicitacao.ACEITA.getId(), SituacaoSolicitacao.CRIADA.getId(), SituacaoSolicitacao.DEFERIDA.getId()));
    }

    public boolean getTemSolicitacaoServicoCARComSituacoesProcessoValidas() {
        return temSolicitacaoServicoCARComSituacoesProcessoValidas;
    }

    public void setTemSolicitacaoServicoCARComSituacoesProcessoValidas(boolean temSolicitacaoServicoCARComSituacoesProcessoValidas) {
        this.temSolicitacaoServicoCARComSituacoesProcessoValidas = temSolicitacaoServicoCARComSituacoesProcessoValidas;
    }

    public Integer getMostraAnexoSimpleDetail() {
        return mostraAnexoSimpleDetail;
    }

    public void setMostraAnexoSimpleDetail(Integer mostraAnexoSimpleDetail) {
        this.mostraAnexoSimpleDetail = mostraAnexoSimpleDetail;
    }

    public List<TcraeCar> getListTcraeCarByCAR() {
        return tcraeCarBO.findAllByCAR(model);
    }

    public List<MovimentacaoCompensacao> getListMovimentacoesByTcraeCAR(TcraeCar tcraeCar) {
        if (ObjectUtil.allNotNull(tcraeCar)) {
            return carBO.getAllMovimentacoesTCRAE(tcraeCar);
        }
        return null;
    }

    public List<TransferenciaTCRAEWrapper> getListTransferenciaWrapperByTcraeCAR(TcraeCar tcraeCar) {
        List<TransferenciaTCRAEWrapper> transferenciaTCRAEWrapperList = new ArrayList<>();

        List<TransferenciaCotasTCRAE> listTransferencias = transferenciaCotasBO.findAllTransferenciaCotasTCRAEByContaAndTcrae(tcraeCar);
        for (TransferenciaCotasTCRAE transferencia : listTransferencias) {
            transferenciaTCRAEWrapperList.add(new TransferenciaTCRAEWrapper(transferencia));
        }

        List<MovimentacaoCompensacao> listMovimentacoes = movimentacaoCompensacaoBO.findByContaAndTcrae(tcraeCar);
        for (MovimentacaoCompensacao movimentacao : listMovimentacoes) {
            transferenciaTCRAEWrapperList.add(new TransferenciaTCRAEWrapper(movimentacao));
        }
        return transferenciaTCRAEWrapperList;
    }

    public Double getCalculaAreaTotalTCRAE() {
        try {
            return tcraeCarBO.somaAreaTCRAEByCAR(model);
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addMessage(e);
        }
        return null;
    }

    public void imprimirSolicitacaoTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = preencheParametrosRelatorioSolicitacaoTransferencia(transferenciaCotasTCRAE);
            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
            params.put("IMAGE_DIR", imageDir);
            String port = String.valueOf(request.getServerPort());
            String serverName = request.getScheme() + "://" + request.getServerName();
            params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));

            String report = reportUtil.getCaminhoArquivo() + "/" + "solicitacaoTransferenciaCotas.jasper";
            JasperPrint print = JasperFillManager.fillReport(report, params, conn);
            reportUtil.imprimeRelatorio("application/pdf", "SolicitacaoTransferenciaCotas", print);
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao gerar o relatório Solicitação de Transferência de Cotas.");
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage(null, e.getMessage());
            }
        }
    }

    private Map<String, Object> preencheParametrosRelatorioSolicitacaoTransferencia(TransferenciaCotasTCRAE transferencia) {
        Map<String, Object> params = new HashMap<>();
        params.put("IdTransferencia", transferencia.getId());
        params.put("numeroTransferencia", String.format("%07d", Integer.valueOf(transferencia.getNumero())));
        params.put("carParaPessoa", transferencia.getContaCorrenteCarOrigem() != null ? transferencia.getContaCorrenteCarOrigem().getId() : null);
        params.put("idCar", transferencia.getContaCorrenteCarOrigem() != null ? transferencia.getContaCorrenteCarOrigem().getCar().getId() : null);
        params.put("pessoaParaPessoa", transferencia.getContaCorrentePessoaOrigem() != null ? transferencia.getContaCorrentePessoaOrigem().getId() : null);
        params.put("quantidadeCotasDisponiveis", transferencia.getContaCorrenteCarOrigem() != null ?
                transferenciaCotasBO.calculaSaldoAtualCotasDisponiveis(transferencia.getContaCorrenteCarOrigem()) :
                transferenciaCotasBO.getSaldoAtualContaCorrenteTransferencia(transferencia));
        params.put("quantidadeCotasTransferencia", transferencia.getSaldo());
        params.put("secretaria", secretariaBO.getSecretaria());
        return params;
    }

    public void imprimirTermoTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = preencheParametrosRelatorioTermoTransferencia(transferenciaCotasTCRAE);
            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
            params.put("IMAGE_DIR", imageDir);
            String port = String.valueOf(request.getServerPort());
            String serverName = request.getScheme() + "://" + request.getServerName();
            params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));
            generateSecurityCodTermoTransferencia(transferenciaCotasTCRAE);

            String report = reportUtil.getCaminhoArquivo() + "/" + "termoTransferenciaCotas.jasper";
            JasperPrint print = JasperFillManager.fillReport(report, params, conn);
            reportUtil.imprimeRelatorio("application/pdf", "TermoTransferenciaCotas", print);
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao gerar o relatório Termo de Transferência de Cotas.");
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage(null, e.getMessage());
            }
        }
    }

    private Map<String, Object> preencheParametrosRelatorioTermoTransferencia(TransferenciaCotasTCRAE transferencia) {
        Map<String, Object> params = new HashMap<>();
        params.put("numeroTransferencia", Integer.valueOf(transferencia.getNumero()));
        params.put("IdContaCorrenteCarOrigem", transferencia.getContaCorrenteCarOrigem() != null ? transferencia.getContaCorrenteCarOrigem().getId() : null);
        params.put("IdContaCorrentePessoaOrigem", transferencia.getContaCorrentePessoaOrigem() != null ? transferencia.getContaCorrentePessoaOrigem().getId() : null);
        params.put("IdContaCorrentePessoaDestino", transferencia.getContaCorrentePessoaDestino() != null ? transferencia.getContaCorrentePessoaDestino().getId() : null);
        params.put("IdTcraeCarOrigem", transferencia.getContaCorrenteCarOrigem() != null ?
                transferencia.getContaCorrenteCarOrigem().getTcraeCar().getId() : transferencia.getContaCorrentePessoaOrigem().getTcraeCar().getId());
        params.put("IdCarOrigem", transferencia.getContaCorrenteCarOrigem() != null ?
                transferencia.getContaCorrenteCarOrigem().getTcraeCar().getCar().getId() : null);
        params.put("IdCar", transferencia.getContaCorrenteCarOrigem() != null ?
                transferencia.getContaCorrenteCarOrigem().getTcraeCar().getCar().getId() : transferencia.getContaCorrentePessoaOrigem().getTcraeCar().getCar().getId());
        params.put("secretaria", secretariaBO.getSecretaria());
        params.put("numeroTransferenciaOrigem", transferencia.getTransferenciaOrigem() != null ? Integer.valueOf(transferencia.getTransferenciaOrigem().getNumero()) : null);
        params.put("numeroTransferenciaAnterior", buscaNumeroTransferenciaAnterior(transferencia));
        params.put("usuarioImpressao", security.getLoggedIn().getNomePessoa());
        return params;
    }

    private Integer buscaNumeroTransferenciaAnterior(TransferenciaCotasTCRAE transferencia) {
        TransferenciaCotasTCRAE transferenciaCotasTCRAEAnterior = null;
        if (transferencia.getContaCorrentePessoaOrigem() != null) {
            transferenciaCotasTCRAEAnterior = transferenciaCotasBO.findNumeroTermoByContaCorrentePessoaOrigem(transferencia.getContaCorrentePessoaOrigem());
        }
        if (transferenciaCotasTCRAEAnterior != null) {
            return Integer.valueOf(transferenciaCotasTCRAEAnterior.getNumero());
        }
        return null;
    }

    private void generateSecurityCodTermoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        if (transferenciaCotasTCRAE != null && transferenciaCotasTCRAE.getCodigoSeguranca() == null) {
            SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
            transferenciaCotasTCRAE.setCodigoSeguranca(securityCodeCarUtil.geraCodigoDeSegurancaRelatorio(transferenciaCotasTCRAE.getId().toString(),
                    TipoRelatorio.TERMO_TRANSFERENCIA_COTAS_RESERVA_AMBIENTAL));
            carBO.updateTransferenciaCotas(transferenciaCotasTCRAE);
        }
    }

    public String getNumeroRelatorio(String numero) {
        if (numero.trim().isEmpty()) {
            return "";
        }
        return String.format("%07d", Integer.valueOf(numero));
    }

    public TransferenciaCotasTCRAE getTransferenciaByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        return transferenciaCotasBO.findTransferenciaByTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);
    }

    public void validaEmitirBoletoTcrae() {
        beginConversation();
        try {
            if (model == null) {
                facesUtil.addWarningMessage(null, "Para solicitar a visualização/impressão do boleto de TCRAE selecione um CAR. ");
                return;
            }
            if (SituacaoCar.SUSPENSO.equals(model.getSituacaoCar())) {
                facesUtil.addWarningMessage(null, "Não é possível realizar esta operação enquanto o CAR estiver na situação SUSPENSO para reativar o CAR, solicite a Reativação em Imprimir > Boleto de Reativação");
                return;
            }
            if (SituacaoCar.CANCELADO.equals(model.getSituacaoCar())) {
                facesUtil.addWarningMessage(null, "Não é possível realizar esta operação enquanto o CAR estiver na situação CANCELADO.");
                return;
            }
            if (!temTcrae()) {
                facesUtil.addErrorMessage(null, "O CAR selecionado, Não possui registro de TCRAE válido. ");
                return;
            } else {
                carregaBoletosTcraePorCarSelecionado();
            }

        } catch (SGIException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    private List<TcraeCar> getTcraesbyCar() {
        return tcraeCarBO.findAllByCAR(model);
    }

    private boolean temTcrae() {
        List<TcraeCar> tcraeCarList = getTcraesbyCar();
        return !tcraeCarList.isEmpty();
    }

    private void carregaBoletosTcraePorCarSelecionado() {
        boletotosTcrae = tcraeCarBO.geraProcessosAdministrativosBoletosEGeraBoletoQuandoVencido(model);
        if (CollectionUtils.isNotEmpty(boletotosTcrae)) {
            Iterator<ProcessoAdministrativoBoleto> it = boletotosTcrae.iterator();
            while (it.hasNext()) {
                ProcessoAdministrativoBoleto toDelete = it.next();
                if (!SituacaoBoleto.EMITIDO.equals(toDelete.getBoleto().getSituacaoBoleto())) {
                    it.remove();
                }
            }
        }
        verificaSituacaoesDoPagamentoTCRAE(boletotosTcrae);
    }

    private void verificaSituacaoesDoPagamentoTCRAE(List<ProcessoAdministrativoBoleto> boletotosTcrae) {
        if (CollectionUtils.isEmpty(boletotosTcrae)) {
            this.facesUtil.addWarningMessage(null, "Não há Boleto(s) de Custas de TCRAE(s) disponíveis para emissão/impressão," +
                    " verifique informações sobre a situação de pagamento de TCRAE na tela de detalhes do CAR.");
        }
    }

    public void emitirBoletoCustasProcessuaisTcrae(Boleto boleto) {
        if (participeBoleto != null && !boleto.getPessoa().equals(participeBoleto.getPessoa())) {
            geradorCobrancaTcraeCarBO.atualizarRequerenteBoletoTcrae(boleto, participeBoleto.getPessoa());
        }

        imprimirBoleto(boleto, "/servlet/xcontroller?XFWEB_FACADE=FacadeImprimirBoleto&XFWEB_OID=");
    }

    public List<ProcessoAdministrativoBoleto> getBoletotosTcrae() {
        return boletotosTcrae;
    }

    public void setBoletotosTcrae(List<ProcessoAdministrativoBoleto> boletotosTcrae) {
        this.boletotosTcrae = boletotosTcrae;
    }

    public String converteNumeroRelatorio(Integer numero) {
        if (!ObjectUtil.allNotNull(numero)) {
            return "";
        }
        return String.format("%07d", Integer.valueOf(numero));
    }

    public void atualizaDataUltimaVerificacaoConflitoPerimetro() {
        if (model != null) {
            analiseAutomaticaCAR = this.carBO.buscaAnaliseAutomaticaCARByIdCAR(model);
            if (analiseAutomaticaCAR != null) {
                analiseAutomaticaCAR = this.carBO.findByIdAndEvictCacheAnaliseAutomaticaCAR(analiseAutomaticaCAR.getId());
                if (analiseAutomaticaCAR.getDataUltimoProcessamentoEtapaPerimetro() != null) {
                    dataUltimaVerificacaoConflito = Calendar.getInstance();
                    dataUltimaVerificacaoConflito.setTime(analiseAutomaticaCAR.getDataUltimoProcessamentoEtapaPerimetro());
                }
            }
        }
    }

    @Override
    public String cancel() {
        this.carBO.evictCARCacheByIdCAR(model.getId());
        return super.cancel();
    }

    public Double convertValorDeficit(Double valor) {
        return this.carBO.convertValorDeficit(valor);
    }

    public void realizarDownloadDoCertificadoDoCar() {
        try {
            downloadCertificadoCar.realizarDownloadCertificadoCar(model.getCodigoSeguranca(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());

        } catch (RelatorioCertificadoWrapperException | IOException e) {
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Não foi possível realizar o download do certificado. Caso o erro persista entre em contato com o nosso suporte");
        }
    }

    public String getIdsEmpreendimentos() {
        return idsEmpreendimentos;
    }

    public void setIdsEmpreendimentos(String idsEmpreendimentos) {
        this.idsEmpreendimentos = idsEmpreendimentos;
    }

    private void montaIdsEmpreendimento() {
        idsEmpreendimentos = null;
        if (security.getLoggedIn().isTecnico()) {
            idsEmpreendimentos = "";
            List<Empreendimento> empreendimentos = empreendimentoBO.findEmpreendimentoVinculadosAProcessosAmbientaisByCar(model);
            if (CollectionUtils.isNotEmpty(empreendimentos)) {
                for (Empreendimento empreendimento : empreendimentos) {
                    idsEmpreendimentos += empreendimento.getId() + ",";
                }
                idsEmpreendimentos = idsEmpreendimentos.substring(0, idsEmpreendimentos.length() - 1);
            }
        }
    }

    public List<Pessoa> buscarListaRequerentes() {
        return processoAdministrativoBO.getRequerentes(model);
    }

    public void salvarRequerentePrincipal() {
        if (this.requerentePrincipalTransacaoMovimentacao != null && this.requerentePrincipalTransacaoMovimentacao.getId() != null) {
            List<TransacaoMovimentacaoCompensacao> listaTransacoes = carBO.findTransacaoesMovimentacaoCompensacaoCar(model);

            if (listaTransacoes != null && (!listaTransacoes.isEmpty())) {
                for (TransacaoMovimentacaoCompensacao transacao : listaTransacoes) {
                    transacao.setRequerentePrincipal(this.requerentePrincipalTransacaoMovimentacao);
                    transacaoMovimentacaoCompensacaoBO.save(transacao);
                }
                facesUtil.addInfoMessage(null, "Requerente principal salvo com sucesso.");
            }
        } else {
            facesUtil.addWarningMessage(null, "Requerente principal - Preenchimento obrigatório.");
            return;
        }
    }

    public void excluirRequerentePrincipal() {
        List<TransacaoMovimentacaoCompensacao> listaTransacoes = carBO.findTransacaoesMovimentacaoCompensacaoCar(model);
        if (listaTransacoes != null && (!listaTransacoes.isEmpty())) {
            for (TransacaoMovimentacaoCompensacao transacao : listaTransacoes) {
                transacao.setRequerentePrincipal(null);
                transacaoMovimentacaoCompensacaoBO.save(transacao);
            }
            this.requerentePrincipalTransacaoMovimentacao = null;
            facesUtil.addInfoMessage(null, "Requerente principal excluído com sucesso.");
        }
    }

    public Pessoa buscarRequerentePrincipalParaTranscoesMovimentacao() {
        List<TransacaoMovimentacaoCompensacao> listaTransacoes = carBO.findTransacaoesMovimentacaoCompensacaoCar(model);
        List<Pessoa> listaRequerentes = buscarListaRequerentes();

        if (listaRequerentes != null && (!listaRequerentes.isEmpty())) {
            for (TransacaoMovimentacaoCompensacao transacao : listaTransacoes) {
                for (Pessoa pessoa : listaRequerentes) {
                    if (ObjectUtil.allNotNull(transacao.getRequerentePrincipal())) {
                        if (transacao.getRequerentePrincipal().equals(pessoa)) {
                            return pessoa;
                        }
                    }
                }
            }
        }

        return null;
    }

    private MovimentacaoCompensacao geraNumeroQrCodeMovimentacaoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao, TipoRelatorio tipoRelatorio) {
        MovimentacaoCompensacao mc = movimentacaoCompensacaoBO.buscarMovimentacaoCompensacaoPeloID(movimentacaoCompensacao);
        if (mc.getCodigoSeguranca() == null || mc.getCodigoSeguranca().isEmpty()) {
            String codigo = String.valueOf(mc.getId());
            SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
            mc.setCodigoSeguranca(securityCodeCarUtil.geraCodigoDeSegurancaRelatorio(codigo, tipoRelatorio));
            movimentacaoCompensacaoBO.save(mc);
        }
        return mc;
    }

    private TransacaoMovimentacaoCompensacao geraNumeroQrCodeTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao, TipoRelatorio tipoRelatorio) {
        TransacaoMovimentacaoCompensacao tmc = transacaoMovimentacaoCompensacaoBO.buscarTransacaoMovimentacaoCompensacaoPorID(transacaoMovimentacaoCompensacao);
        if (tmc.getCodigoSeguranca() == null || tmc.getCodigoSeguranca().isEmpty()) {
            String codigo = String.valueOf(tmc.getId());
            SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
            tmc.setCodigoSeguranca(securityCodeCarUtil.geraCodigoDeSegurancaRelatorio(codigo, tipoRelatorio));
            transacaoMovimentacaoCompensacaoBO.save(tmc);
        }
        return tmc;
    }

    public boolean verificarSeNaoPassouLimiteAdesaoPRA() {
        try {
            if (model.getAderirPrograma() != null && model.getAderirPrograma()) {
                return false;
            }
            Date dataLimiteParaAdesao = DateUtil.get("31/12/2020 23:59", "dd/MM/yyyy HH:mm");
            if (DateUtil.today().before(dataLimiteParaAdesao)) {
                return false;
            }
            if (model.getDataInicio() != null && model.getDataInicio().before(dataLimiteParaAdesao)) {
                return false;
            }
        } catch (Exception e) {
            logger.error("Erro ao fazer conversao de dataLimiteParaAdesao");
        }
        return true;
    }

    public void alterarLimiteDeAdesaoPRA() {
        // setando para falso apenas se a pessoa ainda nao atende a regra de limite adesao PRA
        if (verificarSeNaoPassouLimiteAdesaoPRA()) {
            model.setAderirPrograma(Boolean.FALSE);
        }
    }


    public Date getUltimaDataRetificacao() {
        CAR ultimoCarRetificado = getUltimaCopiaDeUmCarRetificado();
        if (ultimoCarRetificado != null) {
            return ultimoCarRetificado.getDataRetificacao();
        }
        return null;
    }

    private CAR getUltimaCopiaDeUmCarRetificado() {
        if (!this.carsRetificados.isEmpty()) {
            int lastPosition = this.carsRetificados.size() - 1;
            return this.carsRetificados.get(lastPosition);
        }
        return null;
    }

    public void setId(Integer id) {
        this.id = id;
        this.model = carBO.findById(CAR.class, id);
    }

    public Integer getId() {
        return this.id;
    }


    public List<HistoricoBlockchainCar> getListHistoricoBlockchainCarInscricao() {
        return listHistoricoBlockchainCarInscricao;
    }

    public void setListHistoricoBlockchainCarInscricao(List<HistoricoBlockchainCar> listHistoricoBlockchainCarInscricao) {
        this.listHistoricoBlockchainCarInscricao = listHistoricoBlockchainCarInscricao;
    }

    public String getUrlBlockchainQRCode() {
        return urlBlockchainQRCode;
    }

    public void setUrlBlockchainQRCode(String urlBlockchainQRCode) {
        this.urlBlockchainQRCode = urlBlockchainQRCode;
    }

    public List<HistoricoBlockchainCar> getListHistoricoBlockchainCarAnaliseTecnica() {
        return listHistoricoBlockchainCarAnaliseTecnica;
    }

    public void setListHistoricoBlockchainCarAnaliseTecnica(List<HistoricoBlockchainCar> listHistoricoBlockchainCarAnaliseTecnica) {
        this.listHistoricoBlockchainCarAnaliseTecnica = listHistoricoBlockchainCarAnaliseTecnica;
    }

    public List<ClasseAreaImovel> getClassesPorGrupo(GrupoAreaImovel grupo) {
        List<ClasseAreaImovel> lista = new ArrayList<ClasseAreaImovel>();
        for (ClasseAreaImovel c : ClasseAreaImovel.values()) {
            if (c.getGrupo() != null && c.getGrupo().equals(grupo)
                    && !ClasseAreaImovel.AREA_ANTROPIZADA.equals(c)
                    && !ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR.equals(c)) {
                if (GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA.equals(c.getGrupo())
                        &&( ClasseAreaImovel.UTILIDADE_PUBLICA.equals(c)
                        || ClasseAreaImovel.RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA.equals(c)
                        || ClasseAreaImovel.INFRAESTRUTURA_PUBLICA.equals(c)))
                    lista.add(c);
                else if (! GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA.equals(c.getGrupo()))
                    lista.add(c);
            }
        }
        return lista;
    }


    public void excluirShape(ArquivoShapeCar shape) {
        if (shape != null && shape.getId() != null) {
            arquivoShapeCarBO.remover(shape.getId());
            atualizarListaShapes();
            facesUtil.addInfoMessage(null, "Arquivo excluído com sucesso!");
        }
    }

    // usado pelo botão da seção (pra atualizar só a tabela daquela seção)
    public void excluirShape(ArquivoShapeCar shape, String secId) {
        excluirShape(shape);
        if (secId != null) {
//			RequestContext rc = RequestContext.getCurrentInstance();
//			UIComponent tabela = tabelaPorSecao.get(secId);
//			if (tabela != null) {
//				rc.update(tabela.getClientId());
//			}
//			rc.update(":principal:msgs");
//			rc.update(":tabView:areasForm:msgs");

        }
    }

    public void excluirShapeListener(ActionEvent e) {
        UIComponent c = e.getComponent();
        Integer id = (Integer) c.getAttributes().get("shapeId");

        if (id != null) {
            arquivoShapeCarBO.remover(id);
            atualizarListaShapes();
            facesUtil.addInfoMessage(null, "Arquivo excluído com sucesso!");
        }
    }

    public void baixarShapeAction(ActionEvent event) {
        try {
            Object idAttr = event.getComponent().getAttributes().get("shapeId");
            if (idAttr == null) {
                facesUtil.addErrorMessage(null, "ID do shape não informado.");
                return;
            }

            Integer shapeId = (idAttr instanceof Integer)
                    ? (Integer) idAttr
                    : Integer.valueOf(idAttr.toString());

            // Busque o entity/DTO pelo ID (use seu service/DAO)
            ArquivoShapeCar shape = arquivoShapeCarBO.buscarPorId(shapeId);
            if (shape == null) {
                facesUtil.addErrorMessage(null, "Shape não encontrado.");
                return;
            }
            baixarShape(shape);

        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Erro ao preparar download: " + e.getMessage());
        }
    }


    public void baixarShape(ArquivoShapeCar shape) {
        try {
            facesUtil.downloadFile(shape.getConteudoZip(), shape.getNomeArquivo(), "application/zip");
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Erro ao baixar arquivo.");
        }
    }

    private void atualizarListaShapes() {
        listaShapesAreaImovel = arquivoShapeCarBO.listarPorCar(model);
    }

    public List<ClasseAreaImovel> getClassesAreaDoImovel() {
        return getClassesPorGrupo(GrupoAreaImovel.AREAS_DO_IMOVEL);
    }

    public ClasseAreaImovel getClasseSelecionada() {
        return classeSelecionada;
    }

    public void setClasseSelecionada(ClasseAreaImovel classeSelecionada) {
        this.classeSelecionada = classeSelecionada;
    }

    public List<ArquivoShapeCar> getListaShapesAreaImovel() {
        return listaShapesAreaImovel;
    }

    public void setListaShapesAreaImovel(List<ArquivoShapeCar> listaShapesAreaImovel) {
        this.listaShapesAreaImovel = listaShapesAreaImovel;
    }

    public String getSistemaReferencia() {
        return sistemaReferencia;
    }

    public void setSistemaReferencia(String sistemaReferencia) {
        this.sistemaReferencia = sistemaReferencia;
    }

    public void abrirUpload(String secId) {
        log.info("secId=" + secId + ", classe=" + classeSelecionadaPorSecao.get(secId)
                + ", largura=" + larguraPorSecao.get(secId));
        this.secaoCorrente = secId;

        // Envia o resultado de volta para o cliente (JS)
        RequestContext context = RequestContext.getCurrentInstance();
        context.addCallbackParam("larguraValida", validaLargura(secId));
    }

    public boolean validaLargura(String secId) {
        boolean result = true;
        try {
            try {
                Double largura = null;

                if (secId == null || secId.trim().isEmpty()) {
                    secId = this.secaoCorrente;
                }

                ClasseAreaImovel classeDaSecao = classeSelecionadaPorSecao.get(secId);
                BigDecimal larguraBD = larguraPorSecao.get(secId);

                if (secId == null || secId.trim().isEmpty()) {
                    facesUtil.addWarningMessage(null, "A seção do upload não foi definida. Tente novamente.");
                    result = false;
                } else if (classeDaSecao == null) {
                    facesUtil.addWarningMessage(null, "Selecione o Tipo de Área antes de anexar o arquivo.");
                    result = false;
                } else if (ClasseAreaImovel.exigeLargura(classeDaSecao)) {
                    if (larguraBD == null || larguraBD.compareTo(BigDecimal.ZERO) <= 0) {
                        facesUtil.addWarningMessage(null, "Informe a largura (m) para a classe selecionada.");
                        result = false;
                    } else {
                        largura = larguraPorSecao.get(secId).doubleValue();
                        if (!ClasseAreaImovel.validaLargura(classeDaSecao, largura)) {
                            facesUtil.addWarningMessage(null, "Largura fora do intervalo permitido para a classe selecionada.");
                            result = false;

                        }
                    }
                } else {
                    largura = 0d;
                }
            } catch (NumberFormatException e) {
                facesUtil.addErrorMessage(null, "O sistema de referência informado é inválido.");
                result = false;
            } catch (Exception e) {
                facesUtil.addErrorMessage(null, "Erro ao salvar arquivo: " + e.getMessage());
                result = false;
            }
        } finally {
            return result;
        }
    }


    public List<ArquivoShapeCar> getListaShapesPorGrupo(GrupoAreaImovel grupo) {
        if (grupo == null || listaShapesAreaImovel == null) {
            return Collections.emptyList();
        }

        List<ArquivoShapeCar> out = new ArrayList<>();
        for (ArquivoShapeCar a : listaShapesAreaImovel) {
            if (a == null) continue;
            ClasseAreaImovel c = a.getClasse();
            if (c == null) continue;
            GrupoAreaImovel g = c.getGrupo();
            if (g == null) continue;

            if (grupo.equals(g)) {
                out.add(a);
            }
        }
        return out;

    }

    public void uploadShape(FileUploadEvent event) {
        try {
            Double largura = null;

            // 1) Pega o secId direto do componente (atributo do p:fileUpload)
            String secId = null;
            Object att = event.getComponent().getAttributes().get("secId");
            if (att != null) {
                secId = String.valueOf(att);
            }

            // 2) Fallback: se não veio no atributo, usa o que foi setado no abrirUpload(secId)
            if (secId == null || secId.trim().isEmpty()) {
                secId = this.secaoCorrente;
            }

            if (secId == null || secId.trim().isEmpty()) {
                facesUtil.addErrorMessage(null, "A seção do upload não foi definida. Tente novamente.");
                return;
            }

            // 3) Buscar classe e largura pela secId resolvida
            ClasseAreaImovel classeDaSecao = classeSelecionadaPorSecao.get(secId);
            if (classeDaSecao == null) {
                facesUtil.addErrorMessage(null, "Selecione o Tipo de Área antes de anexar o arquivo.");
                return;
            }

            BigDecimal larguraBD = larguraPorSecao.get(secId);


            if (ClasseAreaImovel.exigeLargura(classeDaSecao)) {
                if (larguraBD == null || larguraBD.compareTo(BigDecimal.ZERO) <= 0) {
                    facesUtil.addErrorMessage(null, "Informe a largura (m) para a classe selecionada.");
                    return;
                }
                largura = larguraPorSecao.get(secId).doubleValue();
                if (!ClasseAreaImovel.validaLargura(classeDaSecao, largura)) {
                    facesUtil.addErrorMessage(null, "Largura fora do intervalo permitido para a classe selecionada.");
                    return;
                }
            } else {
                largura = 0d;
            }

            byte[] conteudo = event.getFile().getContents();
            String nome = event.getFile().getFileName();

            Integer srid = (sistemaReferencia != null && !sistemaReferencia.isEmpty())
                    ? Integer.valueOf(sistemaReferencia) : null;

            arquivoShapeCarBO.salvar(model, classeDaSecao, conteudo, nome, srid, largura);

            facesUtil.addInfoMessage(null, "Arquivo salvo com sucesso!");
            atualizarListaShapes();

        } catch (NumberFormatException e) {
            facesUtil.addErrorMessage(null, "O sistema de referência informado é inválido.");
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    public Map<String, ClasseAreaImovel> getClasseSelecionadaPorSecao() {
        return classeSelecionadaPorSecao;
    }

    public void setClasseSelecionadaPorSecao(Map<String, ClasseAreaImovel> map) {
        this.classeSelecionadaPorSecao = map;
    }

    public Map<String, BigDecimal> getLarguraPorSecao() {
        return larguraPorSecao;
    }

    public boolean exibeColunaLargura(GrupoAreaImovel grupo) {
        List<ArquivoShapeCar> lista = getListaShapesPorGrupo(grupo);
        if (lista == null) return false;
        for (ArquivoShapeCar s : lista) {
            if (s != null && s.getClasse() != null && Boolean.TRUE.equals(s.getClasse().isLarguraRequired())) {
                return true;
            }
        }
        return false;
    }

}