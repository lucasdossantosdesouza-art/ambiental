package br.gov.ms.imasul.siriema.mb;

import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.Consumer.ConsumerAmbientalMapa;
import br.gov.ms.imasul.siriema.Consumer.ConsumerInterseccaoMataAtlantica;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.bo.rule.IProcessoAdministrativoDocumentoTcraeBO;
import br.gov.ms.imasul.siriema.bo.rule.TransacaoMovimentacaoCompensacaoBO;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelTcraeClient;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.exception.RelatorioCertificadoWrapperException;
import br.gov.ms.imasul.siriema.exception.RelatorioTcraeWrapperException;
import br.gov.ms.imasul.siriema.util.*;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.imasul.siriema.wrapper.TransferenciaTCRAEWrapper;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.PreferenciaMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import com.lowagie.text.pdf.codec.Base64;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.DualListModel;
import org.primefaces.model.SortOrder;
import org.richfaces.component.util.Strings;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.*;
import java.util.Map.Entry;

/**
 * @author dbsilva
 */

@Named
@ConversationScoped
public class AnaliseCarMB extends BaseMB<CAR> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    private static final String PERFIL_REQUERENTE = "requerente";
    private static final String PERFIL_PROCURADOR = "procurador";

    @EJB
    ICarBO carBO;
    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;
    @EJB
    IImovelBO imovelBO;
    @EJB
    IBaseBO<PendenciaAnaliseTecnica> pendenciaAnaliseTecnicaBO;
    @EJB
    IAreaImovelBO areaImovelBO;
    @EJB
    IBaseBO<TermoAjusteConduta> termoAjusteCondutaBO;
    @EJB
    IAnaliseCarBO analiseCarBO;
    @EJB
    IBaseBO<AnaliseTecnicaCAR> analiseTecnicaCARBO;
    @EJB
    IEtapaBO etapaBO;
    @EJB
    ITecnicoBO tecnicoBO;

    @EJB
    IDownloadTcraeCar iDownloadTcraeCar;
    @EJB
    IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;
    @EJB
    ISequenciaBO sequenciaBO;
    @EJB
    IOficioPendenciaBO oficioPendenciaBO;
    @EJB
    IBaseBO<ProcessoAdministrativoDocumento> processoAdministrativoDocumentoBO;
    @EJB
    IPessoaDocumentoBO pessoaDocumentoBO;
    @EJB
    IModeloPendenciaBO modeloPendenciaBO;
    @EJB
    IProcessoAdministrativoParticipeBO processoAdministrativoParticipeBO;
    @EJB
    IBaseBO<ParecerProcessoAdministrativo> parecerProcessoAdministrativoBO;
    @EJB
    IUnidadeConservacaoBO unidadeConservacaoBO;
    @EJB
    IBaseBO<Bioma> biomaBO;
    @EJB
    IDocumentoTecnicoCarBO documentoTecnicoCarBO;
    @EJB
    ISecretariaBO secretariaBO;
    @EJB
    SolicitacaoCancelamentoTcraeBO solicitacaoCancelamentoTcraeBO;
    @EJB
    ITcraeCarBO tcraeCarBO;
    @EJB
    TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;
    @EJB
    IProcessoAdministrativoDocumentoTcraeBO processoAdministrativoDocumentoTcraeBO;
    @EJB
    IDocumentoBO documentoBO;
    @EJB
    ITransferenciaCotasBO transferenciaCotasBO;
    @EJB
    MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;
    @EJB
    IDownloadCertificadoCar downloadCertificadoCar;

    @EJB IEmpreendimentoBO empreendimentoBO;


    @Inject
    SecurityMB security;
    @Inject
    MunicipioBO municipioBO;
    @Inject
    PreferenciaMB preferencias;
    @Inject
    UploadMB uploadMB;
    @Inject
    ProcessoAdministrativoDocumentoMB processoAdministrativoDocumentoMB;
    @Inject
    ConsumerInterseccaoMataAtlantica consumerInterseccaoMataAtlantica;
    @Inject
    ValidaSobreposicoesCRAEBO validaSobreposicoesCRAEBO;

    @Inject
    private ConsumerAmbientalMapa consumerAmbientalMapa;

    @Resource(lookup = "java:app/data/temp")
    private String pathTemp = null;

    private String motivoRecusaTCRAEEtapaAnalise;

    private List<String> paginas = new ArrayList<String>();

    private List<String> breadCrumb = new ArrayList<String>();

    private int indice;

    private String paginaAtual;

    private Integer progresso;

    private Calendar dataUltimaVerificacaoConflito = null;

    private Integer segundosAtual;

    private String dataUltimaVerificacaoConflitoFMT;

    private Integer quantidadeSeconds;

    private DocumentoTecnicoCar documentoTecnicoCar;

    private Boolean editarPendencia;

    private PendenciaAnaliseTecnica pendenciaAnaliseTecnicaEdit;

    private List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel = new ArrayList<DocumentoPropriedadeImovel>();

    private TituloCotaReservaLegal tituloCotaReservaLegal = new TituloCotaReservaLegal();

    private ProcessoAdministrativoParticipe responsavelTecnico = new ProcessoAdministrativoParticipe();

    private List<ProcessoAdministrativoParticipe> listParticipantes = new ArrayList<ProcessoAdministrativoParticipe>();

    private List<DocumentoComprobatorioCar> listDocumentoComprobatorioCar = new ArrayList<DocumentoComprobatorioCar>();

    private List<PassivoInfracaoCar> listPassivoInfracaoCar = new ArrayList<PassivoInfracaoCar>();

    private List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovada = new ArrayList<DocumentoReservaLegalAprovada>();

    private List<AlternativaCompensacaoCar> alternativasCompensacaoCar = new ArrayList<AlternativaCompensacaoCar>();

    private List<PradeCar> listPradeCar = new ArrayList<PradeCar>();

    private List<ProcessoReservaLegalAndamentoCAR> listProcessoReservaLegalAndamento = new ArrayList<ProcessoReservaLegalAndamentoCAR>();

    private List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumento = new ArrayList<>();

    private Boleto boleto = new Boleto();

    private String idsEmpreendimentos;

    private String posse;

    private Map<ClasseAreaImovel, Double> areasImovel = new HashMap<ClasseAreaImovel, Double>();

    private String caminhoArquivoVisualizador;

    private ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();

    private Integer visaoAtual;

    private AnaliseTecnicaCAR analiseTecnicaCAR = new AnaliseTecnicaCAR();

    private EtapaAnaliseTecnicaCAR etapaAtualAnalise = null;

    private List<ModeloPendencia> filteredModelosPendencia;

    private Tramitacao tramitacao = new Tramitacao();

    private OficioPendencia oficioPendenciaSelecionado = new OficioPendencia();

    private DualListModel<SituacaoCar> situacaoCarDualList;
    private List<SituacaoCar> situacaoCarSource = new ArrayList<SituacaoCar>();
    private List<SituacaoCar> situacaoCarTarget = new ArrayList<SituacaoCar>();

    private DualListModel<UnidadeConservacao> zonaAmortecimentoDualList;
    private List<UnidadeConservacao> zonaAmortecimentoSource = new ArrayList<UnidadeConservacao>();
    private List<UnidadeConservacao> zonaAmortecimentoTarget = new ArrayList<UnidadeConservacao>();

    private DualListModel<UnidadeConservacao> unidadeConservacaoDualList;
    private List<UnidadeConservacao> unidadeConservacaoSource = new ArrayList<UnidadeConservacao>();
    private List<UnidadeConservacao> unidadeConservacaoTarget = new ArrayList<UnidadeConservacao>();

    private DualListModel<Bioma> biomaDualList;
    private List<Bioma> biomaSource = new ArrayList<Bioma>();
    private List<Bioma> biomaTarget = new ArrayList<Bioma>();

    private Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapParticipesDocumento = new HashMap<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>>();

    private DualListModel<Etapa> etapaDualList;
    private List<Etapa> etapaSource = new ArrayList<Etapa>();
    private List<Etapa> etapaTarget = new ArrayList<Etapa>();

    private DualListModel<Municipio> municipioDualList;
    private List<Municipio> municipioSource = new ArrayList<Municipio>();
    private List<Municipio> municipioTarget = new ArrayList<Municipio>();

    private List<PessoaFisica> listTecnicosCI = new ArrayList<PessoaFisica>();

    private BaseLazyDataModel<CAR> lazyListVisao;

    private boolean isSearch;

    private boolean pesquisaDocumentacaoTCRAE;

    private String motivoRecusaFormar;
    private CentroInformacao setorSelected;

    private String arquivoParecer;

    private ParecerProcessoAdministrativo parecer = new ParecerProcessoAdministrativo();

    private List<ParecerProcessoAdministrativo> listPareceres = new ArrayList<ParecerProcessoAdministrativo>();

    private boolean editar;

    private String idProcesso;

    private MovimentacaoCompensacao movimentacaoCompensacaoCancelar;
    private RazaoCancelamentoCompensacao razaoCancelamentoCompensacao;

    private static final int MINHA_PAUTA = 1;
    private static final int PAUTA_GERAL = 2;
    private static final int PRE_PROCESSO = 3;
    private static final int PESQUISA = 4;
    private static final int PENDENTEAR = 5;

    private static final int DOCUMENTACAO_TCRAE = 1;
    private static final int TCRAE = 2;
    private static final int TRANSFERENCIA = 3;

    private boolean ismensagem;

    private ListaVerificacoes listaVerificacoes = new ListaVerificacoes();

    private DualListModel<String> terraIndigenaDualList;
    private List<String> terraIndigenaSource = new ArrayList<String>();
    private List<String> terraIndigenaTarget = new ArrayList<String>();

    private List<String> arquivosParaGaleria = new ArrayList<String>();

    private TcraeCar tcraeCarCompensacao;

    private AnaliseAutomaticaCAR analiseAutomaticaCAR = new AnaliseAutomaticaCAR();

    private TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao;

    private List<CodigoDocumentoTCRAE> codigosDocumentosTCRAECARParaAnalisarDocumentacao;

    private List<TcraeCar> listTcraeCar;

    private TransferenciaCotasTCRAE transferenciaCotasTCRAE;

    private boolean possuiCompensacaoUC;

    private Date dataInicioVerificacao = new Date();

    private List<MovimentacaoCompensacao> movimentacoesAnaliseDocumetal = new ArrayList<>();

    private MovimentacaoCompensacao movimentacaoCompensacaoPedido = new MovimentacaoCompensacao();


    private MovimentacaoCompensacao movimentacaoCompensacaoDoacao = new MovimentacaoCompensacao();

    public List<MovimentacaoCompensacao> getMovimentacoesAnaliseDocumetal() {
        return movimentacoesAnaliseDocumetal;
    }

    public MovimentacaoCompensacao getMovimentacaoCompensacaoDoacao() {
        return movimentacaoCompensacaoDoacao;
    }

    public void setMovimentacaoCompensacaoDoacao(MovimentacaoCompensacao movimentacaoCompensacaoDoacao) {
        this.movimentacaoCompensacaoDoacao = movimentacaoCompensacaoDoacao;
    }

    public void setMovimentacoesAnaliseDocumetal(List<MovimentacaoCompensacao> movimentacoesAnaliseDocumetal) {
        this.movimentacoesAnaliseDocumetal = movimentacoesAnaliseDocumetal;
    }

    public MovimentacaoCompensacao getMovimentacaoCompensacaoPedido() {
        return movimentacaoCompensacaoPedido;
    }

    public void setMovimentacaoCompensacaoPedido(MovimentacaoCompensacao movimentacaoCompensacaoPedido) {
        this.movimentacaoCompensacaoPedido = movimentacaoCompensacaoPedido;
    }

    public TransferenciaCotasTCRAE getTransferenciaCotasTCRAE() {
        return transferenciaCotasTCRAE;
    }

    public void setTransferenciaCotasTCRAE(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        this.transferenciaCotasTCRAE = transferenciaCotasTCRAE;
    }

    public TransacaoMovimentacaoCompensacao getTransacaoMovimentacaoCompensacao() {
        return transacaoMovimentacaoCompensacao;
    }

    public void setTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        this.transacaoMovimentacaoCompensacao = transacaoMovimentacaoCompensacao;
    }

    public TcraeCar getTcraeCarCompensacao() {
        return tcraeCarCompensacao;
    }

    public void setTcraeCarCompensacao(TcraeCar tcraeCarCompensacao) {
        this.tcraeCarCompensacao = tcraeCarCompensacao;
    }

    private ProcessoAdministrativoDocumento processoAdministrativoDocumento;
    private List<ProcessoAdministrativoDocumento> documentos;

    public ListaVerificacoes getListaVerificacoes() {
        return listaVerificacoes;
    }

    public void setListaVerificacoes(ListaVerificacoes listaVerificacoes) {
        this.listaVerificacoes = listaVerificacoes;
    }

    public AnaliseCarMB() {
        this.situacaoCarDualList = new DualListModel<SituacaoCar>( this.situacaoCarSource, this.situacaoCarTarget );
        this.etapaDualList = new DualListModel<Etapa>( this.etapaSource, this.etapaTarget );
        this.municipioDualList = new DualListModel<Municipio>( this.municipioSource, this.municipioTarget );
        progresso = 0;
        segundosAtual = 0;
        quantidadeSeconds = 120;
    }


    public void populaListaDePaginas() {
        if (paginas.isEmpty()) {
            paginas = Arrays.asList( EtapaAnaliseTecnicaCAR.getNomesDasConstantesFormatados() );
        }
    }

    public void populaBreadCrumb() {
        if (breadCrumb == null || breadCrumb.isEmpty()) {
            breadCrumb = Arrays.asList( EtapaAnaliseTecnicaCAR.getValores() );
        }
    }

    public String getPaginaAtual() {
        populaListaDePaginas();
        if (indice >= (paginas.size() - 1)) {
            paginaAtual = paginas.get( paginas.size() - 1 );
        } else {
            paginaAtual = paginas.get( indice );
        }

        return paginaAtual;
    }

    public String avancar() throws Exception {
        if (paginas.isEmpty() || (indice >= paginas.size() - 1)) {
            indice = paginas.size() - 1;
        } else {
            indice++;
        }

        //salva alteração feitas na tela "Lista de Verificações"
        if (etapaListaVerificacaoNaoEstaConcluida()) {
            salvarListaVerificacoes();
        }

        criarAnaliseTecnicaSeNaoExistir();

        if (etapaAtualAnalise != null && etapaAtualAnalise.equals( EtapaAnaliseTecnicaCAR.LISTA_VERIFICACOES ) || etapaAtualAnalise.equals( EtapaAnaliseTecnicaCAR.CONCLUSAO )) {
            carregaListVerificacoes();

        }

        if (etapaAtualAnalise.equals( EtapaAnaliseTecnicaCAR.CONCLUSAO ) && existeEtapaNaoConcluida()) {
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addErrorMessage( null, "A tela de conclusão somente estará disponível após a conclusão de todas as etapas." );
            indice--;
            return viewAnalise();
        }


        return FacesUtil.getViewId() + "?faces-redirect=true";
    }

    private boolean etapaListaVerificacaoNaoEstaConcluida() {
        return analiseTecnicaCAR != null && analiseTecnicaCAR.getEtapa() != null && analiseTecnicaCAR.getEtapa().equals( EtapaAnaliseTecnicaCAR.LISTA_VERIFICACOES ) && analiseTecnicaCAR.getConcluida() != null && !analiseTecnicaCAR.getConcluida();
    }

    public String voltar() throws Exception {
        if (indice <= 0) {
            indice = 0;
        } else {
            indice--;
        }

        //salva alteração feitas na tela "Lista de Verificações"
        if (etapaListaVerificacaoNaoEstaConcluida()) {
            salvarListaVerificacoes();
        }

        criarAnaliseTecnicaSeNaoExistir();

        if (etapaAtualAnalise != null && etapaAtualAnalise.equals( EtapaAnaliseTecnicaCAR.LISTA_VERIFICACOES )) {
            carregaListVerificacoes();
        }

        return FacesUtil.getViewId() + "?faces-redirect=true";
    }

    public String analisarProcesso() throws Exception {
        if (model == null) {
            facesUtil.addErrorMessage( null, "Favor Selecionar um processo para esta operação." );
            return null;
        }

        if (!model.getSituacaoCar().equals( SituacaoCar.INSCRITO )) {
            facesUtil.addErrorMessage( null, "Somente processos INSCRITOS podem ser analisados." );
            return null;
        }

        if (!model.getSituacaoProcesso().equals( SituacaoProcesso.ATIVO )) {
            facesUtil.addErrorMessage( null, "Somente processos ATIVOS podem ser analisados." );
            return null;
        }

        if (!model.getTramitacaoAtual().getTecnico().equals( security.getLoggedIn() )) {
            facesUtil.addErrorMessage( null, "Somente o Técnico responsável atualmente pelo Processo pode analisá-lo." );
            return null;
        }

        beginConversation();

        montaIdsEmpreendimento();

        try {
            listDocumentoPropriedadeImovel.clear();
            listDocumentoPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis( model );

            tcraeCarCompensacao = carBO.buscaTcraeCarByCar( model );

            if (this.model.getPossuiTituloCotaReservaLegal() != null && this.model.getPossuiTituloCotaReservaLegal()) {
                this.tituloCotaReservaLegal = carBO.getTituloCotaReservaLegal( this.model );
            }

            listParticipantes = processoAdministrativoBO.getProcessoAdministrativoParticipes( this.model );
            responsavelTecnico = new ProcessoAdministrativoParticipe();

            for (ProcessoAdministrativoParticipe pap : listParticipantes) {
                if (pap.isResponsavelTecnico()) {
                    responsavelTecnico = pap;
                }

                if (pap.getPapel().getNome().toLowerCase().contains( "requerente" )) {
                    if (model.getPessoaCadastrante().equals( pap.getPessoa() )) {
                        setPosse( PERFIL_REQUERENTE );
                    }
                }

                if (pap.getPapel().getNome().toLowerCase().contains( "procurador" )) {
                    if (model.getPessoaCadastrante().equals( pap.getPessoa() )) {
                        setPosse( PERFIL_PROCURADOR );
                    }
                }
            }

            listDocumentoComprobatorioCar.clear();
            listDocumentoComprobatorioCar = carBO.getDocumentosComprobatoriosCar( model );

            listPassivoInfracaoCar.clear();
            listPassivoInfracaoCar = carBO.getPassivoInfracoesCar( model );

            documentosReservaLegalAprovada.clear();
            documentosReservaLegalAprovada = carBO.getDocumentoReservaLegalAprovadas( model );

            alternativasCompensacaoCar.clear();
            alternativasCompensacaoCar = carBO.getAlternativasCompensacaoCarComTransacao( model );

            listPradeCar.clear();
            listPradeCar = carBO.getPradesCar( model );

            listProcessoReservaLegalAndamento.clear();
            listProcessoReservaLegalAndamento = carBO.getProcessosReservaLegalAndamentoCAR( this.model );

            this.boleto = carBO.getBoleto( this.model );

        } catch (SGIException e) {
            facesUtil.addMessage( e );
        }

        return viewAnalise();
    }

    public String viewDadosProcesso() {
        tramitacao = new Tramitacao();
        //linha seguinte comentada pq ainda não temos os dados para realizar a consulta, comentada para não dar null
        //carregarBiomasUnidadeConservacao();
        carregaListVerificacoes();
        return "/car/analise/dadosprocesso?faces-redirect=true";
    }

    public void carregarBiomasUnidadeConservacao() {
        for (AlternativaCompensacaoCar ac : alternativasCompensacaoCar) {
            if (ac.getUnidadeConservacao() != null) {
                List<String> biomasUC = carBO.consultaBiomasUnidadeConservacao( ac.getUnidadeConservacao().getNome() );
                ac.getUnidadeConservacao().setBioma( getBiomasUC( biomasUC ) );
            }
        }
    }

    private String getBiomasUC(List<String> biomasUC) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String nomeUC : biomasUC) {
            if ("BIOMA CERRADO".equals( nomeUC )) {
                stringBuilder.append( "Cerrado" );
                stringBuilder.append( ", " );
            }
            if ("BIOMA MATA ATLÂNTICA".equals( nomeUC )) {
                stringBuilder.append( "Mata Atlântica" );
                stringBuilder.append( ", " );
            }
            if ("BIOMA PANTANAL".equals( nomeUC )) {
                stringBuilder.append( "Pantanal" );
                stringBuilder.append( ", " );
            }
        }

        String resultado = "";
        if (!stringBuilder.toString().trim().equals("")) {
            resultado = stringBuilder.toString().substring( 0, stringBuilder.length() - 2 );
        }
        return resultado;
    }

    public void validarLiberarCARParaRetificacao() {
        if (model == null) {
            facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
            return;
        }

        if(model.getTramitacaoAtual() != null && !model.getTramitacaoAtual().getEtapa().getNome().equals("Análise Técnica")) {
            facesUtil.addWarningMessage( null, "Só é possível liberar a retificação de CARs na etapa Análise Técnica," +
                    " caso o CAR esteja em outra etapa, retenha e altere a etapa antes de liberar a retificação." );
            return;
        }

        if (!EnumSet.of(SituacaoCar.PENDENTE, SituacaoCar.EM_RETIFICACAO, SituacaoCar.INSCRITO, SituacaoCar.APROVADO)
                .contains( model.getSituacaoCar() )) {
            facesUtil.addWarningMessage( null, "Não é possível liberar para retificação o CAR nessa Situação" );
            return;
        }

        if (possuiSolicitacaoCancelamentoCARDeferida()) {
            facesUtil.addWarningMessage( null, "O CAR não pode ser liberado para retificação porque já foi liberado para cancelamento pelo requerente/procurador." );
            return;
        }
    }

    public void validarLiberarCARParaRetificacaoDocumental() {
        if (model == null) {
            facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
            return;
        }

        if(model.getTramitacaoAtual() != null && !model.getTramitacaoAtual().getEtapa().getNome().equals("Análise Técnica")) {
            facesUtil.addWarningMessage( null, "Só é possível liberar a retificação de CARs na etapa Análise Técnica," +
                    " caso o CAR esteja em outra etapa, retenha e altere a etapa antes de liberar a retificação." );
            return;
        }

        if (!EnumSet.of(SituacaoCar.PENDENTE, SituacaoCar.EM_RETIFICACAO, SituacaoCar.INSCRITO, SituacaoCar.APROVADO)
                .contains( model.getSituacaoCar() )) {
            facesUtil.addWarningMessage( null, "Não é possível liberar para retificação o CAR nessa Situação" );
            return;
        }

        if (possuiSolicitacaoCancelamentoCARDeferida()) {
            facesUtil.addWarningMessage( null, "O CAR não pode ser liberado para retificação porque está em processo de cancelamento ou já foi cancelado pelo requerente/procurador." );
            return;
        }
    }

    private Boolean possuiSolicitacaoCancelamentoCARDeferida() {
        return carBO.possuiSolicitacaoCancelamentoCARDeferida(model);
    }

    public void desbloquearEdicaoCAR() {
        model.setBloqueadoEdicao(Boolean.FALSE);
        model.setOrigemBloqueio(null);
        liberarCARParaRetificacao();
    }

    public void desbloquearEdicaoDocumentalCAR() {
        model.setBloqueadoEdicao(Boolean.FALSE);
        model.setOrigemBloqueio(null);
        liberarCARParaRetificacaoDocumental();
    }

    public void liberarCARParaRetificacao() {
        try {
            if (model.isBloqueadoEdicao()) {
                RequestContext.getCurrentInstance().execute("PF('widgetEdicaoCAR').show()");
                return;
            }

            model.setTipoRetificacao(TipoRetificacao.TOTAL);
            model.setSituacaoCar(SituacaoCar.PENDENTE);
            if(SituacaoProcesso.CANCELADO.equals(model.getSituacaoProcesso())){
                model.setSituacaoProcesso(SituacaoProcesso.ATIVO);
            }
            model.setBloqueadoEdicao(Boolean.FALSE);
            model.setDataLiberacaoRetificacao(new Date());
            model.setTecnicoLiberacaoRetificacao(security.getLoggedIn());
            carBO.atualizaAreaImoveisParaAtivo(model);
            model = carBO.save(model);
            facesUtil.addInfoMessage("pendenciaModelo","Operação realizada com sucesso.");
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }


    public void liberarCARParaRetificacaoDocumental() {
        try {
            if (model.isBloqueadoEdicao()) {
                RequestContext.getCurrentInstance().execute("PF('widgetEdicaoDocumentalCAR').show()");
                return;
            }

            model.setTipoRetificacao(TipoRetificacao.DOCUMENTAL);
            model.setSituacaoCar(SituacaoCar.PENDENTE);
            if(SituacaoProcesso.CANCELADO.equals(model.getSituacaoProcesso())){
                model.setSituacaoProcesso(SituacaoProcesso.ATIVO);
            }
            model.setBloqueadoEdicao(Boolean.FALSE);
            model.setDataLiberacaoRetificacao(new Date());
            model.setTecnicoLiberacaoRetificacao(security.getLoggedIn());
            carBO.atualizaAreaImoveisParaAtivo(model);
            model = carBO.save(model);
            facesUtil.addInfoMessage("pendenciaModelo","Operação realizada com sucesso.");
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public String viewAnalise() throws Exception {
        setEditable( true );
        if (etapaListaVerificacaoNaoEstaConcluida()) {
            salvarListaVerificacoes();
        }

        etapaAtualAnalise = null;

        listPareceres = processoAdministrativoBO.getParecerProcessoAdministrativos( model );

        listTcraeCar = tcraeCarBO.findAllByCARAndDiferenteDeSituacoes( model, EnumSet.of( SituacaoTcraeCar.CANCELADO, SituacaoTcraeCar.RECUSADO, SituacaoTcraeCar.EXCLUIDO ) );

        return "/car/analise/analise?faces-redirect=true";
    }

    public String viewValidarDocumentacaoTCRAE() {
        if (model == null) {
            facesUtil.addErrorMessage( null, "Favor Selecionar um processo para esta operação." );
            return null;
        }
        Integer numeroRelatorio = model.getNumeroRelatorio();
        String tipoDocumento = model.getTipoDocumento();

        model = carBO.findById( CAR.class, model.getId() );

        if (("Termo de Compensação").equalsIgnoreCase( tipoDocumento )) {
            return viewValidarTCRAEBeneficiario( numeroRelatorio );
        } else if (("Título de Cotas").equalsIgnoreCase( tipoDocumento )) {
            return viewValidarTCRAEDoador( numeroRelatorio );
        } else if (("Solicitação de Cancelamento").equalsIgnoreCase( tipoDocumento )) {
            return viewValidarTcraeSolicitacaoCancelamento();
        } else if (("Termo de Cancelamento").equalsIgnoreCase( tipoDocumento )) {
            return viewValidarTcraeTermoCancelamento();
        } else if (isSolicitacaoTransferencia( tipoDocumento ) || isTermoTransferencia( tipoDocumento )) {
            return viewValidarDocumentacaoTransferencia( tipoDocumento, numeroRelatorio );
        }
        facesUtil.addErrorMessage( null, "Ocorreu um erro ao validar transação TCRAE. Favor contatar o suporte técnico." );
        return null;
    }

    public String viewValidarTcraeTermoCancelamento() {
        try {
            listDocumentoPropriedadeImovel.clear();
            listDocumentoPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis( model );

            if (this.model.getPossuiTituloCotaReservaLegal() != null && this.model.getPossuiTituloCotaReservaLegal()) {
                this.tituloCotaReservaLegal = carBO.getTituloCotaReservaLegal( this.model );
            }

            alternativasCompensacaoCar = carBO.getAlternativasCompensacaoCarComTransacao( this.model );

        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }

        return "/car/analisecrae/validarTcraeTermoCancelamento?faces-redirect=true";
    }

    private String viewValidarTcraeSolicitacaoCancelamento() {
        try {
            alternativasCompensacaoCar.clear();
            alternativasCompensacaoCar = carBO.getAlternativasCompensacaoCarComSolicitacaoCancelamentoCompensacoes( this.model );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }

        return "/car/analisecrae/validarTcraeSolicitacaoCancelamento?faces-redirect=true";
    }

    public String viewValidarTCRAEBeneficiario(Integer numeroRelatorio) {
        try {
            listDocumentoPropriedadeImovel.clear();
            listDocumentoPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis( model );

            if (this.model.getPossuiTituloCotaReservaLegal() != null && this.model.getPossuiTituloCotaReservaLegal()) {
                this.tituloCotaReservaLegal = carBO.getTituloCotaReservaLegal( this.model );
            }

            carregaMovimentacoesParaAnaliseDocumental( numeroRelatorio );

            carregaMovimentacaoPedido();

            alternativasCompensacaoCar = carBO.getAlternativasCompensacaoCarComTransacao( this.model );

            for (AlternativaCompensacaoCar alternativaCompensacaoCar : alternativasCompensacaoCar) {
                alternativaCompensacaoCar.setArquivoTermoCompensacaoReserva( carBO.getCaminhoTermoCompensacaoReserva( alternativaCompensacaoCar.getCarCompensacao(), alternativaCompensacaoCar.getCAR() ) );
            }

        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }

        return "/car/analisecrae/validarDocumentacaoTCRAEBeneficiario?faces-redirect=true";
    }

    private void carregaMovimentacaoPedido() {
        if (CollectionUtils.isNotEmpty( movimentacoesAnaliseDocumetal )) {
            for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesAnaliseDocumetal) {
                if (RazaoCompensacao.PEDIDO.equals( movimentacaoCompensacao.getRazaoCompensacao() )) {
                    movimentacaoCompensacaoPedido = movimentacaoCompensacao;
                } else if (RazaoCompensacao.DOACAO.equals( movimentacaoCompensacao.getRazaoCompensacao() )) {
                    movimentacaoCompensacaoDoacao = movimentacaoCompensacao;
                }
            }
        }
    }

    private void carregaMovimentacoesParaAnaliseDocumental(Integer numeroRelatorio) {
        movimentacoesAnaliseDocumetal = movimentacaoCompensacaoBO.
                findMovimentacaoByNumeroRelatorioTransacaoMovimentacaoCompensacao( numeroRelatorio );
    }

    public String viewValidarTCRAEDoador(Integer numeroRelatorioTcrae) {
        try {
            listDocumentoPropriedadeImovel.clear();
            listDocumentoPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis( model );

            tcraeCarCompensacao = tcraeCarBO.findTcraeCarByNumeroRelatorio( String.valueOf( numeroRelatorioTcrae ) );


            carregaDocumentosTcraeCar();

            if (this.model.getPossuiTituloCotaReservaLegal() != null && this.model.getPossuiTituloCotaReservaLegal()) {
                this.tituloCotaReservaLegal = carBO.getTituloCotaReservaLegal( this.model );
            }

        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }

        return "/car/analisecrae/validarDocumentacaoTCRAEDoador?faces-redirect=true";
    }

    public String viewValidarDocumentacaoTransferencia(String tipoDocumento, Integer numeroRelatorioTcrae) {
        try {
            transferenciaCotasTCRAE = new TransferenciaCotasTCRAE();
            transferenciaCotasTCRAE = transferenciaCotasBO.findByNumeroTermo( String.valueOf( numeroRelatorioTcrae ) );

            if (EnumSet.of( SituacaoTransferencia.ENVIADA, SituacaoTransferencia.DOCUMENTACAORESPONDIDA ).contains( transferenciaCotasTCRAE.getSituacaoTransferencia() )) {
                if (isSolicitacaoTransferencia( tipoDocumento )) {
                    carregaDocumentoTransferenciaCotas( isSolicitacaoTransferencia( tipoDocumento ) );
                    return "/car/analisecrae/validarsolicitacaotransferencia?faces-redirect=true";
                } else if (isTermoTransferencia( tipoDocumento )) {
                    carregaDocumentoTransferenciaCotas( isSolicitacaoTransferencia( tipoDocumento ) );
                    return "/car/analisecrae/validartermotransferencia?faces-redirect=true";
                }
            }
        } catch (SGIException e) {
            facesUtil.addMessage( e );
        }
        return null;
    }

    private boolean isSolicitacaoTransferencia(String tipo) {
        return ("Solicitação de Transferência").equalsIgnoreCase( tipo );
    }

    private boolean isTermoTransferencia(String tipo) {
        return ("Termo de Transferência").equalsIgnoreCase( tipo );
    }

    private void carregaDocumentosTcraeCar() {
        listProcessoAdministrativoDocumento.clear();
        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : processoAdministrativoBO.getProcessoAdministrativoDocumentos( model )) {
            if (processoAdministrativoDocumento.getDocumento() != null && CodigoDocumentoTCRAE.DOADOR_CERTIDAO_NEGATIVA_ITR.equals( processoAdministrativoDocumento.getDocumento().getCodigoDocumento() )) {
                listProcessoAdministrativoDocumento.add( processoAdministrativoDocumento );
            }
        }
        ProcessoAdministrativoDocumento processoAdministrativoDocumento = processoAdministrativoDocumentoTcraeBO.
                findProcessoAdministrativoDocumentoByTcraeAndTipoDocumentoTCRAE( tcraeCarCompensacao, CodigoDocumentoTCRAE.DOADOR_TITULO_COTAS, TipoDocumentoTCRAE.TCRAE_CAR, tcraeCarCompensacao.getCar().getId() );
        listProcessoAdministrativoDocumento.add( processoAdministrativoDocumento );
    }

    private void carregaDocumentoTransferenciaCotas(boolean isSolicitacaoTransferenciaCotas) {
        TcraeCar tcraeCar = transferenciaCotasTCRAE.getContaCorrenteCarOrigem() != null ? transferenciaCotasTCRAE.getContaCorrenteCarOrigem().getTcraeCar() : transferenciaCotasTCRAE.getContaCorrentePessoaOrigem().getTcraeCar();
        if (tcraeCar != null) {
            ProcessoAdministrativoDocumento processoAdministrativoDocumento = processoAdministrativoDocumentoTcraeBO.
                    findProcessoAdministrativoDocumentoByTransferenciaAndTipoDocumentoTCRAE( transferenciaCotasTCRAE, isSolicitacaoTransferenciaCotas ? CodigoDocumentoTCRAE.TRANSFERENCIA_SOLICITACAO : CodigoDocumentoTCRAE.TRANSFERENCIA_TERMO, TipoDocumentoTCRAE.TRANSFERENCIA_COTAS, tcraeCar.getCar().getId() );
            listProcessoAdministrativoDocumento.clear();
            listProcessoAdministrativoDocumento.add( processoAdministrativoDocumento );
        }
    }

    public String validarDocumentacaoTCRAEDoador() {
        try {
            if (tcraeCarCompensacao.isPersistent()) {
                TcraeCar tcraeCar = tcraeCarCompensacao;
                tcraeCar.setSituacaoTcraeCar( SituacaoTcraeCar.REGULAR );
                tcraeCar.setTecnicoResponsavelAceiteRecusaTcraeCar( getTecnico() );
                tcraeCar.setDataAceiteRecusaTcraeCar(new Date());
                carBO.saveTcrae(tcraeCar);
                return viewDefaultRedirectMessageValidarDocumentacao();
            }
        } catch (SGIException e) {
            facesUtil.addErrorMessage( null, "ocorreu um erro ao salvar o titulo de cotas TCRAE. favor contactar nosso Suporte Técnico." );
            return null;
        }
        return null;
    }

    public String validarSolicitacaoCancelamentoCompensacoesDocumentalTCRAE() {
        try {
            solicitacaoCancelamentoTcraeBO.validarSolicitacaoCancelamentoCompensacoesDocumentalTCRAE( alternativasCompensacaoCar, model, getTecnico() );
            analiseCarBO.enviaEmailValidacaoSolicitacaoCancelamento( model );
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
        return viewDefaultRedirectMessageCancelarDocumentacao();
    }

    public String validarTermoCancelamentoCompensacoesDocumentalTCRAE() {
        try {
            solicitacaoCancelamentoTcraeBO.validarTermoCancelamentoCompensacoesDocumentalTCRAE( alternativasCompensacaoCar, model, getTecnico() );

            analiseCarBO.enviaEmailDeAceiteTermoCancelamento( model );

        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
        return viewDefaultRedirectMessageCancelarDocumentacao();
    }

    public String recusarSolicitacaoCancelamentoCompensacoesDocumentalTCRAE() {
        try {
            validacaoUtil.assertRequired( this.motivoRecusaFormar, "Motivo da Recusa - Preenchimento Obrigatório" );
            if (!validacaoUtil.isValid()) {
                return null;
            }

            analiseCarBO.preparaRecusarCancelamentoTCRAE( model, motivoRecusaFormar, getTecnico(), alternativasCompensacaoCar );

            analiseCarBO.enviaEmailDeRecusaSolicitacaoCancelamento( model, motivoRecusaFormar );

        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
        return viewDefaultRedirectMessage( "Documentação recusada com sucesso." );
    }

    public String recusarTermoCancelamentoCompensacoesDocumentalTCRAE() {
        try {
            validacaoUtil.assertRequired( this.motivoRecusaFormar, "Motivo da Recusa - Preenchimento Obrigatório" );
            if (!validacaoUtil.isValid()) {
                return null;
            }

            analiseCarBO.preparaRecusarCancelamentoTCRAE( model, motivoRecusaFormar, getTecnico(), alternativasCompensacaoCar );
            analiseCarBO.enviaEmailRecusaTermoCancelamentoCompensacao( model, motivoRecusaFormar );

        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
        return viewDefaultRedirectMessage( "Documentação recusada com sucesso." );
    }


    public String recusarSolicitacaoTransferenciaCotas() {
        try {
            validacaoUtil.assertRequired( this.motivoRecusaFormar, "Motivo da Recusa - Preenchimento Obrigatório" );
            if (!validacaoUtil.isValid()) {
                return null;
            }
            analiseCarBO.recusarSolicitacaoTransferencia( transferenciaCotasTCRAE, motivoRecusaFormar, getTecnico() );
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
        return viewDefaultRedirectMessage( "Solicitação de Transferência  recusada com sucesso." );
    }

    public String recusarTermoTransferenciaCotas() {
        try {
            validacaoUtil.assertRequired( this.motivoRecusaFormar, "Motivo da Recusa - Preenchimento Obrigatório" );
            if (!validacaoUtil.isValid()) {
                return null;
            }
            analiseCarBO.recusarTermoTransferencia( transferenciaCotasTCRAE, motivoRecusaFormar, getTecnico() );
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
        return viewDefaultRedirectMessage( "Solicitação de Transferência  recusada com sucesso." );
    }

    private String viewDefaultRedirectMessageValidarDocumentacao() {
        return facesUtil.redirectToPageWithMessage( redirectDefaulCRAE(), "A documentação do TCRAE foi validada com sucesso.", SGIException.Level.INFO );
    }

    private String viewDefaultRedirectMessageCancelarDocumentacao() {
        return facesUtil.redirectToPageWithMessage( redirectDefaulCRAE(), "A documentação de Solicitação de Cancelamento de Compensação do TCRAE foi validada com sucesso.", SGIException.Level.INFO );
    }

    public String recusarDocumentacaoTCRAEDoador() {
        try {
            validacaoUtil.assertRequired( this.motivoRecusaFormar, "Motivo da Recusa - Preenchimento Obrigatório" );
            if (!validacaoUtil.isValid()) {
                return null;
            }
            if (tcraeCarCompensacao.isPersistent()) {
                analiseCarBO.recusarDocumentacaoTCRAEDoador( model, tcraeCarCompensacao, motivoRecusaFormar, getTecnico() );
                analiseCarBO.enviaEmailDeRecusaDocumentalTCRAEdoador( model );
            }
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
        return viewDefaultRedirectMessage( "Documentação recusada com sucesso." );
    }

    public String validarDocumentacaoTCRAEBeneficiario() {
        try {
            if (CollectionUtils.isNotEmpty( movimentacoesAnaliseDocumetal )) {
                for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesAnaliseDocumetal) {
                    if (SituacaoTransacaoMovimentacaoCompensacao.DOCUMENTACAORESPONDIDA.equals( movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getSituacaoTransacaoMovimentacaoCompensacao() )) {
                        movimentacaoCompensacao.setSituacaoMovimentoCompensacao( SituacaoMovimentoCompensacao.APROVADO );
                        movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setSituacaoTransacaoMovimentacaoCompensacao( SituacaoTransacaoMovimentacaoCompensacao.APROVADA );
                        movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setDataAceiteRecusaTransacao( new Date() );
                        movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setTecnicoResponsavelAceiteRecusaTransacao( security.getLoggedIn() );
                        movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setDataHoraAprovacao( new Date() );
                        if (TipoTemporariedadeTCRAE.TEMPORARIA.equals( movimentacaoCompensacao.getTipoTemporariedadeTCRAE() )) {
                            movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setDataVencimentoCompensacao( carBO.calculaDataVencimentoPeloPrazoEmAnos( movimentacaoCompensacao.getDuracao(), movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getDataHoraAprovacao() ) );
                        }
                        movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setResponsavelAprovacao( getTecnico() );
                    }
                }
            }

            carBO.saveMovimentacaoDocumentacaoTCRAECAR( model, movimentacoesAnaliseDocumetal );

            return viewDefaultRedirectMessageValidarDocumentacao();
        } catch (SGIException e) {
            facesUtil.addMessage( e );
        }
        return null;
    }

    public String recusarDocumentacaoTCRAEBeneficiario() {
        try {
            validacaoUtil.assertRequired( this.motivoRecusaFormar, "Motivo da Recusa - Preenchimento Obrigatório" );
            if (!validacaoUtil.isValid()) {
                return null;
            }
            analiseCarBO.recusarDocumentacaoTCRAEBeneficiario( model, motivoRecusaFormar, getTecnico() );
            analiseCarBO.enviaEmailDeRecusaDocumentalTcraeBeneficiario( model );
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
        return viewDefaultRedirectMessage( "Documentação recusada com sucesso." );
    }

    public String viewInserirDocumentoCar() {
        if (model == null) {
            facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
            return null;
        }
        documentoTecnicoCar = new DocumentoTecnicoCar();
        model.getDocumentosTecnicoCar().clear();
        model.getDocumentosTecnicoCar().addAll( carBO.getDocumentoTecnicoCars( model ) );
        return "/car/analise/inserirdocumentos?faces-redirect=true";
    }

    public void uploadArquivoDocumento(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals( event.getPhaseId() )) {
            event.setPhaseId( PhaseId.INVOKE_APPLICATION );
            event.queue();
        } else {
            if (this.documentoTecnicoCar != null) {
                String path = uploadMB.doUpload( event );
                this.documentoTecnicoCar.setArquivo( path );
            }
        }
    }

    public void uploadArquivoDocumentoCancelamentoCAR(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals( event.getPhaseId() )) {
            event.setPhaseId( PhaseId.INVOKE_APPLICATION );
            event.queue();
        } else {
            if (this.model != null) {
                String path = uploadMB.doUpload( event );
                this.processoAdministrativoDocumento.setArquivo( path );
            }
        }

    }

    public void addDocumentoCar() {
        try {
            documentoTecnicoCar.setCar( model );
            documentoTecnicoCar.setDataCriacao( new Date() );
            documentoTecnicoCar.setTecnicoCadastrante( getTecnico() );
            documentoTecnicoCarBO.save( documentoTecnicoCar );
            model.getDocumentosTecnicoCar().clear();
            model.getDocumentosTecnicoCar().addAll( carBO.getDocumentoTecnicoCars( model ) );
            documentoTecnicoCar = new DocumentoTecnicoCar();
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        }
    }

    public void addDocumento() {
        try {
            adicionarDocumento( this.processoAdministrativoDocumento.getArquivo(), this.processoAdministrativoDocumento.getDescricao() );
        } catch (SGIException e) {
            this.facesUtil.addErrorMessage( null, e.getMessage() );
        } catch (Exception e) {
            this.facesUtil.addErrorMessage( null, "Ocorreu um erro ao tentar salvar o documento." );
            e.printStackTrace();
        }
    }

    public void removerDocumento() {
        this.documentos.remove( processoAdministrativoDocumento );
    }

    public void removerDocumentoCar(DocumentoTecnicoCar documentoTecnicoCar) {
        documentoTecnicoCarBO.delete( documentoTecnicoCar );
        model.getDocumentosTecnicoCar().clear();
        model.getDocumentosTecnicoCar().addAll( carBO.getDocumentoTecnicoCars( model ) );
    }

    private void adicionarDocumento(String arquivo, String descricao) {
        this.processoAdministrativoDocumento = buildProcessoAdministrativoDocumento( arquivo, descricao );
        boolean existeNaLista = verificaExisteNaLista( this.processoAdministrativoDocumento, this.documentos );
        if (!existeNaLista && !(nomeDocumentoNaoPreenchido())) {
            this.documentos.add( this.processoAdministrativoDocumento );
        } else {
            this.facesUtil.addErrorMessage( null, "Documento - Preenchimento obrigatório." );
        }
        processoAdministrativoDocumento = new ProcessoAdministrativoDocumento();
    }

    private boolean nomeDocumentoNaoPreenchido() {
        return (this.processoAdministrativoDocumento == null || this.processoAdministrativoDocumento.getDescricao() == null) || (StringUtils.EMPTY.equals( this.processoAdministrativoDocumento.getDescricao().trim() )) || (this.processoAdministrativoDocumento.getArquivo() == null) || (StringUtils.EMPTY.equals( this.processoAdministrativoDocumento.getArquivo().trim() ));
    }

    public ProcessoAdministrativoDocumento buildProcessoAdministrativoDocumento(String arquivo, String descricao) {
        ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento();
        processoAdministrativoDocumento.setArquivo( arquivo );
        processoAdministrativoDocumento.setDescricao( descricao );
        processoAdministrativoDocumento.setPessoa( security.getLoggedIn() );
        processoAdministrativoDocumento.setDataEnvio( new Date() );
        return processoAdministrativoDocumento;
    }

    private boolean verificaExisteNaLista(ProcessoAdministrativoDocumento documento, List<ProcessoAdministrativoDocumento> lista) {
        for (ProcessoAdministrativoDocumento doc : lista) {
            if (doc.getArquivo().equals( documento.getArquivo() )) {
                return true;
            }
        }
        return false;
    }

    public String viewAnaliseDetail() throws Exception {
        if (etapaAtualAnalise == null) {
            return viewAnalise();
        } else {
            return viewDadosProcesso();
        }
    }

    @Override
    public String viewDetail() {
        String retorno = super.viewDetail();
        montaIdsEmpreendimento();

        if (StringUtils.isEmpty( retorno )) {
            return null;
        }

        try {
            listDocumentoPropriedadeImovel.clear();
            listDocumentoPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis( model );

            if (this.model.getPossuiTituloCotaReservaLegal() != null && this.model.getPossuiTituloCotaReservaLegal()) {
                this.tituloCotaReservaLegal = carBO.getTituloCotaReservaLegal( this.model );
            }

            listParticipantes = processoAdministrativoBO.getProcessoAdministrativoParticipes( this.model );
            responsavelTecnico = new ProcessoAdministrativoParticipe();

            for (ProcessoAdministrativoParticipe pap : listParticipantes) {
                if (pap.isResponsavelTecnico()) {
                    responsavelTecnico = pap;
                }

                if (pap.getPapel().getNome().toLowerCase().contains( "requerente" )) {
                    if (model.getPessoaCadastrante().equals( pap.getPessoa() )) {
                        setPosse( PERFIL_REQUERENTE );
                    }
                }

                if (pap.getPapel().getNome().toLowerCase().contains( "procurador" )) {
                    if (model.getPessoaCadastrante().equals( pap.getPessoa() )) {
                        setPosse( PERFIL_PROCURADOR );
                    }
                }
            }

            listDocumentoComprobatorioCar.clear();
            listDocumentoComprobatorioCar = carBO.getDocumentosComprobatoriosCar( model );

            listPassivoInfracaoCar.clear();
            listPassivoInfracaoCar = carBO.getPassivoInfracoesCar( model );

            documentosReservaLegalAprovada.clear();
            documentosReservaLegalAprovada = carBO.getDocumentoReservaLegalAprovadas( model );

            alternativasCompensacaoCar.clear();
            alternativasCompensacaoCar = carBO.getAlternativasCompensacaoCar( model );

            listPradeCar.clear();
            listPradeCar = carBO.getPradesCar( model );

            listProcessoReservaLegalAndamento.clear();
            listProcessoReservaLegalAndamento = carBO.getProcessosReservaLegalAndamentoCAR( this.model );

            this.boleto = carBO.getBoleto( this.model );

            alternativasCompensacaoCar = carBO.getAlternativasCompensacaoCarComTransacao( this.model );

        } catch (SGIException e) {
            facesUtil.addMessage( e );
        }
        return retorno;
    }


    public Double getAreaImovel(ClasseAreaImovel classe) {
        return areaImovelBO.getValorDaAreaDoImovel( classe, areasImovel, model );
    }

    public boolean hasShape() {
        try {
            if (model.getArquivoGeorreferenciamento() != null) {
                FileSystemUtil.getFileFromURL( model.getArquivoGeorreferenciamento() );
                return true;
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage( null, "Não foi possível carregar seu arquivo shape, ele pode ter sido substituído e não ter sido processado. " + "É necessário anexá-lo novamente antes de um novo processamento." );
        } catch (Exception e) {
            log.error( e );
            facesUtil.addErrorMessage( null, "Não foi possível carregar seu arquivo shape, ele pode ter sido substituído e não ter sido processado. " + "É necessário anexá-lo novamente antes de um novo processamento." );
        }
        return false;
    }

    public boolean isShapeProcessado() {
        return hasShape() && getAreaImovel( ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL ) > 0.0;
    }

    public boolean getHasDeficit() {
        if (hasShape()) {
            return getDeficitReservaLegal() > 0.0 ? true : false;
        } else {
            return false;
        }
    }

    public String concluirEtapa() throws Exception {

        boolean concluirEtapa = true;

        if (analiseCarBO.existePendenciaNaEtapa( analiseTecnicaCAR )) {
            facesUtil.addErrorMessage( null, "Não é possível concluir essa etapa, pois ela ainda possui pendências em aberto vinculadas." );
            concluirEtapa = false;
        }

        if (etapaAtualAnalise.equals( EtapaAnaliseTecnicaCAR.LISTA_VERIFICACOES )) {
            if (!validaListaVerificacoes()) {
                return null;
            }

            salvarListaVerificacoes();
        }

        saveAnaliseTecnicaCAR( security.getLoggedIn(), concluirEtapa );

        if (concluirEtapa) {
            analiseTecnicaCAR = new AnaliseTecnicaCAR();
            etapaAtualAnalise = null;
            return avancar();
        }

        return null;
    }

    private void salvarListaVerificacoes() throws Exception {
        listaVerificacoes.setCar( model );

        /*Se o Não está inserido em terras indigenas, zera o campo de terras.*/
        if (listaVerificacoes.getInseridoTerrasIndigenas() != null && !listaVerificacoes.getInseridoTerrasIndigenas()) {
            listaVerificacoes.setTerrasIndigenas( null );
            populaDualListTerrasIndigena();
        } else if (listaVerificacoes.getInseridoTerrasIndigenas() != null && listaVerificacoes.getInseridoTerrasIndigenas()) {
            listaVerificacoes.setTerrasIndigenas( analiseCarBO.buildStringFromListTribos( this.terraIndigenaDualList.getTarget() ) );
        }

        analiseCarBO.salvarListaVerificacoes( listaVerificacoes, zonaAmortecimentoDualList.getTarget(), unidadeConservacaoDualList.getTarget(), biomaDualList.getTarget() );

        List<AnaliseTecnicaCAR> analisesTecnicaCAR = analiseCarBO.findAnalisesTecnicaByCARAndEtapas( model, EnumSet.of( etapaAtualAnalise ) );

        if (!analisesTecnicaCAR.isEmpty()) {
            analiseTecnicaCAR = analisesTecnicaCAR.get( 0 );
        }

        populaDualListZonaAmortecimento();
        populaDualListTerrasIndigena();
        populaUnidadeConservacaoDualList();
        populaDualListBioma();
    }

    private boolean validaListaVerificacoes() {

        Boolean preenchidoCorretamente = true;

        if (listaVerificacoes.getAreaConsolidada() == null) {
            facesUtil.addErrorMessage( null, "Área foi consolidada antes de julho de 2008? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getIsdenominacao() == null) {
            facesUtil.addErrorMessage( null, "Denominação constante na matricula coincide com a informada? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getDenominacao() == null) {
            facesUtil.addErrorMessage( null, "Denominação - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getMatricula() == null) {
            facesUtil.addErrorMessage( null, "Matricula(s) / Documento(s) de posse - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getCertificadoIncra() == null) {
            facesUtil.addErrorMessage( null, "Imóvel é certificado pelo INCRA? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        } else {
            if (listaVerificacoes.getCertificadoIncra() && listaVerificacoes.getNumeroMatriculaCertificacao() == null) {
                facesUtil.addErrorMessage( null, "Número da matrícula de Certificação - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }
        }

        if (listaVerificacoes.getTituloCotaRL() == null) {
            facesUtil.addErrorMessage( null, "Imóvel possui Titulo de Cota de Reserva Legal aprovado? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        } else {
            if (listaVerificacoes.getTituloCotaRL() && listaVerificacoes.getNumeroTituloCota() == null) {
                facesUtil.addErrorMessage( null, "Número do Título da Cota - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }
        }

        if (listaVerificacoes.getPeriodoRL() == null) {
            facesUtil.addErrorMessage( null, "A Reserva Legal do Imóvel está submetida à legislação de qual período? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getImovelAreaTotal() == null) {
            facesUtil.addErrorMessage( null, "Área total do Imóvel - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getImovelAreaRemanescente() == null) {
            facesUtil.addErrorMessage( null, "Área remanescente de vegetação nativa - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (biomaDualList.getTarget().isEmpty()) {
            facesUtil.addErrorMessage( null, "Biomas - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getRecursoHidrico() == null) {
            facesUtil.addErrorMessage( null, "Recursos hídricos foram identificados? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        } else {
            if (!listaVerificacoes.getRecursoHidrico() && listaVerificacoes.getQuantidadeRecursoHidricoOcultado() == null) {
                facesUtil.addErrorMessage( null, "Quantidade de Recursos Hídricos ocultadas pelo declarante - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }
        }

        if (listaVerificacoes.getMorros() == null) {
            facesUtil.addErrorMessage( null, "Morros/Encostas/Escarpas foram identificados? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPossuiAreaInclinacao() == null) {
            facesUtil.addErrorMessage( null, "Foi informado pelo declarante da existência de classes: áreas de " + "inclinação 25º a 45º, Topo de Morro ou Tabuleiro? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getInseridoUC() == null) {
            facesUtil.addErrorMessage( null, "O imóvel está inserido em UC's? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        } else {
            if (listaVerificacoes.getInseridoUC() && unidadeConservacaoDualList.getTarget().isEmpty()) {
                facesUtil.addErrorMessage( null, "Em quais UC's?  - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }
        }

        if (listaVerificacoes.getInseridoZA() == null) {
            facesUtil.addErrorMessage( null, "O imóvel está inserido em Z.A.? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        } else {
            if (listaVerificacoes.getInseridoZA() && zonaAmortecimentoDualList.getTarget().isEmpty()) {
                facesUtil.addErrorMessage( null, "Em quais Zonas de Amortecimento? - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }
        }

        if (listaVerificacoes.getInseridoTerrasIndigenas() == null) {
            facesUtil.addErrorMessage( null, "O imóvel está inserido em terras indígenas? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPossuiAreaUsoConsolidada() == null) {
            facesUtil.addErrorMessage( null, "O imóvel possui área de uso consolidado? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPreservacaoAreaTotal() == null) {
            facesUtil.addErrorMessage( null, "Área total de Preservação Permanente - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPreservacaoAreaUsoConsolidado() == null) {
            facesUtil.addErrorMessage( null, "Área de uso consolidado sobreposta à APP - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPassivoAPP() == null) {
            facesUtil.addErrorMessage( null, "Possui passivo de APP? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPassivoAPP() != null && listaVerificacoes.getPassivoAPP() && listaVerificacoes.getPassivoAPPAreaTotal() == null) {
            facesUtil.addErrorMessage( null, "Área total de passivo - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getAppNaoIdentificado() == null) {
            facesUtil.addErrorMessage( null, "Foi encontrado passivo de APP não identificado pelo sistema? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getAppNaoIdentificado() != null && listaVerificacoes.getAppNaoIdentificado() && (listaVerificacoes.getAppLatGrau() == null || listaVerificacoes.getAppLatMin() == null || listaVerificacoes.getAppLatSeg() == null)) {
            facesUtil.addErrorMessage( null, "Latitude do passivo de APP não identificado pelo sistema - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getAppNaoIdentificado() != null && listaVerificacoes.getAppNaoIdentificado() && (listaVerificacoes.getAppLongGrau() == null || listaVerificacoes.getAppLongMin() == null || listaVerificacoes.getAppLongSeg() == null)) {
            facesUtil.addErrorMessage( null, "Longitude do passivo de APP não identificado pelo sistema - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPassivoAPP() != null && listaVerificacoes.getPassivoAPP()) {
            if (listaVerificacoes.getConferePassivosAppInformados() == null) {
                facesUtil.addErrorMessage( null, "Todos os passivos de APP informados pelo declarante confere com os identificados na área analisada? " + "- Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            } else if (!listaVerificacoes.getConferePassivosAppInformados()) {
                if (listaVerificacoes.getForamCorrigidos() == null) {
                    facesUtil.addErrorMessage( null, "Eles foram corrigidos? - Preenchimento obrigatório" );
                    preenchidoCorretamente = false;
                }
            }
        }
        if (listaVerificacoes.getAreaRLaprovada() == null) {
            facesUtil.addErrorMessage( null, "Possui área de reserva legal aprovada pelo IBAMA ou IMASUL? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getAreaRLaprovada() != null && listaVerificacoes.getAreaRLaprovada() && (listaVerificacoes.getNumeroDocumentoReservaLegal() == null)) {
            facesUtil.addErrorMessage( null, "Informe o número do documento - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getAreaRLaprovada() != null && listaVerificacoes.getAreaRLaprovada() && (listaVerificacoes.getQtdAreaRLAprovada() == null)) {
            facesUtil.addErrorMessage( null, "Área de reserva legal aprovada - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (renderedAreaProposta() & listaVerificacoes.getAreaRLcontempla() == null) {
            facesUtil.addErrorMessage( null, "A área proposta para reserva legal contempla 20% da área total do imóvel? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPossuiAreaPropostaTCRAE() == null) {
            facesUtil.addErrorMessage( null, "Possui área proposta para TCRAE? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }
        if (listaVerificacoes.getPossuiAreaPropostaTCRAE() != null && listaVerificacoes.getPossuiAreaPropostaTCRAE()) {
            if (listaVerificacoes.getAreaCerrado() == null) {
                facesUtil.addErrorMessage( null, "Área no bioma Cerrado - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }

            if (listaVerificacoes.getAreaMataAtlantica() == null) {
                facesUtil.addErrorMessage( null, "Área no bioma Mata Atlântica - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }

            if (listaVerificacoes.getAreaPantanal() == null) {
                facesUtil.addErrorMessage( null, "Área no bioma Pantanal - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }
        }

        if (listaVerificacoes.getAreaRLSobrepostaAPP() == null) {
            facesUtil.addErrorMessage( null, "Área de reserva legal sobreposta à APP - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getBlocosConfrontantesComApp() == null) {
            facesUtil.addErrorMessage( null, "A área de Reserva Legal possui blocos confrontantes com APP? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getAreaUsoRestritoSobrepostaRL() == null) {
            facesUtil.addErrorMessage( null, "A área de uso restrito sobrepõe a reserva legal? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        } else if (listaVerificacoes.getAreaUsoRestritoSobrepostaRL() && (listaVerificacoes.getAreaConsolidadaSobrepostaRL() == null || listaVerificacoes.getAreaConsolidadaSobrepostaRL() == 0.0d)) {
            facesUtil.addErrorMessage( null, "Informe a área - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPossuiPassivoRL() == null) {
            facesUtil.addErrorMessage( null, "Possui passivo de reserva legal? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPossuiPassivoRL() != null && listaVerificacoes.getPossuiPassivoRL() && listaVerificacoes.getPassivoRLAreaTotal() == null) {
            facesUtil.addErrorMessage( null, "Área total de passivo? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPossuiPassivoRL() != null && listaVerificacoes.getPossuiPassivoRL() && (listaVerificacoes.getRlAlternativaCompensacao() == false && listaVerificacoes.getRlAlternativaRecomposicao() == false && listaVerificacoes.getRlAlternativaRegeneracao() == false)) {
            facesUtil.addErrorMessage( null, "Alternativas para regularização de reserva Legal - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPossuiPrada() == null) {
            facesUtil.addErrorMessage( null, "O Imóvel possui PRADA? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPradaAprovado() == null) {
            facesUtil.addErrorMessage( null, "O PRADA foi aprovado? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        } else if (listaVerificacoes.getPradaAprovado() && listaVerificacoes.getComPendenciaOuSem() == null) {
            facesUtil.addErrorMessage( null, "Com Pendência ou Sem Pendência? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getDeveCriarPendencias() != null && listaVerificacoes.getDeveCriarPendencias()) {
            if (listaVerificacoes.getQuaisPendencias() == null) {
                facesUtil.addErrorMessage( null, "Quais Pendências? - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }

        }

        if (listaVerificacoes.getPossuiAreaUsoRestrito() == null) {
            facesUtil.addErrorMessage( null, "Possui área de uso restrito? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getIsInseridoPantanal() == null) {
            facesUtil.addErrorMessage( null, "O imóvel está inserido em área de uso restrito da planície do pantanal? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPossuiInclinacao() == null) {
            facesUtil.addErrorMessage( null, "O imóvel possui área de uso restrito com inclinação de 25 a 45 graus de declividade? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPossuiMultasAberto() == null) {
            facesUtil.addErrorMessage( null, "O imóvel possui multas em aberto relativas a supressão irregular de APP, reserva legal ou área de uso restrito? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getExisteTAC() == null) {
            facesUtil.addErrorMessage( null, "Existe algum Termo de Ajuste de Conduta (TAC) aprovado referente a passivo de imóvel? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getAnaliseComVistoria() == null) {
            facesUtil.addErrorMessage( null, "Análise com vistoria? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getImagensAnalise() == null) {
            facesUtil.addErrorMessage( null, "Imagens utilizadas para análise - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getAreaRlFoiComputadaComoApp() == null) {
            facesUtil.addErrorMessage( null, "A área de RL aprovada foi computada como área de APP? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        } else {
            if (listaVerificacoes.getAreaRlFoiComputadaComoApp() && listaVerificacoes.getAreaRlComputadaComoApp() == null) {
                facesUtil.addErrorMessage( null, "Informar a área de APP - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }
        }

        if (listaVerificacoes.getInseridoTerrasIndigenas() != null && listaVerificacoes.getInseridoTerrasIndigenas()) {
            if (this.terraIndigenaDualList.getTarget().isEmpty()) {
                facesUtil.addErrorMessage( null, "Em quais Terras Indígenas? - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }
        }

        if (listaVerificacoes.getAreaRemanescenteConfereAnalisada() == null) {
            facesUtil.addErrorMessage( null, "A área remanescente de vegetação nativa informada pelo declarante, confere com área existente analisada? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        } else {
            if (!listaVerificacoes.getAreaRemanescenteConfereAnalisada() && (listaVerificacoes.getAreaRemanescenteVegetacaoNativa() == null)) {
                facesUtil.addErrorMessage( null, "Informe a área (ha) - Preenchimento obrigatório" );
                preenchidoCorretamente = false;
            }
        }

        if (listaVerificacoes.getSobrepoeAreaUmida() == null) {
            facesUtil.addErrorMessage( null, "A área de reserva legal sobrepõe área úmida? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        if (listaVerificacoes.getPossuiImoveisLindeirosDeMesmaTitularidade() == null) {
            facesUtil.addErrorMessage( null, "Infome se o Imóvel possui Imóveis lindeiros de mesma Titularidade? - Preenchimento obrigatório" );
            preenchidoCorretamente = false;
        }

        return preenchidoCorretamente;
    }

    private void saveAnaliseTecnicaCAR(Pessoa pessoaLogada, boolean concluirEtapa) {
        analiseCarBO.saveAnaliseTecnicaCAR( analiseTecnicaCAR, concluirEtapa, pessoaLogada );
    }

    public void registrarModeloDePendencia(ModeloPendencia modeloPendencia) {
        try {
            for (PendenciaAnaliseTecnica pendencia : this.listPendenciaAnaliseTecnicas()) {
                if (pendencia.getProcessoAdministrativoPendencia().getDescricao().equals( modeloPendencia.getDescricao() )) {
                    facesUtil.addErrorMessage( "pendenciaModelo", "Esse modelo de pendência já foi adicionado a esse ofício, favor selecionar um outro modelo para adicionar." );
                    return;
                }
            }

            this.pendencia.setDescricao( modeloPendencia.getDescricao() );
            registrarNovaPendencia();

            facesUtil.addInfoMessage( "pendenciaModelo", "O modelo foi adicionado com sucesso." );
        } catch (SGIException e) {
            log.error( e );
            facesUtil.addMessage( e );
        } catch (Exception e) {
            log.error( e );
            e.getMessage();
        }
    }

    public void validaRegistroPendencia() {
        List<OficioPendencia> oficios = oficioPendenciaBO.findAllByProcessoAdministrativoAndSituacao( this.model, SituacaoOficioPendencia.RESPONDIDO );

        if (!oficios.isEmpty()) {
            facesUtil.addErrorMessage( null, "Para registrar novas Pendências é necessário encerrar o Ofício em aberto." );
        }
    }

    public void registrarNovaPendencia() {
        try {
            if (this.pendencia.getDescricao() == null || this.pendencia.getDescricao() == "") {
                this.facesUtil.addErrorMessage( "novaPendencia", "Descrição - Preenchimento Obrigatório." );
                return;
            }
            criarAnaliseTecnicaSeNaoExistir();
            analiseCarBO.saveAnaliseTecnicaCAR( analiseTecnicaCAR, false, getTecnico() );
            analiseCarBO.registrarPendenciaAnalise( model, pendencia, analiseTecnicaCAR, getTecnico() );

            pendencia = new ProcessoAdministrativoPendencia();

        } catch (SGIException e) {
            log.error( e );
            facesUtil.addMessage( e );
        } catch (Exception e) {
            log.error( e );
            facesUtil.addWarningMessage( "mensagemPendencia", e.getCause().getCause().getMessage() );
        }
    }

    public void deletePendenciaAnaliseTecnica(PendenciaAnaliseTecnica pendenciaAnaliseTecnica) {
        try {
            OficioPendencia oficioPendencia = pendenciaAnaliseTecnica.getProcessoAdministrativoPendencia().getOficio();
            if (oficioPendencia != null && !oficioPendencia.getSituacao().equals( SituacaoOficioPendencia.ABERTO )) {
                facesUtil.addInfoMessage( "dialogVerPendenciaMensagem", "Somente é possível remover Pendências que ainda não foram enviadas aos responsáveis pelo CAR através de Ofício." );
                return;
            }

            analiseCarBO.deletePendenciaAnaliseTecnica( pendenciaAnaliseTecnica );
            oficioPendenciaBO.getOrdem( pendenciaAnaliseTecnica.getProcessoAdministrativoPendencia().getOficio() );

            facesUtil.addInfoMessage( "dialogVerPendenciaMensagem", "Operação realizada com sucesso." );
        } catch (SGIException e) {
            facesUtil.addErrorMessage( "dialogVerPendenciaMensagem", "Essa pendência não pode ser excluída." );
        }
    }

    public void viewEditPendencia(PendenciaAnaliseTecnica pendencia) {
        if (!SituacaoOficioPendencia.ABERTO.equals( pendencia.getProcessoAdministrativoPendencia().getOficio().getSituacao() )) {
            editarPendencia = false;
            facesUtil.addErrorMessage( "dialogVerPendenciaMensagem", "Não é possível editar essa Pendência, pois o Ofício associado a ela possui situação diferente de Aberto." );
            return;
        }
        this.editarPendencia = true;
        this.pendenciaAnaliseTecnicaEdit = pendencia;
    }

    public void updatePendencia() {
        try {
            this.editarPendencia = false;
            pendenciaAnaliseTecnicaEdit = analiseCarBO.updatePendenciaAnalise( pendenciaAnaliseTecnicaEdit, getTecnico() );
        } catch (SGIException e) {
            log.error( e );
            facesUtil.addMessage( e );
        } catch (Exception e) {
            log.error( e );
            e.getMessage();
        }
    }

    public void cancelEditPendencia() {
        this.editarPendencia = false;
    }

    public String concluirAnaliseDoCAR() {
        try {

            validacaoUtil.assertRequired( this.tramitacao.getEtapa(), "Próxima Etapa - Preenchimento Obrigatório." );
            validacaoUtil.assertRequired( this.tramitacao.getCentroInformacao(), "Próximo Setor - Preenchimento Obrigatório." );

            if (tramitacao.getEtapa() != null && tramitacao.getEtapa().getTipoEncaminhamento().equals( TipoEncaminhamentoEtapa.ENCAMINHAMENTO_OBRIGATORIO ))
                validacaoUtil.assertRequired( this.tramitacao.getTecnico(), "Próximo Responsável - Preenchimento Obrigatório." );

            if (!validacaoUtil.isValid()) {
                return null;
            }

            boolean concluiEtapa = true;
            if (analiseCarBO.validaPendenciasNaConclusao( analiseTecnicaCAR )) {
                facesUtil.addErrorMessage( null, "Não é possível concluir a análise técnica desse Processo de CAR, pois ainda existem pendências em aberto." );
                concluiEtapa = false;
            }

            if (existeEtapaNaoConcluida()) {
                facesUtil.addErrorMessage( null, "Não é possível concluir a análise técnica desse Processo de CAR, pois ainda existem etapas que não foram concluidas." );
                concluiEtapa = false;
            }

            if (!concluiEtapa) {
                saveAnaliseTecnicaCAR( getTecnico(), concluiEtapa );
                return null;
            }

            analiseCarBO.concluirAnaliseTecnicaCAR( model, tramitacao, getTecnico(), analiseTecnicaCAR, concluiEtapa );

            analiseTecnicaCAR = new AnaliseTecnicaCAR();
            etapaAtualAnalise = null;

            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addInfoMessage( null, "Operação realizada com sucesso." );

            carBO.enviaEmailBeneficiario( model );
            enviaEmailPrazoTituloCotasMatricula( model );

            return viewDefaultRedirect();
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            return facesUtil.redirectToPageWithMessage( viewDefaultRedirect(), e.getMessage(), SGIException.Level.WARNING );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    public String tramitarAnaliseDoCAR() {
        try {

            validacaoUtil.assertRequired( this.tramitacao.getEtapa(), "Próxima Etapa - Preenchimento Obrigatório." );
            validacaoUtil.assertRequired( this.tramitacao.getCentroInformacao(), "Próximo Setor - Preenchimento Obrigatório." );

            if (tramitacao.getEtapa() != null && tramitacao.getEtapa().getTipoEncaminhamento().equals( TipoEncaminhamentoEtapa.ENCAMINHAMENTO_OBRIGATORIO ))
                validacaoUtil.assertRequired( this.tramitacao.getTecnico(), "Próximo Responsável - Preenchimento Obrigatório." );

            if (!validacaoUtil.isValid()) {
                return null;
            }

            boolean concluiEtapa = true;
            if (analiseCarBO.validaPendenciasNaConclusao( analiseTecnicaCAR )) {
                facesUtil.addErrorMessage( null, "Não é possível concluir a análise técnica desse Processo de CAR, pois ainda existem pendências em aberto." );
                concluiEtapa = false;
            }

            if (existeEtapaNaoConcluida()) {
                facesUtil.addErrorMessage( null, "Não é possível concluir a análise técnica desse Processo de CAR, pois ainda existem etapas que não foram concluidas." );
                concluiEtapa = false;
            }

            if (!concluiEtapa) {
                saveAnaliseTecnicaCAR( getTecnico(), concluiEtapa );
                return null;
            }

            analiseCarBO.tramitarCAR( tramitacao, model );
            saveAnaliseTecnicaCAR( getTecnico(), concluiEtapa );

            analiseTecnicaCAR = new AnaliseTecnicaCAR();
            etapaAtualAnalise = null;

            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addInfoMessage( null, "Operação realizada com sucesso." );

            return viewDefaultRedirect();
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    private boolean existeEtapaNaoConcluida() {
        List<AnaliseTecnicaCAR> listAnaliseTecnicaCARs = analiseCarBO.findAnalisesTecnicaByCARAndEtapas( model, EnumSet.copyOf( Arrays.asList( EtapaAnaliseTecnicaCAR.values() ) ) );


        if (listAnaliseTecnicaCARs != null && (listAnaliseTecnicaCARs.size() < (EtapaAnaliseTecnicaCAR.values().length - 1))) {
            return true;
        } else {
            for (AnaliseTecnicaCAR analiseTecnicaCAR : listAnaliseTecnicaCARs) {
                if (!analiseTecnicaCAR.getConcluida() && analiseTecnicaCAR.getEtapa() != EtapaAnaliseTecnicaCAR.CONCLUSAO) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean existeEtapaNaoConcluidaListaVerificacao() {
        List<AnaliseTecnicaCAR> listAnaliseTecnicaCARs = analiseCarBO.findAnalisesTecnicaByCARAndEtapas( model, EnumSet.copyOf( Arrays.asList( EtapaAnaliseTecnicaCAR.values() ) ) );


        if (listAnaliseTecnicaCARs != null && (listAnaliseTecnicaCARs.size() < (EtapaAnaliseTecnicaCAR.values().length - 2))) {
            return true;
        } else {
            for (AnaliseTecnicaCAR analiseTecnicaCAR : listAnaliseTecnicaCARs) {
                if (!analiseTecnicaCAR.getConcluida() && analiseTecnicaCAR.getEtapa() != EtapaAnaliseTecnicaCAR.CONCLUSAO && analiseTecnicaCAR.getEtapa() != EtapaAnaliseTecnicaCAR.LISTA_VERIFICACOES) {

                    return true;
                }
            }
        }

        return false;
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

    public boolean isIndiceFinal() {
        return indice == paginas.size() - 1;
    }

    //Significa que se a etapa for igual a Lista de Verificação ou conclusão, não deve aparecer o botão registro de pendencia.
    public boolean deveExibirRegistroPendencia() {
        if ((indice == paginas.size() - 1) || (indice == paginas.size() - 2)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean renderedAreaProposta() {
        if (model != null & model.getImovel() != null & model.getImovel().getQuantidadeModuloFiscal() != null) {
            if (model.getImovel().getQuantidadeModuloFiscal() <= 4.00) {
                return true;
            }
        }
        return false;
    }

    public Double getCalculoReservaLegal() {
        try {
            double somaARL = areaImovelBO.getSomaAreaByCarEClasse( model, EnumSet.of( ClasseAreaImovel.RESERVA_LEGAL_AVERBADA ) );
            double aRLShapeSobreARLDocumento = model.getSobreposicaoAreaImovel() == null ? 0.0 : model.getSobreposicaoAreaImovel().getARLShapeSobreARLDocumento();

            if (aRLShapeSobreARLDocumento > 0.0) {
                facesUtil.addInfoMessage( null, "Foi identificado que o seu shape está " + "informando áreas de Reserva Legal aprovada que já constam no " + "banco de dados do SISAMA. Para garantirmos a consistência de " + "dados, essas áreas foram substituídas pelas áreas recuperadas " + "automaticamente da nossa base de dados. Confirme as áreas de " + "Reserva Legal recuperadas em Visualizar Mapa do Imóvel." );

                somaARL -= aRLShapeSobreARLDocumento;
            }
            return somaARL;
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addMessage( e );
        }
        return null;
    }

    public Double getAreaReservaLegalExigidaLei() {
        return carBO.getAreaReservaLegalExigidaLei( this.model.getImovel() );
    }

    public Double getTotalAreaReservaLegalAprovada() {
        return carBO.getTotalAreaReservaLegalAprovada( this.model );
    }

    public Double getTotalAreaReservaLegalPosposta() {
        return carBO.getTotalAreaReservaLegalPosposta( this.model );
    }

    public Boolean getDeveCalcularDeficitReservaLegal() {
        return carBO.deveCalcularDeficitReservaLegal( this.model );
    }

    public Double getAreaTotalApp() {
        return this.model.getAreaTotalApp();
    }

//	@Deprecated
//	public Double getAreaTotalApp() {
//		return getSomaDasAreas(GrupoAreaImovel.APP);
//	}

    public String getBiomas() {
        StringBuffer biomas = new StringBuffer();
        List<ImovelBioma> listBiomas = null;

        if (getImovel().isPersistent()) {
            listBiomas = imovelBO.getImovelBiomas( getImovel() );
        } else {
            listBiomas = getImovel().getImovelBiomas();
        }

        int index = listBiomas.size() - 1;
        for (int i = 0; i <= index; i++) {
            biomas.append( listBiomas.get( i ).getBioma().getNome() );
            if (i < index) {
                biomas.append( ", " );
            }
        }
        if (biomas.toString().isEmpty()) {
            return "---";
        } else {
            return biomas.toString();
        }
    }

    public String getMunicipios() {
        StringBuffer municipios = new StringBuffer();

        List<ImovelMunicipio> listMuncipios = new ArrayList<ImovelMunicipio>();
        if (getImovel().isPersistent()) {
            listMuncipios = imovelBO.getImovelMunicipios( getImovel() );
        } else {
            listMuncipios = getImovel().getImovelMunicipios();
        }

        int index = listMuncipios.size() - 1;
        for (int i = 0; i <= index; i++) {
            municipios.append( listMuncipios.get( i ).getNomeEModulosFiscais() );
            if (i < index) {
                municipios.append( ", " );
            }
        }
        if (municipios.toString().isEmpty()) {
            return "---";
        } else {
            return municipios.toString();
        }
    }

    public String getUnidadesConservacao() {
        StringBuffer unidadesConservacao = new StringBuffer();

        List<ImovelUnidadeConservacao> listUnidadeConservacao = null;

        if (getImovel().isPersistent()) {
            listUnidadeConservacao = imovelBO.findAllImovelUnidadeConservacaoByImovel( model.getImovel() );
        } else {
            listUnidadeConservacao = getImovel().getImovelUnidadeConservacoes();
        }

        int index = listUnidadeConservacao.size() - 1;
        for (int i = 0; i <= index; i++) {
            if (listUnidadeConservacao.get( i ) == null) break;
            unidadesConservacao.append( listUnidadeConservacao.get( i ).getNomeEArea() );
            if (i < index) {
                unidadesConservacao.append( ", " );
            }
        }
        if (unidadesConservacao.toString().isEmpty()) {
            return "---";
        } else {
            return unidadesConservacao.toString();
        }
    }

    public Double getDeficitReservaLegal() {
        return carBO.getDeficitReservaLegal( this.model );
    }

    public int getIndice() {
        return indice;
    }

    public void setIndice(int indice) {
        this.indice = indice;
        criarAnaliseTecnicaSeNaoExistir();
    }

    private void criarAnaliseTecnicaSeNaoExistir() {
        criarEtapaAnaliseTecnica( indice );
        analiseTecnicaCAR = analiseCarBO.criarAnaliseTecnicaSeNaoExistir( model, etapaAtualAnalise, indice );
    }

    private void criarEtapaAnaliseTecnica(int indice) {
        etapaAtualAnalise = EtapaAnaliseTecnicaCAR.findById( indice );
    }

    public List<String> getListBreadCrumb() {
        populaBreadCrumb();
        if (indice == 0) {
            return Arrays.asList( "Dados gerais" );
        }

        if (indice >= (breadCrumb.size() - 1)) {
            return breadCrumb.subList( 0, breadCrumb.size() );
        }

        return breadCrumb.subList( 0, indice + 1 );
    }

    public int getIndiceDaPagina(String pagina) {
        return paginas.indexOf( pagina );
    }

    public void setPaginaAtual(int index) {
        indice = index;
        criarEtapaAnaliseTecnica( index );
    }

    public String getNomesFromDocumentoPropriedadePessoas(List<DocumentoPropriedadePessoa> listDocumentoPropriedadePessoas) {
        StringBuilder nomes = new StringBuilder();

        for (DocumentoPropriedadePessoa pessoa : listDocumentoPropriedadePessoas) {
            if (nomes.length() > 0) {
                nomes.append( ", " );
            }
            nomes.append( pessoa.getPessoa().getNomeCompleto() );
        }

        return nomes.toString();
    }

    public void setPosse(String posse) {
        this.posse = posse;
    }

    public List<String> getPaginas() {
        populaListaDePaginas();
        return paginas;
    }

    public void setPaginas(List<String> paginas) {
        this.paginas = paginas;
    }

    public List<String> getBreadCrumb() {
        return breadCrumb;
    }

    public void setBreadCrumb(List<String> breadCrumb) {
        this.breadCrumb = breadCrumb;
    }

    public List<DocumentoPropriedadeImovel> getListDocumentoPropriedadeImovel() {
        return listDocumentoPropriedadeImovel;
    }

    public void setListDocumentoPropriedadeImovel(List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel) {
        this.listDocumentoPropriedadeImovel = listDocumentoPropriedadeImovel;
    }

    public TituloCotaReservaLegal getTituloCotaReservaLegal() {
        return tituloCotaReservaLegal;
    }

    public void setTituloCotaReservaLegal(TituloCotaReservaLegal tituloCotaReservaLegal) {
        this.tituloCotaReservaLegal = tituloCotaReservaLegal;
    }

    public ProcessoAdministrativoParticipe getResponsavelTecnico() {
        return responsavelTecnico;
    }

    public void setResponsavelTecnico(ProcessoAdministrativoParticipe responsavelTecnico) {
        this.responsavelTecnico = responsavelTecnico;
    }

    public List<ProcessoAdministrativoParticipe> getListParticipantes() {
        return listParticipantes;
    }

    public void setListParticipantes(List<ProcessoAdministrativoParticipe> listParticipantes) {
        this.listParticipantes = listParticipantes;
    }

    public List<DocumentoComprobatorioCar> getListDocumentoComprobatorioCar() {
        return listDocumentoComprobatorioCar;
    }

    public void setListDocumentoComprobatorioCar(List<DocumentoComprobatorioCar> listDocumentoComprobatorioCar) {
        this.listDocumentoComprobatorioCar = listDocumentoComprobatorioCar;
    }

    public List<PassivoInfracaoCar> getListPassivoInfracaoCar() {
        return listPassivoInfracaoCar;
    }

    public void setListPassivoInfracaoCar(List<PassivoInfracaoCar> listPassivoInfracaoCar) {
        this.listPassivoInfracaoCar = listPassivoInfracaoCar;
    }

    public List<DocumentoReservaLegalAprovada> getDocumentosReservaLegalAprovada() {
        return documentosReservaLegalAprovada;
    }

    public void setDocumentosReservaLegalAprovada(List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovada) {
        this.documentosReservaLegalAprovada = documentosReservaLegalAprovada;
    }

    public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCar() {
        return alternativasCompensacaoCar;
    }

    public void setAlternativasCompensacaoCar(List<AlternativaCompensacaoCar> alternativasCompensacaoCar) {
        this.alternativasCompensacaoCar = alternativasCompensacaoCar;
    }

    public List<PradeCar> getListPradeCar() {
        return listPradeCar;
    }

    public void setListPradeCar(List<PradeCar> listPradeCar) {
        this.listPradeCar = listPradeCar;
    }

    public List<ProcessoReservaLegalAndamentoCAR> getListProcessoReservaLegalAndamento() {
        return listProcessoReservaLegalAndamento;
    }

    public void setListProcessoReservaLegalAndamento(List<ProcessoReservaLegalAndamentoCAR> listProcessoReservaLegalAndamento) {
        this.listProcessoReservaLegalAndamento = listProcessoReservaLegalAndamento;
    }

    public Boleto getBoleto() {
        return boleto;
    }

    public void setBoleto(Boleto boleto) {
        this.boleto = boleto;
    }

    public String getPosse() {
        return posse;
    }

    public Imovel getImovel() {
        if (model != null) {
            return model.getImovel();
        }
        return null;
    }

    public PessoaFisica getTecnico() {
        return (PessoaFisica) security.getLoggedIn();
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public ProcessoAdministrativoPendencia getPendencia() {
        return pendencia;
    }

    public void setPendencia(ProcessoAdministrativoPendencia pendencia) {
        this.pendencia = pendencia;
    }


    public void validaAssumirProcesso() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
                return;
            }

            Iterator<CAR> it = lazyListVisao.iterator();
            while (it.hasNext()) {
                if (DateUtil.compare( it.next().getDataFormacao(), this.model.getDataFormacao() ) < 0) {
                    facesUtil.addWarningMessage( null, "Só é possível assumir o primeiro Processo da fila." );
                    return;
                }
            }

            analiseCarBO.validaAssumirCAR( this.model, getTecnico() );
        } catch (SGIException e) {
            facesUtil.addWarningMessage( null, e.getMessage() );
        }
    }

    public void assumirProcesso() {
        try {
            analiseCarBO.assumirCAR( this.model, getTecnico() );
            facesUtil.addInfoMessage( null, "O processo foi assumido com sucesso e pode ser acessado na visão Minha Pauta." );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
        }
    }

    public String validaReterProcesso() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
                return null;
            }

            analiseCarBO.validaReterCAR( this.model, getTecnico() );
            tramitacao = new Tramitacao();
            return "reter?faces-redirect=true";
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    public String validaCancelar() {
        if (model == null) {
            facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
            return null;
        }

        if (SituacaoCar.CANCELADO.equals( model.getSituacaoCar() )) {
            facesUtil.addWarningMessage( null, "Esse processo já se encontra com a situação cancelado." );
            return null;
        }
        processoAdministrativoDocumento = new ProcessoAdministrativoDocumento();
        this.documentos = new ArrayList<>();
        model.setJustificativaCancelamento( null );
        model.setDataCancelamento( null );

        return "cancelar.xhtml?faces-redirect=true";
    }

    public String reterProcesso() {
        try {
            validacaoUtil.assertRequired( this.tramitacao.getComentario(), "Texto - Preenchimento Obrigatório." );
            validacaoUtil.assertRequired(this.tramitacao.getEtapa(), "Próxima Etapa- Preenchimento Obrigatório");
            validacaoUtil.assertRequired( this.tramitacao.getPublico(), "Deseja exibir o seu Parecer para os Partícipes do Processo? - Preenchimento Obrigatório." );
            if (!validacaoUtil.isValid()) {
                return null;
            }
            analiseCarBO.reterCAR( this.tramitacao, this.model, getTecnico() );
            return viewDefaultRedirect();
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    public String validaTramitarProcesso() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
                return null;
            }
            analiseCarBO.validaTramitarCAR( this.model, getTecnico() );
            tramitacao = new Tramitacao();
            return "tramitar?faces-redirect=true";
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    public String atualizaBancoTCRAE() {
        try {
            analiseCarBO.criarTCRAECARPorContaCorrenteComTCRAEInstituidoENaoAprovadoESemTransacao();
            analiseCarBO.criarTCRAECARPorContaCorrenteComTCRAEInstituidoEAprovadoESemTransacao();
            return null;
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    public String atualizaBancoCompensacoes() {
        try {
            while (analiseCarBO.criaTransacaoEMovimentacaoTipoDoacaoComMesmoDadosMovimentacaoPedido()) ;
            return null;
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    public void cancelarProcesso() {

        if (this.model == null) {
            facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
            return;
        }

        validacaoUtil.assertRequired( model.getJustificativaCancelamento(), "Justificativa - Preenchimento obrigatório." );

        validacaoUtil.assertRequired( model.getCondicaoAnaliseSicar(), "Fator Motivador do Cancelamento - Preencimento obrigatório." );

        validacaoUtil.assertRequired( this.documentos.size() == 0, "Documento de cancelamento - Anexo obrigatório." );

        if (!validacaoUtil.isValid()) {
            return;
        }

        Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
        if (!tramitacaoAtual.getTecnico().equals( getTecnico() )) {
            facesUtil.addWarningMessage( null, "Você não é o responsável pelo processo." );
            return;
        }

        if (SituacaoCar.CANCELADO.equals( model.getSituacaoCar() )) {
            facesUtil.addWarningMessage( null, "Esse processo já se encontra com a situação cancelado." );
            return;
        }

        try {
            for (ProcessoAdministrativoDocumento documento : this.documentos) {
                ProcessoAdministrativoDocumento processoAdministrativoDocumento = buildDocumentoCAR( documento, model );
                model.getProcessoAdministrativoDocumentos().add( processoAdministrativoDocumento );
            }

            model.setResponsavelCancelamento( getTecnico() );
            model = analiseCarBO.cancelar( model );

            analiseCarBO.notificaCancelamentoCAR( model );

            FacesUtil.getFlash().setKeepMessages( true );

            facesUtil.addInfoMessage( null, "O CAR foi cancelado com sucesso no SIRIEMA." );
            facesUtil.addInfoMessage( null, "O CAR foi enviado para cancelamento junto ao Sicar, acompanhe o processamento na aba \"Sicar\", na tela de Detalhes." );
            FacesUtil.getNavigationHandler().performNavigation( viewDefaultRedirect() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return;
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } finally {
            endConversation();
            this.model = this.getModelInstance();
        }
        return;
    }

    private ProcessoAdministrativoDocumento buildDocumentoCAR(ProcessoAdministrativoDocumento processoAdministrativoDocumento, CAR car) {
        ProcessoAdministrativoDocumento processoAdministrativoDocumentoCAR = new ProcessoAdministrativoDocumento();
        processoAdministrativoDocumentoCAR.setArquivo( processoAdministrativoDocumento.getArquivo() );
        processoAdministrativoDocumentoCAR.setDescricao( processoAdministrativoDocumento.getDescricao() );
        processoAdministrativoDocumentoCAR.setPessoa( processoAdministrativoDocumento.getPessoa() );
        processoAdministrativoDocumentoCAR.setDataEnvio( new Date() );
        processoAdministrativoDocumentoCAR.setDocumento( documentoBO.findByCodigo( "CANCCAR" ) );
        processoAdministrativoDocumentoCAR.setProcessoAdministrativo( car );
        return processoAdministrativoDocumentoCAR;
    }

    public String tramitarProcesso() {
        try {
            validacaoUtil.assertRequired( this.tramitacao.getEtapa(), "Próxima Etapa - Preenchimento Obrigatório." );
            validacaoUtil.assertRequired( this.tramitacao.getCentroInformacao(), "Próximo Setor - Preenchimento Obrigatório." );
            validacaoUtil.assertRequired( this.tramitacao.getComentario(), "Texto - Preenchimento Obrigatório." );
            validacaoUtil.assertRequired( this.tramitacao.getPublico(), "Deseja exibir o seu Parecer para os Partícipes do Processo? - Preenchimento Obrigatório." );

            if (tramitacao.getEtapa() != null && tramitacao.getEtapa().getTipoEncaminhamento().equals( TipoEncaminhamentoEtapa.ENCAMINHAMENTO_OBRIGATORIO ))
                validacaoUtil.assertRequired( this.tramitacao.getTecnico(), "Próximo Responsável - Preenchimento Obrigatório." );

            if (!validacaoUtil.isValid()) {
                return null;
            }
            analiseCarBO.tramitarCAR( this.tramitacao, this.model );
            return viewDefaultRedirect();
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    public String validaViewFormarProcesso() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
                return null;
            }
            analiseCarBO.validaFormarCAR( this.model );
            tramitacao = new Tramitacao();
            setorSelected = new CentroInformacao();
            listProcessoAdministrativoDocumento = new ArrayList<>( this.model.getProcessoAdministrativoDocumentos() );
            this.mapParticipesDocumento.clear();
            setupMapParticipesDocumento();
            return "formar?faces-redirect=true";
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    public void validaFormarProcesso() {
        try {
            for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
                if (!pad.getSituacao().equals( SituacaoProcessoAdministrativoDocumento.ACEITO )) {
                    facesUtil.addWarningMessage( null, "Todos os documentos precisam ser aceitos antes de formar um processo." );
                    return;
                }
            }

            for (ProcessoAdministrativoParticipe key : this.mapParticipesDocumento.keySet()) {
                for (ProcessoAdministrativoDocumento pad : this.mapParticipesDocumento.get( key )) {
                    if (!pad.getSituacao().equals( SituacaoProcessoAdministrativoDocumento.ACEITO )) {
                        facesUtil.addWarningMessage( null, "Todos os documentos precisam ser aceitos antes de formar um processo." );
                        return;
                    }
                }
            }
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return;
        }
    }

    public void setupInformacoesAnalise() {
        for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
            pad.setTecnicoResponsavelAnalise( (PessoaFisica) security.getLoggedIn() );
            pad.setDataAnalise( new Date() );
        }

        for (ProcessoAdministrativoParticipe key : this.mapParticipesDocumento.keySet()) {
            for (ProcessoAdministrativoDocumento pad : this.mapParticipesDocumento.get( key )) {
                pad.setTecnicoResponsavelAnalise( (PessoaFisica) security.getLoggedIn() );
                pad.setDataAnalise( new Date() );
                pad.setPessoa( key.getPessoa() );
            }
        }
    }

    public void formarProcesso() {
        try {
            setupInformacoesAnalise();
            analiseCarBO.formarCAR( this.model, setorSelected, getTecnico(), getEtapa(), this.listProcessoAdministrativoDocumento, this.mapParticipesDocumento );
            FacesUtil.getNavigationHandler().performNavigation( viewDefaultRedirect() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return;
        }
    }

    public String recusarFormarProcesso() {
        try {
            validacaoUtil.assertRequired( this.motivoRecusaFormar, "Motivo da Recusa - Preenchimento Obrigatório" );
            if (!validacaoUtil.isValid()) {
                return null;
            }
            analiseCarBO.recusarFormarCAR( this.model, motivoRecusaFormar, getTecnico() );
            analiseCarBO.enviaEmailParticipesCAR( model.getProcessoAdministrativoParticipes(), model, "car/templates/pendenciaformar.html" );
            return viewDefaultRedirect();
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            return facesUtil.redirectToPageWithMessage( viewDefaultRedirect(), e.getMessage(), SGIException.Level.WARNING );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    public List<String> getArquivosProcessosAdministrativos() {
        List<String> arquivos = new ArrayList<>();
        for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
            arquivos.add( pad.getArquivo() );
        }

        for (ProcessoAdministrativoParticipe key : this.mapParticipesDocumento.keySet()) {
            for (ProcessoAdministrativoDocumento pad : this.mapParticipesDocumento.get( key )) {
                arquivos.add( pad.getArquivo() );
            }
        }

        return arquivos;
    }

    public List<CentroInformacao> getSetores() {
        return etapaBO.getCentroInformacoes( getEtapa() );
    }

    public Etapa getEtapa() {
        Map<String, Object> filters = new HashMap<>();
        filters.put( "fluxo", model.getTipoProcesso().getFluxo() );
        filters.put( "tipo", TipoEtapa.PRE_PROCESSO );
        return processoAdministrativoBO.getEtapaByFluxoAndTipo( filters );
    }

    public void aceitarDocumento(ProcessoAdministrativoDocumento documento) {
        documento.setSituacao( SituacaoProcessoAdministrativoDocumento.ACEITO );
    }

    public void recusarDocumento(ProcessoAdministrativoDocumento documento) {
        documento.setSituacao( SituacaoProcessoAdministrativoDocumento.RECUSADO );
    }

    public void aceitarTodosDocumentos() {
        for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
            pad.setSituacao( SituacaoProcessoAdministrativoDocumento.ACEITO );
        }

        for (ProcessoAdministrativoParticipe key : this.mapParticipesDocumento.keySet()) {
            for (ProcessoAdministrativoDocumento pad : this.mapParticipesDocumento.get( key )) {
                pad.setSituacao( SituacaoProcessoAdministrativoDocumento.ACEITO );
            }
        }
    }

    public void recusarTodosDocumentos() {
        for (ProcessoAdministrativoDocumento pad : this.listProcessoAdministrativoDocumento) {
            pad.setSituacao( SituacaoProcessoAdministrativoDocumento.RECUSADO );
        }

        for (ProcessoAdministrativoParticipe key : this.mapParticipesDocumento.keySet()) {
            for (ProcessoAdministrativoDocumento pad : this.mapParticipesDocumento.get( key )) {
                pad.setSituacao( SituacaoProcessoAdministrativoDocumento.RECUSADO );
            }
        }
    }

    public String getVisaoSelecionada() {
        switch (this.getVisaoAtual()) {
            case MINHA_PAUTA:
                this.visaoAtual = MINHA_PAUTA;
                return "Minha Pauta";

            case PAUTA_GERAL:
                this.visaoAtual = PAUTA_GERAL;
                return "Pauta Geral";

            case PRE_PROCESSO:
                this.visaoAtual = PRE_PROCESSO;
                return "Pré-Processo";

            case PESQUISA:
                this.visaoAtual = PESQUISA;
                return "Pesquisa";

            case PENDENTEAR:
                this.visaoAtual = PENDENTEAR;
                return "Pendente de AR";

            default:
                return "---";
        }
    }

    public String getVisaoSelecionadaCRAE() {
        switch (this.getVisaoAtual()) {
            case DOCUMENTACAO_TCRAE:
                this.visaoAtual = DOCUMENTACAO_TCRAE;
                return "Análise Documental";
            case TCRAE:
                this.visaoAtual = TCRAE;
                return "TCRAE";
            case TRANSFERENCIA:
                this.visaoAtual = TRANSFERENCIA;
                return "Transferência de Cotas";

            default:
                return "---";
        }
    }

    public void atualizaVisaoAtual(Integer visao) {
        this.visaoAtual = visao;
        preferencias.put( "visao", visao );
        isSearch = false;
        pesquisaDocumentacaoTCRAE = false;
        if (this.visaoAtual != null) {
            if (visao == PESQUISA) {
                populaDualListSituacaoCar();
                populaDualListEtapa();
                populaDualListMunicipio();
                this.filters.put( "ativo", true );
            }
        }

    }

    public void atualizaPesquisaDocumentacaoTCRAE() {
        pesquisaDocumentacaoTCRAE = true;
        isSearch = false;
    }

    @Override
    public String viewDefault() {
        if (isSearch) {
            return "default";
        }

        return super.viewDefault();
    }

    @Override
    public void clearFilters() {
        super.clearFilters();
        this.situacaoCarDualList = new DualListModel<SituacaoCar>();
        this.situacaoCarSource = new ArrayList<SituacaoCar>();
        this.situacaoCarTarget = new ArrayList<SituacaoCar>();

        this.municipioDualList = new DualListModel<Municipio>();
        this.municipioSource = new ArrayList<Municipio>();
        this.municipioTarget = new ArrayList<Municipio>();

        this.etapaSource = new ArrayList<Etapa>();
        this.etapaTarget = new ArrayList<Etapa>();
        this.etapaDualList = new DualListModel<Etapa>();

        if (this.visaoAtual == DOCUMENTACAO_TCRAE) {
            atualizaVisaoAtual( DOCUMENTACAO_TCRAE );
        } else {
            atualizaVisaoAtual( PESQUISA );
        }
    }

    @SuppressWarnings("unchecked")
    public void populaDualListSituacaoCar() {
        try {
            if (this.filters.containsKey( "situacaoCar" )) {
                this.situacaoCarTarget = (ArrayList<SituacaoCar>) this.filters.get( "situacaoCar" );
            }
            this.situacaoCarDualList.setTarget( this.situacaoCarTarget );

            this.situacaoCarSource = new ArrayList<SituacaoCar>( Arrays.asList( SituacaoCar.values() ) );

            this.situacaoCarSource.removeAll( this.situacaoCarTarget );
            this.situacaoCarDualList.setSource( this.situacaoCarSource );
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public void populaDualListEtapa() {
        if (this.filters.containsKey( "tramitacaoAtual.etapa" )) {
            this.etapaTarget = (List<Etapa>) this.filters.get( "tramitacaoAtual.etapa" );
        }
        this.etapaDualList.setTarget( this.etapaTarget );
        this.etapaSource = this.getListEtapas();
        this.etapaSource.removeAll( this.etapaTarget );
        this.etapaDualList.setSource( this.etapaSource );
    }

    @SuppressWarnings("unchecked")
    public void populaDualListMunicipio() {
        if (this.filters.containsKey( "imovel.municipio" )) {
            this.municipioTarget = (List<Municipio>) this.filters.get( "imovel.municipio" );
        }
        this.municipioDualList.setTarget( this.municipioTarget );
        this.municipioSource = municipioBO.findAllByEstadoUf( "ms" );
        this.municipioSource.removeAll( this.municipioTarget );
        this.municipioDualList.setSource( this.municipioSource );
    }

    public void populaDualListTerrasIndigena() throws Exception {
        setTerraIndigenaDualList( new DualListModel<String>() );

        if (listaVerificacoes.getTerrasIndigenas() != null) {
            this.terraIndigenaTarget = new ArrayList<String>();
            this.terraIndigenaTarget.addAll( analiseCarBO.buildListTriboFromString( listaVerificacoes.getTerrasIndigenas() ) );
        }

        getTerraIndigenaDualList().setTarget( getTerraIndigenaTarget() );
        this.terraIndigenaSource = analiseCarBO.getAllTribos();

        if (this.terraIndigenaSource == null) {
            this.terraIndigenaSource = new ArrayList<String>();
        }

        this.getTerraIndigenaSource().removeAll( this.getTerraIndigenaTarget() );
        getTerraIndigenaDualList().setSource(this.terraIndigenaSource);
    }

    private List<Etapa> getListEtapas() {
        List<Fluxo> listFluxos = analiseCarBO.findFluxos();

        return etapaBO.findEtapasByFluxos( listFluxos );
    }

    @Override
    public void loadLazyList() throws Exception {
        lazyList = new BaseLazyDataModel<CAR>() {

            /**
             *
             */
            private static final long serialVersionUID = 1L;

            @Override
            public List<CAR> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filterss) {
                try {
                    datasource = analiseCarBO.findFiltered( CAR.class, startingAt, maxPerPage, filters, getSortOrder( sortOrder ), sortField );

                    if (getRowCount() == 0) {
                        setRowCount( analiseCarBO.getRowCountFiltered( filters, CAR.class ).intValue() );
                    }
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }

                setPageSize( maxPerPage );

                return datasource;
            }
        };
    }

    public void populaTecnicosCI() {
        listTecnicosCI.clear();
        listTecnicosCI.addAll( tecnicoBO.getAllByCentroInformacao( (CentroInformacao) this.filters.get( "tramitacaoAtual.centroInformacao" ) ) );
    }

    @Override
    public String lazySearch() {
        isSearch = true;
        if (!this.situacaoCarDualList.getTarget().isEmpty()) {
            if (filters.containsKey( "allSituacaoCar" )) {
                filters.remove( "allSituacaoCar" );
            }
            filters.put( "situacaoCar", this.situacaoCarDualList.getTarget() );
        } else {
            List<SituacaoCar> situacoes = new ArrayList<SituacaoCar>( Arrays.asList( SituacaoCar.values() ) );
            situacoes.remove( SituacaoCar.INCOMPLETO );
            situacoes.remove( SituacaoCar.EM_PROCESSAMENTO );
            situacoes.remove( SituacaoCar.RETIFICADO );
            filters.put( "allSituacaoCar", situacoes );
        }

        if (!this.etapaDualList.getTarget().isEmpty()) {
            filters.put( "tramitacaoAtual.etapa", this.etapaDualList.getTarget() );
        }

        if (!this.municipioDualList.getTarget().isEmpty()) {
            filters.put( "imovel.municipio", this.municipioDualList.getTarget() );
        }

        return super.lazySearch();
    }

    @Override
    public void lazySearchList() throws Exception {
        if (!filters.isEmpty()) {
            lazyList = new FilteredLazyDataModel<CAR>( CAR.class, analiseCarBO, filters ) {
                /**
                 *
                 */
                private static final long serialVersionUID = 1L;

                @Override
                public List<CAR> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filtersNaoUtilizar) {
                    try {
                        if (getVisaoAtual() == DOCUMENTACAO_TCRAE) {
                            datasource = analiseCarBO.findFilteredPautaDocumentacaoTCRAE( clazz, filters, new DefaultSorting().sort( sortField, sortOrder.name() ), new DefaultPaging( startingAt, maxPerPage ) );

                            if (getRowCount() == 0) {
                                setRowCount( analiseCarBO.getRowCountFilteredDocumentacaoTCRAE( filters, clazz ).intValue() );
                            }
                        } else {
                            datasource = analiseCarBO.findFiltered( clazz, filters, new DefaultSorting().sort( sortField, sortOrder.name() ), new DefaultPaging( startingAt, maxPerPage ) );

                            if (getRowCount() == 0) {
                                setRowCount( bo.getRowCountFiltered( filters, clazz ).intValue() );
                            }
                        }

                        setPageSize( maxPerPage );

                    } catch (ClassNotFoundException e) {
                        throw new SGIErrorException( "Erro ao executar a consulta. O tipo informado não foi encontrado." );
                    }

                    return datasource;
                }
            };
        }
    }

    public void salvarParecer() {
        validacaoUtil.assertRequired( parecer.getTipo(), "Tipo do Parecer - Preenchimento Obrigatório" );
        validacaoUtil.assertRequired( parecer.getArquivo(), "Arquivo - Preenchimento Obrigatório" );
        validacaoUtil.assertRequired( parecer.getPublico(), "Público - Preenchimento Obrigatório" );

        if (!validacaoUtil.isValid()) {
            return;
        }

        parecer.setPessoa( getTecnico() );

        try {

            if (!parecer.isPersistent()) {
                parecer.setData( new Date() );
                parecer.setProcessoAdministrativo( model );
            }

            parecer = parecerProcessoAdministrativoBO.save( parecer );
            if (!listPareceres.contains( parecer )) {
                listPareceres.add( parecer );
            }

            resetCamposParecer();
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return;
        }
    }

    public void resetCamposParecer() {
        setParecer( new ParecerProcessoAdministrativo() );
        setEditar( false );
    }

    public void editarParecer() {

        if (!isValidParecer()) {
            return;
        }

        if (!podeEditarProcesso()) {
            facesUtil.addErrorMessage( null, "Você não é o técnico responsável desse processo." );
            return;
        }

        if (!getTecnico().equals( parecer.getPessoa() )) {
            facesUtil.addErrorMessage( null, "Somente o técnico que criou esse parecer pode editá-lo." );
            return;
        }

        setEditar( true );
    }

    public boolean isValidParecer() {
        if (parecer == null || !parecer.isPersistent()) {
            facesUtil.addWarningMessage( null, "Selecione um item para essa operação." );
            return false;
        }
        return true;
    }

    public void excluirParecer() {

        if (!isValidParecer()) {
            return;
        }

        if (!podeEditarProcesso()) {
            facesUtil.addErrorMessage( null, "Você não é o técnico responsável desse processo." );
            return;
        }

        if (!getTecnico().equals( parecer.getPessoa() )) {
            facesUtil.addErrorMessage( null, "Somente o técnico que criou esse parecer pode exclui-lo." );
            parecer = null;
            return;
        }

        processoAdministrativoBO.deleteParecer( listPareceres, parecer );
        facesUtil.addInfoMessage( null, "Item excluído com sucesso." );
    }

    public void uploadArquivoParecer(FileUploadEvent event) {
        try {
            parecer.setArquivo( upload( event, parecer.getArquivo() ) );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
        }
    }

    private String upload(FileUploadEvent event, String path) {
        if (!PhaseId.INVOKE_APPLICATION.equals( event.getPhaseId() )) {
            event.setPhaseId( PhaseId.INVOKE_APPLICATION );
            event.queue();
        } else {
            if (path != null) {
                path = uploadMB.doUploadWithReplace( event, path );
            } else {
                path = uploadMB.doUpload( event );
            }
            return path;
        }
        return null;
    }

    public int getMinhaPauta() {
        return MINHA_PAUTA;
    }

    public int getPautaGeral() {
        return PAUTA_GERAL;
    }

    public int getPreProcesso() {
        return PRE_PROCESSO;
    }

    public int getPesquisa() {
        return PESQUISA;
    }

    public int getPendenteAR() {
        return PENDENTEAR;
    }

    public int getDocumentacaoTCRAE() {
        return DOCUMENTACAO_TCRAE;
    }

    public int getTcrae() {
        return TCRAE;
    }

    public int getTransferencia() {
        return TRANSFERENCIA;
    }

    public Integer getVisaoAtual() {
        if (this.visaoAtual == null) {
            if (preferencias.contains( "visao" )) {
                atualizaVisaoAtual( (Integer) preferencias.get( "visao" ) );
            } else {
                atualizaVisaoAtual( MINHA_PAUTA );
            }
        }
        return visaoAtual;
    }

    public void setVisaoAtual(Integer visaoAtual) {
        this.visaoAtual = visaoAtual;
    }

    public DualListModel<SituacaoCar> getSituacaoCarDualList() {
        return situacaoCarDualList;
    }

    public void setSituacaoCarDualList(DualListModel<SituacaoCar> situacaoCarDualList) {
        this.situacaoCarDualList = situacaoCarDualList;
    }

    public DualListModel<Etapa> getEtapaDualList() {
        return etapaDualList;
    }

    public void setEtapaDualList(DualListModel<Etapa> etapaDualList) {
        this.etapaDualList = etapaDualList;
    }

    public DualListModel<Municipio> getMunicipioDualList() {
        return municipioDualList;
    }

    public void setMunicipioDualList(DualListModel<Municipio> municipioDualList) {
        this.municipioDualList = municipioDualList;
    }

    public List<PessoaFisica> getListTecnicosCI() {
        return listTecnicosCI;
    }

    public void setListTecnicosCI(List<PessoaFisica> listTecnicosCI) {
        this.listTecnicosCI = listTecnicosCI;
    }

    public BaseLazyDataModel<CAR> getLazyListVisao() {
        beginConversation();

        if (lazyListVisao == null) {
            lazyListVisao = new BaseLazyDataModel<CAR>() {

                /**
                 *
                 */
                private static final long serialVersionUID = 1L;

                @Override
                public List<CAR> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
                    PessoaFisica tecnico = (PessoaFisica) security.getLoggedIn();
                    CentroInformacao centroInformacao = tecnico.getPropriedadesTecnico().getCentroInformacao();

                    switch (getVisaoAtual()) {
                        case MINHA_PAUTA:
                            datasource = analiseCarBO.findMinhaPauta( security.getLoggedIn(), new DefaultSorting().sort( sortField, sortOrder.name() ), new DefaultPaging( startingAt, maxPerPage ) );

                            setRowCount( analiseCarBO.getRowCountMinhaPauta( tecnico ).intValue() );
                            break;

                        case PAUTA_GERAL:
                            datasource = analiseCarBO.findPautaGeral( tecnico, tecnico.getPropriedadesTecnico().getCentroInformacao(), new DefaultSorting().sort( sortField, sortOrder.name() ), new DefaultPaging( startingAt, maxPerPage ) );

                            setRowCount( analiseCarBO.getRowCountPautaGeral( tecnico, centroInformacao ).intValue() );
                            break;

                        case PRE_PROCESSO:
                            datasource = analiseCarBO.findPreProcesso( (PessoaFisica)security.getLoggedIn(), new DefaultSorting().sort( sortField, sortOrder.name() ), new DefaultPaging( startingAt, maxPerPage ) );

                            setRowCount( analiseCarBO.getRowCountPreProcesso(tecnico) );
                            break;

                        case PENDENTEAR:
                            datasource = analiseCarBO.findAllPendenteAR( startingAt, maxPerPage );

                            setRowCount( analiseCarBO.findAllPendenteAR( 0, Integer.MAX_VALUE ).size() );
                            break;

                        default:
                            break;
                    }

                    setPageSize( maxPerPage );

                    return datasource;
                }
            };
        }

        return lazyListVisao;
    }

    public BaseLazyDataModel<CAR> getLazyListVisaoDocumentacaoTCRAE() {
        beginConversation();

        if (lazyListVisao == null) {
            lazyListVisao = new BaseLazyDataModel<CAR>() {

                /**
                 *
                 */
                private static final long serialVersionUID = 1L;

                @Override
                public List<CAR> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
                    PessoaFisica tecnico = (PessoaFisica) security.getLoggedIn();
                    CentroInformacao centroInformacao = tecnico.getPropriedadesTecnico().getCentroInformacao();

                    switch (getVisaoAtual()) {
                        case DOCUMENTACAO_TCRAE:
                            datasource = analiseCarBO.findAllDocumentacaoTCRAE( startingAt, maxPerPage );
                            setRowCount( analiseCarBO.countAllDocumentacaoTCRAE() );
                            break;

                        default:
                            break;
                    }

                    setPageSize( maxPerPage );

                    return datasource;
                }
            };
        }

        return lazyListVisao;
    }

    public String getSortByField() {
        switch (getVisaoAtual()) {
            case MINHA_PAUTA:
                return "tipoRetificacao";

            case PAUTA_GERAL:
                return "dataFormacao";

            case PRE_PROCESSO:
                return "numero";

            case PENDENTEAR:
                return "numero";

            default:
                return "numero";
        }
    }

    public String getSortOrder() {
        switch (getVisaoAtual()) {
            case MINHA_PAUTA:
                return "ASCENDING";

            case PAUTA_GERAL:
                return "ASCENDING";

            case PRE_PROCESSO:
                return "ASCENDING";

            case PENDENTEAR:
                return "ASCENDING";

            default:
                return "ASCENDING";
        }
    }

    public Double getAreaDeRecomposicaoDeApp() {
        return carBO.getAreaDeRecomposicaoDeApp( model );
    }

    public void setLazyListVisao(BaseLazyDataModel<CAR> lazyListVisao) {
        this.lazyListVisao = lazyListVisao;
    }

    public boolean getIsSearch() {
        return isSearch;
    }

    public void setIsSearch(boolean isSearch) {
        this.isSearch = isSearch;
    }


    public Tramitacao getTramitacao() {
        return tramitacao;
    }

    public void setTramitacao(Tramitacao tramitacao) {
        this.tramitacao = tramitacao;
    }

    public AnaliseTecnicaCAR getAnaliseTecnicaCAR() {
        return analiseTecnicaCAR;
    }

    public void setAnaliseTecnicaCAR(AnaliseTecnicaCAR analiseTecnicaCAR) {
        this.analiseTecnicaCAR = analiseTecnicaCAR;
    }

    public String getTypeButton(String index) {

        EtapaAnaliseTecnicaCAR etapa = EtapaAnaliseTecnicaCAR.findById( Integer.valueOf( index ) );
        List<AnaliseTecnicaCAR> analisesTecnicaCAR = analiseCarBO.findAnalisesTecnicaByCARAndEtapas( model, EnumSet.of( etapa ) );
        if (analisesTecnicaCAR == null || analisesTecnicaCAR.isEmpty()) {
            return "default";
        } else if (analisesTecnicaCAR.get( 0 ).getConcluida()) {
            return "success";
        } else if (analiseCarBO.existePendenciaNaEtapa( analisesTecnicaCAR.get( 0 ) )) {
            return "warning";
        } else {
            return "default";
        }
    }

    public List<Tramitacao> getListTramitacoes() {
        return processoAdministrativoBO.getTramitacoes( model );
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoAdministrativoDocumento() {
        return listProcessoAdministrativoDocumento;
    }

    public void setListProcessoAdministrativoDocumento(List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumento) {
        this.listProcessoAdministrativoDocumento = listProcessoAdministrativoDocumento;
    }

    public String getMotivoRecusaFormar() {
        return motivoRecusaFormar;
    }

    public void setMotivoRecusaFormar(String motivoRecusaFormar) {
        this.motivoRecusaFormar = motivoRecusaFormar;
    }

    public CentroInformacao getSetorSelected() {
        return setorSelected;
    }

    public void setSetorSelected(CentroInformacao setorSelected) {
        this.setorSelected = setorSelected;
    }

    public List<PendenciaAnaliseTecnica> listPendenciaAnaliseTecnicas() {
        return analiseCarBO.getListPendenciaByAnaliseTecnica( analiseTecnicaCAR );
    }

    public boolean podeConcluirCAR() {
        try {
            List<AnaliseTecnicaCAR> listAnaliseTecnicaCARs = analiseCarBO.getListAnaliseTecnicaCARByCAR( model );
            if (listAnaliseTecnicaCARs != null && ObjectUtil.containsValue( listAnaliseTecnicaCARs, "concluida", false ) && !((AnaliseTecnicaCAR) ObjectUtil.getObjectFromValue( listAnaliseTecnicaCARs, "concluida", false )).getEtapa().equals( EtapaAnaliseTecnicaCAR.CONCLUSAO )) {
                return false;
            } else if (listAnaliseTecnicaCARs == null || listAnaliseTecnicaCARs.isEmpty() || existeEtapaNaoConcluida()) {
                return false;
            }
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return false;
        }
        return true;
    }

    public boolean podeListarVerificacao() {
        try {
            List<AnaliseTecnicaCAR> listAnaliseTecnicaCARs = analiseCarBO.getListAnaliseTecnicaCARByCAR( model );
            if (listAnaliseTecnicaCARs != null && ObjectUtil.containsValue( listAnaliseTecnicaCARs, "concluida", false ) && !((AnaliseTecnicaCAR) ObjectUtil.getObjectFromValue( listAnaliseTecnicaCARs, "concluida", false )).getEtapa().equals( EtapaAnaliseTecnicaCAR.LISTA_VERIFICACOES )) {
                return false;
            } else if (listAnaliseTecnicaCARs == null || listAnaliseTecnicaCARs.isEmpty() || existeEtapaNaoConcluidaListaVerificacao()) {
                return false;
            }
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return false;
        }
        return true;
    }

    public String getDescricaoPendencia(String descricao) {
        if (StringUtils.isEmpty( descricao )) {
            return descricao;
        }

        return descricao.length() > 50 ? descricao.substring( 0, 50 ).concat( "..." ) : descricao;
    }

    public String viewReceberAR() {
        try {
            if (this.model == null) {
                facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
                return null;
            }
            if (!model.getSituacaoCar().equals( SituacaoCar.CANCELADO )) {
                oficioPendenciaSelecionado = oficioPendenciaBO.findOneByProcessoAdministrativoAndSituacao( this.model, SituacaoOficioPendencia.ENVIADO );
                if (oficioPendenciaSelecionado == null) {
                    facesUtil.addWarningMessage( null, "Não é possível identificar o recebimento de AR de um Ofício que não foi enviado para os Partícipes." );
                    return null;
                }
                if (!oficioPendenciaSelecionado.getSituacao().equals( SituacaoOficioPendencia.ENVIADO )) {
                    facesUtil.addWarningMessage( null, "Não é possível identificar o recebimento de AR de um Ofício que não foi enviado para os Partícipes." );
                    return null;
                }
            }
            return "receberar?faces-redirect=true";
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        }
    }

    public String receberAR() {
        try {
            if (model.getSituacaoCar().equals( SituacaoCar.PENDENTE )) {
                validacaoUtil.assertRequired( oficioPendenciaSelecionado.getNumeroCorreio(), "Número do objeto - Preenchimento Obrigatório" );
                validacaoUtil.assertRequired( oficioPendenciaSelecionado.getDataRecebimentoAR(), "Data de recebimento - Preenchimento Obrigatório" );
                validacaoUtil.assertRequired( oficioPendenciaSelecionado.getArquivoARDigitalizado(), "AR Digitalizado - Preenchimento Obrigatório" );
                if (!validacaoUtil.isValid()) {
                    return null;
                }
                analiseCarBO.receberAR( oficioPendenciaSelecionado, getTecnico() );
            } else if (model.getSituacaoCar().equals( SituacaoCar.CANCELADO )) {
                validacaoUtil.assertRequired( model.getNumeroCorreio(), "Número do objeto - Preenchimento Obrigatório" );
                validacaoUtil.assertRequired( model.getDataRecebimentoAR(), "Data de recebimento - Preenchimento Obrigatório" );
                validacaoUtil.assertRequired( model.getArquivoARDigitalizado(), "AR Digitalizado - Preenchimento Obrigatório" );
                if (!validacaoUtil.isValid()) {
                    return null;
                }
                model.setResponsavelAR( getTecnico() );
                model.setDataConfirmacaoCancelamento( new Date() );
                model = analiseCarBO.save( model );
            }

            FacesUtil.getFlash().setKeepMessages( true );

            facesUtil.addInfoMessage( null, "Operação realizada com sucesso" );

            return super.viewDefaultRedirect();
        } catch (SGIException e) {
            facesUtil.addErrorMessage( null, "Ocorreu um erro ao salvar as informações." );
            return null;
        }
    }

    public void uploadAR(FileUploadEvent event) throws SGIException {
        if (model.getSituacaoCar().equals( SituacaoCar.PENDENTE )) {
            if (oficioPendenciaSelecionado != null) {
                String path = oficioPendenciaSelecionado.getArquivoARDigitalizado();
                oficioPendenciaSelecionado.setArquivoARDigitalizado( upload( event, path ) );
            }
        } else if (model.getSituacaoCar().equals( SituacaoCar.CANCELADO )) {
            String path = model.getArquivoARDigitalizado();
            model.setArquivoARDigitalizado( upload( event, path ) );
        }
    }

    public OficioPendencia getOficioPendenciaSelecionado() {
        return oficioPendenciaSelecionado;
    }

    public void setOficioPendenciaSelecionado(OficioPendencia oficioPendenciaSelecionado) {
        this.oficioPendenciaSelecionado = oficioPendenciaSelecionado;
    }

    @Deprecated
    public Double getSomaDasAreas(GrupoAreaImovel grupoAreaImovel) {
        try {
            if (model.isPersistent()) {
                return areaImovelBO.getSomaAreaByCarEGrupo( model, EnumSet.of( grupoAreaImovel ) );
            } else {
                double area = 0.0;
                for (Map.Entry<ClasseAreaImovel, Double> entry : areasImovel.entrySet()) {
                    if (entry.getKey().getGrupo().equals( grupoAreaImovel )) {
                        area += entry.getValue();
                    }
                }
                return area;
            }
        } catch (Exception e) {
            log.error( e );
            facesUtil.addErrorMessage( null, e.getMessage() );
            return null;
        }
    }

    public boolean hasAreas(GrupoAreaImovel grupoAreaImovel) {
        return getSomaDasAreas( grupoAreaImovel ) > 0.0;
    }

    public void validaCertificadoRegularidadeCar() {
        try {
            if (model == null) {
                this.facesUtil.addErrorMessage( null, "Favor selecionar um item para essa operação." );
                return;
            }

            if (!this.model.getSituacaoCar().equals( SituacaoCar.APROVADO )) {
                this.facesUtil.addErrorMessage( null, "Somente cadastros com situação Aprovados podem imprimir o certificado de Regularidade." );
                return;
            }
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        }
    }


    public void validaListaVerificacao() {
        try {
            if (model == null) {
                this.facesUtil.addErrorMessage( null, "Favor selecionar um item para essa operação." );
                return;
            }

            List<AnaliseTecnicaCAR> listaAnaliseTecnicaCARs = analiseCarBO.findAnalisesTecnicaByCARAndEtapas( model, EnumSet.of( EtapaAnaliseTecnicaCAR.findById( 7 ) ) );

            analiseTecnicaCAR = listaAnaliseTecnicaCARs.isEmpty() ? null : listaAnaliseTecnicaCARs.get( 0 );


            if (analiseTecnicaCAR == null || etapaListaVerificacaoNaoEstaConcluida()) {
                this.facesUtil.addErrorMessage( null, "Somente cadastros que tiveram a Etapa \"Lista de Verificações\" concluída pode ter o relatório impresso." );
                return;
            }
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        }
    }

    public void imprimirListaVerificacaoCar() {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = new HashMap<String, Object>();
            params.put( "id", model.getId() );

            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace( request.getRequestURI(), "/resources/img" );
            params.put( "IMAGE_DIR", imageDir );
            String port = String.valueOf( request.getServerPort() );
            String serverName = request.getScheme() + "://" + request.getServerName();
            params.put( "SERVER_NAME", serverName + (port.equals( "80" ) ? "/" : ":" + port + "/") );

            String report = reportUtil.getCaminhoArquivo() + "/" + "analiseListaVerificacaoCARMS.jasper";
            JasperPrint print = JasperFillManager.fillReport( report, params, conn );
            reportUtil.viewRelatorio( "application/pdf", print );
        } catch (SGIException e) {
            log.error( e );
            facesUtil.addMessage( e );
        } catch (JRException e) {
            log.error( e );
            e.printStackTrace();
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        } finally {

            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage( null, e.getMessage() );
            }
        }
    }

    public void imprimirQuantidadeCar() {
        imprimirRelatoriosCar( getQuantidadeCAR() );
    }

    public void imprimirQuantidadeCarPorMunicipio() {
        imprimirRelatoriosCar( getQuantidadeCARPorMunicipio() );
    }

    public void imprimirQuantidadeCarPassivosReservaLegal() {
        imprimirRelatoriosCar( getQuantidadeCARPassivosReservaLegal() );
    }

    public void imprimirQuantidadeCarPassivosApp() {
        imprimirRelatoriosCar( getQuantidadeCARPassivosApp() );
    }

    private String getQuantidadeCARPassivosApp() {
        return "quantidadeCARPassivosApp.jasper";
    }

    private String getQuantidadeCARPassivosReservaLegal() {
        return "quantidadeCARPassivosReservaLegal.jasper";
    }

    private String getQuantidadeCARPorMunicipio() {
        return "quantidadeCARPorMunicipio.jasper";
    }

    private String getQuantidadeCAR() {
        return "quantidadeCAR.jasper";
    }

    private void imprimirRelatoriosCar(String nomeRelatorio) {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = new HashMap<String, Object>();

            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace( request.getRequestURI(), "/resources/img" );
            params.put( "IMAGE_DIR", imageDir );
            String port = String.valueOf( request.getServerPort() );
            String serverName = request.getScheme() + "://" + request.getServerName();
            params.put( "SERVER_NAME", serverName + (port.equals( "80" ) ? "/" : ":" + port + "/") );

            String report = reportUtil.getCaminhoArquivo() + "/" + nomeRelatorio;
            JasperPrint print = JasperFillManager.fillReport( report, params, conn );
            reportUtil.viewRelatorio( "application/pdf", print );
        } catch (SGIException e) {
            log.error( e );
            facesUtil.addErrorMessage( null, e.getMessage() );
        } catch (JRException e) {
            log.error( e );
            e.printStackTrace();
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        } finally {

            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage( null, e.getMessage() );
            }
        }
    }

    public void validaCertificadoCar() {
        try {
            if (this.model == null) {
                this.facesUtil.addErrorMessage( null, "Favor selecionar um item para essa operação." );
                return;
            }

            if (!this.model.getSituacaoCar().equals( SituacaoCar.INSCRITO )) {
                this.facesUtil.addErrorMessage( null, "Somente cadastros com situação Inscritos podem imprimir o certificado de inscrição." );
                return;
            }
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        }
    }

    public void realizarDownloadDoCertificadoDoCar() {
        try {
            downloadCertificadoCar.realizarDownloadCertificadoCar(model.getCodigoSeguranca(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());

        } catch (RelatorioCertificadoWrapperException | IOException e) {
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Não foi possível realizar o download do certificado. Caso o erro persista entre em contato com o nosso suporte");
        }
    }

    public String getMsgPendenciaPradaApp() {
        if (verificaPossuiPendenciaPradaAPP()) {
            if (vegetacaoNativaIsTrueAndRecomposicaoIsFalse()) {
                return "Apresentar PRADA para recuperação de Passivos de Área de Preservação Permanente em até " + XContext.VariableModule.getVariableByName( "PRAZO.PRADA.REGENERACAO" ) + " meses, contados a partir da data de inscrição.";
            }

            if (passivoAppRecomposicaoIsTrue()) {
                return "Apresentar PRADA para recuperação de Passivos de Área de Preservação Permanente em até " + XContext.VariableModule.getVariableByName( "PRAZO.PRADA.RECOMPOSICAO" ) + " meses, contados a partir da data de inscrição.";
            }
        }
        return "";
    }

    public String getMsgPendenciaPradaRl() {
        if (model.getRegularizacaoPassivoRL() != null) {
            if (possuiPendenciaPradaReservaLegal() && !possuiPendenciaAlternativaCompensacaoReservaLegal()) {
                if (regeneracaoVegetacaoNativaIsTrue() && !passivoRLRecomposicaoIsTrue()) {
                    return "Apresentar PRADA para regularização de Passivos de Reserva Legal em até " + XContext.VariableModule.getVariableByName( "PRAZO.PRADA.REGENERACAO" ) + " meses, contados a partir da data de inscrição.";
                }

                if (passivoRLRecomposicaoIsTrue()) {
                    return "Apresentar PRADA para regularização de Passivos de Reserva Legal em até " + XContext.VariableModule.getVariableByName( "PRAZO.PRADA.RECOMPOSICAO" ) + " meses, contados a partir da data de inscrição.";
                }
            }
        }
        return "";
    }

    public String getMsgPendenciaAlternativaCompensacaoRL() {
        if (possuiPendenciaPradaReservaLegal() && possuiPendenciaAlternativaCompensacaoReservaLegal()) {
            return "Apresentar PRADA e proposta de compensação para regularização de Passivos de Reserva Legal em até " + XContext.VariableModule.getVariableByName( "PRAZO.COMPENSACAO" ) + " meses, contados a partir da data de inscrição.";
        }

        if (model.getRegularizacaoPassivoRL() != null && !possuiPendenciaPradaReservaLegal() && possuiPendenciaAlternativaCompensacaoReservaLegal()) {
            return "Apresentar a proposta de compensação para regularização de Passivos de Reserva Legal em até " + XContext.VariableModule.getVariableByName( "PRAZO.COMPENSACAO" ) + " meses, contados a partir da data de inscrição";
        }
        return "";
    }

    private Boolean passivoAppRecomposicaoIsTrue() {
        return model.getRegularizacaoPassivoApp().getRecomposicao() != null && model.getRegularizacaoPassivoApp().getRecomposicao();
    }

    private boolean vegetacaoNativaIsTrueAndRecomposicaoIsFalse() {
        return model.getRegularizacaoPassivoApp().getRegeracaoVegetacaoNativa() != null && model.getRegularizacaoPassivoApp().getRegeracaoVegetacaoNativa() && !passivoAppRecomposicaoIsTrue();
    }

    private boolean verificaPossuiPendenciaPradaAPP() {
        return model.getRegularizacaoPassivoApp() != null && model.getRegularizacaoPassivoApp().getPendenciaPradaAPP() != null && model.getRegularizacaoPassivoApp().getPendenciaPradaAPP();
    }

    private Boolean regeneracaoVegetacaoNativaIsTrue() {
        return model.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa() && model.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa();
    }

    private Boolean passivoRLRecomposicaoIsTrue() {
        return model.getRegularizacaoPassivoRL().getRecomposicao() != null && model.getRegularizacaoPassivoRL().getRecomposicao();
    }

    private boolean possuiPendenciaAlternativaCompensacaoReservaLegal() {
        return model.getRegularizacaoPassivoRL().getPendenciaAlternativaCompensacaoRL() != null && model.getRegularizacaoPassivoRL().getPendenciaAlternativaCompensacaoRL();
    }

    private boolean possuiPendenciaPradaReservaLegal() {
        return model.getRegularizacaoPassivoRL().getPendenciaPradaRL() != null && model.getRegularizacaoPassivoRL().getPendenciaPradaRL();
    }

    public String getMsgExcedenteVegetacaoRemanescente() {
//        ArrayList<AreaImovel> areasCRAE = new ArrayList<AreaImovel>( this.areaImovelBO.findByCarEClasse( this.model, EnumSet.of( ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE ) ) );
//        if (!areasCRAE.isEmpty()) {
//            Double cotas = 0d;
//            for (AreaImovel ae : areasCRAE) {
//                cotas += ae.getArea();
//            }
//            String cotasFormatadas = new DecimalFormat( "#.0000" ).format( cotas );
//            return "Este Imóvel solicitou a constituição de um Título de Cotas de Reserva Ambiental Estadual contemplando " + cotasFormatadas + " cotas.";
//        }

        return "";
    }

    public String getArquivoParecer() {
        return arquivoParecer;
    }

    public void setArquivoParecer(String arquivoParecer) {
        this.arquivoParecer = arquivoParecer;
    }

    public List<ParecerProcessoAdministrativo> getListPareceres() {
        return listPareceres;
    }

    public void setListPareceres(List<ParecerProcessoAdministrativo> listPareceres) {
        this.listPareceres = listPareceres;
    }

    public ParecerProcessoAdministrativo getParecer() {
        return parecer;
    }

    public void setParecer(ParecerProcessoAdministrativo parecer) {
        this.parecer = parecer;
    }

    public boolean getEditar() {
        return editar;
    }

    public void setEditar(boolean editar) {
        this.editar = editar;
    }

    public List<TipoParecer> getListTipoPareceres() {
        List<TipoParecer> listTipoPareceres = new ArrayList<TipoParecer>( Arrays.asList( TipoParecer.values() ) );
        listTipoPareceres.remove( TipoParecer.TECNICO );
        return listTipoPareceres;
    }

    public void onRowSelect(SelectEvent event) {
        parecer = (ParecerProcessoAdministrativo) event.getObject();
    }

    public boolean podeEditarProcesso() {
        Tramitacao tramitacao = this.model.getTramitacaoAtual();
        if (tramitacao != null) {
            Pessoa tecnicoResponsavel = tramitacao.getTecnico();
            return this.getTecnico().equals( tecnicoResponsavel );
        }
        return false;

    }

    public List<ProcessoAdministrativoDocumento> getProcessoAdministrativoDocumentoByPessoa(Pessoa pessoa) {
        List<ProcessoAdministrativoDocumento> documentos = new ArrayList<ProcessoAdministrativoDocumento>();

        Iterator<ProcessoAdministrativoDocumento> iterator = new ArrayList<ProcessoAdministrativoDocumento>( listProcessoAdministrativoDocumento ).iterator();

        while (iterator.hasNext()) {
            ProcessoAdministrativoDocumento pad = iterator.next();
            if (pessoa.equals( pad.getPessoa() )) {
                documentos.add( pad );
                iterator.remove();
            }
        }

        return documentos;
    }

    public void setupMapParticipesDocumento() {
        listParticipantes = processoAdministrativoBO.getProcessoAdministrativoParticipes( this.model );
        List<Pessoa> listPessoasDistinct = new ArrayList<Pessoa>();

        for (ProcessoAdministrativoParticipe pap : listParticipantes) {
            if (!listPessoasDistinct.contains( pap.getPessoa() )) {
                listPessoasDistinct.add( pap.getPessoa() );
                mapParticipesDocumento.put( pap, geraProcessoAdministrativoDocumentoByPessoa( pap.getPessoa() ) );
            }
        }
    }

    public List<ProcessoAdministrativoDocumento> geraProcessoAdministrativoDocumentoByPessoa(Pessoa pessoa) {
        List<ProcessoAdministrativoDocumento> documentos = new ArrayList<ProcessoAdministrativoDocumento>();

        for (PessoaDocumento documento : pessoaDocumentoBO.getDocumentos( pessoa )) {
            ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento( documento.getArquivo(), true, documento.getDocumento(), this.model );
            processoAdministrativoDocumento.setSituacao( SituacaoProcessoAdministrativoDocumento.ENTREGUE );
            documentos.add( processoAdministrativoDocumento );
        }

        return documentos;
    }

    public List<ModeloPendencia> getListModeloPendenciaCar() {
        try {
            return modeloPendenciaBO.findAllByCategoria( CategoriaProcessoAdministrativo.CAR );
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
            return null;
        }
    }

    public List<Entry<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>>> getMapParticipesDocumento() {
        return new ArrayList<Entry<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>>>( this.mapParticipesDocumento.entrySet() );
    }

    public void setMapParticipesDocumento(Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapParticipesDocumento) {
        this.mapParticipesDocumento = mapParticipesDocumento;
    }

    public List<ModeloPendencia> getFilteredModelosPendencia() {
        return filteredModelosPendencia;
    }

    public void setFilteredModelosPendencia(List<ModeloPendencia> filteredModelosPendencia) {
        this.filteredModelosPendencia = filteredModelosPendencia;
    }

    public Boolean getEditarPendencia() {
        if (this.editarPendencia == null) {
            this.editarPendencia = false;
        }
        return editarPendencia;
    }

    public void setEditarPendencia(Boolean editarPendencia) {
        this.editarPendencia = editarPendencia;
    }

    public PendenciaAnaliseTecnica getPendenciaAnaliseTecnicaEdit() {
        return pendenciaAnaliseTecnicaEdit;
    }

    public void setPendenciaAnaliseTecnicaEdit(PendenciaAnaliseTecnica pendenciaAnaliseTecnicaEdit) {
        this.pendenciaAnaliseTecnicaEdit = pendenciaAnaliseTecnicaEdit;
    }

    public String getIdProcesso() {
        return idProcesso;
    }

    public void setIdProcesso(String idProcesso) {
        this.idProcesso = idProcesso;
    }

    public Boolean possuiPrada() {
        return !carBO.findPradeCarByCar( this.model ).isEmpty();
    }

    public Boolean possuiTCRAE() {
//        return areaImovelBO.findByCarEClasse( this.model, EnumSet.of( ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE ) ).isEmpty();
        return false;
    }

    public Boolean possuiAlternativaCompensacaoCotas() {
        return !carBO.findAlternativaCompensacaoByCarAndTipo( this.model, TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE ).isEmpty();
    }

    public Boolean possuiAlternativaCompensacaoDoacao() {
        return !carBO.findAlternativaCompensacaoByCarAndTipo( this.model, TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO ).isEmpty();
    }

    public void validaCancelamento() {
        if (idProcesso != null) {
            model = bo.findById( CAR.class, Integer.valueOf( new String( Base64.decode( idProcesso ) ) ) - ((1024 * 11) * 3) );
            if (model != null) {
                if (model.getDataConfirmacaoCancelamento() == null) {
                    model.setDataConfirmacaoCancelamento( new Date() );
                    model = bo.save( model );
                }
            } else {
                facesUtil.addErrorMessage( null, "Não foi encontrado um processo com os parâmetros especificados." );
                return;
            }
        } else {
            facesUtil.addErrorMessage( null, "URL inválida." );
            return;
        }
    }

    public String viewIndicadores() {
        beginConversation();
        return "/car/indicadores/default.xhtml?faces-redirect=true";
    }

    public String viewCancelarTCRAE() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
            return null;
        }

            return "cancelarTCRAE?faces-redirect=true";
    }

    public String viewCancelarTCRLC() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage( null, "Favor selecionar um item para essa operação." );
            return null;
        }

        if (SituacaoCar.CANCELADO.equals( (model.getSituacaoCar()) )) {
            facesUtil.addWarningMessage( null, "Esse processo já se encontra com a situação cancelado." );
            return null;
        } else {
            return "cancelarTCRLC?faces-redirect=true";
        }
    }

    public List<MovimentacaoCompensacao> getCompensacoesTCRLCAguradandoAprovacaoAprovadasByCarOrigem() {
        try{
            return carBO.findMovimentacoesCompensacaoTCRLCAguardandoAprovacaoAprovadasByCarOrigem(model);
        }catch (Exception e) {
            log.error(e);
            e.printStackTrace();
        }
        return new ArrayList<MovimentacaoCompensacao>();
    }

    public List<MovimentacaoCompensacao> getCompensacoesTCRAEAguardandoAprovacaoAprovadasByCarOrigem() {
        try {
            return carBO.findMovimentacoesCompensacaoTCRAEAguardandoAprovacaoAprovadasByCarOrigem( this.model );
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        }
        return new ArrayList<MovimentacaoCompensacao>();
    }

    public void cancelarCompensacaoTCRAE() {
        try {
            if (this.razaoCancelamentoCompensacao == null) {
                facesUtil.addWarningMessage( "dialogCancelarCompensancao", "Razão Cancelamento - Preenchimento Obrigatório." );
                return;
            }

            carBO.cancelarMovimentacaoCompensacaoTCRAE( movimentacaoCompensacaoCancelar, razaoCancelamentoCompensacao, getTecnico() );
            facesUtil.addInfoMessage( null, "Transação cancelada com Sucesso." );

        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
            facesUtil.addInfoMessage( null, "Transação cancelada com Sucesso." );
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
            facesUtil.addErrorMessage( null, "Não foi possível cancelar a Compensação selecionada." );
            return;
        }
    }

    public void cancelarCompensacaoTCRLC() {
        try {
            if (this.razaoCancelamentoCompensacao == null) {
                facesUtil.addWarningMessage( "dialogCancelarCompensancao", "Razão Cancelamento - Preenchimento Obrigatório." );
                return;
            }

            carBO.cancelarMovimentacaoCompensacaoTCRLC( movimentacaoCompensacaoCancelar, razaoCancelamentoCompensacao, getTecnico() );
            facesUtil.addInfoMessage( null, "Transação cancelada com Sucesso." );

        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
            facesUtil.addInfoMessage( null, "Transação cancelada com Sucesso." );
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
            facesUtil.addErrorMessage( null, "Não foi possível cancelar a Compensação selecionada." );
            return;
        }
    }

    public RazaoCancelamentoCompensacao getRazaoCancelamentoCompensacao() {
        return razaoCancelamentoCompensacao;
    }

    public void setRazaoCancelamentoCompensacao(RazaoCancelamentoCompensacao razaoCancelamentoCompensacao) {
        this.razaoCancelamentoCompensacao = razaoCancelamentoCompensacao;
    }

    public MovimentacaoCompensacao getMovimentacaoCompensacaoCancelar() {
        return movimentacaoCompensacaoCancelar;
    }

    public void setMovimentacaoCompensacaoCancelar(MovimentacaoCompensacao movimentacaoCompensacaoCancelar) {
        this.movimentacaoCompensacaoCancelar = movimentacaoCompensacaoCancelar;
    }

    private void carregaListVerificacoes() {
        this.listaVerificacoes = analiseCarBO.getListaVerificacoes( model );
        populaDualListZonaAmortecimento();
        try {
            populaDualListTerrasIndigena();
        } catch (Exception e) {
            e.printStackTrace();
        }
        populaUnidadeConservacaoDualList();
        populaDualListBioma();
    }

    public Boolean getEtapaConcluida() {
        List<AnaliseTecnicaCAR> analisesTecnicaCAR = analiseCarBO.findAnalisesTecnicaByCARAndEtapas( model, EnumSet.of( etapaAtualAnalise ) );

        if (analisesTecnicaCAR.isEmpty()) {
            return false;
        }

        return analisesTecnicaCAR.get( 0 ).getConcluida();
    }

    public void setEtapaConcluida(Boolean etapa) {
    }

    public void desconcluirListaVerificacoes() {

        analiseCarBO.desconcluirListaVerificacoes( model );
        criarAnaliseTecnicaSeNaoExistir();

        carregaListVerificacoes();
    }

    public boolean deveExibirEditarListaVerificacoes() {

        if (etapaAtualAnalise != null && etapaAtualAnalise.equals( EtapaAnaliseTecnicaCAR.LISTA_VERIFICACOES ))
            return true;

        return false;
    }

    public String aprovarProcesso() {

        if (model == null) {
            facesUtil.addErrorMessage( null, "Por favor, selecione um item para essa operação." );
            return null;
        }

        analiseTecnicaCAR = new AnaliseTecnicaCAR();

        analiseTecnicaCAR.setCAR( model );

        analiseTecnicaCAR.setEtapa( EtapaAnaliseTecnicaCAR.CONCLUSAO );

        boolean concluiEtapa = true;
        if (analiseCarBO.validaPendenciasNaConclusao( analiseTecnicaCAR )) {
            facesUtil.addErrorMessage( null, "Não é possível concluir a análise técnica desse Processo de CAR, pois ainda existem pendências em aberto." );
            concluiEtapa = false;
        }

        if (existeEtapaNaoConcluida()) {
            facesUtil.addErrorMessage( null, "Não é possível concluir a análise técnica desse Processo de CAR, pois ainda existem etapas que não foram concluidas." );
            concluiEtapa = false;
        }

        if (concluiEtapa) {
            tramitacao = new Tramitacao();
            carregaListVerificacoes();
            return "/car/analise/aprovar?faces-redirect=true";
        }
        return null;
    }

    public boolean getIsNotEtapaConclusao() {
        if (etapaAtualAnalise.equals( EtapaAnaliseTecnicaCAR.CONCLUSAO )) {
            return false;
        }

        return true;
    }

    public void tornarCarsSemNumeroEDataInscricaoIncompleto() {
        try {
            carBO.tornarCarsSemNumeroEDataInscricaoIncompleto();
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        }
    }

    public void populaDualListZonaAmortecimento() {
        try {
            if (this.getListaVerificacoes().isPersistent()) {
                this.zonaAmortecimentoTarget = analiseCarBO.getZonasAmortecimentoByListaVerificacoes( this.listaVerificacoes );
            }

            this.zonaAmortecimentoDualList = new DualListModel<UnidadeConservacao>();
            this.zonaAmortecimentoDualList.setTarget( this.zonaAmortecimentoTarget );
            this.zonaAmortecimentoSource = unidadeConservacaoBO.findAll( UnidadeConservacao.class );
            this.zonaAmortecimentoSource.removeAll( this.zonaAmortecimentoTarget );
            this.zonaAmortecimentoDualList.setSource( this.zonaAmortecimentoSource );
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        }
    }

    public void populaDualListBioma() {
        try {
            if (this.getListaVerificacoes().isPersistent()) {
                this.biomaTarget = analiseCarBO.getBiomasByListaVerificacoes( this.listaVerificacoes );
            }

            this.biomaDualList = new DualListModel<Bioma>();
            this.biomaDualList.setTarget( this.biomaTarget );
            this.biomaSource = biomaBO.findAll( Bioma.class );
            this.biomaSource.removeAll( this.biomaTarget );
            this.biomaDualList.setSource( this.biomaSource );
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        }
    }

    public void populaUnidadeConservacaoDualList() {
        try {
            if (this.getListaVerificacoes().isPersistent()) {
                this.unidadeConservacaoTarget = analiseCarBO.getUnidadeConservacaoByListaVerificacoes( listaVerificacoes );//Busca unidade de conservação da lista de verificações
            }

            this.unidadeConservacaoDualList = new DualListModel<UnidadeConservacao>();
            this.unidadeConservacaoDualList.setTarget( this.unidadeConservacaoTarget );
            this.unidadeConservacaoSource = unidadeConservacaoBO.findAll( UnidadeConservacao.class );
            this.unidadeConservacaoSource.removeAll( this.unidadeConservacaoTarget );
            this.unidadeConservacaoDualList.setSource( this.unidadeConservacaoSource );
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
        }
    }

    public DualListModel<UnidadeConservacao> getZonaAmortecimentoDualList() {
        return zonaAmortecimentoDualList;
    }

    public void setZonaAmortecimentoDualList(DualListModel<UnidadeConservacao> zonaAmortecimentoDualList) {
        this.zonaAmortecimentoDualList = zonaAmortecimentoDualList;
    }

    public List<UnidadeConservacao> getZonaAmortecimentoSource() {
        return zonaAmortecimentoSource;
    }

    public void setZonaAmortecimentoSource(List<UnidadeConservacao> zonaAmortecimentoSource) {
        this.zonaAmortecimentoSource = zonaAmortecimentoSource;
    }

    public List<UnidadeConservacao> getZonaAmortecimentoTarget() {
        return zonaAmortecimentoTarget;
    }

    public void setZonaAmortecimentoTarget(List<UnidadeConservacao> zonaAmortecimentoTarget) {
        this.zonaAmortecimentoTarget = zonaAmortecimentoTarget;
    }

    public DualListModel<String> getTerraIndigenaDualList() {
        return terraIndigenaDualList;
    }

    public void setTerraIndigenaDualList(DualListModel<String> terraIndigenaDualList) {
        this.terraIndigenaDualList = terraIndigenaDualList;
    }

    public List<String> getTerraIndigenaSource() {
        return terraIndigenaSource;
    }

    public void setTerraIndigenaSource(List<String> terraIndigenaSource) {
        this.terraIndigenaSource = terraIndigenaSource;
    }

    public List<String> getTerraIndigenaTarget() {
        return terraIndigenaTarget;
    }

    public void setTerraIndigenaTarget(List<String> terraIndigenaTarget) {
        this.terraIndigenaTarget = terraIndigenaTarget;
    }

    public DualListModel<UnidadeConservacao> getUnidadeConservacaoDualList() {
        return unidadeConservacaoDualList;
    }

    public void setUnidadeConservacaoDualList(DualListModel<UnidadeConservacao> unidadeConservacaoDualList) {
        this.unidadeConservacaoDualList = unidadeConservacaoDualList;
    }

    public List<UnidadeConservacao> getUnidadeConservacaoSource() {
        return unidadeConservacaoSource;
    }

    public void setUnidadeConservacaoSource(List<UnidadeConservacao> unidadeConservacaoSource) {
        this.unidadeConservacaoSource = unidadeConservacaoSource;
    }

    public List<UnidadeConservacao> getUnidadeConservacaoTarget() {
        return unidadeConservacaoTarget;
    }

    public void setUnidadeConservacaoTarget(List<UnidadeConservacao> unidadeConservacaoTarget) {
        this.unidadeConservacaoTarget = unidadeConservacaoTarget;
    }

    public boolean possuiuOficios() {
        return oficioPendenciaBO.possuiuOficiosEnviados( getModel() );
    }

    public DualListModel<Bioma> getBiomaDualList() {
        return biomaDualList;
    }

    public void setBiomaDualList(DualListModel<Bioma> biomaDualList) {
        this.biomaDualList = biomaDualList;
    }

    public List<Bioma> getBiomaSource() {
        return biomaSource;
    }

    public void setBiomaSource(List<Bioma> biomaSource) {
        this.biomaSource = biomaSource;
    }

    public List<Bioma> getBiomaTarget() {
        return biomaTarget;
    }

    public void setBiomaTarget(List<Bioma> biomaTarget) {
        this.biomaTarget = biomaTarget;
    }

    public DefaultStreamedContent getMapaCompletoDoImovel() {
        try {
            CAR2ShapeFileUtil car2ShapeFileUtil = new CAR2ShapeFileUtil( model, pathTemp );
            return new DefaultStreamedContent( new FileInputStream( car2ShapeFileUtil.getZipFile() ), "application/zip", car2ShapeFileUtil.getZipName() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            return null;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage( null, "Ocorreu um erro na geração do arquivo .zip. Tente novamente ou entre em contato com nosso suporte." );
            return null;
        }
    }

    public DocumentoTecnicoCar getDocumentoTecnicoCar() {
        return documentoTecnicoCar;
    }

    public void setDocumentoTecnicoCar(DocumentoTecnicoCar documentoTecnicoCar) {
        this.documentoTecnicoCar = documentoTecnicoCar;
    }

    public void visualizarGaleriaDocumentosTecnicosCar() {
        List<DocumentoTecnicoCar> documentos = carBO.getDocumentoTecnicoCars( model );
        if (documentos != null && !documentos.isEmpty()) {
            arquivosParaGaleria = new ArrayList<String>();
            for (DocumentoTecnicoCar dtc : documentos) {
                arquivosParaGaleria.add( dtc.getArquivo() );
            }
        }
    }

    public List<String> getArquivosParaGaleria() {
        return arquivosParaGaleria;
    }

    public void setArquivosParaGaleria(List<String> arquivosParaGaleria) {
        this.arquivosParaGaleria = arquivosParaGaleria;
    }

    public void processarCarsSemContaCorrenteCRAE() {
        try {
            carBO.processaCARsSemContaCorrenteTCRAE();
            facesUtil.addInfoMessage( null, "CARs reprocessados com sucesso." );
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
            facesUtil.addErrorMessage( null, e.getMessage() );
        }
    }

    public void processarCARSemMovimentacao() {
        try {
            carBO.processarCARSemMovimentacao();
            facesUtil.addInfoMessage( null, "CARs reprocessados com sucesso." );
        } catch (Exception e) {
            log.error( e );
            e.printStackTrace();
            facesUtil.addErrorMessage( null, e.getMessage() );
        }
    }

    public List<ContaCorrenteCompensacao> getListContasCorrenteComSaldoAtualTCRAE() {
        return carBO.getAllContasCorrenteComSaldoAtualTCRAE( model );
    }

    public List<MovimentacaoCompensacao> getListMovimentacoesTCRAE() {
        return carBO.getAllMovimentacoesTCRAE( model );
    }

    public String getSituacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativa) {
        return analiseCarBO.getSituacaoByAlternativaCompensacao( alternativa );
    }

    public List<MovimentacaoCompensacao> getListMovimentacaoDoacao() {
        return analiseCarBO.getListMovimentacaoDoacao( model );
    }

    public String getNomeRazaoSocialPrimeiroParticipe() {
        if (!CollectionUtils.isEmpty( listParticipantes )) {
            for (ProcessoAdministrativoParticipe participe : listParticipantes) {
                if (participe.isRequerente()) {
                    return Strings.firstNonEmpty( participe.getPessoa().getNomeRazao(), participe.getPessoa().getNomePessoa() );
                }
            }
        }

        return null;
    }

    public double descontarAreaDoBiomaMataAtlanticaNoBiomaPantanal() {
        return areaImovelBO.descontarAreaDoBiomaMataAtlanticaNoBiomaPantanal( areasImovel, model, getMataAtlantica() );
    }

    public Bioma getMataAtlantica() {
        return new BiomaBO().getBiomaMataAtlantica();
    }

    public String getAreaUsoRestritoQueNaoPossuiClasse() {
        return AreaUsoRestritoQueNaoPossuiClasse.AREA_DE_USO_RESTRITO_DA_PLANICE_INUNDAVEL_DO_PANTANAL_EM_FRAGMENTO_DE_MATA_ATLANTICA.getDescricao();
    }

    public List<CondicaoAnaliseSicar> getGrupoCancelados() {
        return CondicaoAnaliseSicar.getGrupoCancelados();
    }

    public ProcessoAdministrativoDocumento getProcessoAdministrativoDocumento() {
        return processoAdministrativoDocumento;
    }

    public void setProcessoAdministrativoDocumento(ProcessoAdministrativoDocumento processoAdministrativoDocumento) {
        this.processoAdministrativoDocumento = processoAdministrativoDocumento;
    }

    public List<ProcessoAdministrativoDocumento> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<ProcessoAdministrativoDocumento> documentos) {
        this.documentos = documentos;
    }

    public void imprimirTermoCompromissoInstituicaoCota(Integer idTcraeCar) {
        TcraeCar tcraeCar = tcraeCarBO.findById(TcraeCar.class,idTcraeCar  );
        if(!SituacaoTcraeCar.SUSPENSO.CANCELADO.EXCLUIDO.RECUSADO.equals(tcraeCar.getSituacaoTcraeCar())) {
            try {

                String codigoSeguranca = geraCodigodeSegurancaTermo(tcraeCar);
                iDownloadTcraeCar.realizarDownloadTermoCompromissoTcrae(TipoRelatorio.TERMO_COMPROMISSO_INSTITUICAO_DE_COTAS_DE_RESERVA_AMBIENTAL_ESTADUAL,tcraeCar.getNumeroRelatorio(),codigoSeguranca, FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());

            } catch (RelatorioTcraeWrapperException | IOException e) {
                log.error(e.getMessage(), e);
                facesUtil.addErrorMessage(null, "Não foi possível realizar o download do Termo de Compromisso de Instituição de Cota. Caso o erro persista entre em contato com o nosso suporte");
            }
        }else{
            facesUtil.addInfoMessage(null, " Não é possível emitir Termo de Compromisso de Instituição de Cotas para o TCRAE nesta situação");
        }
    }

    public void imprimeRelatorioTCRAE(TcraeCar tcraeCar) {
        try {
            String codigoSeguranca = geraCodigodeSegurancaTitulo(tcraeCar);
            iDownloadTcraeCar.realizarDownloadTermoCompromissoTcrae(TipoRelatorio.TITULO_COTAS_RESERVA_AMBIENTAL_ESTADUAL,tcraeCar.getNumeroRelatorio(),codigoSeguranca, FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());

        } catch (RelatorioTcraeWrapperException | IOException e) {
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
        }
    }

    public String geraCodigodeSegurancaTitulo(TcraeCar tcraeCar){
        return geraNumeroQrCodeTCRAECar(TipoRelatorio.TITULO_COTAS_RESERVA_AMBIENTAL_ESTADUAL, tcraeCar);
    }

    public String geraCodigodeSegurancaTermo(TcraeCar tcraeCar){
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


    public void populaMovimentacoesTCRAE(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        transacaoMovimentacaoCompensacao = carBO.getMovimentacaoByAlternativaCompensacao( alternativaCompensacaoCar ).getTransacaoMovimentacaoCompensacao();
    }

    public void populaTcraeCarCompensacao() {
        tcraeCarCompensacao = carBO.buscaTcraeCarByCar( model );
    }

    public void visualizarSolicitacaoCompensacaoBeneficiario(MovimentacaoCompensacao transacao) {
        try {
            if (transacao.getTransacaoMovimentacaoCompensacao() == null) {
                facesUtil.addWarningMessage( null, "Esta movimentação não possui transação associada!" );
                return;
            }
            imprimirSolicitacaoCompensacaoBeneficiario( transacao );

        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage( null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico." );
        }
    }

    public void imprimirSolicitacaoCompensacaoBeneficiario(MovimentacaoCompensacao movimentacaoCompensacao) {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = new HashMap<>();
            params.put( "idCarOrigem", movimentacaoCompensacao.getCarOrigem().getId() );
            params.put( "idCarDestino", movimentacaoCompensacao.getCarDestino().getId() );
            params.put( "secretaria", secretariaBO.getSecretaria() );
            params.put( "idMovimentacao", movimentacaoCompensacao.getId() );

            params.put( "idTransacao", movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getId() );

            MovimentacaoCompensacao movimentacaoDoacao = movimentacaoCompensacaoBO.findMovimentacaoDoacaoByMovimentacaoPedido( movimentacaoCompensacao );

            preencheParametrosRelatorioCompensacao( params, movimentacaoDoacao );

            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace( request.getRequestURI(), "/resources/img" );
            params.put( "IMAGE_DIR", imageDir );
            String port = String.valueOf( request.getServerPort() );
            String serverName = request.getScheme() + "://" + request.getServerName();
            params.put( "SERVER_NAME", serverName + (port.equals( "80" ) ? "/" : ":" + port + "/") );

            String report = reportUtil.getCaminhoArquivo() + "/" + "solicitacaoCompensacaoTCRAE.jasper";
            JasperPrint print = JasperFillManager.fillReport( report, params, conn );
            reportUtil.viewRelatorio( "application/pdf", print );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
        } catch (JRException e) {
            e.printStackTrace();
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage( null, e.getMessage() );
            }
        }
    }

    private Map<String, Object> preencheParametrosRelatorioCompensacao(Map<String, Object> params, MovimentacaoCompensacao movimentacaoCompensacaoDoacao) throws SGIException {
        try {
            TransferenciaCotasTCRAE transferenciaCotasTCRAEOrigem = recuperaTransferenciaOrigem( movimentacaoCompensacaoDoacao );

            if (movimentacaoCompensacaoDoacao.getContaCorrenteConpensacao() != null && movimentacaoCompensacaoDoacao.getContaCorrenteConpensacao().getTcraeCar() != null) {
                params.put( "IdTcraeCar", movimentacaoCompensacaoDoacao.getContaCorrenteConpensacao().getTcraeCar().getId() );
            } else if (movimentacaoCompensacaoDoacao.getContaCorrenteConpensacao() == null && (movimentacaoCompensacaoDoacao.getContaCorrentePessoaOrigem() != null && movimentacaoCompensacaoDoacao.getContaCorrentePessoaOrigem().getTcraeCar() != null)) {
                params.put( "IdTcraeCar", movimentacaoCompensacaoDoacao.getContaCorrentePessoaOrigem().getTcraeCar().getId() );
            }

            if (transferenciaCotasTCRAEOrigem != null && transferenciaCotasTCRAEOrigem.getTransferenciaOrigem() != null) {
                params.put( "numeroTransferenciaOrigem", Integer.valueOf( transferenciaCotasTCRAEOrigem.getTransferenciaOrigem().getNumero() ) );
            } else if (transferenciaCotasTCRAEOrigem != null) {
                params.put( "numeroTransferenciaOrigem", Integer.valueOf( transferenciaCotasTCRAEOrigem.getNumero() ) );
            }

            if (transferenciaCotasTCRAEOrigem != null) {
                params.put( "numeroTransferenciaAnterior", recuperaTransferenciaAnterior( movimentacaoCompensacaoDoacao ) != null ? Integer.valueOf( recuperaTransferenciaAnterior( movimentacaoCompensacaoDoacao ).getNumero() ) : Integer.valueOf( transferenciaCotasTCRAEOrigem.getNumero() ) );
                params.put( "idTransferencia", recuperaTransferenciaAtual( movimentacaoCompensacaoDoacao ) != null ? recuperaTransferenciaAtual( movimentacaoCompensacaoDoacao ).getId() : transferenciaCotasTCRAEOrigem.getId() );
            }
            return params;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException( "Ocorreu um erro inesperado ao gerar relatório para impressão!" );
        }
    }

    private TransferenciaCotasTCRAE recuperaTransferenciaAtual(MovimentacaoCompensacao movimentacaoCompensacao) {
        return transferenciaCotasBO.buscarTransferenciaOrigem( movimentacaoCompensacao );
    }

    private TransferenciaCotasTCRAE recuperaTransferenciaAnterior(MovimentacaoCompensacao movimentacaoCompensacao) {
        return transferenciaCotasBO.findTransferenciaCotasAntecessor( movimentacaoCompensacao.getContaCorrentePessoaOrigem() );
    }

    private TransferenciaCotasTCRAE recuperaTransferenciaOrigem(MovimentacaoCompensacao movimentacaoCompensacao) {
        return transferenciaCotasBO.buscarTransferenciaOrigem( movimentacaoCompensacao );
    }

    public boolean getPesquisaDocumentacaoTCRAE() {
        return pesquisaDocumentacaoTCRAE;
    }

    public void setPesquisaDocumentacaoTCRAE(boolean pesquisaDocumentacaoTCRAE) {
        this.pesquisaDocumentacaoTCRAE = pesquisaDocumentacaoTCRAE;
    }

    public List<CodigoDocumentoTCRAE> getCodigosDocumentosTCRAECARParaAnalisarDocumentacao() {
        if (codigosDocumentosTCRAECARParaAnalisarDocumentacao == null) {
            codigosDocumentosTCRAECARParaAnalisarDocumentacao = CodigoDocumentoTCRAE.getCodigosDocumentosTCRAECARParaAnalisarDocumentacao();
        }
        return codigosDocumentosTCRAECARParaAnalisarDocumentacao;
    }

    public List<TcraeCar> getListTcraeCar() {
        return listTcraeCar;
    }

    public void setListTcraeCar(List<TcraeCar> listTcraeCar) {
        this.listTcraeCar = listTcraeCar;
    }

    public boolean possuiCompensacaoRLDoacaoDeUC() {
        return carBO.possuiAlternativaCompensacaoCarRLDoacaoDeUC( this.model );
    }

    public List<TcraeCar> getListTcraeCarByCAR() {
        return tcraeCarBO.findAllByCAR( model );
    }

    public String getNumeroTituloCotas(Integer numeroTituloCotas) {
        try {
            if (ObjectUtil.allNotNull( numeroTituloCotas )) {
                return retornaNumeroTituloCotasFormatado( numeroTituloCotas );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "---";
    }

    private String retornaNumeroTituloCotasFormatado(Integer numeroTituloCotas) {
        return String.format( "%07d", numeroTituloCotas );
    }

    public List<ContaCorrenteCompensacao> getListContasCorrenteComSaldoAtualTCRAE(TcraeCar tcraeCar) {
        if (ObjectUtil.allNotNull( tcraeCar )) {
            return carBO.getAllContasCorrenteComSaldoAtualTCRAE( tcraeCar );
        }
        return null;
    }

    public List<MovimentacaoCompensacao> getListMovimentacoesByTcraeCAR(TcraeCar tcraeCar) {
        if (ObjectUtil.allNotNull( tcraeCar )) {
            return carBO.getAllMovimentacoesTCRAE( tcraeCar );
        }
        return null;
    }

    public void recusaPropostaTCRAE() {
        try {
            if (ObjectUtil.allNotNull( tcraeCarCompensacao )) {
                List<TransacaoMovimentacaoCompensacao> transacoesTCRAE = tcraeCarBO.findTransacoesByTcraeCar( tcraeCarCompensacao );
                if (!validaRecusaPropostaTCRAE( transacoesTCRAE )) {
                    resetarCampoMotivoRecusa();
                    return;
                }
                tcraeCarBO.recusarTCRAE( tcraeCarCompensacao, security.getLoggedIn(), motivoRecusaTCRAEEtapaAnalise, transacoesTCRAE );
                new MicroServiceGeoCarAreaImovelTcraeClient().alterarSituacaoGeoTcrae( tcraeCarCompensacao.getId() );
                facesUtil.addInfoMessage( null, "Proposta de TCRAE N° " + getNumeroTituloCotas( tcraeCarCompensacao.getNumeroRelatorio() ) + " recusada com sucesso!" );
                resetarCampoMotivoRecusa();
            }
        } catch (Exception e) {
            facesUtil.addErrorMessage( null, e.getMessage() );
            e.printStackTrace();
        }
    }

    private boolean validaRecusaPropostaTCRAE(List<TransacaoMovimentacaoCompensacao> transacoesTCRAE) {
        if (motivoRecusaTCRAEEtapaAnalise == null || motivoRecusaTCRAEEtapaAnalise.trim().isEmpty()) {
            facesUtil.addErrorMessage( null, "Motivo Recusa - Preenchimento Obrigatório." );
            return false;
        }

        if (CollectionUtils.isNotEmpty( transacoesTCRAE )) {
            for (TransacaoMovimentacaoCompensacao transacao : transacoesTCRAE) {
                if (!EnumSet.of( SituacaoTransacaoMovimentacaoCompensacao.PENDENTE, SituacaoTransacaoMovimentacaoCompensacao.CANCELADA, SituacaoTransacaoMovimentacaoCompensacao.RECUSADA ).contains( transacao.getSituacaoTransacaoMovimentacaoCompensacao() )) {
                    facesUtil.addWarningMessage( null, "Não é possível Recusar um TCRAE com compensações vinculadas, solicite o cancelamento das compensações ativas." );
                    return false;
                }
            }
        }

        return true;
    }

    private void resetarCampoMotivoRecusa() {
        this.motivoRecusaTCRAEEtapaAnalise = null;
    }

    public String getMotivoRecusaTCRAEEtapaAnalise() {
        return motivoRecusaTCRAEEtapaAnalise;
    }

    public void setMotivoRecusaTCRAEEtapaAnalise(String motivoRecusaTCRAEEtapaAnalise) {
        this.motivoRecusaTCRAEEtapaAnalise = motivoRecusaTCRAEEtapaAnalise;
    }

    public Double getCalculaAreaTotalTCRAE() {
        try {
            return tcraeCarBO.somaAreaTCRAEByCAR( model );
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addMessage( e );
        }
        return null;
    }

    public String formataNumeroRelatorioTcrae(Integer numero) {
        return String.format( "%07d", numero );
    }

    public String validaDocumentoSolicitacaoTransferenciaCotas() {
        try {
            if (transferenciaCotasTCRAE.isPersistent()) {
                transferenciaCotasBO.validarSolicitacaoTransferenciaAnalise( transferenciaCotasTCRAE, getTecnico() );
                transferenciaCotasBO.enviaEmailSolicitacaoTransferenciaCotas( transferenciaCotasTCRAE, "car/templates/validadocumentosolicitacaotransferencia.html" );
                transferenciaCotasBO.enviaEmailParticipesTransferenciaCotas( transferenciaCotasTCRAE, "car/templates/avisoparticipestransferencia.html" );
                return facesUtil.redirectToPageWithMessage( "default?faces-redirect=true", "A documentação de Transferência de Cotas foi validada com sucesso.", SGIException.Level.INFO );
            }
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
        } catch (Exception e) {
            facesUtil.addErrorMessage( null, e.getMessage() );
            e.printStackTrace();
        }
        return null;
    }

    public String formataNumeroRelatorioTransferencia() {
        String numero = transferenciaCotasTCRAE.getNumero();
        return String.format( "%07d", Integer.valueOf( numero ) );
    }

    public String validaDocumentoTermoTransferenciaCotas() {
        try {
            if (transferenciaCotasTCRAE.isPersistent()) {
                transferenciaCotasBO.validarTermoTransferenciaAnalise( transferenciaCotasTCRAE, getTecnico() );
                transferenciaCotasBO.enviaEmailTermoTransferenciaCotas( transferenciaCotasTCRAE, "car/templates/validadocumentotermotransferencia.html" );
                return facesUtil.redirectToPageWithMessage( "default?faces-redirect=true", "A documentação de Transferência de Cotas foi validada com sucesso.", SGIException.Level.INFO );
            }
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages( true );
            facesUtil.addWarningMessage( null, e.getMessage() );
        } catch (SGIException e) {
            facesUtil.addMessage( e );
        } catch (Exception e) {
            facesUtil.addErrorMessage( null, e.getMessage() );
            e.printStackTrace();
        }
        return null;
    }

    public List<TransferenciaTCRAEWrapper> getListTransferenciaWrapperByTcraeCAR(TcraeCar tcraeCar) {
        List<TransferenciaTCRAEWrapper> transferenciaTCRAEWrapperList = new ArrayList<>();

        List<TransferenciaCotasTCRAE> listTransferencias = transferenciaCotasBO.findAllTransferenciaCotasTCRAEByContaAndTcrae( tcraeCar );
        for (TransferenciaCotasTCRAE transferencia : listTransferencias) {
            transferenciaTCRAEWrapperList.add( new TransferenciaTCRAEWrapper( transferencia ) );
        }

        List<MovimentacaoCompensacao> listMovimentacoes = movimentacaoCompensacaoBO.findByContaAndTcrae( tcraeCar );
        for (MovimentacaoCompensacao movimentacao : listMovimentacoes) {
            transferenciaTCRAEWrapperList.add( new TransferenciaTCRAEWrapper( movimentacao ) );
        }
        return transferenciaTCRAEWrapperList;
    }

    public String getNumeroTransferencia(TransacaoMovimentacaoCompensacao transacao) {
        try {
            if (ObjectUtil.allNotNull( transacao )) {
                String numero = transferenciaCotasBO.findNumeroTransferenciaByTransacaoMovimentacaoCompensacao( transacao );
                carregaTransferencia( numero );

                return retornaNumeroTransferenciaFormatado( numero ) + " - " + transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getNomePessoa() + " - " + transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getNumeroIdentificacao();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public String getNumeroTituloCotasByTransacao(TransacaoMovimentacaoCompensacao transacao) {
        try {
            if (ObjectUtil.allNotNull( transacao )) {
                Integer numeroTituloCotas = carBO.findNumeroTermoTcraeCarByTransacao( transacao );
                if (ObjectUtil.allNotNull( numeroTituloCotas )) {
                    carregaTituloCotas( String.valueOf( numeroTituloCotas ) );
                    return retornaNumeroTituloCotasFormatado( numeroTituloCotas );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    private void carregaTituloCotas(String numeroTermoTransferenciaOuTituloCotas) {
        if (numeroTermoTransferenciaOuTituloCotas != null) {
            tcraeCarCompensacao = tcraeCarBO.findTcraeCarByNumeroRelatorio( numeroTermoTransferenciaOuTituloCotas );
        }
    }

    private void carregaTransferencia(String numero) {
        if (numero != null) {
            transferenciaCotasTCRAE = transferenciaCotasBO.findByNumeroTermo( numero );
        }
    }

    public String retornaNumeroTransferenciaFormatado(String numeroTransferencia) {
        return String.format( "%07d", Integer.valueOf( numeroTransferencia ) );
    }

    public String redirectDefaulCRAE() {
        beginConversation();
        return "/car/analisecrae/default?faces-redirect=true";
    }

    public boolean verificasePossuiCompensacaoUC() {
        try {
           return possuiCompensacaoUC = validaSobreposicoesCRAEBO.possuiUCDominioPublicoAndProtecaoIntegralByCAR( model );
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException( e.getMessage() );
        }
    }

    public boolean getPossuiCompensacaoUC() {
        return possuiCompensacaoUC;
    }

    public void setPossuiCompensacaoUC(boolean possuiCompensacaoUC) {
        this.possuiCompensacaoUC = possuiCompensacaoUC;
    }

    public String getTituloDefaultCRAE() {
        switch (this.getVisaoAtual()) {
            case DOCUMENTACAO_TCRAE:
                this.visaoAtual = DOCUMENTACAO_TCRAE;
                return "Análise Documental";
            case TCRAE:
                this.visaoAtual = TCRAE;
                return "Título de Cotas de Reserva Ambiental Estadual";
            case TRANSFERENCIA:
                this.visaoAtual = TRANSFERENCIA;
                return "Transferência de Cotas de Reserva Ambiental Estadual";
            default:
                return "---";
        }
    }

    public void viewDesenhoCar() {
        model.setRecomposicao( 0 );
        String url = consumerAmbientalMapa.verMapaByCar(model.getId());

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
        model.setRecomposicao( 1 );
        redirectJsf( "/mapa/draw/mapCarRecomposicao.xhtml?" + "&recomposicao=" + 1 + "&carId=" + model.getId() + "&munId=" + model.getImovel().getMunicipio().getPkMunicipio() );
    }

    private void redirectJsf(String page) {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            ec.redirect( ec.getRequestContextPath() + "/" + page );
        } catch (IOException e) {
            log.error( "Não foi possível redirecionar o CAR " + model.getNumero() + " para mapa do imóvel", e );
        }
    }

    public boolean verificaPossuiConflitoProcessado() {

        if (analiseAutomaticaCAR != null && analiseAutomaticaCAR.getDataUltimoProcessamentoEtapaPerimetro() != null) {
            int MILLIS_IN_DAY = 86400000;
            Calendar dataAtual = Calendar.getInstance();
            dataUltimaVerificacaoConflito.setTime( analiseAutomaticaCAR.getDataUltimoProcessamentoEtapaPerimetro() );
            Long diferenca = (dataAtual.getTimeInMillis() - dataUltimaVerificacaoConflito.getTimeInMillis()) / MILLIS_IN_DAY;
            if (diferenca.intValue() > 30 && (model.getDataInicio().compareTo( dataUltimaVerificacaoConflito.getTime() ) == 1 || model.getDataInicio().compareTo( dataUltimaVerificacaoConflito.getTime() ) == -1)) {
                processarConflito( 0, 1 );
                return false;
            }
        }
        return true;
    }
    public void reprocessarShape() {
        try {
            model = carBO.reprocessar(model);
            desconcluirEtapaAnaliseTecnica();
            facesUtil.addInfoMessage( null,"Reprocessamento do shape feito com sucesso" );
            return;
        } catch (SGIException e) {
            facesUtil.addMessage( e );
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    private void desconcluirEtapaAnaliseTecnica() {
        List<AnaliseTecnicaCAR> listAnaliseTecnicaCARs = analiseCarBO.getListAnaliseTecnicaCARByCAR( model );
        for (AnaliseTecnicaCAR analiseTecnicaCAR: listAnaliseTecnicaCARs){
            analiseCarBO.saveAnaliseTecnicaCAR( analiseTecnicaCAR, false );
            analiseCarBO.findByIdAndEvictCacheAnaliseTecnicaCAR(analiseTecnicaCAR.getId());
        }
        return;
    }

    private void resetarProgresso() {
        progresso = 0;
        segundosAtual = 0;
        atualizaDataUltimaVerificacaoConflitoPerimetro();
    }

    public void atualizarProgresso(Integer acao, Integer segundos, Integer sleep) {
        //calculo para o percentual do processo em relacao a quantidade de notas
        progresso = (segundos * 100) / quantidadeSeconds;
        segundosAtual = segundos;
        try {
            Thread.sleep( sleep );
            processarConflito( segundos, acao );
        } catch (Exception ex) {
            facesUtil.addErrorMessage( null, ex.getMessage() );
        }
    }

    public void processarConflito(Integer segundos, Integer acao) {
        if (acao == 1) {
            analiseCarBO.adicionaFilaVerificaConflito( model );
        }
        try {
            resetarProgresso();
            switch (acao) {

                case 1:
                    if (!analiseCarBO.verificaDataUltimaVerificacaoConflito( model, dataInicioVerificacao )) {
                        atualizarProgresso( (acao + 1), (segundos + 30), 30000 );
                    }
                    break;
                case 2:
                    ismensagem = false;
                    if (!analiseCarBO.verificaDataUltimaVerificacaoConflito( model, dataInicioVerificacao )) {
                        atualizarProgresso( (acao + 1), (segundos + 30), 30000 );
                    }
                    break;
                case 3:
                    ismensagem = false;
                    if (!analiseCarBO.verificaDataUltimaVerificacaoConflito( model, dataInicioVerificacao )) {
                        atualizarProgresso( (acao + 1), (segundos + 30), 30000 );
                    }
                    break;
                default:
                    ismensagem = true;
                    facesUtil.addWarningMessage( null, "Não foi possível obter a resposta da validação do " + "conflito de perímetro (foi realizado 3 tentativas), aguarde uns instantes, e tente novamente mais tarde." );
                    break;
            }

            if (ismensagem == false && analiseCarBO.verificaDataUltimaVerificacaoConflito( model, dataInicioVerificacao )) {
                ismensagem = true;
                if (analiseCarBO.findConflitos( model )) {
                    facesUtil.addInfoMessage( null, "Foi identificado que o CAR possui conflito de perímetro, " + "sendo assim, foi devolvido ao requerente para correção" );
                } else {
                    facesUtil.addInfoMessage( null, "Não foi identificado conflito de perímetro para o CAR, conforme exposto na tela de detalhes." );
                }
            }

            resetarProgresso();
        } catch (Exception e) {
            facesUtil.addWarningMessage( null, "Não foi possível obter a resposta da validação do " + "conflito de perímetro (foi realizado 3 tentativas), aguarde uns instantes, e tente novamente mais tarde." );
        }
    }

    public void atualizaDataUltimaVerificacaoConflitoPerimetro( ) {
        if (model != null) {
            analiseAutomaticaCAR = this.carBO.buscaAnaliseAutomaticaCARByIdCAR( model );
            if (analiseAutomaticaCAR != null && analiseAutomaticaCAR.getId() != null) {
                analiseAutomaticaCAR = this.analiseCarBO.findByIdAndEvictCacheAnaliseAutomaticaCAR( analiseAutomaticaCAR.getId() );
                if (analiseAutomaticaCAR.getDataUltimoProcessamentoEtapaPerimetro() != null) {
                    dataUltimaVerificacaoConflito = Calendar.getInstance();
                    dataUltimaVerificacaoConflito.setTime( analiseAutomaticaCAR.getDataUltimoProcessamentoEtapaPerimetro() );
                }
            }
        }
    }

    public Integer getProgresso() {
        return progresso;
    }

    public void setProgresso(Integer progresso) {
        this.progresso = progresso;
    }

    public Integer getQuantidadeSeconds() {
        return quantidadeSeconds;
    }

    public void setQuantidadeSeconds(Integer quantidadeSeconds) {
        this.quantidadeSeconds = quantidadeSeconds;
    }

    public Integer getSegundosAtual() {
        return segundosAtual;
    }

    public void setSegundosAtual(Integer segundosAtual) {
        this.segundosAtual = segundosAtual;
    }

    public Calendar getDataUltimaVerificacaoConflito() {
        return dataUltimaVerificacaoConflito;
    }

    public void setDataUltimaVerificacaoConflito(Calendar dataUltimaVerificacaoConflito) {
        this.dataUltimaVerificacaoConflito = dataUltimaVerificacaoConflito;
    }

    public String getDataUltimaVerificacaoConflitoFMT() {
        if (getDataUltimaVerificacaoConflito() != null) {
            return DateUtil.format( getDataUltimaVerificacaoConflito().getTime(), DateUtil.DEFAULT_DATETIME_FORMAT );
        }else {
            if (model.getDataInicio() != null) {
                return DateUtil.format( model.getDataInicio(), DateUtil.DEFAULT_DATETIME_FORMAT );
            }
            else {
                return "";
            }
        }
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

    public Double convertValorDeficit(Double valor) {
        return this.carBO.convertValorDeficit(valor);
    }

    public String getIdsEmpreendimentos() {
        return idsEmpreendimentos;
    }

    public void setIdsEmpreendimentos(String idsEmpreendimentos) {
        this.idsEmpreendimentos = idsEmpreendimentos;
    }

    private void montaIdsEmpreendimento() {
        idsEmpreendimentos = null;
        if(security.getLoggedIn().isTecnico()){
            idsEmpreendimentos = "";
            List<Empreendimento> empreendimentos = empreendimentoBO.findEmpreendimentoVinculadosAProcessosAmbientaisByCar(model);
            if(CollectionUtils.isNotEmpty(empreendimentos)){
                for (Empreendimento empreendimento : empreendimentos) {
                    idsEmpreendimentos += empreendimento.getId() + ",";
                }
                idsEmpreendimentos = idsEmpreendimentos.substring(0, idsEmpreendimentos.length() - 1);
            }
        }
    }

    private void enviaEmailPrazoTituloCotasMatricula (CAR model) throws FalhaEnvioEmailException{
        for(ProcessoAdministrativoParticipe participe : model.getProcessoAdministrativoParticipes()){
            carBO.enviaEmailPrazoTituloCotasMatricula(participe.getPessoa(), model);
        }
    }

}
