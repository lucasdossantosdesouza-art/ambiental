package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.Consumer.ConsumerTransparencia;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.bo.rule.TransacaoMovimentacaoCompensacaoBO;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelTcraeClient;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.exception.*;
import br.gov.ms.imasul.siriema.repository.TcraeCarRepository;
import br.gov.ms.imasul.siriema.util.*;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.imasul.siriema.wrapper.ArvoreTCRAEWrapper;
import br.gov.ms.imasul.siriema.wrapper.CompensacaoTCRAEWrapper;
import br.gov.ms.imasul.siriema.wrapper.TransferenciaTCRAEWrapper;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import br.gov.ms.sgi.crud.view.util.UploadUtil;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.javers.common.collections.Sets;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.TransferEvent;
import org.primefaces.model.*;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.faces.event.ValueChangeEvent;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;


@Named
@ConversationScoped
public class TcraeCarMB extends BaseMB<TcraeCar> implements Serializable {

    private static final long serialVersionUID = 1L;


    @EJB
    ITcraeCarBO tcraeCarBO;

    @EJB
    ICarBO carBO;

    @EJB
    IImovelBO imovelBO;

    @EJB
    IAreaImovelBO areaImovelBO;

    @Inject
    ProjecaoBO projecaoBO;

    @Inject
    BiomaBO biomaBO;

    @EJB
    MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;

    @Inject
    private SecurityMB security;

    @Inject
    SearchPessoaMB searchPessoaMB;

    @EJB
    IDocumentoPropriedadeImovelBO documentoPropriedadeImovelBO;

    @EJB
    IBaseBO<Pessoa> pessoaBaseBO;

    @Inject
    PapelBO papelBO;

    @EJB
    IPessoaBO pessoaBO;

    @EJB
    IProcessoAdministrativoParticipeBO processoAdministrativoParticipeBO;

    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;

    @EJB
    IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;


    @EJB
    ISecretariaBO secretariaBO;

    @EJB
    NumeroMatriculaCarBO matriculaCarBO;

    @EJB ITramitacaoBO tramitacaoBO;

    @EJB
    private IPendenciaCarBO pendenciaCarBO;

    @EJB
    PendenciaFinanceiraTcraeCarBO pendenciaFinanceiraTcraeCarBO;

    @EJB
    ITransferenciaCotasBO transferenciaCotasBO;

    @EJB
    IDownloadTcraeCar iDownloadTcraeCar;

    @Resource(lookup = "java:app/data/temp")
    private String pathTemp = null;

    @Inject
    UploadUtil uploadUtil;

    @Inject
    UploadMB uploadMB;

    @Inject
    TcraeCarRepository tcraeCarRepository;

    @Inject ValidaSobreposicoesCRAEBO validaSobreposicoesCRAEBO;

    @Inject
    ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

    @EJB
    private GeradorCobrancaTcraeCarBO geradorCobrancaTcraeCarBO;

    @Inject
    ConsumerTransparencia consumerTransparencia;

    @EJB
    IDownloadTermoDeSolicitacaoCompensacaoDeReservaLegal downloadTermoDeSolicitacaoCompensacaoDeReservaLegal;

    @EJB
    IDownloadTermoDeCompensacaoDeReservaLegal downloadTermoDeCompensacaoDeReservaLegal;

    @EJB
    TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;

    private TreeNode tcraePai;

    private static final long CONVERSATION_TIMEOUT = 1800000;

    private CAR car;

    private String numeroCAR;

    private String motivoRecusaTransacaoTCRAE;

    private String motivoRecusaTransferenciaCotas;

    private TransferenciaCotasTCRAE transferenciaCotasTCRAE;

    private MovimentacaoCompensacao movimentacaoCompensacaoTcrae;

    private SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE;

    private TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao;

    private List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel = new ArrayList<DocumentoPropriedadeImovel>();

    private TcraeCar tcraeCarCompensacao;

    private List<DocumentoPropriedadeImovel> documentoPropriedadeImovelCompensacoesList = new ArrayList<>();

    private DocumentoPropriedadeImovel documentoPropriedadeImovel = new DocumentoPropriedadeImovel();

    private List<DocumentoPropriedadePessoa> listDocumentoPropriedadePessoa = new ArrayList<DocumentoPropriedadePessoa>();

    private Estado cartorioEstado;

    private TipoRelacaoPosse tipoRelacaoPosse = TipoRelacaoPosse.PROPRIEDADE;

    private DocumentoPropriedadePessoa documentoPropriedadePessoa = new DocumentoPropriedadePessoa();

    private String nomePessoa = null;

    private String numeroDocumentoPessoa = null;

    private List<ProcessoAdministrativoParticipe> listParticipantes = new ArrayList<ProcessoAdministrativoParticipe>();
    private List<ProcessoAdministrativoParticipe> listParticipes = new ArrayList<>(  );
    private Pessoa pessoa;

    private Pessoa requerentePrincipal;


    private TipoTemporariedadeTCRAE temporariedadeCRAECAR;

    private Bioma biomaTCRAE;

    private Bioma biomaPantanal;

    private List<Bioma> biomasTCRAE;
    private List<ProcessoAdministrativoBoleto> boletosEmitidos = new ArrayList<>();
    private List<ProcessoAdministrativoParticipe> participes = new ArrayList<>();

    private Map<ClasseAreaImovel, Double> areasImovel = new HashMap<ClasseAreaImovel, Double>();

    private Boolean contemBiomaPantanalRenderer;

    private boolean validarShapeFile;

    private List<MovimentacaoCompensacao> movimentacoesExclusao = new ArrayList<>();

    private Map<ClasseAreaImovel, AreaImovel> feicoes = new  HashMap<ClasseAreaImovel, AreaImovel>();

    List<String> geoInterctionsMatriculasCRAE = new ArrayList<>();

    boolean terminouProcessamento;

    List<ContaCorrenteCompensacao> contaCorrenteCompensacoesCrae = new ArrayList<>();

    Map<Integer, AreaImovel> feicoesShapeMatriculasIntersectcomCrae = new LinkedHashMap<>();

    String caminhoCertidaoITR;

    boolean isCompensacoes = false;

    boolean isSearch = false;

    public boolean isCompensacoes() {
        return isCompensacoes;
    }

    public void setCompensacoes(boolean compensacoes) {
        isCompensacoes = compensacoes;
    }

    public String getCaminhoCertidaoITR() {
        return caminhoCertidaoITR;
    }

    public void setCaminhoCertidaoITR(String caminhoCertidaoITR) {
        this.caminhoCertidaoITR = caminhoCertidaoITR;
    }

    private List<SituacaoTcraeCar> situacoesTarget = new ArrayList<>();

    private List<SituacaoTcraeCar> situacoesSource = new ArrayList<>();

    private DualListModel<SituacaoTcraeCar> situacoesDualList = new DualListModel<>();

    public boolean getIsSearch() {
        return isSearch;
    }

    public void setSearch(boolean search) {
        isSearch = search;
    }

    private ProcessoAdministrativoParticipe participeBoleto;

    private List<ContaCorrenteCompensacao> listContasCorrenteComSaldoAtualTCRAE;

    static final String SIRGAS_21S = "31981";
    static final String SIRGAS_22S = "31982";

    @Override
    public void lazySearchList() throws Exception {
        this.isSearch = true;
        if (!filters.isEmpty()) {
            lazyList = new FilteredLazyDataModel<TcraeCar>(TcraeCar.class, tcraeCarBO, filters) {
                private static final long serialVersionUID = 1L;
                @Override
                public List<TcraeCar> load(int startingAt, int maxPerPage, String sortField,
                                           SortOrder sortOrder, Map<String, String> filtersNaoUtilizar) {
                    try {
                        datasource = tcraeCarBO.findAllTCRAEsByFilters(clazz, filters, new DefaultSorting().sort(sortField,
                                sortOrder.name()), new DefaultPaging(startingAt, maxPerPage));
                        if (getRowCount() == 0) {
                            setRowCount(tcraeCarBO.countAllTCRAEsByFilters(filters).intValue());
                        }
                        setPageSize(maxPerPage);
                    } catch (ClassNotFoundException e) {
                        throw new SGIErrorException("Erro ao executar a consulta. O tipo informado não foi encontrado.");
                    }
                    return datasource;
                }
            };
        }
    }

    public void clearFiltersAnaliseTCRAE() {
        this.isSearch = false;
        populaDualListSituacoesTCRAE();
        super.clearFilters();
    }

    public String viewDetailAnaliseTCRAE() {
        try {
            if (model == null || !model.isPersistent()) {
                this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            } else {
                beginConversation();
                tcraeCarCompensacao = carBO.buscaTcraeCar(model);
                requerentePrincipal = tcraeCarCompensacao.getRequerentePrincipal();
                setupEdicaoTCRAE();
                return "/car/analisecrae/tcrae/detail?faces-redirect=true";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public String lazySearch() {
        DualListModel<SituacaoTcraeCar> situacoes = getSituacoesDualList();
        if (situacoes.getTarget().size() > 0) {
            filters.put("situacoes", situacoes.getTarget());
        } else {
            filters.put("situacoes", EnumSet.allOf(SituacaoTcraeCar.class));
        }
        return super.lazySearch();
    }

    @Override
    public String viewDefault() {
        return super.viewDefault();
    }

    @Override
    public String viewNew() {
        model = getModelInstance();
        beginConversation();
        return "/car/tcrae/new?faces-redirect=true";
    }

    public Double getAreaImovel(ClasseAreaImovel classe) {
        if (classe != null) {
            if (!areasImovel.containsKey(classe)) {
                Double area = areaImovelBO.getSomaAreaByCarEClasse(model.getCar(), EnumSet.of(classe));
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

    public String getUnidadesConservacao() {
        StringBuffer unidadesConservacao = new StringBuffer();

        List<ImovelUnidadeConservacao> listUnidadeConservacao = null;

        if (getImovel().isPersistent()) {
            listUnidadeConservacao = imovelBO.findAllImovelUnidadeConservacaoByImovel(model.getCar().getImovel());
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

    public List<ProcessoAdministrativoParticipe> listarParticipes(){
        return listParticipes = processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model.getCar());
    }

    public List<Pessoa> buscarListaRequerentes() {
        return processoAdministrativoBO.getRequerentes(this.model.getCar());
    }

    @Override
    public String viewDetail() {
        try {
            if (model == null || !model.isPersistent()) {
                this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            } else {
                beginConversation();
                tcraeCarCompensacao = carBO.buscaTcraeCar(model);
                requerentePrincipal = tcraeCarCompensacao.getRequerentePrincipal();
                setupEdicaoTCRAE();
                return "detail?faces-redirect=true";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public String viewEdit() {
        if (model == null || !model.isPersistent()) {
            facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        }

        if(carInvalido()){
            return null;
        }

        if (!SituacaoTcraeCar.PENDENTE.equals(model.getSituacaoTcraeCar())) {
            this.facesUtil.addWarningMessage(null, "Só é possível editar um TCRAE com a situação Pendente. Verifique a situação do seu TCRAE e em caso de dúvidas entre em contato com ÓRGÃO AMBIENTAL.");
            return null;
        }

        if (SituacaoProcesso.ATIVO.equals(model.getCar().getSituacaoProcesso())) {

            if (!SituacaoCar.EM_RETIFICACAO.equals(model.getCar().getSituacaoCar()) && !model.getCar().isEmRetificacao()) {

                if (model.getCar().getAbertoRetificacao() == null || !model.getCar().getAbertoRetificacao()) {

                    if (!SituacaoCar.PENDENTE.equals(model.getCar().getSituacaoCar())) {
                        facesUtil.addWarningMessage(null, "Não é possível editar um TCRAE vinculado a um CAR que está em análise técnica por parte do ÓRGÃO AMBIENTAL.");
                        return null;
                    }
                }
            }
        }
        try {
            populaTcraeCarCompensacao();
            populaListaProcessoAdministrativoDocumentosCAR();
            setupEdicaoTCRAE();
        } catch (Exception e) {
            throw new SGIWarnException(e.getMessage());
        }
        beginConversation();
        return "/car/tcrae/edit?faces-redirect=true";
    }

    private boolean carInvalido() {
        boolean invalido = false;
        if (SituacaoCar.SUSPENSO.equals(model.getCar().getSituacaoCar())) {
            facesUtil.addWarningMessage(null, "Não é possível realizar esta operação enquanto o" +
                    " CAR estiver na situação SUSPENSO. Para reativar o CAR, acesse o menu Inscrições > Meus Imóveis Inscritos na opção imprimir solicite o Boleto de Reativação.");
            invalido = true;
        }

        if (SituacaoCar.CANCELADO.equals(model.getCar().getSituacaoCar())) {
            facesUtil.addWarningMessage(null, "Não é possível realizar esta operação enquanto o CAR estiver na situação CANCELADO. ");
            invalido = true;
        }
        return invalido;
    }

    private void setupEdicaoTCRAE() throws Exception {
        List<CarAreaImovelTcrae> carAreaImovelTcraeList = tcraeCarBO.findGeoCarmsAreaTCRAE(model);
        if (CollectionUtils.isNotEmpty(carAreaImovelTcraeList)) {
            model.setCarAreaImovelTcrae(carAreaImovelTcraeList.get(0));
            model.getCarAreaImovelTcrae().setGeometry(new GeoUtil().getGeometry(carAreaImovelTcraeList.get(0).getWkt()));
            model.getCarAreaImovelTcrae().setProjecao(Integer.valueOf(model.getCar().getProjecaoGeorreferenciamento().getCodigo()));
            AreaImovel areaImovelTcrae = new AreaImovel();
            areaImovelTcrae.setCAR(model.getCar());
            areaImovelTcrae.setArea(model.getArea());
            areaImovelTcrae.setClasse(ClasseAreaImovel.findByCodigo(model.getCarAreaImovelTcrae().getClasse()));
            if(model.getCar().getProjecaoGeorreferenciamento().getCodigo().equals(SIRGAS_21S)
                    || model.getCar().getProjecaoGeorreferenciamento().getCodigo().equals(SIRGAS_22S)){
                areaImovelTcrae.setGeometry(tcraeCarBO.convertWKT(model.getCarAreaImovelTcrae()).getWkt());
            }else{
                areaImovelTcrae.setGeometry(new GeoUtil().getGeometry(model.getCarAreaImovelTcrae().getWkt()).toText());
            }
//            feicoes.put(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE, areaImovelTcrae);
            validaSobreposicoesCRAEBO.setFeicoesShape(feicoes);
            setupBiomaPantanalCerradoTcrae();
            listContasCorrenteComSaldoAtualTCRAE = carBO.getAllContasCorrenteComSaldoAtualTCRAE(model);
        }
    }

    private void setupBiomaPantanalCerradoTcrae() {
        for(ContaCorrenteCompensacao contaCorrenteCompensacao : model.getContaCorrenteCompensacoes()){
            if(contaCorrenteCompensacao.getAtivo().equals(true)
                    && contaCorrenteCompensacao.getBioma().getNome().equals(biomaBO.getBiomaPantanal().getNome())){
                biomaTCRAE = biomaBO.getBiomaPantanal();
                return;
            }
        }
        biomaTCRAE = biomaBO.getBiomaCerrado();
    }

    public String viewPedidosCompensacao() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        } else {
            isCompensacoes = true;
            beginConversation();
            return "solicitacoescompensacoes?faces-redirect=true";
        }
    }

    public String viewPedidosTransferencia() {
        if (model == null || !model.isPersistent()) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        } else {
            isCompensacoes = false;
            beginConversation();
            return "solicitacoestransferencias?faces-redirect=true";
        }
    }

    @Override
    public List<TcraeCar> getList() {
        List<TcraeCar> listCraeCar = new ArrayList<>();
        try {
            listCraeCar = tcraeCarBO.findlistTcraeCar(security.getLoggedIn());

        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return listCraeCar;
    }

    public List<CAR> searchCARTCRAE(String numero) {
        List<CAR> listCarSearch = new ArrayList<>();
        List<CAR> listCarEncontrados = tcraeCarBO.findAllByNumeroAndRequerenteOrProcurador(numero.toUpperCase(), security.getLoggedIn());
        if ((numero.trim()).isEmpty() || !numero.toUpperCase().startsWith("CARMS")) {
            facesUtil.addErrorMessage(null, "Número do CAR inválido ou incompleto! ex: CARMS0000001");

        } else if (CollectionUtils.isEmpty(listCarEncontrados)) {
            facesUtil.addWarningMessage(null, "Este CAR não existe ou você não está identificado como Procurador ou " +
                    "Requerente do CAR informado!");

        } else {
            for (CAR carEncontrado : listCarEncontrados) {
                if (EnumSet.of(SituacaoCar.INSCRITO, SituacaoCar.APROVADO, SituacaoCar.PENDENTE).contains(carEncontrado.getSituacaoCar())
                        && carEncontrado.getAtivo() != null && carEncontrado.getAtivo()) {
                    listCarSearch.add(carEncontrado);
                    break;
                }
            }
            if (CollectionUtils.isEmpty(listCarSearch)){
                facesUtil.addWarningMessage(null, "Não é possível solicitar TCRAE para CARs Cancelados, Excluídos, Incompletos, Em Retificação, " +
                        "Em Processamento, Irregulares e Suspensos. Verifique a situação do CAR informado.");
            }
        }

        return listCarSearch;
    }

    public void handleSelectCARTCRAE(SelectEvent event) {
        if (event.getObject() != null && (event.getObject()).equals(car)) {
            setupDadosCARTCRAE();
        } else {
            limparCarTcrae();
            facesUtil.addErrorMessage(null, "Não foi possível associar o CAR ao TCRAE.");
        }
    }

    private void setupDadosCARTCRAE() {
        if(ObjectUtil.allNotNull(car)) {
            this.getModel().setCar(car);
        } else {
            facesUtil.addWarningMessage(null, "CAR não encontrado.");
        }
    }

    private void limparCarTcrae() {
        car = null;
        numeroCAR = null;
    }

    public DefaultStreamedContent getMapaCompletoDoImovel() {
        try {
            CAR2ShapeFileUtil car2ShapeFileUtil = new CAR2ShapeFileUtil(model.getCar(), pathTemp);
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

    public void imprimeRelatorioTransacaoTCRAE(MovimentacaoCompensacao movimentacaoCompensacao) {
        try {
            movimentacaoCompensacao.setTransacaoMovimentacaoCompensacao(geraNumeroQrCodeTransacaoMovimentacaoCompensacao(
                    movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao(),
                    TipoRelatorio.TERMO_COMPENSACAO_RL));
            this.downloadTermoDeCompensacaoDeReservaLegal.realizarDownloadTermoDeCompensacaoDeReservaLegal(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getCodigoSeguranca(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());
        } catch(IOException | TermoDeCompensacaoDeReservaLegalException e){
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Não foi possível realizar o download do termo de compensação. Caso o erro persista entre em contato com o nosso suporte");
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

    public void imprimirTermoCompromissoInstituicaoCota() {
        if(!SituacaoTcraeCar.SUSPENSO.CANCELADO.EXCLUIDO.RECUSADO.equals(tcraeCarCompensacao.getSituacaoTcraeCar())) {
            try {

                geraCodigodeSegurancaTermo();
                iDownloadTcraeCar.realizarDownloadTermoCompromissoTcrae(TipoRelatorio.TERMO_COMPROMISSO_INSTITUICAO_DE_COTAS_DE_RESERVA_AMBIENTAL_ESTADUAL,tcraeCarCompensacao.getNumeroRelatorio(),tcraeCarCompensacao.getCodigoSeguranca(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());

            } catch (RelatorioTcraeWrapperException | IOException e) {
                log.error(e.getMessage(), e);
                facesUtil.addErrorMessage(null, "Não foi possível realizar o download do Termo de Compromisso de Instituição de Cota. Caso o erro persista entre em contato com o nosso suporte");
            }
        }else{
            facesUtil.addInfoMessage(null, " Não é possível emitir Termo de Compromisso de Instituição de Cotas para o TCRAE nesta situação");
        }
    }

    public void imprimirTcrae() {
        try {
            geraCodigodeSegurancaTitulo();
            iDownloadTcraeCar.realizarDownloadTermoCompromissoTcrae(TipoRelatorio.TITULO_COTAS_RESERVA_AMBIENTAL_ESTADUAL,model.getNumeroRelatorio(),model.getCodigoSeguranca(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());
        } catch (RelatorioTcraeWrapperException | IOException e) {
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
        }
    }

    public void geraCodigodeSegurancaTitulo(){
        model.setCodigoSeguranca(geraNumeroQrCodeTCRAECar(TipoRelatorio.TITULO_COTAS_RESERVA_AMBIENTAL_ESTADUAL));
    }

    public void geraCodigodeSegurancaTermo(){
        tcraeCarCompensacao.setCodigoSeguranca(geraNumeroQrCodeTCRAECar(TipoRelatorio.TERMO_COMPROMISSO_INSTITUICAO_DE_COTAS_DE_RESERVA_AMBIENTAL_ESTADUAL));
    }

    private boolean verificasePossuiCompensacaoUC() {
        return carBO.verificasePossuiCompensacaoUC(model.getCar());
    }



    private String generateSecurityCodTituloCotas() {
        SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
        model.getCar().setCodSegurancaTitulo(securityCodeCarUtil.geraCodigoSeguranca(model.getId()));
        carBO.save(model.getCar());
        return model.getCar().getCodSegurancaTitulo();
    }

    private void geraNumeroQRCode(CAR model) {
        if (model.getCodigoSeguranca() != null) {
            carBO.geraCodigoSeguranca(model);
        }
    }

    public Integer getNumeroTermoTcrae(MovimentacaoCompensacao movimentacaoCompensacao) {
        if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getNumeroRelatorio() == null) {
            movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setNumeroRelatorio(carBO.getNumeroTermoTcrae(movimentacaoCompensacao));
        }
        return movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getNumeroRelatorio();
    }

    private String generateSecurityCodMovimentacao(MovimentacaoCompensacao transacao) {
        SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
        transacao.setCodigoSeguranca(securityCodeCarUtil.geraCodigoSeguranca(transacao.getId()));
        carBO.updateMovimentacao(transacao);
        return transacao.getCodigoSeguranca();
    }

    public void populaTcraeCarCompensacao(){
        tcraeCarCompensacao = carBO.buscaTcraeCar(model);
        if(tcraeCarCompensacao != null && tcraeCarCompensacao.getRequerentePrincipal() != null ) {
            requerentePrincipal = tcraeCarCompensacao.getRequerentePrincipal();
        }

    }

    public List<MovimentacaoCompensacao> getListMovimentacoesTCRAE() {
        return carBO.getAllMovimentacoesTCRAE(model);
    }

    public List<ContaCorrenteCompensacao> getListContasCorrenteComSaldoAtualTCRAE() {
        return listContasCorrenteComSaldoAtualTCRAE;
    }

    public void populaMovimentacoesTCRAE(MovimentacaoCompensacao movimentacaoCompensacao) {
        this.transacaoMovimentacaoCompensacao = movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao();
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

    public void uploadITR(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.model != null) {
                String path = uploadMB.doUpload(event);
                model.setCaminhoCertidaoITR(path);
            }
        }
    }

    public boolean renderSolicitacaoDeTCRAEBySituacoesCarAndTCRAE(){
        return tcraeCarCompensacao!=null && !SituacaoCar.APROVADO.equals(model.getCar().getSituacaoCar())
                && SituacaoTcraeCar.PENDENTE.equals(tcraeCarCompensacao.getSituacaoTcraeCar());
    }

    public void salvarBooleanoMostrarSaldoCar(){
        try {
            carBO.save(model.getCar());
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    public List<MovimentacaoCompensacao> getListMovimentacoesByCarDoacaoPendenteAguardandoAprovacaoECancelado() {
        List<MovimentacaoCompensacao> movimentacoes = carBO.getCarPossuiMovimentacoesDoadorTCRAE(model);

        for(MovimentacaoCompensacao movimentacaoCompensacao : movimentacoes){
            if(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() != null) {
                solicitacaoCancelamentoTCRAE = carBO.findSolicitacaoCancelamentoByTransacao(movimentacaoCompensacao);
                if(solicitacaoCancelamentoTCRAE != null){
                    movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setSolicitacaoCancelamentoTCRAE(solicitacaoCancelamentoTCRAE);
                }
            }
        }

        return movimentacoes;
    }

    public void aceitarTransacaoTCRAE(MovimentacaoCompensacao movimentacaoCompensacao){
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
        }  catch (FalhaEnvioEmailException e) {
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

    public boolean transacaoAtualNaoEhPendente(MovimentacaoCompensacao movimentacaoCompensacao){
        if(!SituacaoMovimentoCompensacao.PENDENTE.equals(movimentacaoCompensacao.getSituacaoMovimentoCompensacao())){
            return true;
        }
        return false;
    }

    public void recusarTransacaoTCRAE() {
        if (motivoRecusaTransacaoTCRAE == null || motivoRecusaTransacaoTCRAE.trim().isEmpty()) {
            facesUtil.addErrorMessage("msgRecusaTransacao", "Motivo Recusa - Preenchimento Obrigatório.");
            return;
        }
        try {
            CompensacaoTCRAEWrapper compensacaoTCRAEWrapper = new CompensacaoTCRAEWrapper(
                    AcaoTransacaoCompensacaoTCRAE.RECUSAR,
                    security.getLoggedIn(),
                    this.motivoRecusaTransacaoTCRAE,
                    movimentacaoCompensacaoTcrae);
            carBO.aceitarRecusarMovimentacoesCompensacaoTCRAE(compensacaoTCRAEWrapper);
            facesUtil.addInfoMessage(null, "Transação recusada com sucesso!");
            carBO.enviaEmailAceiteRecusaCompensacaoTCRAE(movimentacaoCompensacaoTcrae, "car/templates/recusapedidocompensacao.html");
            limpaDadosTCRAE();
        }  catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        }  catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    public void visualizarSolicitacaoCompensacaoBeneficiario(MovimentacaoCompensacao movimentacaoCompensacao) {
        try {
            if(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() == null){
                facesUtil.addWarningMessage(null, "Esta movimentação não possui transação associada!");
                return;
            }
            imprimirSolicitacaoCompensacaoBeneficiario(movimentacaoCompensacao);

        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
        }
    }

    public void imprimirSolicitacaoCompensacaoBeneficiario(MovimentacaoCompensacao movimentacaoCompensacao) {
        try {
            movimentacaoCompensacao  = geraNumeroQrCodeMovimentacaoCompensacao(movimentacaoCompensacao,
                    TipoRelatorio.TERMO_SOLICITACAO_COMPENSACAO_RL); // gerar codigo de segurança

            this.downloadTermoDeSolicitacaoCompensacaoDeReservaLegal.realizarDownloadTermoDeSolicitacaoCompensacaoDeReservaLegal(movimentacaoCompensacao.getCodigoSeguranca(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance());

        } catch(IOException | TermoDeSolicitacaoCompensacaoDeReservaLegalException e) {
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Não foi possível realizar o download do termo de solicitação de compensação. Caso o erro persista entre em contato com o nosso suporte");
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

    private void limpaDadosTCRAE() {
        this.movimentacaoCompensacaoTcrae = null;
        motivoRecusaTransacaoTCRAE = null;
    }

    public void processaGeorreferenciamento() throws Exception {
        if(model.getCar() == null) {
            facesUtil.addWarningMessage(null, "Informe o Número do CAR na aba Dados Gerais.");
            return;
        }
        if(model.getArquivoGeorreferenciamento() ==  null){
            facesUtil.addWarningMessage(null, "Não foi possível carregar seu arquivo shape, ele pode ter sido substituído" +
                                                  " e não ter sido processado. É necessário anexá-lo novamente antes de um novo processamento.");
            return;
        }
        if (!validaZipEProjecao()) {
            return;
        }
        try {
            validaConclusaoTCRAEAndPassivoReservaLegal(model.getCar());

            tcraeCarBO.preProcessamentoArquivoGeorreferenciamento(model);

            feicoes = tcraeCarBO.processaArquivoGeorreferenciamento(model);

            feicoesShapeMatriculasIntersectcomCrae =
                    tcraeCarBO.verificaSobreposicaoAreaTcraeEMatriculasIndividualizada(feicoes, model.getCar(),model.getProjecaoGeorreferenciamento());

            contaCorrenteCompensacoesCrae.clear();

            armazenaRegimeDeUsoTcraeCar(model ,feicoes,model.getProjecaoGeorreferenciamento());

            biomaTCRAE = new Bioma();

//            listContasCorrenteComSaldoAtualTCRAE = contaCorrenteTCRAEBO.montaContaCorrenteCrae(feicoes.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE), model);

            facesUtil.addInfoMessage(null, "O arquivo do projeto foi processado com sucesso.");

            if(ObjectUtil.allNotNull(feicoes)){
                terminouProcessamento = true;
            }

        }catch (SGIErrorException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        } catch (SGIException e) {
            facesUtil.addMessage(e, System.getProperty("line.separator"));
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    @Override
    public String save() {
        try {
            if(ObjectUtil.allNotNull(model, feicoes)){

                if(!validaCamposObrigatoriosTCRAE()) {
                    return null;
                }

                validaTemporariedadeTcrae();

                validaDocumentoNumeroMatriculaTcrae(model.getCar());

                verificaEtapaCarESituacaoTcrae();

                criaContaCorrenteTCRAE(model, feicoes);

                if (terminouProcessamento) {
                    validaSobreposicoesCRAEBO.validaNumeroMatriculaCar(feicoesShapeMatriculasIntersectcomCrae, model);
                }

                preparaTcraeCar();

                tcraeCarBO.saveTcrae(model);

                tcraeCarBO.insereAreaImovelGIS(model, feicoes, model.getProjecaoGeorreferenciamento());
                return viewDefaultRedirectMessageSave("A solicitação do Título de Cotas de Reserva Ambiental Estadual foi salva com sucesso!");
            }
        } catch (SGIErrorException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao salvar solicitação de tcrae.");
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addWarningMessage(null, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado ao salvar solicitação de tcrae.");
        }
      return null;
    }

    private void criaContaCorrenteTCRAE(TcraeCar model, Map<ClasseAreaImovel, AreaImovel> feicoes) throws Exception {
        try {
            if(getContemBiomaPantanalRenderer() && !contaCorrenteCompensacoesCrae.isEmpty()) {
               tcraeCarBO.saveContaCorrenteComPantanalCerrado(contaCorrenteCompensacoesCrae, model);
            }else{
                tcraeCarBO.criaContasCorrenteTcrae(feicoes, model);
            }
        } catch (Exception e) {
            throw e;
        }
    }


    private void validaTemporariedadeTcrae() throws Exception{
        if(model.getArquivoGeorreferenciamento() != null
                && model.getTemporariedadeTCRAE() == null){
            throw new SGIWarnException("Prazo de Vigência - Preenchimento Obrigatório.");
        }

        if(TipoTemporariedadeTCRAE.TEMPORARIA.equals(model.getTemporariedadeTCRAE())){
            validaPrazoVigencia(model.getPrazoVigenciaTCRAE());
        }

    }

    public void validaDocumentoNumeroMatriculaTcrae(CAR car) {
         tcraeCarBO.validaDocumentoNumeroMatriculaClasse145(car);
    }

    private void verificaEtapaCarESituacaoTcrae() {
        if(SituacaoProcesso.ATIVO.equals(model.getCar().getSituacaoProcesso()) &&
                SituacaoCar.INSCRITO.equals(model.getCar().getSituacaoCar())){
            throw new SGIWarnException("Não é possível criar/editar um TCRAE enquanto o CAR está sendo analisado pelo " +
                    "Técnico do ÓRGÃO AMBIENTAL. Solicite a retificação do CAR ao técnico responsável.");
        }

        List<TcraeCar> tcraeCars = tcraeCarBO.findAllTcraeCarAndSituacao(model.getCar(),
                EnumSet.of(SituacaoTcraeCar.AGUARDANDODOCUMENTACAO, SituacaoTcraeCar.DOCUMENTACAORESPONDIDA));

        if (CollectionUtils.isNotEmpty(tcraeCars)) {
            throw new SGIWarnException("Não é possível solicitar um novo TCRAE devido a existência de um TCRAE na " +
                    "situação Aguardando Documentação ou Documentação Respondida. Finalize a regularização do TCRAE " +
                    "já existente antes de solicitar um Novo.");
        }

    //Esse método foi comentado para verificação com o Rayner quando ele voltar de férias
//        if (SituacaoProcesso.ATIVO.equals(model.getCar().getSituacaoProcesso())) {
//
//            if (!SituacaoCar.EM_RETIFICACAO.equals(model.getCar().getSituacaoCar()) && !model.getCar().isEmRetificacao()) {
//
//                if (model.getCar().getAbertoRetificacao() == null || !model.getCar().getAbertoRetificacao()) {
//
//                    if (!SituacaoCar.PENDENTE.equals(model.getCar().getSituacaoCar())) {
//                        throw new SGIWarnException("N?o ? poss?vel solicitar um novo TCRAE devido a exist?ncia de um TCRAE na situa??o " +
//                                "Aguardando Documenta??o ou Documenta??o Respondida. Finalize a regulariza??o do TCRAE j? existente antes de solicitar um Novo.");
//
//                    }
//                }
//            }
//        }
    }

    private String viewDefaultRedirectMessageSave(String message) {
        endConversation();
        return facesUtil.redirectToPageWithMessage("default?faces-redirect=true", message, SGIException.Level.INFO);
    }

    private void preparaTcraeCar() {
        if(!model.isPersistent()) {
            carBO.geraNumeroRelatorioTcrae(model);
            model.setSituacaoTcraeCar(SituacaoTcraeCar.PENDENTE);
            model.setDataCriacao(new Date());
        }
    }

    private void armazenaRegimeDeUsoTcraeCar(TcraeCar tcraeCar, Map<ClasseAreaImovel, AreaImovel> feicoes, Projecao projecao) throws Exception {
        tcraeCarBO.armazenaRegimeDeUsoTcraeCar(tcraeCar,feicoes,projecao);
        setTemporariedadeCRAECAR(tcraeCar.getTemporariedadeTCRAE());
    }

    private boolean validaZipEProjecao() {
        validacaoUtil.assertRequired(model.getArquivoGeorreferenciamento(), "Arquivo do Projeto (.zip) - Preenchimento obrigatório.")
                .assertRequired(model.getProjecaoGeorreferenciamento(), "Projeção - Preenchimento obrigatório.");

        if (!validacaoUtil.isValid()) {
            return false;
        }
        return true;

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

    public boolean isShapeProcessado() {
        if (model == null) {
            return false;
        }

        if (!model.isPersistent()) {
            return !StringUtils.isEmpty(model.getArquivoGeorreferenciamento()) && terminouProcessamento;
        }

        return ObjectUtil.allNotNull(model.getArquivoGeorreferenciamento(), model);
    }

    public void changeListenerTipoTemporariedade(ValueChangeEvent event) throws SGIException {
        Object tipoSelecionado = (TipoTemporariedadeTCRAE) event.getNewValue();
        if (validaSeExisteMovimentacoesAtiva()) {
            throw new SGIWarnException("Não é possível alterar a temporariedade e/ou" +
                    " prazo de vigência do Título de Cotas de Reserva Ambiental Estadual pois já existem compensação(s) associadas a esse título.");
        }

        if (!(tipoSelecionado instanceof TipoTemporariedadeTCRAE)) {
            return;
        }

        model.setTemporariedadeTCRAE((TipoTemporariedadeTCRAE)event.getOldValue());

        TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE = (TipoTemporariedadeTCRAE) tipoSelecionado;
        if (tipoTemporariedadeTCRAE != null && tipoTemporariedadeTCRAE.equals(TipoTemporariedadeTCRAE.PERPETUA)) {
            model.setPrazoVigenciaTCRAE(null);
            model.getCar().setPrazoVigenciaTCRAE(null);
        }

        model.setTemporariedadeTCRAE(tipoTemporariedadeTCRAE);
        model.getCar().setTemporariedadeTCRAE(tipoTemporariedadeTCRAE);
    }

    public boolean validaTeporariedadeDeCompensacoes() {
        return tcraeCarBO.validaTeporariedadeDeCompensacoes(model);
    }

    public boolean validaSeExisteMovimentacoesAtiva() {
        if (tcraeCarBO.possuiMovimentacoesAtivasDeCRAE(model)) {
            return true;
        }
        return false;
    }

    public Boolean getPossuiContaCorrenteCompensacaoCRAE() {
        return carBO.possuiContaCorrenteCompensacaoCRAE(model.getCar());
    }

    public Boolean getContemBiomaPantanalRenderer() throws Exception {
        return getBiomas().contains("Pantanal/Cerrado");
    }

    public String getBiomas() {
        StringBuffer biomas = new StringBuffer();
        try {
//            if (feicoes.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE) != null
//                    && ObjectUtil.allNotNull(feicoes.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE).getGeometry(), model)) {
//                List<br.gov.ms.imasul.siriema.domain.Bioma> listBiomas =
//                        tcraeCarBO.getTcraeBiomas(feicoes.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE).getGeometry(),
//                                model.getProjecaoGeorreferenciamento());
//                if (CollectionUtils.isNotEmpty(listBiomas)) {
//                    int index = listBiomas.size() - 1;
//                    for (int i = 0; i <= index; i++) {
//                        if (listBiomas.get(i).getCdLegenda().equalsIgnoreCase(biomaBO.getBiomaCerrado().getNome())) {
//                            biomas.append("Cerrado");
//                        } else if (listBiomas.get(i).getCdLegenda().equalsIgnoreCase(biomaBO.getBiomaPantanal().getNome())) {
//                            biomas.append("Pantanal/Cerrado");
//                        } else if (listBiomas.get(i).getCdLegenda().equalsIgnoreCase(biomaBO.getBiomaMataAtlantica().getNome())) {
//                            biomas.append("Mata Atlântica");
//                        }
//                        if (i < index) {
//                            biomas.append(", ");
//                        }
//                    }
//                    if (biomas.toString().isEmpty()) {
//                        return "--";
//                    } else {
//                        return biomas.toString();
//                    }
//                }
//            }
        }catch (Exception e){
            return "--";
        }
        return "--";
    }

    public void changeBiomaPantanal(ValueChangeEvent event) throws Exception {
        Bioma tipoSelecionado = (Bioma) event.getNewValue();
        AreaImovel areaImovel = null; //feicoes.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE);
        Map<Bioma, Double> biomasImoveis = contaCorrenteTCRAEBO.calculaAreaPorBiomas(areaImovel, model.getProjecaoGeorreferenciamento());

        if(!(tipoSelecionado instanceof Bioma)){
            return;
        }

        if(validaSeExisteMovimentacoesAtiva()) {
            this.facesUtil.addWarningMessage(null, "Não é possível alterar o bioma, pois existem movimentações ativas.");
            return;
        }
        if (!model.isPersistent()){
            if (biomaBO.getBiomaCerrado().getNome().equals(tipoSelecionado.getNome())) {
                construirListaDeSaldoCompensacaoCraePorBioma(biomasImoveis, tipoSelecionado);

            }
            if (biomaBO.getBiomaPantanal().getNome().equals(tipoSelecionado.getNome())) {
                contaCorrenteCompensacoesCrae.clear();
            }
        } else if ((model.getContaCorrenteCompensacoes().size() > 1
                && biomaBO.getBiomaCerrado().equals(tipoSelecionado))
                && getContemBiomaPantanalRenderer()) {

                contaCorrenteCompensacoesCrae.clear();
                setaBiomas(tipoSelecionado, areaImovel);

        }else if (model.getContaCorrenteCompensacoes().size() == 1){

                setaBiomas(tipoSelecionado, areaImovel);

        }

        biomaTCRAE = tipoSelecionado;
    }

    private void setaBiomas(Bioma tipoSelecionado, AreaImovel areaImovel) throws Exception {
        List<ContaCorrenteCompensacao> correnteCompensacaoes = contaCorrenteTCRAEBO.montaContaCorrenteCrae(areaImovel, model);
        List<ContaCorrenteCompensacao> correnteCompensacaoesAtualizado = atualizaContaCorrentePantanalCerrado(correnteCompensacaoes,
                tipoSelecionado);
        if (CollectionUtils.isNotEmpty(correnteCompensacaoesAtualizado)) {
            for (ContaCorrenteCompensacao conta : correnteCompensacaoesAtualizado) {
                conta.setCar(model.getCar());
                conta.setTcraeCar(model);
                conta.setTipoAlternativaCompensacaoCar(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
            }
            contaCorrenteCompensacoesCrae.addAll(correnteCompensacaoesAtualizado);
        }
    }

    private List<ContaCorrenteCompensacao> atualizaContaCorrentePantanalCerrado(List<ContaCorrenteCompensacao> contas, Bioma bioma) throws Exception {
        ContaCorrenteCompensacao contaCerrado = null;
        ContaCorrenteCompensacao contaPantanal = null;
        ContaCorrenteCompensacao contaMataAltantica = null;

        for(ContaCorrenteCompensacao conta : contas){
            if (biomaBO.getBiomaCerrado().equals(conta.getBioma())) {
                contaCerrado = conta;
            } else if (biomaBO.getBiomaPantanal().equals(conta.getBioma())) {
                contaPantanal = conta;
            } else if (biomaBO.getBiomaMataAtlantica().equals(conta.getBioma())){
                contaMataAltantica = conta;
            }
        }
        if (ObjectUtil.allNotNull(contaCerrado, contaPantanal) && biomaBO.getBiomaCerrado().equals(bioma)) {
            contas.clear();
            Double saldoPantanal = contaPantanal.getSaldo();
            Double saldoCerrado = contaCerrado.getSaldo();
            contaCerrado.setSaldo(contaCerrado.getSaldo() + contaPantanal.getSaldo());
            contaCerrado.setAtivo(verificaBiomaContaIgualBiomaSelecionado(contaCerrado.getBioma(), bioma));

                if (contaCerrado.getSaldo() > 0) {
                    contaCerrado.setSaldoAnterior(saldoCerrado);
                }
                contas.add(contaCerrado);

                contaPantanal.setSaldo(0D);
                contaPantanal.setSaldoAnterior(saldoPantanal);
                contaPantanal.setAtivo(verificaBiomaContaIgualBiomaSelecionado(contaPantanal.getBioma(), bioma));
                contas.add(contaPantanal);

            }
            if (ObjectUtil.allNotNull(contaCerrado, contaPantanal) && biomaBO.getBiomaPantanal().equals(bioma)) {
                contas.clear();
                Double saldoPantanal = contaPantanal.getSaldo();
                Double saldoCerrado = contaCerrado.getSaldo();

                if (contaCerrado.getSaldoAnterior() != null) {
                    contaCerrado.setSaldo(contaCerrado.getSaldoAnterior());
                    contaCerrado.setAtivo(true);
                } else {
                    contaCerrado.setSaldo(0D);
                    contaCerrado.setAtivo(false);
                }
                contaCerrado.setSaldoAnterior(0D);
                contas.add(contaCerrado);

                contaPantanal.setSaldo(contaPantanal.getSaldoAnterior());
                contaPantanal.setSaldoAnterior(0D);
                contaPantanal.setAtivo(true);
                contas.add(contaPantanal);

            } else if (contaCerrado == null
                    && contaPantanal != null
                    && biomaBO.getBiomaCerrado().equals(bioma)) {
                contas.clear();
                ContaCorrenteCompensacao contaCorrenteCerrado = new ContaCorrenteCompensacao();
                contaCorrenteCerrado.setBioma(biomaBO.getBiomaCerrado());
                contaCorrenteCerrado.setSaldo(contaPantanal.getSaldo());
                contaCorrenteCerrado.setAtivo(true);
                contas.add(contaCorrenteCerrado);

                contaPantanal.setAtivo(false);
                contaPantanal.setSaldoAnterior(contaPantanal.getSaldo());
                contaPantanal.setSaldo(0D);
                contas.add(contaPantanal);
            } if (contaMataAltantica != null) {
                contas.add(contaMataAltantica);
            }

        return contas;
    }

    private boolean verificaBiomaContaIgualBiomaSelecionado(Bioma biomaConta, Bioma biomaSelecionado){
        return biomaSelecionado.equals(biomaConta);
    }

    public void construirListaDeSaldoCompensacaoCraePorBioma(Map<Bioma, Double> biomasImoveis, Bioma tipoSelecionado) {
        ContaCorrenteCompensacao contaCorrenteCompensacao = new ContaCorrenteCompensacao();
        contaCorrenteCompensacoesCrae.clear();

        List<ContaCorrenteCompensacao> contasCorrenteCrae = preencheContaCorrenteCompensacao(biomasImoveis, tipoSelecionado);

        for(ContaCorrenteCompensacao conta : contasCorrenteCrae) {
            conta.setCar(model.getCar());
            conta.setTcraeCar(model);
            conta.setTipoAlternativaCompensacaoCar(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
        }
        contaCorrenteCompensacoesCrae.addAll(contasCorrenteCrae);
    }

    private List<ContaCorrenteCompensacao> preencheContaCorrenteCompensacao(Map<Bioma, Double> biomasImoveis, Bioma tipoSelecionado) {
        Double saldoPantanal = 0D, saldoPantanalAnterior = 0D,  saldoCerradoAnterior = 0D;
        ContaCorrenteCompensacao contaCorrente = null;
        List<ContaCorrenteCompensacao> contas = new ArrayList<>();

        for(Map.Entry<Bioma, Double> entry: biomasImoveis.entrySet()) {
            Bioma bioma = entry.getKey();
            Double saldo = entry.getValue();

            if(biomaBO.getBiomaMataAtlantica().getNome().equals(bioma.getNome())) {
                contaCorrente = new ContaCorrenteCompensacao();
                contaCorrente.setBioma(bioma);
                contaCorrente.setSaldo(saldo);
                contaCorrente.setAtivo(true);
                contas.add(contaCorrente);
            } else if (biomaBO.getBiomaPantanal().getNome().equals(bioma.getNome())) {
                saldoPantanal += saldo;
                saldoPantanalAnterior += saldo;

                if(tipoSelecionado.getNome().equals(biomaBO.getBiomaCerrado().getNome())) {
                    /*o tipo seleciona na tela é "Cerrado" e não se encontra na lista de biomas: Então criar uma conta
                    corrente com biomaCerrado*/
                    if (!biomasImoveis.containsKey(biomaBO.getBiomaCerrado())){
                        ContaCorrenteCompensacao contaCorrenteCerrado = buildContaCorrenteCerrado(saldoPantanal);
                        contas.add(contaCorrenteCerrado);
                    } else {
                        double saldoCerrado = biomasImoveis.get(biomaBO.getBiomaCerrado());
                        biomasImoveis.put(biomaBO.getBiomaCerrado(), (saldoCerrado + saldoPantanal));
                    }/*Cria-se uma conta corrente de Pantanal com ativo = false. pq foi colocado o saldo na CC de Cerrado*/
                    ContaCorrenteCompensacao contaCorrentePantanal = buildContaCorrentePantanalComAtivoFalso(saldoPantanalAnterior, bioma);
                    contas.add(contaCorrentePantanal);

                }else {
                    saldoCerradoAnterior = biomasImoveis.get(biomaBO.getBiomaCerrado());
                    contaCorrente = new ContaCorrenteCompensacao();
                    contaCorrente.setBioma(bioma);
                    contaCorrente.setSaldo(saldoPantanal);
                    contaCorrente.setSaldoAnterior(saldoCerradoAnterior);
                    contaCorrente.setAtivo(true);
                    contas.add(contaCorrente);
                }

            }else if (bioma.getNome().equals(biomaBO.getBiomaCerrado().getNome())) {
                saldoPantanalAnterior += biomasImoveis.get(biomaBO.getBiomaPantanal());
                if (tipoSelecionado.getNome().equals(biomaBO.getBiomaCerrado().getNome())) {
                    saldo += saldoPantanalAnterior;
                    biomasImoveis.put(biomaBO.getBiomaPantanal(), 0D);
                }
                saldoCerradoAnterior = biomasImoveis.get(biomaBO.getBiomaCerrado());
                contaCorrente = new ContaCorrenteCompensacao();
                contaCorrente.setBioma(bioma);
                contaCorrente.setSaldo(saldo);
                contaCorrente.setSaldoAnterior(saldoCerradoAnterior);
                contaCorrente.setAtivo(true);
                contas.add(contaCorrente);

            }
        }
        return contas;
    }

    private ContaCorrenteCompensacao buildContaCorrenteCerrado(Double saldoPantanal) {
        ContaCorrenteCompensacao contaCorrenteCerrado = new ContaCorrenteCompensacao();
        contaCorrenteCerrado.setBioma(biomaBO.getBiomaCerrado());
        contaCorrenteCerrado.setSaldo(saldoPantanal);
        contaCorrenteCerrado.setAtivo(true);
        return contaCorrenteCerrado;
    }

    private ContaCorrenteCompensacao buildContaCorrentePantanalComAtivoFalso(Double saldoPantanalAnterior, Bioma bioma) {
        ContaCorrenteCompensacao contaCorrentePantanal = new ContaCorrenteCompensacao();
        contaCorrentePantanal.setBioma(bioma);
        contaCorrentePantanal.setSaldo(0D);
        contaCorrentePantanal.setSaldoAnterior(saldoPantanalAnterior);
        contaCorrentePantanal.setAtivo(false);
        return contaCorrentePantanal;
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

    public Imovel getImovel() {
        return model.getCar().getImovel();
    }

    public void changeBiomaPantanal(){
        if(validaSeExisteMovimentacoesAtiva()){
            refreshTemporariedadeModelTCRAE();
            RequestContext.getCurrentInstance().update(":principal:tabView:panelGridTemporariedadeTCRAE");
            return;
        }
    }

    public void refreshTemporariedadeModelTCRAE() {
        model.setCar(carBO.refreshModelTemporariedadeCRAR(model.getCar()));
    }

    public List<Bioma> getBiomasTCRAE() {
        if(ObjectUtil.allNotNull(model, model.getCar(), model.getCar().getImovel(), model.getCar().getImovel().getImovelBiomas())){
            List<ImovelBioma> imovelBiomas = model.getCar().getImovel().getImovelBiomas();
            for (ImovelBioma imovelBioma : imovelBiomas) {
                if(getBiomaPantanal().equals(imovelBioma.getBioma())){
                    biomasTCRAE = new ArrayList<>();
                    biomasTCRAE.add(biomaBO.getBiomaPantanal());
                    biomasTCRAE.add(biomaBO.getBiomaCerrado());
                    break;
                }
            }
        } else {
            List<Bioma> biomas = carBO.buscaBiomasTCRAE(model.getCar());

            if(biomas == null) {
                return null;
            }

            for (Bioma bioma : biomas) {
                if(getBiomaPantanal().equals(bioma)){
                    biomasTCRAE = new ArrayList<>();
                    biomasTCRAE.add(biomaBO.getBiomaPantanal());
                    biomasTCRAE.add(biomaBO.getBiomaCerrado());
                    break;
                }
            }
        }

        return biomasTCRAE;
    }

    public Bioma getBiomaPantanal() {
        if(biomaPantanal==null){
            biomaPantanal = biomaBO.getBiomaPantanal();
        }

        return biomaPantanal;
    }

    public Bioma getBiomaTCRAE() {
        return biomaTCRAE;
    }

    public void setBiomaTCRAE(Bioma biomaTCRAE) {
        this.biomaTCRAE = biomaTCRAE;
    }

    public CAR getCar() {
        return car;
    }

    public void setCar(CAR car) {
        this.car = car;
    }

    public String getNumeroCAR() {
        return numeroCAR;
    }

    public void setNumeroCAR(String numeroCAR) {
        this.numeroCAR = numeroCAR;
    }

    public String verCompensacoes() {
        try {
            beginConversation();
            if (model == null) {
                this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }

            if (!carBO.validaCarComContaCorrente(model.getCar()) && carBO.possuiContaCorrenteCompensacaoCRAE(model.getCar())) {
                this.facesUtil.addWarningMessage(null, "Esta área do sistema é reservada para CARs que possuem Título de Cotas de Reserva Ambiental " +
                        "Estadual.");
                return null;
            }

            carregaDocumentoITR();
            carregaListasTelaCompensacoes();
            carregaListaDocumentoPropriedadeImovel();
            listarParticipes();

            return "compensacaotcrae_doador?faces-redirect=true";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private void carregaDocumentoITR() {
        caminhoCertidaoITR = "";
        if(StringUtils.isNotEmpty(model.getCaminhoCertidaoITR())) {
            caminhoCertidaoITR = model.getCaminhoCertidaoITR();
        }
    }

    private void carregaListasTelaCompensacoes() {
        listDocumentoPropriedadeImovel.clear();
        listDocumentoPropriedadeImovel = carBO.getDocumentoPropriedadeImoveis(model.getCar());
        if(CollectionUtils.isEmpty(model.getCar().getDocumentoPropriedadeImoveis())){
            model.getCar().getDocumentoPropriedadeImoveis().addAll(listDocumentoPropriedadeImovel);
        }
        tcraeCarCompensacao = carBO.buscaTcraeCar(model);
        if(tcraeCarCompensacao!=null){
            carregaListaDocumentoPropriedadeImovel();
            if(tcraeCarCompensacao.getRequerentePrincipal() != null) {
                requerentePrincipal = tcraeCarCompensacao.getRequerentePrincipal();
            }
        }
    }

    private void carregaListaDocumentoPropriedadeImovel() {
        documentoPropriedadeImovelCompensacoesList.clear();
        for (DocumentoPropriedadeImovel documentoPropriedadeImovelOriginal : model.getCar().getDocumentoPropriedadeImoveis()) {
            documentoPropriedadeImovelCompensacoesList.add(getDocumentoPropriedadeImovelClonado(documentoPropriedadeImovelOriginal));
        }
    }

    private DocumentoPropriedadeImovel getDocumentoPropriedadeImovelClonado(DocumentoPropriedadeImovel documentoPropriedadeImovelOriginal) {
        DocumentoPropriedadeImovel documentoPropriedadeImovelClone = SerializationUtil.clone(documentoPropriedadeImovelOriginal);
        return documentoPropriedadeImovelClone;
    }

    public List<DocumentoPropriedadeImovel> getListDocumentoPropriedadeImovel() {
        return listDocumentoPropriedadeImovel;
    }

    public void setListDocumentoPropriedadeImovel(List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel) {
        this.listDocumentoPropriedadeImovel = listDocumentoPropriedadeImovel;
    }

    public TcraeCar getTcraeCarCompensacao() {
        return tcraeCarCompensacao;
    }

    public void setTcraeCarCompensacao(TcraeCar tcraeCarCompensacao) {
        this.tcraeCarCompensacao = tcraeCarCompensacao;
    }

    public List<DocumentoPropriedadeImovel> getDocumentoPropriedadeImovelCompensacoesList() {
        return documentoPropriedadeImovelCompensacoesList;
    }

    public void setDocumentoPropriedadeImovelCompensacoesList(List<DocumentoPropriedadeImovel> documentoPropriedadeImovelCompensacoesList) {
        this.documentoPropriedadeImovelCompensacoesList = documentoPropriedadeImovelCompensacoesList;
    }

    public DocumentoPropriedadeImovel getDocumentoPropriedadeImovel() {
        return documentoPropriedadeImovel;
    }

    public void setDocumentoPropriedadeImovel(DocumentoPropriedadeImovel documentoPropriedadeImovel) {
        this.documentoPropriedadeImovel = documentoPropriedadeImovel;
    }

    public List<DocumentoPropriedadePessoa> getListDocumentoPropriedadePessoa() {
        return listDocumentoPropriedadePessoa;
    }

    public void setListDocumentoPropriedadePessoa(List<DocumentoPropriedadePessoa> listDocumentoPropriedadePessoa) {
        this.listDocumentoPropriedadePessoa = listDocumentoPropriedadePessoa;
    }

    public Estado getCartorioEstado() {
        return cartorioEstado;
    }

    public void setCartorioEstado(Estado cartorioEstado) {
        this.cartorioEstado = cartorioEstado;
    }

    public TipoRelacaoPosse getTipoRelacaoPosse() {
        return tipoRelacaoPosse;
    }

    public DocumentoPropriedadePessoa getDocumentoPropriedadePessoa() {
        return documentoPropriedadePessoa;
    }

    public void setDocumentoPropriedadePessoa(DocumentoPropriedadePessoa documentoPropriedadePessoa) {
        this.documentoPropriedadePessoa = documentoPropriedadePessoa;
    }

    public void setTipoRelacaoPosse(TipoRelacaoPosse tipoRelacaoPosse) {
        this.tipoRelacaoPosse = tipoRelacaoPosse;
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

    public String getNumeroDocumentoPessoa() {
        return numeroDocumentoPessoa;
    }

    public void setNumeroDocumentoPessoa(String numeroDocumentoPessoa) {
        this.numeroDocumentoPessoa = numeroDocumentoPessoa;
    }

    public List<ProcessoAdministrativoParticipe> getListParticipantes() {
        return listParticipantes;
    }

    public void setListParticipantes(List<ProcessoAdministrativoParticipe> listParticipantes) {
        this.listParticipantes = listParticipantes;
    }

    public void atualizarDocumentoPropriedadeImovel(DocumentoPropriedadeImovel documentoPropriedadeImovel) {
        this.documentoPropriedadeImovel = documentoPropriedadeImovel;
        listDocumentoPropriedadePessoa.clear();
        listDocumentoPropriedadePessoa.addAll(this.documentoPropriedadeImovel.getDocumentoPropriedadePessoas());
        this.setTipoRelacaoPosse(this.documentoPropriedadeImovel.getRelacaoPosse().getTipo());
        if (documentoPropriedadeImovel.getRelacaoPosse().getTipo().equals(TipoRelacaoPosse.PROPRIEDADE)) {
            this.setCartorioEstado(documentoPropriedadeImovel.getMunicipioCartorio().getEstado());
        }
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

    private String getPathFromUpload(FileUploadEvent event, String path) {
        if (path != null) {
            path = model.getCar().isEmRetificacao() ? uploadUtil.save(event.getFile()) : uploadMB.doUploadWithReplace(event, path);
        } else {
            path = uploadMB.doUpload(event);
        }
        return path;
    }

    public Boolean getRequiredDocumentoDigitalizado() {
        if (this.tipoRelacaoPosse == TipoRelacaoPosse.PROPRIEDADE
                || (this.model.getCar().getImovel().getLoteReformaAgraria() == null) || ((this.tipoRelacaoPosse == TipoRelacaoPosse.POSSE
                || this.tipoRelacaoPosse == TipoRelacaoPosse.CONCESSAO)
                && !this.model.getCar().getImovel().getLoteReformaAgraria())) {
            return true;
        }

        return false;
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
                    facesUtil.addErrorMessage(null, "Formato de arquivo não suportado.");
                    return;
                }
                List<PessoaFisica> listFinal = carBO.saveListaConcessionarios(this.model.getCar(), listPF);
                if(validaAddConcecionarioExcel(listFinal)){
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

    public void addDocumentoPropriedadePessoa() {
        try{
            if (validateDocumentoPropriedadePessoa()) {
                this.setNumeroDocumentoPessoa(null);
                searchPessoaMB.setAutoCompleteSelected(null);
            }
        }catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.WARNING);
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
            if(carBO.validateAddDocumentoPropriedadePessoa(documentoPropriedadePessoa, listDocumentoPropriedadePessoa, listParticipantes)) {
                listDocumentoPropriedadePessoa.add(documentoPropriedadePessoa);
                documentoPropriedadePessoa = new DocumentoPropriedadePessoa();
            }
            return true;
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.WARNING);
        }
    }

    public void addDocumentoPropriedadeImovel() {

        if(!validaDocumentoProprieadaImovel()) {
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

            documentoPropriedadeImovel.setCAR(model.getCar());
            documentoPropriedadeImovel = documentoPropriedadeImovelBO.save(documentoPropriedadeImovel, listDocumentoPropriedadePessoa);
            listDocumentoPropriedadeImovel.add(documentoPropriedadeImovel);
            addAreaTotalDoDocumentoNoImovel();


            if (model.getCar().getImovel().getLoteReformaAgraria()
                    && TipoRelacaoPosse.PROPRIEDADE.equals(documentoPropriedadeImovel.getRelacaoPosse().getTipo())) {
                addParticipesDocumento(documentoPropriedadeImovel);
            } else if (!model.getCar().getImovel().getLoteReformaAgraria()) {
                addParticipesDocumento(documentoPropriedadeImovel);
            }

            resetDocumentoPropriedadeImovel();

            Collections.sort(listDocumentoPropriedadeImovel, new Comparator<DocumentoPropriedadeImovel>() {
                public int compare(DocumentoPropriedadeImovel o1, DocumentoPropriedadeImovel o2) {
                    return o1.getRelacaoPosse().getNome().compareTo(o2.getRelacaoPosse().getNome());
                }
            });

            model.getCar().getDocumentoPropriedadeImoveis().clear();
            model.getCar().getDocumentoPropriedadeImoveis().addAll(listDocumentoPropriedadeImovel);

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
                && !this.model.getCar().getImovel().getLoteReformaAgraria())) {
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

        if (!validacaoUtil.isValid()) {
            return false;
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

            documentoPropriedadeImovel.setCAR(model.getCar());
            documentoPropriedadeImovel = documentoPropriedadeImovelBO.save(documentoPropriedadeImovel, listDocumentoPropriedadePessoa);
            listDocumentoPropriedadeImovel.add(documentoPropriedadeImovel);
            addAreaTotalDoDocumentoNoImovel();

            if (model.getCar().getImovel().getLoteReformaAgraria() && TipoRelacaoPosse.PROPRIEDADE.equals(documentoPropriedadeImovel.getRelacaoPosse().getTipo())) {
                addParticipesDocumento(documentoPropriedadeImovel);
            } else if (!model.getCar().getImovel().getLoteReformaAgraria()) {
                addParticipesDocumento(documentoPropriedadeImovel);
            }

            resetDocumentoPropriedadeImovel();

            Collections.sort(listDocumentoPropriedadeImovel, new Comparator<DocumentoPropriedadeImovel>() {
                public int compare(DocumentoPropriedadeImovel o1, DocumentoPropriedadeImovel o2) {
                    return o1.getRelacaoPosse().getNome().compareTo(o2.getRelacaoPosse().getNome());
                }
            });

            model.getCar().getDocumentoPropriedadeImoveis().clear();
            model.getCar().getDocumentoPropriedadeImoveis().addAll(listDocumentoPropriedadeImovel);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }

        return true;
    }

    public void resetDocumentoPropriedadeImovel() {
        documentoPropriedadeImovel = new DocumentoPropriedadeImovel();
        listDocumentoPropriedadePessoa.clear();
        documentoPropriedadePessoa = new DocumentoPropriedadePessoa();
        cartorioEstado = null;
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
        cb.owner(model.getCar()).members(pessoasDocumento).type(papelBO.getRequerente());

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
        listParticipantes.addAll(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model.getCar()));
    }

    public void addRepresentantesComoParticipes(Pessoa pessoa) {
        List<Pessoa> representantes = new ArrayList<Pessoa>();
        representantes.addAll(pessoaBO.getRepresentantesByTipoRelacao(pessoa, TipoRelacaoPessoa.REPRESENTANTE_LEGAL));
        representantes.remove(model.getCar().getPessoaCadastrante());

        ProcessoAdministrativoParticipe.CollectionBuilder cbr = new ProcessoAdministrativoParticipe.CollectionBuilder();
        cbr.owner(model.getCar()).members(representantes).type(papelBO.getProcurador());

        List<ProcessoAdministrativoParticipe> participesRepresentantesDocumento = cbr.build();
        List<ProcessoAdministrativoParticipe> participesCAR = new ArrayList<ProcessoAdministrativoParticipe>();

        participesCAR.addAll(listParticipantes);
        participesCAR.removeAll(participesRepresentantesDocumento);
        participesRepresentantesDocumento.removeAll(listParticipantes);
        participesCAR.addAll(participesRepresentantesDocumento);

        try {
            participesCAR = processoAdministrativoParticipeBO.save(participesCAR);
            listParticipantes.clear();
            listParticipantes.addAll(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model.getCar()));
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void addAreaTotalDoDocumentoNoImovel() {
        Double areaTotal = 0.0d;
        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : listDocumentoPropriedadeImovel) {
            areaTotal += documentoPropriedadeImovel.getAreaTotal();
        }
        this.model.getCar().getImovel().setAreaTotal(areaTotal);
        imovelBO.save(this.model.getCar().getImovel());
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
            for (RelacaoPessoa relacaoPessoa : pessoaBO.getRelacaoPessoaByPessoaAndTiposRelacao(objPessoa.getPessoa(),
                    EnumSet.of(TipoRelacaoPessoa.REPRESENTANTE_LEGAL, TipoRelacaoPessoa.PROCURADOR))) {
                if (!listRepresentantesLegais.contains(relacaoPessoa.getRepresentante()))
                    listRepresentantesLegais.add(relacaoPessoa.getRepresentante());
            }
        }

        //Remove da lista de Responsaveis Legais construída anteriormente os responsaveis legais ja adicionados em outros Documentos.
        for (DocumentoPropriedadeImovel objImovel : documentosRestantes) {
            for (DocumentoPropriedadePessoa objPessoa : objImovel.getDocumentoPropriedadePessoas()) {
                for (RelacaoPessoa relacaoPessoa : pessoaBO.getRelacaoPessoaByPessoaAndTiposRelacao(objPessoa.getPessoa(),
                        EnumSet.of(TipoRelacaoPessoa.REPRESENTANTE_LEGAL, TipoRelacaoPessoa.PROCURADOR))) {
                    listRepresentantesLegais.remove(relacaoPessoa.getRepresentante());
                }
            }
        }

        listRepresentantesLegais.removeAll(pessoasDocumento);
        listRepresentantesLegais.remove(security.getLoggedIn());
        ProcessoAdministrativoParticipe.CollectionBuilder cb = new ProcessoAdministrativoParticipe.CollectionBuilder();
        cb.owner(model.getCar()).members(listRepresentantesLegais).type(papelBO.getProcurador());
        List<ProcessoAdministrativoParticipe> responsaveisLegais = cb.build();

        pessoasDocumento.remove(security.getLoggedIn());
        ProcessoAdministrativoParticipe.CollectionBuilder cb2 = new ProcessoAdministrativoParticipe.CollectionBuilder();
        cb2.owner(model.getCar()).members(pessoasDocumento).type(papelBO.getRequerente());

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
        listParticipantes.addAll(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model.getCar()));
    }

    public void baixarRelatorioTCRAE() {
        geraNumeroTermoInstituicaoCota();
    }

    public void geraNumeroTermoInstituicaoCota() {
        try {
            validaCarCompensacao();
            tcraeCarCompensacao = carBO.buscaTcraeCar(model);
            requerentePrincipal = tcraeCarCompensacao.getRequerentePrincipal();
            imprimirTermoCompromissoInstituicaoCota();
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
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

    public boolean getPodeBaixarRelatorioTCRAE(){
        return !SituacaoCar.INCOMPLETO.equals(model.getCar().getSituacaoCar()) && temTCRAEPendente();
    }

    private boolean temTCRAEPendente() {
        return tcraeCarCompensacao != null && SituacaoTcraeCar.PENDENTE.equals(tcraeCarCompensacao.getSituacaoTcraeCar());
    }

    public boolean validaSePodeAlterarTermoTCRAE() {
        return tcraeCarCompensacao != null && tcraeCarCompensacao.getCaminhoRelatorioSolicitacaoTituloCotas() != null
                && SituacaoTcraeCar.AGUARDANDODOCUMENTACAO.equals(tcraeCarCompensacao.getSituacaoTcraeCar());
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

    public void baixarRelatorioTituloCotasReservaAmbientalEstatual() {
        try {
            if (!SituacaoCar.INCOMPLETO.equals(model.getCar().getSituacaoCar())){
                imprimirTcrae();
            }
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar gravar o relatório. Favor contate o suporte técnico.");
        }

    }

    private String geraNumeroQrCodeTCRAECar(TipoRelatorio tipoRelatorio) {
        String codigoseguranca = null;
        String codigo = String.valueOf(model.getId());
        model.setCodigoSeguranca(null);
        SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
        codigoseguranca = securityCodeCarUtil.geraCodigoDeSegurancaRelatorio(codigo, tipoRelatorio);
        model.setCodigoSeguranca(codigoseguranca);
        tcraeCarBO.save(model);

        return codigoseguranca;
    }

    public boolean renderRelatorioDeTCRAEBySituacoesCarAndTCRAE(){
        return tcraeCarCompensacao != null && SituacaoTcraeCar.AGUARDANDODOCUMENTACAO.equals(tcraeCarCompensacao.getSituacaoTcraeCar());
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

    public boolean renderAtualizacaoDeMatriculaTCRAEBySituacaoCarAndTCRAE(){
        return SituacaoCar.APROVADO.equals(model.getCar().getSituacaoCar())
                && Sets.asSet(SituacaoTcraeCar.DOCUMENTACAORESPONDIDA, SituacaoTcraeCar.REGULAR).contains(model.getSituacaoTcraeCar());
    }

    public void salvarRequerentePrincipal(){
        if(requerentePrincipal!= null && requerentePrincipal.getId()!= null) {
            tcraeCarCompensacao.setRequerentePrincipal( requerentePrincipal );
            model.setRequerentePrincipal( requerentePrincipal );
            tcraeCarBO.save( tcraeCarCompensacao );
            tcraeCarBO.save( model );
            facesUtil.addInfoMessage(null, "Requerente principal salvo com sucesso.");
        }else{
            facesUtil.addWarningMessage(null,
                    "Requerente principal - Preenchimento Obrigatório.");
            return;
        }
    }

    public void excluirRequerentePrincipal(){
        tcraeCarCompensacao.setRequerentePrincipal( null );
        model.setRequerentePrincipal( null );
        tcraeCarBO.save( tcraeCarCompensacao );
        facesUtil.addInfoMessage(null, "Requerente principal excluído com sucesso.");
    }
    public void salvarSolicitacaoDeTituloTCRAEDoador() {

        if (validaSalvarSolicitacaoTCRAE()) {
            if (tcraeCarCompensacao.isPersistent()) {
                carBO.salvarSolicitacaoDeTituloTCRAEDoador(tcraeCarCompensacao, pessoa);
            }
        }
    }

    public String deixaCarInscritoSeNaoTiverPendenciaAberta(){
        carBO.deixaInscritoSeNaoExistirPendencia(tcraeCarCompensacao);

        return viewDefaultRedirectMessageSalvarCompensacoes();
    }

    private boolean validaSalvarSolicitacaoTCRAE() {
        if(tcraeCarCompensacao.getCaminhoRelatorioSolicitacaoTituloCotas() == null){
            facesUtil.addWarningMessage(null,
                    "Termo de Compromisso de Instituição de Cota de Reserva Ambiental Estadual Assinado - Preenchimento Obrigatório.");
            return false;
        }

        return true;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    private String viewDefaultRedirectMessageSalvarCompensacoes() {
        endConversation();
        return facesUtil.redirectToPageWithMessage("default?faces-redirect=true", "Documentação salva com sucesso.", SGIException.Level.INFO);
    }

    public void validaSalvarTCRAE() {
        if(tcraeCarCompensacao.getCaminhoRelatorioTituloCotas() == null){
            facesUtil.addWarningMessage(null,
                    "Título de Cotas de Reserva Ambiental Estadual - Preenchimento Obrigatório.");
            return;
        }

    }

    public String salvarTituloTCRAEDoador(){

        carBO.validaTituloTCRAEDoador(model.getCar(), tcraeCarCompensacao, security.getLoggedIn(),
                documentoPropriedadeImovelCompensacoesList, CodigoDocumentoTCRAE.DOADOR_TITULO_COTAS);

        return viewDefaultRedirectMessageSalvarCompensacoes();
    }

    public String getNumeroRelatorio(String numero) {
        if(numero.trim().isEmpty()) {
            return "";
        }
        return String.format("%07d", Integer.valueOf(numero));
    }

    public String getMotivoRecusaTransacaoTCRAE() {
        return motivoRecusaTransacaoTCRAE;
    }

    public void setMotivoRecusaTransacaoTCRAE(String motivoRecusaTransacaoTCRAE) {
        this.motivoRecusaTransacaoTCRAE = motivoRecusaTransacaoTCRAE;
    }

    public String getMotivoRecusaTransferenciaCotas() {
        return motivoRecusaTransferenciaCotas;
    }

    public void setMotivoRecusaTransferenciaCotas(String motivoRecusaTransferenciaCotas) {
        this.motivoRecusaTransferenciaCotas = motivoRecusaTransferenciaCotas;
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

    public MovimentacaoCompensacao getMovimentacaoCompensacaoTcrae() {
        return movimentacaoCompensacaoTcrae;
    }

    public void setMovimentacaoCompensacaoTcrae(MovimentacaoCompensacao movimentacaoCompensacaoTcrae) {
        this.movimentacaoCompensacaoTcrae = movimentacaoCompensacaoTcrae;
    }

    public TransferenciaCotasTCRAE getTransferenciaCotasTCRAE() {
        return transferenciaCotasTCRAE;
    }

    public void setTransferenciaCotasTCRAE(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        this.transferenciaCotasTCRAE = transferenciaCotasTCRAE;
    }

    public TipoTemporariedadeTCRAE getTemporariedadeCRAECAR() {
        return temporariedadeCRAECAR;
    }

    public void setTemporariedadeCRAECAR(TipoTemporariedadeTCRAE temporariedadeCRAECAR) {
        this.temporariedadeCRAECAR = temporariedadeCRAECAR;
    }

    public void validaExcluirTcrae() {
        try {
            if (model == null) {
                this.facesUtil.
                        addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return;
            }

            if(!SituacaoTcraeCar.PENDENTE.equals(model.getSituacaoTcraeCar())) {
                this.facesUtil.addWarningMessage( null, " Só é possível excluir propostas de TCRAE nas " + "situações PENDENTE. Para outras situações, solicite o Cancelamento ao ÓRGÃO AMBIENTAL." );
                return;
            }

            if (SituacaoProcesso.ATIVO.equals(model.getCar().getSituacaoProcesso())) {

                if (!SituacaoCar.EM_RETIFICACAO.equals(model.getCar().getSituacaoCar()) && !model.getCar().isEmRetificacao()) {

                    if (model.getCar().getAbertoRetificacao() == null || !model.getCar().getAbertoRetificacao()) {

                        if (!SituacaoCar.PENDENTE.equals(model.getCar().getSituacaoCar())) {
                            this.facesUtil.addWarningMessage(null,"Não é possível excluir um " +
                                    "TCRAE enquanto o CAR está sendo analisado pelo Técnico do ÓRGÃO AMBIENTAL. Solicite a " +
                                    "retificação do CAR ao técnico responsável.");
                            return ;
                        }
                    }
                }
            }

            movimentacoesExclusao.clear();
            movimentacoesExclusao = tcraeCarBO.verificaPossuiCompensacoesVinculadas(model);

            if(!movimentacoesExclusao.isEmpty()){
                this.facesUtil.
                        addWarningMessage(null, "Não é possível excluir uma proposta de TCRAE " +
                                "que possui compensações vinculadas. Solicite o cancelamento das compensações antes " +
                                "de excluir sua proposta de TCRAE.");
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void excluirTcrae(){
        if(carInvalido()){
            return;
        }
        try {
            tcraeCarBO.excluirTcrae(model, security.getLoggedIn());
            new MicroServiceGeoCarAreaImovelTcraeClient().alterarSituacaoGeoTcrae(model.getId());
            facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
        }catch (Exception e){
            facesUtil.addErrorMessage(null,e.getMessage());
        }
    }

    public boolean validaCamposObrigatoriosTCRAE() {
        validacaoUtil.assertRequired(this.model.getCar(), "Número do CAR - Preenchimento Obrigatório")
                .assertRequired( this.model.getCaminhoCertidaoITR(),"Certidão Negativa de Débitos do Imposto sobre a Propriedade Territorial Rural - ITR - Preenchimento Obrigatório" )
                .assertRequired(this.model.getArquivoGeorreferenciamento(), "Arquivo Georreferenciamento - Preenchimento Obrigatório")
                .assertRequired(this.model.getProjecaoGeorreferenciamento(), "Projeção - Obrigatório");

        if (this.model.getArquivoGeorreferenciamento() == null && !this.terminouProcessamento) {
            throw new SGIWarnException("Processamento do Shape é obrigatório!");
        }

        if (!validacaoUtil.isValid()) {
            return false;
        }

        return true;
    }

    public List<MovimentacaoCompensacao> getMovimentacoesExclusao() {
        return movimentacoesExclusao;
    }

    public void setMovimentacoesExclusao(List<MovimentacaoCompensacao> movimentacoesExclusao) {
        this.movimentacoesExclusao = movimentacoesExclusao;
    }

    public void validaPrazoVigencia(Integer prazo) throws Exception{
        if(prazo == null ) {
            throw new SGIWarnException( "Duração(anos) - Preenchimento Obrigatório");
        }

        if (validaTeporariedadeDeCompensacoes()) {
            refreshTemporariedadeModelTCRAE();
            RequestContext.getCurrentInstance().update(":principal:tabView:panelGridTemporariedadeTCRAE");
            throw new SGIWarnException("Não é possível alterar a temporariedade e/ou prazo de vigência" +
                    " do Título de Cotas de Reserva Ambiental Estadual pois já existem compensaçõe(s) associadas a esse título.");
        }


        checkSePrazoEhValido(prazo);

        model.setPrazoVigenciaTCRAE(prazo);
        model.getCar().setPrazoVigenciaTCRAE(prazo);
        return;
    }

    private void checkSePrazoEhValido(Integer prazo) throws Exception{
//        if (tcraeCarBO.intersectAreaParamComCRAE(model.getCar(),
//                                                ClasseAreaImovel.SERVIDAO_AMBIENTAL,
//                                                feicoes.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE).getGeometry(),
//                                                model.getCar().getProjecaoGeorreferenciamento())) {
//            if (prazo < 15) {
//                throw new SGIWarnException("O prazo mínimo de Título de Cotas de Reserva Ambiental instituído sobre área de Servidão Ambiental é de no mínimo 15 anos.");
//            }
//        } else if (prazo < 5) {
//            throw new SGIWarnException("O prazo mínimo de Título de Cotas de Reserva Ambiental, instituído sobre a Reserva Legal do imóvel, é de no mínimo 5 anos.");
//        }
    }

    public void changeTemporariedadeTCRAE() {
        if (validaSeExisteMovimentacoesAtiva()) {
            refreshTemporariedadeModelTCRAE();
            RequestContext.getCurrentInstance().update(":principal:tabView:panelGridTemporariedadeTCRAE");
            return;
        }
    }

    public String getBiomasCar() {
        StringBuffer biomas = new StringBuffer();
        List<ImovelBioma> listBiomas = imovelBO.getImovelBiomas(getImovel());

        if (CollectionUtils.isEmpty(listBiomas)) {
            listBiomas = model.getCar().getImovel().getImovelBiomas();
        }
        if(CollectionUtils.isEmpty(listBiomas)) {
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

    public void validaConclusaoTCRAEAndPassivoReservaLegal(CAR car) {
        if(car.getPossuiRLEmOutroImovelCondominio() == null || !car.getPossuiRLEmOutroImovelCondominio()){
            if((car.getRegularizacaoPassivoRL() != null
             && car.getRegularizacaoPassivoRL().getPossuiPassivoRL())) {
                throw new SGIWarnException("Não é possível criar TCRAE em um CAR que possua passivo de Reserva Legal. " +
                        "Entre em contato com a Gerência de Recursos Florestais do Órgão Ambiental para maiores esclarecimentos. ");
            }
        }
    }

    private void populaListaProcessoAdministrativoDocumentosCAR() {
        if(CollectionUtils.isNotEmpty(model.getCar().getProcessoAdministrativoDocumentos())) {
            model.getCar().getProcessoAdministrativoDocumentos().clear();
            model.getCar().getProcessoAdministrativoDocumentos().addAll(processoAdministrativoBO.getProcessoAdministrativoDocumentos(model.getCar()));
        }
    }

    public List<TransferenciaCotasTCRAE> getListTransferenciasByTCRAEAndNotInSituacoes() {
        return transferenciaCotasBO.findAllTransferenciasByTCRAEAndNotInSituacoes(model, EnumSet.of(SituacaoTransferencia.CANCELADA));
    }

    public void recusarTransferenciaCotas() {
        if (motivoRecusaTransferenciaCotas == null || motivoRecusaTransferenciaCotas.trim().isEmpty()) {
            facesUtil.addErrorMessage("msgRecusaTransferencia", "Motivo Recusa - Preenchimento Obrigatório.");
            return;
        }
        try {
            transferenciaCotasBO.recusarTransferenciaCotas(transferenciaCotasTCRAE, security.getLoggedIn(), motivoRecusaTransferenciaCotas);
            facesUtil.addInfoMessage(null, "Transferência recusada com sucesso!");
            transferenciaCotasBO.enviaEmailAceiteRecusaTransferenciaCotas(transferenciaCotasTCRAE,
                    "car/templates/recusapedidotransferencia.html");
            limpaDadosTransferenciaCotas();
        }  catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    public void aceitarTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE){
        try {
            if(transferenciaCotasBO.aceitarTransferenciaCotas(transferenciaCotasTCRAE, security.getLoggedIn())) {
                facesUtil.addInfoMessage(null, "Transferência aceita com sucesso!");
                transferenciaCotasBO.enviaEmailAceiteRecusaTransferenciaCotas(transferenciaCotasTCRAE,
                        "car/templates/aceitepedidotransferencia.html");
            } else {
                facesUtil.addWarningMessage(null, "Saldo de cotas insuficiente para aceitar esta transferência!");
            }
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            e.printStackTrace();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    private void limpaDadosTransferenciaCotas() {
        transferenciaCotasTCRAE = null;
        motivoRecusaTransferenciaCotas = null;
    }

    public boolean transferenciaAtualNaoEhPendente(TransferenciaCotasTCRAE transferencia){
        return !SituacaoTransferencia.PENDENTE.equals(transferencia.getSituacaoTransferencia());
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

    private void populaDualListSituacoesTCRAE() {
        try {
            situacoesSource.removeAll(Arrays.asList(SituacaoTcraeCar.values()));
            situacoesTarget.removeAll(Arrays.asList(SituacaoTcraeCar.values()));
            situacoesSource.addAll(Arrays.asList(SituacaoTcraeCar.values()));
            situacoesDualList.setSource(situacoesSource);
            situacoesDualList.setTarget(situacoesTarget);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public DualListModel<SituacaoTcraeCar> getSituacoesDualList() {
        try {
            if(situacoesDualList.getSource().isEmpty()) {
                situacoesSource.addAll(Arrays.asList(SituacaoTcraeCar.values()));
            }
            situacoesDualList.setSource(situacoesSource);
            situacoesDualList.setTarget(situacoesTarget);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return situacoesDualList;
    }

    public void setSituacoesDualList(DualListModel<SituacaoTcraeCar> situacoesDualList) {
        this.situacoesDualList = situacoesDualList;
    }

    public void onTransferSituacoes(TransferEvent event) {
        for(Object situacao : event.getItems()) {
            if (!situacoesTarget.contains(situacao)) {
                situacoesTarget.add((SituacaoTcraeCar) situacao);
                situacoesSource.remove(situacao);
            } else {
                situacoesTarget.remove(situacao);
                situacoesSource.add((SituacaoTcraeCar) situacao);
            }
        }
        situacoesDualList.setTarget(situacoesTarget);
    }

    public void rastreamentoTCRAE() {
        List<TransferenciaCotasTCRAE> transferencias = transferenciaCotasBO.
                findAllTransferenciaCotasTCRAEByContaAndTcrae(model);
        this.tcraePai = new DefaultTreeNode(new ArvoreTCRAEWrapper(model), null);
        adicionarNosRastreamento(retornaArvoreWrapperComTransferencias(transferencias), this.tcraePai);
    }

    public void adicionarNosRastreamento(List<ArvoreTCRAEWrapper> arvoreWrapperList, TreeNode tcraePai) {
        for (ArvoreTCRAEWrapper itemArvoreWrapper : arvoreWrapperList) {
            TreeNode no = new DefaultTreeNode(itemArvoreWrapper, tcraePai);
            List<TransferenciaCotasTCRAE> transferencias = transferenciaCotasBO.
                    findTransferenciaCotasTCRAEByContaCorrentePessoaDestinoAndSituacoes(
                            itemArvoreWrapper.getTransferenciaCotasTCRAE().getContaCorrentePessoaDestino(),
                    EnumSet.allOf(SituacaoTransferencia.class));
            adicionarNosRastreamento(retornaArvoreWrapperComTransferencias(transferencias), no);
        }
    }

    private List<ArvoreTCRAEWrapper> retornaArvoreWrapperComTransferencias(List<TransferenciaCotasTCRAE> transferencias) {
        List<ArvoreTCRAEWrapper> arvoreWrapperList = new ArrayList<>();
        if(!transferencias.isEmpty()) {
            for (TransferenciaCotasTCRAE transferencia : transferencias) {
                arvoreWrapperList.add(new ArvoreTCRAEWrapper(transferencia));
            }
        }
        return arvoreWrapperList;
    }

    public TreeNode getTcraePai() {
        return tcraePai;
    }

    public String redirectDefaulCRAE() {
        beginConversation();
        return "/car/analisecrae/default?faces-redirect=true";
    }
    public void viewDesenhoCar() {
        redirectJsf("/mapa/draw/mapCar.xhtml?"
                + "&recomposicao=" + 0
                + "&carId=" + model.getCar().getId()
                + "&munId=" + model.getCar().getImovel().getMunicipio().getPkMunicipio());
    }

    private void redirectJsf(String page) {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            ec.redirect(ec.getRequestContextPath() + "/" + page);
        } catch (IOException e) {
            log.error("Não foi possível redirecionar o CAR " + model.getCar().getNumero() + " para mapa do imóvel", e);
        }
    }

    public void validaEmitirBoletoTcrae() {
        beginConversation();
        boolean isSituacaoBoletoValido = true;

        if(model == null || !model.isPersistent()){
            facesUtil.addWarningMessage(null, "Para solicitar a visualização/impressão do boleto de TCRAE, selecione um registro.");
            return;
        }

        if (model != null && model.isPersistent()){
            if(carInvalido()){
                return;
            }

            isSituacaoBoletoValido = validaAntesDeEmitirBoletoVerificaSituacaoBoleto();

            switch (model.getSituacaoPagamentoTcrae()){
                case ISENTO:
                    this.facesUtil.addWarningMessage(null, "O TCRAE selecionado é ISENTO de " +
                            "custas de análise de TCRAE, assim como o CAR, logo não há possibilidade de gerar/imprimir o boleto de custas de análise de TCRAE.");
                    break;
                case PAGO:
                    this.facesUtil.addWarningMessage(null, "O TCRAE selecionado já está com situação igual a PAGO, logo não há a possibilidade " +
                            "de gerar/imprimir o boleto de custas de análise de TCRAE.");
                    break;
                case PENDENTE:
                    if(!isSituacaoBoletoValido){
                        carregaBoletosTcrae();
                    }
                    break;
            }

        }else {
            this.facesUtil.addWarningMessage(null, "Para solicitar a visualização/impressão do boleto de TCRAE, selecione um registro.");
        }
    }

    private boolean validaAntesDeEmitirBoletoVerificaSituacaoBoleto() {
        boolean isSituacaoBoletoValido;
        if(isSituacaoBoletoValido = Sets.asSet(SituacaoTcraeCar.CANCELADO, SituacaoTcraeCar.VENCIDO, SituacaoTcraeCar.EXCLUIDO, SituacaoTcraeCar.RECUSADO).contains(
                model.getSituacaoTcraeCar())){
            this.facesUtil.addWarningMessage(null, "Não é possível gerar/imprimir " +
                    "Boleto de Custas de TCRAE na situação "+model.getSituacaoTcraeCar().getValor());
        }
        return isSituacaoBoletoValido;
    }


    private void carregaBoletosTcrae () {
        boletosEmitidos = tcraeCarBO.findAllBySituacaoUltimoBoletoByTcraeCar(EnumSet.of(SituacaoBoleto.EMITIDO, SituacaoBoleto.VENCIDO), model);
        tcraeCarBO.verificaBoletoVencidoEGeraUmNovoBoleto(boletosEmitidos);
    }

    public List<ProcessoAdministrativoBoleto> getBoletosEmitidos() {
        return boletosEmitidos;
    }

    public void setBoletosEmitidos(List<ProcessoAdministrativoBoleto> boletosEmitidos) {
        this.boletosEmitidos = boletosEmitidos;
    }

    public void emitirBoletoCustasProcessuaisTcrae(Boleto boleto){
        try{
            emitirBoletoTcrae(boleto);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    private void emitirBoletoTcrae(Boleto boleto) {
      geradorCobrancaTcraeCarBO.gerarCobrancaBoletoTcrae(model);

      if (participeBoleto != null && !boleto.getPessoa().equals(participeBoleto.getPessoa())) {
          geradorCobrancaTcraeCarBO.atualizarRequerenteBoletoTcrae(boleto, participeBoleto.getPessoa());
      }

      imprimirBoletoTcrae(boleto, "/servlet/xcontroller?XFWEB_FACADE=FacadeImprimirBoleto&XFWEB_OID=");
    }

    private void imprimirBoletoTcrae(Boleto boleto, String url) throws SGIException {
        try {
            String redirect = url + boleto.getId();
            FacesUtil.getHttpServletResponse().sendRedirect(redirect);
        } catch (Exception e) {
            throw new SGIErrorException("Não foi possível solicitar a impressão do boleto.");
        }
    }

    public ProcessoAdministrativoParticipe getParticipeBoleto() {
        return participeBoleto;
    }

    public void setParticipeBoleto(ProcessoAdministrativoParticipe participeBoleto) {
        this.participeBoleto = participeBoleto;
    }

    public List<ProcessoAdministrativoParticipe> getParticipes() {
        if (model != null) {
            return processoAdministrativoBO.getProcessoAdministrativoParticipes(model.getCar());
        }
        return null;
    }

    public void setParticipes(List<ProcessoAdministrativoParticipe> participes) {
        this.participes = participes;
    }

    private void preparaCarParaAnaliseTecnica() throws ClassNotFoundException, IllegalAccessException, NoSuchFieldException, InstantiationException {

        if (model.getCar().getDataAprovacao() != null) {
            Map<String, Object> filters = new HashMap<>();
            filters.put("processoAdministrativo", model.getCar());
            filters.put("antecessora", null);

            Tramitacao tramitacaoInicial = tramitacaoBO.findFiltered(Tramitacao.class, filters).get(0);

            Tramitacao tramitacao = ObjectUtil.cloneObject(tramitacaoInicial, true);
            tramitacao.setDataCriacao(new Date());
            tramitacao.setDataAceite(new Date());
            tramitacao.setAntecessora(model.getCar().getTramitacaoAtual




                    ());
            model.getCar().setTramitacaoAtual(tramitacaoBO.save(tramitacao));
        }
    }

    public Pessoa getRequerentePrincipal() {
        return requerentePrincipal;
    }

    public void setRequerentePrincipal(Pessoa requerentePrincipal) {
        this.requerentePrincipal = requerentePrincipal;
    }

    public List<ProcessoAdministrativoParticipe> getListParticipes() {
        return listParticipes;
    }

    public void setListParticipes(List<ProcessoAdministrativoParticipe> listParticipes) {
        this.listParticipes = listParticipes;
    }

    private MovimentacaoCompensacao geraNumeroQrCodeMovimentacaoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao,TipoRelatorio tipoRelatorio) {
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
}
