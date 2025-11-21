package br.gov.ms.imasul.siriema.mb;


import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.consumer.ConsumerSolicitacaoServicoExterno;
import br.gov.ms.imasul.siriema.consumer.ConsumerSolicitacaoServicoInterno;
import br.gov.ms.imasul.siriema.consumer.ConsumerTramitacaoSolicitacao;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.domain.wrapper.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.mb.util.DocumentoMbUtil;
import br.gov.ms.imasul.siriema.mb.util.TramitacaoUtil;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.EmailServicosUtil;
import br.gov.ms.imasul.siriema.util.jsf.ComponentsJsfUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseCDIMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import org.apache.log4j.Logger;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.DualListModel;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.text.ParseException;
import java.util.*;

@Named
@ConversationScoped
public class SolicitacaoServicoInternoMB extends BaseCDIMB<SolicitacaoWrapper> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private SecurityMB securityMB;

    @Inject
    DocumentoMbUtil documentoMbUtil;

    @Inject
    UploadMB uploadMB;

    @Inject
    private ConsumerSolicitacaoServicoInterno consumerSolicitacaoServico;

    @Inject
    private ConsumerSolicitacaoServicoExterno consumerSolicitacaoServicoExterno;

    @Inject
    private ConsumerTramitacaoSolicitacao consumerTramitacao;

    @Inject
    private TramitacaoUtil tramitacaoUtil;

    @Inject
    private EmailServicosUtil emailServicosUtil;

    private String caminhoArquivoVisualizador;
    private SolicitacaoServico solicitacaoServico;
    private VisaoSolicitacaoServicoInterno visao;
    private List<SolicitacaoWrapper> listSolicitacoesServicos;
    private Tramitacao tramitacao;
    private Date dataAtual;
    private List<KeyValueWrapper> listWrapperProximasEtapas;
    private KeyValueWrapper keyValueTipoEncaminhamento;
    private CentroInformacao setorSelected;
    private List<DocumentoSolicitacaoWrapper> documentosInternos;
    private DocumentoSolicitacaoWrapper anexoSelecionado;
    private SolicitacaoWrapper solicitacaoWrapper;

    private List<SolicitacaoWrapper> solicitacaoWrappers;

    private String sourcePageTipoSolicitacaoDadosGerais;
    private String sourcePageTipoSolicitacaoAnexos;
    private String sourcePageTipoSolicitacaoTramitacoes;

    private TramitacaoSolicitacaoWrapper tramitacaoSolicitacaoWrapper;

    private List<ProcessoAdministrativoDocumento> listDocumentosTecnicoSolicitacao;
    private DualListModel<SituacaoSolicitacao> situacaoDualList;
    private List<SituacaoSolicitacao> situacaoSolicitacaoServicoTarget;
    private List<SituacaoSolicitacao> situacaoSolicitacaoServicoSource;
    private DualListModel<KeyValueWrapper> etapasDualList;
    private List<KeyValueWrapper> etapaSource;
    private List<KeyValueWrapper> etapaTarget;
    private Date[] datafiltro;
    private Integer idSetorSelected;
    private String motivoRecusaFormar;

    private String sourcePageTipoSolicitacao;
    private String lastPage;

    private List<CategoriaServicoWrapper> categoriaServicoWrappers;
    private List<TipoProcessoSolicitacaoServicoWrapper> tipoProcessoSolicitacaoServicoWrappers;
    private TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitacaoServicoWrapper;
    private DualListModel<AreaInteresse> areasInteresseDualList;
    private List<AreaInteresse> areasInteresseSource;
    private List<AreaInteresse> areasInteresseTarget;

    private DualListModel<TipoSolicitacao> tipoSolicitacaoDualList;
    private List<TipoSolicitacao> tipoSolicitacaoSource;
    private List<TipoSolicitacao> tipoSolicitacaoTarget;

    private List<KeyValueWrapper> centroInformacaoList = new ArrayList<KeyValueWrapper>();
    private List<KeyValueWrapper> listTecnicosCI = new ArrayList<KeyValueWrapper>();
    private Integer idCar;
    private Integer idCarDestino;

    private List<CondicaoAnaliseSicar> grupoCancelados;

    private List<String> arquivosParaGaleria = new ArrayList<String>();

    public static final Long DAYS_MILLISECONDS = 86400000L;
    public static final Integer HOURS_MILLISECONDS = 3600000;


    protected static Logger logger = Logger.getRootLogger();

    public SolicitacaoServicoInternoMB() {
        this.solicitacaoServico = new SolicitacaoServico();
        this.listSolicitacoesServicos = new ArrayList<>();
        this.tramitacao = new Tramitacao();
        this.dataAtual = new Date();
        this.listWrapperProximasEtapas = new ArrayList<>();
        this.tramitacao = new Tramitacao();
        this.documentosInternos = new ArrayList<>();
        this.anexoSelecionado = new DocumentoSolicitacaoWrapper();
        this.situacaoSolicitacaoServicoSource = Arrays.asList(SituacaoSolicitacao.values());
        this.situacaoSolicitacaoServicoTarget = new ArrayList<>();
        this.datafiltro = new Date[2];

        this.areasInteresseSource = Arrays.asList(AreaInteresse.values());
        this.areasInteresseTarget = new ArrayList<>();

        this.tipoSolicitacaoSource = Arrays.asList(TipoSolicitacao.values());
        this.tipoSolicitacaoTarget = new ArrayList<>();

        setAreasInteresseDualList(new DualListModel<AreaInteresse>(areasInteresseSource, areasInteresseTarget));
        setTipoSolicitacaoDualList(new DualListModel<TipoSolicitacao>(tipoSolicitacaoSource, tipoSolicitacaoTarget));
    }

    @PostConstruct
    private void init() {
        setBo(consumerSolicitacaoServico);
        this.tramitacaoSolicitacaoWrapper = new TramitacaoSolicitacaoWrapper();
        centroInformacaoList = populaCentroInformacao();
    }

    public String atualizarVisao(String visao) {
        beginConversation();
        VisaoSolicitacaoServicoInterno visaoAtual = VisaoSolicitacaoServicoInterno.valueOf(visao);
        model = new SolicitacaoWrapper();

        listSolicitacoesServicos = new ArrayList<SolicitacaoWrapper>();
        switch (visaoAtual) {
            case NOVAS_SOLICITACOES:
                listSolicitacoesServicos = getNovasSolicitacoes();
                break;
            case PAUTA_GERAL:
                listSolicitacoesServicos = getSolicitacaoServicosPautaGeral();
                break;
            case MINHA_PAUTA:
                listSolicitacoesServicos = getListMinhaPauta();
                break;
            case PESQUISAR:
                atualizarDadosTelaLocalizar();
                break;
        }

        this.visao = visaoAtual;
        return facesUtil.redirectToPage(visaoAtual.getPath());
    }

    private void registrarTecnicoResponsavel() {
        if (solicitacaoWrapper.getTecnicoResponsavel() == null) {
            solicitacaoWrapper.setTecnicoResponsavel(securityMB.getLoggedIn().getPkPessoa());
        }
    }

    public void validaSolicitacaoSelecionada() {
        if (solicitacaoWrapper == null) {
            facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
        }
    }

    @Override
    public String viewDetail() {
        if (this.solicitacaoWrapper == null) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        } else {
            try {
                findCarByNumero();
                return viewDetalhesExterno(solicitacaoWrapper);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public String viewDetalhesExterno(SolicitacaoWrapper solicitacaoWrapper) throws Exception {
        if (solicitacaoWrapper != null) {
            beginConversation();
            findCarByNumero();
            TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitacaoServicoWrapper = getTipoProcessoSolicitacaoServico(solicitacaoWrapper.getTipoSolicitacao().toString());
            carregaDetalhesSolicitacao();
            setPathTipoSolicitacaoDetail(tipoProcessoSolicitacaoServicoWrapper);
            return facesUtil.redirectToPage("/solicitacao/analise/detail.xhtml");
        }
        facesUtil.addWarningMessage(null, "Selecione um item para realizar a operação.");
        return null;
    }

    public TipoProcessoSolicitacaoServicoWrapper getTipoProcessoSolicitacaoServico(String siglaTipoSolicitacao) throws Exception {
        return consumerSolicitacaoServicoExterno.findTipoSolicitacaoBySigla(siglaTipoSolicitacao);
    }

    public void carregaDetalhesSolicitacao() {
        try {
            this.solicitacaoWrapper = consumerSolicitacaoServicoExterno.getDetalhesSolicitacao(this.solicitacaoWrapper);
            carregaDocumentosSolicitacao(this.solicitacaoWrapper);
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    public void carregaDocumentosSolicitacao(SolicitacaoWrapper solicitacaoWrapper) throws Exception {
        solicitacaoWrapper.setDocumentos(consumerSolicitacaoServicoExterno.getDocumentosSolicitacaoBySolicitacao(solicitacaoWrapper));
    }

    public String redirectTelaConsulta() {
        setVisao(VisaoSolicitacaoServicoInterno.PESQUISAR);
        return "localizar.xhtml";
    }

    public void getProximasEtapas(SolicitacaoWrapper solicitacaoWrapper) {
        this.listWrapperProximasEtapas = new ArrayList<>();
        this.listWrapperProximasEtapas = consumerTramitacao.getProximasEtapas(solicitacaoWrapper.getTramitacaoSolicitacaoWrapper().getIdEtapa());
        atualizarProximasEtapas();
    }

    private void atualizarProximasEtapas() {
        if (validaTramite()) {
            Iterator<KeyValueWrapper> keyValueWrapperIterator = listWrapperProximasEtapas.iterator();
            while (keyValueWrapperIterator.hasNext()) {
                KeyValueWrapper keyValueWrapper = keyValueWrapperIterator.next();
                if (!keyValueWrapper.getValue().equalsIgnoreCase("Concluído")) {
                    listWrapperProximasEtapas.remove(keyValueWrapper);
                }
            }
        }
    }

    public boolean validaTramite() {
        try {
            return consumerTramitacao.validaTramitacaoByPessoaAndTramitacao(buildValidarTramitacaoWrapper());
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Ocorreu um erro insperado. Favor contate o suporte.");
            e.printStackTrace();
        }
        return false;
    }

    public List<KeyValueWrapper> getCentrosInformacaoByEtapa(Integer idEtapa) {
        this.keyValueTipoEncaminhamento = consumerTramitacao.getTipoEncaminhamentoByEtapa(idEtapa);
        return consumerTramitacao.getCentrosInformacaoByEtapaKeyValue(idEtapa);
    }

    public List<KeyValueWrapper> getPessoasByCentroInformacao(Integer idCentroInformacao) {
        return consumerTramitacao.getPessoasByCentroInformacaoKeyValue(idCentroInformacao);
    }

    public void assumirSolicitacaoServico() {
        try {
            this.tramitacaoSolicitacaoWrapper = buildTramitacaoAssumirWrapper();
            consumerTramitacao.assumir(this.tramitacaoSolicitacaoWrapper);
            facesUtil.addInfoMessage(null, "A Solicitação foi assumida com sucesso e poderá ser acessada na visão Minha Pauta");
            listSolicitacoesServicos.remove(solicitacaoWrapper);
            model = new SolicitacaoWrapper();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao assumir a Solicitação..");
            e.printStackTrace();
        }

    }

    public String reterSolicitacaoServico() {
        try {
            consumerTramitacao.reter(buildTramitacaoReterWrapper());
            setTramitacao(new Tramitacao());
            listSolicitacoesServicos.remove(solicitacaoWrapper);
            return facesUtil.redirectToPageWithMessage("tramitacao_resultado_localizar.xhtml",
                    "A Solicitação foi retida com sucesso e poderá ser acessada na visão Minha Pauta.", SGIException.Level.INFO);
        } catch (Exception e) {
            e.printStackTrace();
            return facesUtil.redirectToPageWithMessage("tramitacao_resultado_localizar.xhtml",
                    "Ocorreu um erro ao reter a Solicitação.", SGIException.Level.ERROR);
        }
    }

    public PessoaFisica getTecnico() {
        return (PessoaFisica) securityMB.getLoggedIn();
    }

    public String validaTramitarSolicitacaoServicoAtivo() {
        try {
            beginConversation();
            if (verificaSeFoiSelecionadoUmSolicitacaoServico()) return null;
            TramitacaoSolicitacaoWrapper tramitacaoAtual = solicitacaoWrapper.getTramitacaoSolicitacaoWrapper();
            if (tramitacaoAtual.getNomeTecnico() != null) {
                boolean tramitar = validaTramitar(this.solicitacaoWrapper, getTecnico());
                if (tramitar) {
                    return null;
                }
            }
            boolean validacao = consumerTramitacao.validaTramitacaoByPessoaAndTramitacao(buildValidarTramitacaoWrapper());
            if (validacao) {
                facesUtil.addWarningMessage(null, "Esta Solicitação somente pode ser respondida e ser encaminhada para Central de Atendimento (CAT).");
                return null;
            }
            this.tramitacaoSolicitacaoWrapper = new TramitacaoSolicitacaoWrapper();
            return "tramitacao_tramitar.xhtml?faces-redirect=true";
        } catch (Exception e) {
            facesUtil.addWarningMessage(null, "Ocorreu um erro inesperado. Favor contate o suporte.");
            return null;
        }

    }

    public boolean validaTramitar(SolicitacaoWrapper solicitacaoWrapper,
                                  PessoaFisica tecnicoLogado) throws Exception {

        if (!solicitacaoWrapper.getSituacaoProcesso().equals(SituacaoProcesso.ATIVO)) {
            facesUtil.addWarningMessage(null, "Somente solicitações Ativas podem ser tramitadas.");
            return true;
        }

        TramitacaoSolicitacaoWrapper tramitacaoAtual = solicitacaoWrapper.getTramitacaoSolicitacaoWrapper();
        if (!tramitacaoAtual.getNomeTecnico().equals(tecnicoLogado.getNomePessoa())) {
            facesUtil.addWarningMessage(null, "você Não é o responsável pela tramitação atual desta Solicitação..");
            return true;
        }
        return false;
    }

    public String tramitarProcesso() {
        this.tramitacaoSolicitacaoWrapper.setIdSolicitacaoServicoTramitada(this.solicitacaoWrapper.getId());
        try {
            this.solicitacaoWrapper = this.consumerTramitacao.tramitar(this.tramitacaoSolicitacaoWrapper);
            setTramitacao(new Tramitacao());
            listSolicitacoesServicos.remove(solicitacaoWrapper);
            this.tramitacaoSolicitacaoWrapper = new TramitacaoSolicitacaoWrapper();
            return facesUtil.redirectToPageWithMessage(atualizarVisao("MINHA_PAUTA"),
                    "A solicitação " + solicitacaoWrapper.getNumero() + " foi tramitada com sucesso.", SGIException.Level.INFO);
        } catch (Exception e) {
            e.printStackTrace();
            this.tramitacaoSolicitacaoWrapper = new TramitacaoSolicitacaoWrapper();
            return facesUtil.redirectToPageWithMessage("minha_pauta.xhtml",
                    e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public String validaViewWrapperProcesso() {
        beginConversation();

        try {
            if (verificaSeFoiSelecionadoUmSolicitacaoServico()) return null;
            if (!SituacaoProcesso.PRE_PROCESSO.equals(this.model.getSituacaoProcesso())) {
                facesUtil.addWarningMessage(null, "Somente solicitações em Pré-processo podem ser formalizadas.");
                return null;
            }
            if (!SituacaoSolicitacao.CRIADA.equals(this.solicitacaoWrapper.getSituacaoSolicitacao())) {
                facesUtil.addWarningMessage(null, "Somente solicitações na situação Criada podem ser formalizadas.");
                return null;
            }
            TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitacaoServicoWrapper = getTipoProcessoSolicitacaoServico(solicitacaoWrapper.getTipoSolicitacao().toString());
            carregaDocumentosSolicitacaoServico();
            findCarByNumero();
            setPathTipoSolicitacaoDetail(tipoProcessoSolicitacaoServicoWrapper);
            tramitacao = new Tramitacao();
            return facesUtil.redirectToPage("tramitacao_formar.xhtml");
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        } catch (Exception e) {
            facesUtil.addMessage(null, e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public String cancel() {
        endConversation();
        if (securityMB.hasUserPermissionInModule(securityMB.getCodigo(), false, "NOVAS_SOLICITACOES")) {
            return atualizarVisao(VisaoSolicitacaoServicoInterno.NOVAS_SOLICITACOES.toString());
        } else {
            return atualizarVisao(VisaoSolicitacaoServicoInterno.PAUTA_GERAL.toString());
        }
    }

    public void formarProcesso() {
        try {
            consumerTramitacao.formalizar(buildTramitacaoWrapper());
            listSolicitacoesServicos = getNovasSolicitacoes();
            facesUtil.getNavigationHandler().performNavigation("novas_solicitacoes.xhtml?faces-redirect=true");
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public List<SolicitacaoWrapper> getListMinhaPauta() {
        try {
            return consumerSolicitacaoServico.getListMinhaPauta(securityMB.getLoggedIn());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<SolicitacaoWrapper> getSolicitacaoServicosPautaGeral() {
        try {
            Pessoa pessoa = securityMB.getLoggedIn();
            return this.solicitacaoWrappers = consumerSolicitacaoServico.findPautaGeralSolicitacaoServico(pessoa);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public boolean verificaSeFoiSelecionadoUmSolicitacaoServico() {
        if (!foiSelecionadoAlgumSolicitacaoServico()) {
            facesUtil.addWarningMessage(null, "Favor selecionar uma Solicitação para esta operação. ");
            return true;
        }
        if (solicitacaoWrapper != null) {
            model = solicitacaoWrapper;
        }
        return false;
    }

    private boolean foiSelecionadoAlgumSolicitacaoServico() {
        if (this.solicitacaoWrapper == null) {
            return solicitacaoWrapper != null;
        }
        return true;
    }

    public String cancelarAnaliseSolicitacaoServico() {
        limparFormularioAnalise();
        return "minha_pauta.xhtml?faces-redirect=true";
    }

    private void limparFormularioAnalise() {
        this.solicitacaoWrapper.setArquivoResposta(null);
        this.solicitacaoWrapper.setDescricaoResposta(null);
    }

    public String cancelarReterProcesso() {
        return "tramitacao_resultado_localizar.xhtml?faces-redirect=true";
    }

    public String cancelarTramitarProcesso() {
        return "minha_pauta.xhtml?faces-redirect=true";
    }

    public VisaoSolicitacaoServicoInterno getVisao() {
        if (visao == null) {
            if (securityMB.hasUserPermissionInModule(securityMB.getCodigo(), false, "MINHAPAUTA_PROCESSO")) {
                atualizarVisao("MINHA_PAUTA");
            } else {
                atualizarVisao("PESQUISAR");
            }
        }
        return visao;
    }

    public void setVisao(VisaoSolicitacaoServicoInterno visao) {
        this.visao = visao;
    }

    public List<SolicitacaoWrapper> getNovasSolicitacoes() {
        try {
            return consumerSolicitacaoServico.findNovasSolicitacoesSolicitacaoServico();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String fechar() {
        String toPage = facesUtil.redirectToPage(lastPage);
        lastPage = null;
        return toPage;
    }

    private void setPathTipoSolicitacaoDetail(TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitcao) {
        setSourcePageTipoSolicitacaoDadosGerais("/solicitacao/analise/include/" + tipoProcessoSolicitcao.getPath() + "/includes/detail_dadosgerais.xhtml");
        setSourcePageTipoSolicitacaoAnexos("/solicitacao/analise/includes_detail/detail_anexos.xhtml");
        setSourcePageTipoSolicitacaoTramitacoes("/solicitacao/analise/includes_detail/detail_tramitacoes.xhtml");
    }

    public String limparFiltrados() {
        clearFilters();
        return findFilters();
    }

    public List<Integer> generateSituacaoIdList() {
        List<Integer> situacoesId = new ArrayList<>();
        for (SituacaoSolicitacao situacao : situacaoDualList.getTarget()) {
            situacoesId.add(situacao.getId());
        }
        return situacoesId;
    }

    public List<Integer> generateEtapaIdList() {
        List<Integer> etapasId = new ArrayList<>();
        List<KeyValueWrapper> etapasList = etapasDualList.getTarget();
        for (KeyValueWrapper etapa : etapasList) {
            etapasId.add(etapa.getId());
        }
        return etapasId;
    }

    public List<KeyValueWrapper> populaCentroInformacao() {
        try {
            return consumerSolicitacaoServico.findCentroInformacao();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void dualListEtapas() {
        try {
            etapaSource = consumerSolicitacaoServico.findEtapas();
        } catch (Exception e) {
            e.printStackTrace();
            etapaSource = new ArrayList<>();
        }
    }

    public List<CentroInformacao> getSetores() {
        if (model != null && model.getTramitacaoSolicitacaoWrapper() != null) {
            return consumerTramitacao.getCentrosInformacaoByEtapa(model.getTramitacaoSolicitacaoWrapper().getIdEtapa());
        } else {
            return consumerTramitacao.getCentrosInformacaoForPreProcesso(model.getTipoProcesso().getFluxo().getId());
        }

    }

    private void carregaDocumentosSolicitacaoServico() {
        try {
            List<DocumentoSolicitacaoWrapper> documentosSolicitacaoServico = consumerSolicitacaoServicoExterno.getDocumentosSolicitacaoBySolicitacao(solicitacaoWrapper);
            solicitacaoWrapper.setDocumentos(documentosSolicitacaoServico);
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao buscar os documentos anexados é Solicitação: "
                    + model.getId());
        }
    }

    public String validaReterProcesso() {
        try {
            if (solicitacaoWrapper == null) {
                facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }
            if (!SituacaoProcesso.ATIVO.equals(this.solicitacaoWrapper.getSituacaoProcesso())) {
                facesUtil.addWarningMessage(null, "Somente solicitações Ativas podem ser retidas.");
                return null;
            }
            if (securityMB.getLoggedIn().getPkPessoa().equals(solicitacaoWrapper.getTramitacaoSolicitacaoWrapper().getIdTecnico())) {
                facesUtil.addWarningMessage(null, "você já é o técnico responsável pela Solicitação.");
                return null;
            }
            tramitacao = new Tramitacao();
            return "tramitacao_reter.xhtml?faces-redirect=true";
        } catch (Exception e) {
            facesUtil.addWarningMessage(null, e.getMessage());
            return null;
        }
    }

    public void uploadArquivoResposta(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.solicitacaoWrapper != null) {
                String path = uploadMB.doUpload(event);
                this.solicitacaoWrapper.setArquivoResposta(path);
            }
        }
    }

    public String deferirSolicitacao() {
        try {
            String mensagem = "";
            if (!SituacaoSolicitacao.ACEITA.equals(solicitacaoWrapper.getSituacaoSolicitacao())) {
                facesUtil.addErrorMessage(null, "Somente solicitações com a Situação igual a ACEITA pode ser Deferida.");
                return null;
            }
            if(TipoSolicitacao.CANCELAMENTO_CAR.equals(solicitacaoWrapper.getTipoSolicitacao())) {
                if(solicitacaoWrapper.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoCARWrapper().getCondicaoAnaliseSicar() == null) {
                    facesUtil.addWarningMessage(null, "Preenchimento do campo Fator Motivador é obrigatório.");
                    return null;
                }
            }

            registrarTecnicoResponsavel();
            solicitacaoWrapper = consumerSolicitacaoServico.deferirAnaliseSolicitacao(solicitacaoWrapper);
            PessoaFisicaWrapper pessoaFisicaWrapper = consumerSolicitacaoServico.findPessoaFisicaById(solicitacaoWrapper.getUsuarioSolicitante());
            if(TipoSolicitacao.CANCELAMENTO_CAR.equals(solicitacaoWrapper.getTipoSolicitacao())) {
                mensagem = "O car de número " + solicitacaoWrapper.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoCARWrapper().getCarOrigem()+" já pode ser cancelado.";
            }
            emailServicosUtil.enviaEmailSolicitacaoServico(pessoaFisicaWrapper, solicitacaoWrapper, mensagem, "solicitacao/templates/emailsolicitacaodeferida.html");
            endConversation();
        }  catch (FalhaEnvioEmailException e) {
            endConversation();
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
            return null;
        }

        return facesUtil.redirectToPageWithMessage("minha_pauta.xhtml", "análise da Solicitacao " + solicitacaoWrapper.getNumero() + " deferida com sucesso.", SGIException.Level.INFO);
    }

    public String indeferirSolicitacao() {
        if (!SituacaoSolicitacao.ACEITA.equals(solicitacaoWrapper.getSituacaoSolicitacao())) {
            facesUtil.addErrorMessage(null, "Somente solicitações com a Situação igual a ACEITA pode ser Deferida.");
            return null;
        }

        try {
            String mensagem = "";
            registrarTecnicoResponsavel();
            solicitacaoWrapper = consumerSolicitacaoServico.indeferirSolicitacao(solicitacaoWrapper);
            PessoaFisicaWrapper pessoaFisicaWrapper = consumerSolicitacaoServico.findPessoaFisicaById(solicitacaoWrapper.getUsuarioSolicitante());
            if(TipoSolicitacao.CANCELAMENTO_CAR.equals(solicitacaoWrapper.getTipoSolicitacao())) {
                mensagem = "O car de número " + solicitacaoWrapper.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoCARWrapper().getCarOrigem()+" Não poderá ser cancelado.";
            }
            emailServicosUtil.enviaEmailSolicitacaoServico(pessoaFisicaWrapper, solicitacaoWrapper, mensagem, "solicitacao/templates/emailsolicitacaoindeferida.html");
            endConversation();
        }  catch (FalhaEnvioEmailException e) {
            endConversation();
            e.printStackTrace();
            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addWarningMessage(null, e.getMessage());
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
            return null;
        }

        return facesUtil.redirectToPageWithMessage("minha_pauta.xhtml", "análise da Solicitacao " + solicitacaoWrapper.getNumero() + " indeferida com sucesso.", SGIException.Level.INFO);
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public Tramitacao getTramitacao() {
        return tramitacao;
    }

    public void setTramitacao(Tramitacao tramitacao) {
        this.tramitacao = tramitacao;
    }

    private TramitacaoSolicitacaoWrapper buildTramitacaoReterWrapper() {
        return new TramitacaoSolicitacaoWrapper(
                solicitacaoWrapper.getId(),
                securityMB.getLoggedIn().getPkPessoa(),
                solicitacaoWrapper.getTramitacaoSolicitacaoWrapper().getIdSetor());
    }

    public TramitacaoSolicitacaoServicoWrapper buildTramitacaoWrapper() {
        return new TramitacaoSolicitacaoServicoWrapper(model.getId(), setorSelected.getId(),
                securityMB.getLoggedIn().getPkPessoa(), tramitacao.getComentario());
    }

    public String viewDetalhes() throws Exception {
        beginConversation();
        if (verificaSeFoiSelecionadoUmSolicitacaoServico()) return null;
        lastPage = getCurrentPage();
        TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitacaoServicoWrapper = getTipoProcessoSolicitacaoServico(solicitacaoWrapper.getTipoSolicitacao().toString());
        findCarByNumero();
        carregaDetalhesSolicitacao();
        setPathTipoSolicitacaoDetail(tipoProcessoSolicitacaoServicoWrapper);
        return facesUtil.redirectToPage("/solicitacao/analise/detail.xhtml");
    }

    public Date getDataAtual() {
        return dataAtual;
    }

    public void setDataAtual(Date dataAtual) {
        this.dataAtual = dataAtual;
    }

    public List<KeyValueWrapper> getListWrapperProximasEtapas() {
        return listWrapperProximasEtapas;
    }

    public void setListWrapperProximasEtapas(List<KeyValueWrapper> listWrapperProximasEtapas) {
        this.listWrapperProximasEtapas = listWrapperProximasEtapas;
    }

    private TramitacaoSolicitacaoWrapper buildTramitacaoAssumirWrapper() {
        return new TramitacaoSolicitacaoWrapper(solicitacaoWrapper.getId(), securityMB.getLoggedIn().getPkPessoa());
    }

    private TramitacaoSolicitacaoWrapper buildValidarTramitacaoWrapper() {
        return new TramitacaoSolicitacaoWrapper(solicitacaoWrapper.getId(), securityMB.getLoggedIn().getPkPessoa());
    }

    public CentroInformacao getSetorSelected() {
        return setorSelected;
    }

    public String analisarSolicitacaoServico() {

        if (this.solicitacaoWrapper == null) {
            facesUtil.addWarningMessage(null, "Favor selecionar uma Solicitação para esta operação. ");
            return null;
        }

        if (!SituacaoSolicitacao.ACEITA.equals(solicitacaoWrapper.getSituacaoSolicitacao())) {
            facesUtil.addErrorMessage(null, "Somente serão analisadas solicitações com a Situação igual a ACEITA. ");
            return null;
        }
        carregaDocumentosSolicitacaoServico();
        findCarByNumero();
        return "/solicitacao/analise/analisar?faces-redirect=true";

    }

    public String recusarFormarProcesso() {
        try {
            validacaoUtil.assertRequired(this.solicitacaoWrapper.getDescricaoResposta(), "Motivo da Recusa - Preenchimento obrigatório");
            if (!validacaoUtil.isValid()) {
                return null;
            }
            try {
                registrarTecnicoResponsavel();
                solicitacaoWrapper = consumerSolicitacaoServico.indeferirSolicitacao(solicitacaoWrapper);
            } catch (Exception e) {
                e.printStackTrace();
            }
            atualizarVisao(VisaoSolicitacaoServicoInterno.NOVAS_SOLICITACOES.toString());
            return facesUtil.redirectToPageWithMessage("novas_solicitacoes.xhtml", "Solicitação " + solicitacaoWrapper.getNumero() + " recusada com sucesso.", SGIException.Level.INFO);

        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    @Override
    public String viewDefault(Boolean endConversation) {
        super.viewDefault(endConversation);
        return "tramitacao_resultado_localizar.xhtml?faces-redirect=true";
    }

    public DocumentoMbUtil getDocumentoMbUtil() {
        return documentoMbUtil;
    }

    public void setDocumentoMbUtil(DocumentoMbUtil documentoMbUtil) {
        this.documentoMbUtil = documentoMbUtil;
    }

    public UploadMB getUploadMB() {
        return uploadMB;
    }

    public void setUploadMB(UploadMB uploadMB) {
        this.uploadMB = uploadMB;
    }

    public ConsumerSolicitacaoServicoInterno getConsumerSolicitacaoServico() {
        return consumerSolicitacaoServico;
    }

    public void setConsumerSolicitacaoServico(ConsumerSolicitacaoServicoInterno consumerSolicitacaoServico) {
        this.consumerSolicitacaoServico = consumerSolicitacaoServico;
    }

    public ConsumerTramitacaoSolicitacao getConsumerTramitacao() {
        return consumerTramitacao;
    }

    public void setConsumerTramitacao(ConsumerTramitacaoSolicitacao consumerTramitacao) {
        this.consumerTramitacao = consumerTramitacao;
    }

    public TramitacaoUtil getTramitacaoUtil() {
        return tramitacaoUtil;
    }

    public void setTramitacaoUtil(TramitacaoUtil tramitacaoUtil) {
        this.tramitacaoUtil = tramitacaoUtil;
    }

    public List<SolicitacaoWrapper> getListSolicitacoesServicos() {
        return listSolicitacoesServicos;
    }

    public void setListSolicitacoesServicos(List<SolicitacaoWrapper> listSolicitacoesServicos) {
        this.listSolicitacoesServicos = listSolicitacoesServicos;
    }

    public KeyValueWrapper getKeyValueTipoEncaminhamento() {
        return keyValueTipoEncaminhamento;
    }

    public void setKeyValueTipoEncaminhamento(KeyValueWrapper keyValueTipoEncaminhamento) {
        this.keyValueTipoEncaminhamento = keyValueTipoEncaminhamento;
    }

    public void setSetorSelected(CentroInformacao setorSelected) {
        this.setorSelected = setorSelected;
    }

    public List<DocumentoSolicitacaoWrapper> getDocumentosInternos() {
        return documentosInternos;
    }

    public void setDocumentosInternos(List<DocumentoSolicitacaoWrapper> documentosInternos) {
        this.documentosInternos = documentosInternos;
    }

    public DocumentoSolicitacaoWrapper getAnexoSelecionado() {
        return anexoSelecionado;
    }

    public void setAnexoSelecionado(DocumentoSolicitacaoWrapper anexoSelecionado) {
        this.anexoSelecionado = anexoSelecionado;
    }

    public DualListModel<SituacaoSolicitacao> getSituacaoDualList() {
        return situacaoDualList;
    }

    public void setSituacaoDualList(DualListModel<SituacaoSolicitacao> situacaoDualList) {
        this.situacaoDualList = situacaoDualList;
    }

    public List<SituacaoSolicitacao> getSituacaoSolicitacaoServicoTarget() {
        return situacaoSolicitacaoServicoTarget;
    }

    public void setSituacaoSolicitacaoServicoTarget(List<SituacaoSolicitacao> situacaoSolicitacaoServicoTarget) {
        this.situacaoSolicitacaoServicoTarget = situacaoSolicitacaoServicoTarget;
    }

    public List<SituacaoSolicitacao> getSituacaoSolicitacaoServicoSource() {
        return situacaoSolicitacaoServicoSource;
    }

    public void setSituacaoSolicitacaoServicoSource(List<SituacaoSolicitacao> situacaoSolicitacaoServicoSource) {
        this.situacaoSolicitacaoServicoSource = situacaoSolicitacaoServicoSource;
    }

    public Date[] getDatafiltro() {
        return datafiltro;
    }

    public void setDatafiltro(Date[] datafiltro) {
        this.datafiltro = datafiltro;
    }

    public Integer getIdSetorSelected() {
        return idSetorSelected;
    }

    public void setIdSetorSelected(Integer idSetorSelected) {
        this.idSetorSelected = idSetorSelected;
    }

    public SolicitacaoServico getSolicitacaoServicoMinisterioPublico() {
        return solicitacaoServico;
    }

    public void setSolicitacaoServicoMinisterioPublico(SolicitacaoServico solicitacaoServico) {
        this.solicitacaoServico = solicitacaoServico;
    }

    public List<SolicitacaoWrapper> getSolicitacaoWrappers() {
        return solicitacaoWrappers;
    }

    public void setSolicitacaoWrappers(List<SolicitacaoWrapper> solicitacaoWrappers) {
        this.solicitacaoWrappers = solicitacaoWrappers;
    }

    public TramitacaoSolicitacaoWrapper getTramitacaoSolicitacaoWrapper() {
        return tramitacaoSolicitacaoWrapper;
    }

    public void setTramitacaoSolicitacaoWrapper(TramitacaoSolicitacaoWrapper tramitacaoSolicitacaoWrapper) {
        this.tramitacaoSolicitacaoWrapper = tramitacaoSolicitacaoWrapper;
    }

    public String calculaTempoDecorridoDaCriacao(SolicitacaoWrapper solicitacaoWrapper) {
        Integer tempo = 0;
        if (solicitacaoWrapper.getDataEdicao() == null) {
            if (solicitacaoWrapper.getDataCriacao() != null) {
                tempo = calculaTempo(solicitacaoWrapper.getDataCriacao());
            } else {
                return "----";
            }
        } else {
            tempo = calculaTempo(solicitacaoWrapper.getDataEdicao());
        }
        return formatDataPorExtenso(tempo);
    }

    private Integer calculaTempo(Date dataInicialSolicitacao) {
        try {
            return DateUtil.getDaysElapsed(dataInicialSolicitacao);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    private String formatDataPorExtenso(Integer data) {
        if (data == null) {
            return "erro";
        } else if (data > 1) {
            return data + " dias ";
        } else {
            return data + " dia ";
        }
    }

    public String getSourcePageTipoSolicitacaoDadosGerais() {
        return sourcePageTipoSolicitacaoDadosGerais;
    }

    public void setSourcePageTipoSolicitacaoDadosGerais(String sourcePageTipoSolicitacaoDadosGerais) {
        this.sourcePageTipoSolicitacaoDadosGerais = sourcePageTipoSolicitacaoDadosGerais;
    }

    public String getSourcePageTipoSolicitacaoAnexos() {
        return sourcePageTipoSolicitacaoAnexos;
    }

    public void setSourcePageTipoSolicitacaoAnexos(String sourcePageTipoSolicitacaoAnexos) {
        this.sourcePageTipoSolicitacaoAnexos = sourcePageTipoSolicitacaoAnexos;
    }

    public String getSourcePageTipoSolicitacaoTramitacoes() {
        return sourcePageTipoSolicitacaoTramitacoes;
    }

    public void setSourcePageTipoSolicitacaoTramitacoes(String sourcePageTipoSolicitacaoTramitacoes) {
        this.sourcePageTipoSolicitacaoTramitacoes = sourcePageTipoSolicitacaoTramitacoes;
    }

    public SolicitacaoWrapper getSolicitacaoWrapper() {
        return solicitacaoWrapper;
    }

    public void setSolicitacaoWrapper(SolicitacaoWrapper solicitacaoWrapper) {
        this.solicitacaoWrapper = solicitacaoWrapper;
        if (solicitacaoWrapper != null && solicitacaoWrapper.getId() != null) {
            this.model = consumerSolicitacaoServico.findById(solicitacaoWrapper.getId());
        } else {
            this.model = null;
        }
    }

    public List<ProcessoAdministrativoDocumento> getListDocumentosTecnicoSolicitacao() {
        return listDocumentosTecnicoSolicitacao;
    }

    public void setListDocumentosTecnicoSolicitacao(List<ProcessoAdministrativoDocumento> listDocumentosTecnicoSolicitacao) {
        this.listDocumentosTecnicoSolicitacao = listDocumentosTecnicoSolicitacao;
    }

    public String getMotivoRecusaFormar() {
        return motivoRecusaFormar;
    }

    public void setMotivoRecusaFormar(String motivoRecusaFormar) {
        this.motivoRecusaFormar = motivoRecusaFormar;
    }

    private String getCurrentPage() {
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        return request.getRequestURI();
    }

    @EnableClientResponseInterceptor
    public String lazySearch() {
        filters.put("ativo", true);
        filters.put("tipoSolicitacao", tipoSolicitacaoDualList.getTarget());
        filters.put("tipoProcesso.categoriaServico.areaInteresse", generateAreaInteresseIdList());
        return super.lazySearch();
    }

    private void atualizarDadosTelaLocalizar() {
        areasInteresseTarget = new ArrayList<>();
        tipoSolicitacaoTarget = new ArrayList<>();
        filters = new HashMap<>();
        setAreasInteresseDualList(new DualListModel<AreaInteresse>(areasInteresseSource, areasInteresseTarget));
        setTipoSolicitacaoDualList(new DualListModel<TipoSolicitacao>(tipoSolicitacaoSource, tipoSolicitacaoTarget));
    }

    public String findFilters() {
        Date dataInicio = null;
        Date dataFim = null;
        if (filters.get("dataCriacao1") != null) {
            dataInicio = (Date) filters.get("dataCriacao1");
        }
        if (filters.get("dataCriacao2") != null) {
            dataFim = (Date) filters.get("dataCriacao2");
        }
        if (dataInicio != null && dataFim != null && dataFim.before(dataInicio)) {
            this.facesUtil.addWarningMessage(null, "O perãodo entre as datas é inválido. A data fim está com valor anterior é data iníiicio.");
            return null;
        }

        filters.put("ativo", true);
        filters.put("tipoProcesso.categoriaServico.areaInteresse", generateAreaInteresseIdList());
        filters.put("tipoSolicitacao", tipoSolicitacaoDualList.getTarget());
        lazySearch();
        setVisao(VisaoSolicitacaoServicoInterno.PESQUISAR);
        return "tramitacao_resultado_localizar.xhtml?faces-redirect=true";
    }

    public List<Integer> generateAreaInteresseIdList() {
        List<Integer> areasInteresseId = new ArrayList<>();
        if (areasInteresseDualList != null) {
            List<AreaInteresse> areasInteresseList = areasInteresseDualList.getTarget();
            for (AreaInteresse areaInteresse : areasInteresseList) {
                areasInteresseId.add(areaInteresse.getId());
            }
        }
        return areasInteresseId;
    }

    public List<Integer> generateTipoSolicitacaoIdList() {
        List<Integer> tipoSolicitacaoId = new ArrayList<>();
        if (tipoSolicitacaoDualList != null) {
            List<TipoSolicitacao> tipoSolicitacaoList = tipoSolicitacaoDualList.getTarget();
            for (TipoSolicitacao tipoSolicitacao : tipoSolicitacaoList) {
                tipoSolicitacaoId.add(tipoSolicitacao.getId());
            }
        }
        return tipoSolicitacaoId;
    }

    public void populaTecnicosCI() {
        listTecnicosCI.clear();
        listTecnicosCI.addAll(getPessoasByCentroInformacao(Integer.parseInt(this.filters.get("tramitacaoAtual.centroInformacao.id").toString())));
    }

    public void clearFilters() {
        super.clearFilters();
        filters.clear();
        setAreasInteresseDualList(new DualListModel<>(areasInteresseSource, areasInteresseTarget));
        setTipoSolicitacaoDualList(new DualListModel<TipoSolicitacao>(tipoSolicitacaoSource, tipoSolicitacaoTarget));
        ComponentsJsfUtil.clearComponent();
    }

    public List<TipoProcessoSolicitacaoServicoWrapper> getTipoProcessoSolicitacaoServicoWrappers() {
        return tipoProcessoSolicitacaoServicoWrappers;
    }

    public void setTipoProcessoSolicitacaoServicoWrappers(List<TipoProcessoSolicitacaoServicoWrapper> tipoProcessoSolicitacaoServicoWrappers) {
        this.tipoProcessoSolicitacaoServicoWrappers = tipoProcessoSolicitacaoServicoWrappers;
    }

    public TipoProcessoSolicitacaoServicoWrapper getTipoProcessoSolicitacaoServicoWrapper() {
        return tipoProcessoSolicitacaoServicoWrapper;
    }

    public void setTipoProcessoSolicitacaoServicoWrapper(TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitacaoServicoWrapper) {
        this.tipoProcessoSolicitacaoServicoWrapper = tipoProcessoSolicitacaoServicoWrapper;
    }

    public DualListModel<AreaInteresse> getAreasInteresseDualList() {
        return areasInteresseDualList;
    }

    public void setAreasInteresseDualList(DualListModel<AreaInteresse> areasInteresseDualList) {
        this.areasInteresseDualList = areasInteresseDualList;
    }

    public List<AreaInteresse> getAreasInteresseSource() {
        return areasInteresseSource;
    }

    public void setAreasInteresseSource(List<AreaInteresse> areasInteresseSource) {
        this.areasInteresseSource = areasInteresseSource;
    }

    public List<AreaInteresse> getAreasInteresseTarget() {
        return areasInteresseTarget;
    }

    public void setAreasInteresseTarget(List<AreaInteresse> areasInteresseTarget) {
        this.areasInteresseTarget = areasInteresseTarget;
    }

    public DualListModel<TipoSolicitacao> getTipoSolicitacaoDualList() {
        return tipoSolicitacaoDualList;
    }

    public void setTipoSolicitacaoDualList(DualListModel<TipoSolicitacao> tipoSolicitacaoDualList) {
        this.tipoSolicitacaoDualList = tipoSolicitacaoDualList;
    }

    public List<TipoSolicitacao> getTipoSolicitacaoSource() {
        return tipoSolicitacaoSource;
    }

    public void setTipoSolicitacaoSource(List<TipoSolicitacao> tipoSolicitacaoSource) {
        this.tipoSolicitacaoSource = tipoSolicitacaoSource;
    }

    public List<TipoSolicitacao> getTipoSolicitacaoTarget() {
        return tipoSolicitacaoTarget;
    }

    public void setTipoSolicitacaoTarget(List<TipoSolicitacao> tipoSolicitacaoTarget) {
        this.tipoSolicitacaoTarget = tipoSolicitacaoTarget;
    }

    public String getSourcePageTipoSolicitacao() {
        return sourcePageTipoSolicitacao;
    }

    public void setSourcePageTipoSolicitacao(String sourcePageTipoSolicitacao) {
        this.sourcePageTipoSolicitacao = sourcePageTipoSolicitacao;
    }

    public List<SituacaoSolicitacao> getListSituacaoSolicitacao() {
        return Arrays.asList(SituacaoSolicitacao.values());
    }

    public List<KeyValueWrapper> getListTecnicosCI() {
        return listTecnicosCI;
    }

    public void setListTecnicosCI(List<KeyValueWrapper> listTecnicosCI) {
        this.listTecnicosCI = listTecnicosCI;
    }

    public List<KeyValueWrapper> getCentroInformacaoList() {
        return centroInformacaoList;
    }

    public void setCentroInformacaoList(List<KeyValueWrapper> centroInformacaoList) {
        this.centroInformacaoList = centroInformacaoList;
    }

    public void sendEmailSolicitacaoDeferida(Pessoa pessoa, SolicitacaoWrapper solicitacaoWrapper)
            throws SGIException {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }

            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile("");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", solicitacaoWrapper.getNomeUsuarioSolicitante());
            map.put("SOLICITACAO.TIPO", solicitacaoWrapper.getTipoSolicitacao().getValor());
            map.put("SOLICITACAO.NUMERO", solicitacaoWrapper.getNumero());
            map.put("PESSOA.EMAIL", pessoa.getEmail());

            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
//            String messageBody = XMail.transformMailTemplate(messageTemplate,
//                    map);
            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
            //mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIException(message, SGIException.Level.WARNING);
        }
    }

    public boolean solicitacaoEhreferenteATcrae() {
        if (TipoSolicitacao.RETIF_TCRAE.equals(solicitacaoWrapper.getTipoSolicitacao()) ||
                TipoSolicitacao.SERVICO_TCRAE.equals(solicitacaoWrapper.getTipoSolicitacao())) {
            return true;
        }
        return false;
    }

    public void findCarByNumero() {
        try {
            CarSolicitacaoWrapper carWrapper = consumerSolicitacaoServico.findCarByNumero(solicitacaoWrapper.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoCARWrapper().getCarOrigem());
            setIdCar(carWrapper.getIdCar());
            if (solicitacaoWrapper.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoCARWrapper().getCarDestino() != null) {
                CarSolicitacaoWrapper carWrapperDestino = consumerSolicitacaoServico.findCarByNumero(solicitacaoWrapper.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoCARWrapper().getCarDestino());
                setIdCarDestino(carWrapperDestino.getIdCar());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Integer getIdCar() {
        return idCar;
    }

    public void setIdCar(Integer idCar) {
        this.idCar = idCar;
    }

    public Integer getIdCarDestino() {
        return idCarDestino;
    }

    public void setIdCarDestino(Integer idCarDestino) {
        this.idCarDestino = idCarDestino;
    }

    public List<CondicaoAnaliseSicar> getGrupoCancelados() {
        return CondicaoAnaliseSicar.getGrupoCancelados();
    }

    public List<String> getArquivosParaGaleria() {
        List<String> arquivos = new ArrayList<String>();

        if (this.model.getDocumentos() != null) {
            for (DocumentoSolicitacaoWrapper documento : this.solicitacaoWrapper.getDocumentos()) {
                arquivos.add(documento.getArquivo());
            }
        }
        return arquivos;
    }

    public void setArquivosParaGaleria(List<String> arquivosParaGaleria) {
        this.arquivosParaGaleria = arquivosParaGaleria;
    }



}