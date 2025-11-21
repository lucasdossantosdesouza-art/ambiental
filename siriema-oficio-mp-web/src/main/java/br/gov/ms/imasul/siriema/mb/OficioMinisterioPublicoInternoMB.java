package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.consumer.*;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.domain.SituacaoProcesso;
import br.gov.ms.imasul.siriema.domain.VisaoOficioMPInterno;
import br.gov.ms.imasul.siriema.domain.wrapper.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.mb.util.DocumentoMbUtil;
import br.gov.ms.imasul.siriema.mb.util.TramitacaoUtil;
import br.gov.ms.imasul.siriema.mb.util.ValidaTramitacaoMbUtil;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.FileDownloadUtil;
import br.gov.ms.imasul.siriema.util.LoggerUtil;
import br.gov.ms.imasul.siriema.util.jsf.ComponentsJsfUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.view.mb.BaseCDIMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.DualListModel;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.text.ParseException;
import java.util.*;

@Named
@ConversationScoped
public class OficioMinisterioPublicoInternoMB extends BaseCDIMB<OficioMinisterioPublico> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private SecurityMB securityMB;

    @Inject
    private LoggerUtil loggerUtil;

    @Inject
    DocumentoMbUtil documentoMbUtil;

    @Inject
    ValidaTramitacaoMbUtil validaTramitacaoMbUtil;

    @Inject
    FileDownloadUtil fileDownloadUtil;

    @Inject
    UploadMB uploadMB;

    @Inject
    private ConsumerOficioMinisterioPublicoInterno consumerOficioInterno;

    @Inject
    private ConsumerOficioMinisterioPublicoPrazoDilacao consumerOficioMinisterioPublicoPrazoDilacao;

    @Inject
    private ConsumerOficioMinisterioPublico consumer;

    @Inject
    private ConsumerTramitacaoOficio consumerTramitacao;

    @Inject
    private ConsumerParecerOficio consumerParecerOficio;

    @Inject
    private TramitacaoUtil tramitacaoUtil;

    private String caminhoArquivoVisualizador;
    private OficioMinisterioPublico oficio;
    private VisaoOficioMPInterno visao;
    private List<OficioMinisterioPublico> listOficios;
    private List<OficioMinisterioPublico> listOficiosComDiligencias;
    private Tramitacao tramitacao;
    private TramitacaoWrapper tramitacaoWrapper;
    private Date dataAtual;
    private List<KeyValueWrapper> listWrapperProximasEtapas;
    private KeyValueWrapper keyValueTipoEncaminhamento;
    private CentroInformacao setorSelected;
    private List<DocumentoAnexadoWrapper> documentosInternos;
    private DocumentoAnexadoWrapper anexoSelecionado;
    private List<ParecerWrapper> pareceres;

    private LocalizarWrapper localizarWrapper;
    private DualListModel<SituacaoOficioMinisterioPublico> situacaoDualList;
    private List<SituacaoOficioMinisterioPublico> situacaoOficioTarget;
    private List<SituacaoOficioMinisterioPublico> situacaoOficioSource;
    private DualListModel<KeyValueWrapper> etapasDualList;
    private List<KeyValueWrapper> etapaSource ;
    private List<KeyValueWrapper> etapaTarget ;
    private Date[] datafiltro;
    private Integer idSetorSelected;
    private Integer prazoDeResposta;

    private String avisoAoPrazoDeDilacaoEscolhido = "";

    private OficioMinisterioPublicoPrazoDilacaoWrapper oficioMinisterioPublicoPrazoDilacaoWrapper;

    public static final Long DAYS_MILLISECONDS = 86400000L;
    public static final Integer HOURS_MILLISECONDS = 3600000;

    private OficioMinisterioPublico oficioMinisterioPublico;

    public OficioMinisterioPublicoInternoMB() {
        this.oficio = new OficioMinisterioPublico();
        this.listOficios = new ArrayList<>();
        this.tramitacao = new Tramitacao();
        this.dataAtual = new Date();
        this.listWrapperProximasEtapas = new ArrayList<>();
        this.tramitacaoWrapper = new TramitacaoWrapper();
        this.tramitacao = new Tramitacao();
        this.documentosInternos = new ArrayList<>();
        this.anexoSelecionado = new DocumentoAnexadoWrapper();
        this.pareceres = new ArrayList<>();
        this.localizarWrapper = new LocalizarWrapper();
        this.situacaoOficioSource = Arrays.asList(SituacaoOficioMinisterioPublico.values());
        this.situacaoOficioTarget =  new ArrayList<>();
        this.datafiltro =  new Date[2];
    }

    @PostConstruct
    private void init() {
        setBo(consumerOficioInterno);
        tramitacaoWrapper = new TramitacaoWrapper();
        consumerTramitacao = new ConsumerTramitacaoOficio();
    }

    public String atualizarVisao(String visao) {
        beginConversation();
        VisaoOficioMPInterno visaoAtual = VisaoOficioMPInterno.valueOf(visao);
        model = new OficioMinisterioPublico();

        listOficios = new ArrayList<OficioMinisterioPublico>();
        if (visaoAtual.equals(VisaoOficioMPInterno.NOVAS_SOLICITACOES)) {
            listOficios = getNovasSolicitacoes();
        } else if (visaoAtual.equals(VisaoOficioMPInterno.PAUTA_GERAL)) {
            listOficios = getOficiosPautaGeral();
        } else if (visaoAtual.equals(VisaoOficioMPInterno.MINHA_PAUTA)) {
            listOficios = getListMinhaPauta();
        } else if (visaoAtual.equals(VisaoOficioMPInterno.PESQUISAR)){
            atualizarDadosTelaLocalizar();
        }

        this.visao = visaoAtual;
        return facesUtil.redirectToPage(visaoAtual.getPath());
    }

    private void atualizarDadosTelaLocalizar() {
        dualListEtapas();
        setorSelected = null;
        etapaTarget = new ArrayList<>();
        situacaoOficioTarget = new ArrayList<>();
        datafiltro = new Date[2];
        filters = new HashMap<>();
        setEtapasDualList(new DualListModel<KeyValueWrapper>(etapaSource, etapaTarget));
        setSituacaoDualList(new DualListModel<SituacaoOficioMinisterioPublico>(situacaoOficioSource, situacaoOficioTarget));
    }

    public void carregarDocumentosInternos() {
        if (model != null) {
            this.documentosInternos = documentoMbUtil.carregaAnexosOficio(model);
        }
    }

    public String viewDocumentosAnexados() {
        beginConversation();
        return facesUtil.redirectToPage("/oficio/analise/documentos_anexados.xhtml");
    }

    public String redirectTelaConsulta(){
        setVisao(VisaoOficioMPInterno.PESQUISAR);
        return "localizar.xhtml";
    }

    public void getProximasEtapas(Etapa etapaAtual) {
        this.listWrapperProximasEtapas = new ArrayList<>();
        this.listWrapperProximasEtapas = consumerTramitacao.getProximasEtapas(etapaAtual);
        atualizarProximasEtapas();
    }

    private void atualizarProximasEtapas(){
        if(validaTramite()){
            Iterator<KeyValueWrapper> keyValueWrapperIterator  = listWrapperProximasEtapas.iterator();
            while(keyValueWrapperIterator.hasNext()){
                KeyValueWrapper keyValueWrapper = keyValueWrapperIterator.next();
                if(!keyValueWrapper.getValue().equalsIgnoreCase("Concluído")){
                    listWrapperProximasEtapas.remove(keyValueWrapper);
                }
            }
        }
    }

    public boolean validaTramite(){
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

    public void assumirOficio() {
        try {
            consumerTramitacao.assumirOficioMinisterioPublico(buildTramitacaoAssumirWrapper());
            facesUtil.addInfoMessage(null, "O processo foi assumido com sucesso e pode ser acessado na visão Minha Pauta");
            listOficios.remove(model);
            model = new OficioMinisterioPublico();
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar assumir Ofício.");
            e.printStackTrace();
        }

    }

    public String reterOficio() {
        try {
            consumerTramitacao.reterOficio(buildTramitacaoReterWrapper());
            setTramitacao(new Tramitacao());
            listOficios.remove(model);
            return facesUtil.redirectToPageWithMessage("tramitacao_resultado_localizar.xhtml",
                    "O Ofício foi retido com sucesso e pode ser acessado na visão Minha Pauta.", SGIException.Level.INFO);
        } catch (Exception e) {
            e.printStackTrace();
            return facesUtil.redirectToPageWithMessage("tramitacao_resultado_localizar.xhtml",
                    "Ocorreu um erro ao tentar reter Ofício.", SGIException.Level.ERROR);
        }
    }

    public PessoaFisica getTecnico() {
        return (PessoaFisica) securityMB.getLoggedIn();
    }

    public String validaTramitarOficioAtivo() {
        try {
            beginConversation();
            if (verificaSeFoiSelecionadoUmOficio()) return null;
            tramitacaoUtil.validaTramitar(model, getTecnico());
            boolean validacao = consumerTramitacao.validaTramitacaoByPessoaAndTramitacao(buildValidarTramitacaoWrapper());
            if(validacao){
                facesUtil.addWarningMessage(null, "Este Ofício somente pode ser respondido e ser encaminhado para Central de Atendimento (CAT).");
                return null;
            }
            return "tramitacao_tramitar.xhtml?faces-redirect=true";
        } catch (Exception e) {
            facesUtil.addWarningMessage(null, "Ocorreu um erro inesperado. Favor contate o suporte.");
            return null;
        }

    }

    public String validaDilacaoPrazo(){
        if(model.getDataPrazoDilacao() == null){
            facesUtil.addErrorMessage(null, "Somente é permitido dilatar prazos para ofícios que já foram formados.");
            return null;
        }
        oficioMinisterioPublicoPrazoDilacaoWrapper = new OficioMinisterioPublicoPrazoDilacaoWrapper();
        return "prazo_dilacao.xhtml?faces-redirect=true";
    }

    public String dilacaoDePrazo(){
        try {

            Calendar prazoDilacao = Calendar.getInstance();
            prazoDilacao.setTime(model.getDataPrazoDilacao());
            prazoDilacao.add(Calendar.DAY_OF_MONTH, oficioMinisterioPublicoPrazoDilacaoWrapper.getDiasDilacao());

            oficioMinisterioPublicoPrazoDilacaoWrapper.setDataAntesDilacao(model.getDataPrazoDilacao());
            oficioMinisterioPublicoPrazoDilacaoWrapper.setDataPosDilacao(prazoDilacao.getTime());
            oficioMinisterioPublicoPrazoDilacaoWrapper.setDataSolicitacao(new Date());
            oficioMinisterioPublicoPrazoDilacaoWrapper.setIdUsuarioSolicitante(securityMB.getLoggedIn().getPkPessoa());
            oficioMinisterioPublicoPrazoDilacaoWrapper.setIdOficioMinisterioPublico(model.getId());

            consumerOficioMinisterioPublicoPrazoDilacao.dilatarPrazoOficioMinisterioPublico(oficioMinisterioPublicoPrazoDilacaoWrapper);
            oficioMinisterioPublicoPrazoDilacaoWrapper = new OficioMinisterioPublicoPrazoDilacaoWrapper();
            return getUrlResultadoLocalizar();
        }catch (Exception e){
            facesUtil.addErrorMessage(null, e.getMessage());
        }
        return null;
    }

    public String responsavelPelaDilacao(){
        return securityMB.getLoggedIn().getNomePessoa();
    }

    public void validaOficioSelecionado() {
        if (model == null) {
            facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
        }
    }

    public void nomeVisaoDefaul() {
        this.setVisao(VisaoOficioMPInterno.MINHA_PAUTA);
    }

    public String tramitarProcesso() {
        this.tramitacaoWrapper.setIdOficioTramitado(this.model.getId());
        try {
            model = this.consumerTramitacao.tramitar(tramitacaoWrapper);
            setTramitacao(new Tramitacao());
            listOficios.remove(model);
            tramitacaoWrapper = new TramitacaoWrapper();
            return facesUtil.redirectToPageWithMessage("minha_pauta.xhtml",
                    "O Ofício " + model.getNumeroOficio() + " foi tramitado com sucesso.", SGIException.Level.INFO);
        } catch (Exception e) {
            e.printStackTrace();
            tramitacaoWrapper = new TramitacaoWrapper();
            return facesUtil.redirectToPageWithMessage("minha_pauta.xhtml",
                    e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public String validaViewFormarProcesso() {
        beginConversation();
        try {
            if (verificaSeFoiSelecionadoUmOficio()) return null;
            if (!SituacaoProcesso.PRE_PROCESSO.equals(this.model.getSituacaoProcesso())) {
                facesUtil.addWarningMessage(null, "Somente Ofícios em Pré-processo podem ser formalizados.");
                return null;
            }
            if (!SituacaoOficioMinisterioPublico.CRIADO.equals(this.model.getSituacaoOficio())) {
                facesUtil.addWarningMessage(null, "Somente Ofícios na situação Criado podem ser formalizados.");
                return null;
            }
            carregaDocumentosOficio();
            tramitacao = new Tramitacao();
            return facesUtil.redirectToPage("tramitacao_formar.xhtml");
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    public String cancel() {
        endConversation();
        if (securityMB.hasUserPermissionInModule(securityMB.getCodigo(), false, "NOVAS_SOLICITACOES_MP")){
            return atualizarVisao(VisaoOficioMPInterno.NOVAS_SOLICITACOES.toString());
        }else{
            return atualizarVisao(VisaoOficioMPInterno.PAUTA_GERAL.toString());
        }
    }

    public String cancelConclusao(){
        return "analisar.xhtml?faces-redirect=true";
    }

    public void formarProcesso() {
        try {
            if(model.getDiasPrazoFinalDeResposta() == null){
                facesUtil.addErrorMessage(null, "O campo 'Prazo' é obrigatório.");
            }
            Calendar dataPrazoResposta = Calendar.getInstance();
            dataPrazoResposta.add(Calendar.DAY_OF_MONTH, model.getDiasPrazoFinalDeResposta());

            model.setDataPrazoFinalOriginal(dataPrazoResposta.getTime());
            model.setDataPrazoDilacao(dataPrazoResposta.getTime());

            consumer.save(model);
            consumerTramitacao.formalizar(buildTramitacaoWrapper());
            listOficios = getNovasSolicitacoes();
            facesUtil.getNavigationHandler().performNavigation("novas_solicitacoes.xhtml?faces-redirect=true");
        }catch(Exception e){
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public String carregarPareceres() {
        try {
            pareceres = consumerParecerOficio.findPareceres(model.getId());
            return "/oficio/analise/pareceres.xhtml?faces-redirect=true";
        } catch (SGIInfoException e) {
            facesUtil.redirectToPageWithMessage(e.getMessage(), "pareceres.xhtml?faces-redirect=true",
                    SGIException.Level.WARNING);
            facesUtil.addWarningMessage(null, e.getMessage());
            return "#";
        }
    }

    public void nomeVisaoDefault() {
        this.setVisao(VisaoOficioMPInterno.MINHA_PAUTA);
    }

    public String viewRedirectToResultadoLocalizar() {
        beginConversation();
        // Criar um filtro correto para o reter
        listOficios = getOficiosPesquisados();
        return "tramitacao_resultado_localizar.xhtml?faces-redirect=true";
    }

    public String getUrlResultadoLocalizar(){
        return "tramitacao_resultado_localizar.xhtml?faces-redirect=true";
    }

    public List<OficioMinisterioPublico> getOficiosPesquisados() {
        try {
            return consumerOficioInterno.getListPesquisados(securityMB.getLoggedIn());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<OficioMinisterioPublico>();
    }

    public List<OficioMinisterioPublico> getListMinhaPauta() {
        try {
            return consumerOficioInterno.getListMinhaPauta(securityMB.getLoggedIn());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<OficioMinisterioPublico> getOficiosPautaGeral() {
        try {
            Pessoa pessoa = securityMB.getLoggedIn();
            return this.listOficios = consumerOficioInterno.findPautaGeralOficio(pessoa);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String analisarOficio() {
        if (verificaSeFoiSelecionadoUmOficio()) return null;
        carregaDocumentosOficio();

        return "/oficio/analise/analisar?faces-redirect=true";

    }

    public boolean verificaSeFoiSelecionadoUmOficio() {
        if(!foiSelecionadoAlgumOficio()) {
            facesUtil.addErrorMessage(null, "Favor selecionar um processo para esta operação. ");
            return true;
        }
        if(model == null && oficioMinisterioPublico != null){
            model = oficioMinisterioPublico;
        }
        return false;
    }

    private boolean foiSelecionadoAlgumOficio(){
        if(model == null){
            return oficioMinisterioPublico != null;
        }
        return true;
    }

    public String cancelarAnaliseOficio() {
        getListMinhaPauta();
        return "minha_pauta.xhtml?faces-redirect=true";
    }

    public String concluirAnaliseOficio() {
        try {

            this.tramitacaoWrapper.setIdOficioTramitado(model.getId());
            consumerTramitacao.getConcluirAnaliseOficio(tramitacaoWrapper);

            return facesUtil.redirectToPageWithMessage("minha_pauta.xhtml",
                    "O Ofício " + model.getNumeroOficio() + " foi concluído com sucesso.", SGIException.Level.INFO);
        } catch (Exception e) {
            e.printStackTrace();
            return facesUtil.redirectToPageWithMessage("minha_pauta.xhtml",
                    "Ocorreu um erro ao tramitar Ofício.", SGIException.Level.ERROR);
        }

    }

    public String cancelarResultadoProcesso() {
        return "localizar.xhtml";
    }

    public String cancelarReterProcesso() {
        getOficiosPesquisados();
        return "tramitacao_resultado_localizar.xhtml?faces-redirect=true";
    }

    public String cancelarTramitarProcesso() {
        return "minha_pauta.xhtml?faces-redirect=true";
    }

    public OficioMinisterioPublico getOficio() {
        return oficio;
    }

    public void setOficio(OficioMinisterioPublico oficio) {
        this.oficio = oficio;
    }

    public VisaoOficioMPInterno getVisao() {
        return visao;
    }

    public void setVisao(VisaoOficioMPInterno visao) {
        this.visao = visao;
    }

    public List<OficioMinisterioPublico> getNovasSolicitacoes() {
        try {
            return consumerOficioInterno.findNovasSolicitacoesOficio();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<OficioMinisterioPublico> findOficiosComDiligencias() {
        try {
            return consumerOficioInterno.findOficiosComDiligencias(securityMB.getLoggedIn().getPkPessoa());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String limparFiltrados(){
        clearFilters();
        return findFilters();
    }

    public void clearFilters() {
        super.clearFilters();
        datafiltro = new Date[2];
        filters.clear();
        setEtapasDualList(new DualListModel<>(etapaSource, etapaTarget));
        setSituacaoDualList(new DualListModel<>(situacaoOficioSource, situacaoOficioTarget));
        idSetorSelected=null;
        visao = VisaoOficioMPInterno.PESQUISAR;
        ComponentsJsfUtil.clearComponent();
    }

    public String findFilters(){
        try {
            filters.put("dataCriacao",datafiltro);
            filters.put("setor", idSetorSelected);
            filters.put("etapa", generateEtapaIdList());
            filters.put("situacaoOficio", generateSituacaoIdList());
            listOficios = consumerOficioInterno.findByFilters(filters);
            setVisao(VisaoOficioMPInterno.PESQUISAR);
            return "tramitacao_resultado_localizar.xhtml?faces-redirect=true";
        } catch (Exception e) {
            loggerUtil.printErrorLog(e);

        }
        return null;
    }

    public List<Integer> generateSituacaoIdList(){
        List<Integer> situacoesId = new ArrayList<>();
        for (SituacaoOficioMinisterioPublico situacao : situacaoDualList.getTarget()) {
            situacoesId.add(situacao.getCodigo());
        }
        return situacoesId;
    }

    public List<Integer> generateEtapaIdList(){
        List<Integer> etapasId = new ArrayList<>();
        List<KeyValueWrapper> etapasList = etapasDualList.getTarget();
        for (KeyValueWrapper etapa : etapasList) {
            etapasId.add(etapa.getId());
        }
        return etapasId;
    }

    public List<KeyValueWrapper> populaCentroInformacao() {
        try {
            return consumerOficioInterno.findCentroInformacao();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void dualListEtapas() {
        try {
            etapaSource = consumerOficioInterno.findEtapas();
        } catch (Exception e) {
            e.printStackTrace();
            etapaSource = new ArrayList<>();
        }
    }

    public List<CentroInformacao> getSetores() {
        if (model != null && model.getTramitacaoAtual() != null) {
            return consumerTramitacao.getCentrosInformacaoByEtapa(model.getTramitacaoAtual().getEtapa().getId());
        } else {
            return consumerTramitacao.getCentrosInformacaoForPreProcesso();
        }

    }

    private void carregaDocumentosOficio() {
        List<DocumentoOficioMinisterioPublico> documentosOficio = documentoMbUtil.carregaDocumentosOficio(model);
        model.setDocumentos(documentosOficio);
    }

    public List<String> getArquivosProcessosAdministrativos() {
        List<String> arquivos = new ArrayList<>();

        for (DocumentoOficioMinisterioPublico documento : this.model.getDocumentos()) {
            arquivos.add(documento.getArquivo());
        }

        return arquivos;
    }

    public List<String> getArquivosParaGaleria() {
        List<String> arquivos = new ArrayList<>();

        for (DocumentoOficioMinisterioPublico documento : this.model.getDocumentos()) {
            arquivos.add(documento.getArquivo());
        }

        return arquivos;
    }

    public String validaReterProcesso() {
        try {
            if(this.model == null){
                facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }
            if (!SituacaoProcesso.ATIVO.equals(this.model.getSituacaoProcesso())) {
                facesUtil.addInfoMessage(null, "Somente processos Ativos podem ser retidos.");
                return null;
            }
            consumerTramitacao.validaReterOficio(buildTramitacaoReterWrapper());
            return "tramitacao_reter.xhtml?faces-redirect=true";
        } catch (Exception e) {
            facesUtil.addWarningMessage(null, e.getMessage());
            return null;
        }
    }

    public String validarResponderOficio(){
        if (verificaSeFoiSelecionadoUmOficio()) return null;
        return "tramitacao_responder.xhtml?faces-redirect=true";
    }

    @EnableClientResponseInterceptor
    public String responderOficio(){
        if (!validaArquivoResposta()){
            facesUtil.addErrorMessage(null, "Documento - Preenchimento obrigatório.");
            return null;
        }

        try {
            consumerTramitacao.responderOficio(buildResponderTramitacaoWrapper());
        } catch (Exception e) {
            e.printStackTrace();
            return facesUtil.redirectToPageWithMessage("minha_pauta.xhtml",
                    "Erro ao responder o Ofício " + model.getNumeroOficio() + ".", SGIException.Level.ERROR);
        }
        return facesUtil.redirectToPageWithMessage("minha_pauta.xhtml",
                "O Ofício " + model.getNumeroOficio() + " foi respondido com sucesso.", SGIException.Level.INFO);
    }

    private boolean validaArquivoResposta() {
        if (tramitacaoWrapper == null)
            return false;
        if (tramitacaoWrapper.getArquivoResposta() == null)
            return false;
        if (tramitacaoWrapper.getArquivoResposta().equalsIgnoreCase(""))
            return false;
        return true;
    }

    public String concluirOficio() {
        beginConversation();
        tramitacaoWrapper = new TramitacaoWrapper();
        return "aprovar.xhtml?faces-redirect=true";
    }

    private String getCaminhoRelatorio(String caminhoDocumento) {
        String path = null;
        path = facesUtil.getFacesContext().getExternalContext().getRealPath(caminhoDocumento);

        return path;
    }

    public void uploadArquivoResposta(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.tramitacaoWrapper != null) {
                String path = uploadMB.doUpload(event);
                this.tramitacaoWrapper.setArquivoResposta(path);
            }
        }
    }

    public String calculaTempoDecorridoCriacao(){
            return calculaTempoDecorridoCriacao(model);
    }

    public String calculaTempoDecorridoCriacao(OficioMinisterioPublico oficio){
        Integer tempo = 0;

        if(SituacaoOficioMinisterioPublico.RESPONDIDO.equals(oficio.getSituacaoOficio())) {
            if(oficio.getDataAprovacao() != null && oficio.getDataCriacao() != null) {
                tempo = calculaTempoOficioRespondido(oficio.getDataCriacao(), oficio.getDataAprovacao());
            }
            return formatDataPorExtenso(tempo);
        }

        if (oficio.getDataEdicao() == null){
            if (oficio.getDataCriacao() != null){
                tempo = calculaTempo(oficio.getDataCriacao());
            }else {
                return  "----";
            }
        }else {
            tempo = calculaTempo(oficio.getDataEdicao());
        }
        return formatDataPorExtenso(tempo);
    }

    private String formatDataPorExtenso(Integer data){
        if (data == null){
            return "erro";
        }else if (data > 1){
            return data + " dias ";
        }else {
            return data + " dia ";
        }
    }

    private Integer calculaTempo(Date dataInicioProcesso) {
        try {
            return DateUtil.getDaysElapsed(dataInicioProcesso);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    private Integer calculaTempoOficioRespondido(Date dataInicioProcesso, Date dataAprovacaoProcesso) {
        long dt = (dataAprovacaoProcesso.getTime() - dataInicioProcesso.getTime()) + HOURS_MILLISECONDS;
        Long diasCorridosAnoLong = (dt / DAYS_MILLISECONDS);
        Integer diasDecorridos = Integer.valueOf(diasCorridosAnoLong.toString());
        return diasDecorridos;
    }

    public void mostrarAviso(){
        if(model == null || model.getDiasPrazoFinalDeResposta() == null) return;
        if(model.getDiasPrazoFinalDeResposta().equals(45)){
            avisoAoPrazoDeDilacaoEscolhido = "No caso da solicitação referir-se a informação disponível em processos em trâmite ou arquivado, esta será encaminhada ao MPE/MS no prazo de até 45 (quarenta e cinco) dias.";
        }else if(model.getDiasPrazoFinalDeResposta().equals(60)){
            avisoAoPrazoDeDilacaoEscolhido = "No caso da solicitação referir-se a informação que requeira vistorias pareceres e/ou manifestações, o prazo para resposta será de até 60 (sessenta) dias, podendo ser prorrogado por igual período conforme a dimensão da informação solicitada.";
        }
    }

    public Boolean mostrarDiligencia(OficioMinisterioPublico oficioMinisterioPublico){
        for(Diligencia diligencia : oficioMinisterioPublico.getDiligencias()) {
            switch (diligencia.getSituacaoOficioMinisterioPublicoDiligencia()){
                case ABERTA:
                case RESOLVIDA:
                case RESPONDIDA:
                case EM_APROVACAO:
                    return true;
            }
        }
        return false;
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public List<OficioMinisterioPublico> getListOficios() {
        return listOficios;
    }

    public void setListOficios(List<OficioMinisterioPublico> listOficios) {
        this.listOficios = listOficios;
    }

    public List<OficioMinisterioPublico> getListOficiosComDiligencias() {
        return listOficiosComDiligencias;
    }

    public void setListOficiosComDiligencias(List<OficioMinisterioPublico> listOficiosComDiligencias) {
        this.listOficiosComDiligencias = listOficiosComDiligencias;
    }

    public Tramitacao getTramitacao() {
        return tramitacao;
    }

    public void setTramitacao(Tramitacao tramitacao) {
        this.tramitacao = tramitacao;
    }

    public void formalizar() {
        consumerTramitacao.formalizar(buildTramitacaoWrapper());
    }

    private TramitacaoWrapper buildTramitacaoReterWrapper() {
        return new TramitacaoWrapper(model.getId(), securityMB.getLoggedIn().getPkPessoa(),
                tramitacao.getComentario(), tramitacao.getPublico());
    }

    public TramitacaoWrapper buildTramitacaoWrapper() {
        return new TramitacaoWrapper(model.getId(), setorSelected.getId(),
                securityMB.getLoggedIn().getPkPessoa(), tramitacao.getComentario());
    }

    public TramitacaoWrapper buildResponderTramitacaoWrapper() {
        return new TramitacaoWrapper(model.getId(), tramitacaoWrapper.getIdCentroInformacao(),
                tramitacaoWrapper.getIdTecnicoTramitacao(), tramitacaoWrapper.getIdEtapa(), tramitacaoWrapper.getObservacao(),
                tramitacaoWrapper.getParecerPublico(), tramitacaoWrapper.getArquivoResposta(), securityMB.getLoggedIn().getPkPessoa());
    }

    public String viewDiligencias() {
        return "diligencias.xhtml?faces-redirect=true";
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

    private TramitacaoWrapper buildTramitacaoAssumirWrapper() {
        return new TramitacaoWrapper(model.getId(), securityMB.getLoggedIn().getPkPessoa());
    }

    private TramitacaoWrapper buildValidarTramitacaoWrapper() {
        return new TramitacaoWrapper(model.getId(), securityMB.getLoggedIn().getPkPessoa());
    }

    private LocalizarWrapper buildLocalizarWrapper() {
        return new LocalizarWrapper(model.getId());
    }

    public CentroInformacao getSetorSelected() {
        return setorSelected;
    }

    public void setSetorSelected(CentroInformacao setorSelected) {
        this.setorSelected = setorSelected;
    }

    public void selectSetor(CentroInformacao setorSelected) {
        this.setorSelected = setorSelected;
    }

    public List<ParecerWrapper> getPareceres() {
        return pareceres;
    }

    public void setPareceres(List<ParecerWrapper> pareceres) {
        this.pareceres = pareceres;
    }

    public KeyValueWrapper getKeyValueTipoEncaminhamento() {
        return keyValueTipoEncaminhamento;
    }

    public List<SituacaoOficioMinisterioPublico> getSituacaoOficioSource() {
        return situacaoOficioSource;
    }

    public void setSituacaoOficioSource(List<SituacaoOficioMinisterioPublico> situacaoOficioSource) {
        this.situacaoOficioSource = situacaoOficioSource;
    }

    public List<SituacaoOficioMinisterioPublico> getSituacaoOficioTarget() {
        return situacaoOficioTarget;
    }

    public void setSituacaoOficioTarget(List<SituacaoOficioMinisterioPublico> situacaoOficioTarget) {
        this.situacaoOficioTarget = situacaoOficioTarget;
    }

    public void setKeyValueTipoEncaminhamento(KeyValueWrapper keyValueTipoEncaminhamento) {
        this.keyValueTipoEncaminhamento = keyValueTipoEncaminhamento;
    }

    public TramitacaoWrapper getTramitacaoWrapper() {
        return tramitacaoWrapper;
    }

    public void setTramitacaoWrapper(TramitacaoWrapper tramitacaoWrapper) {
        this.tramitacaoWrapper = tramitacaoWrapper;
    }

    public List<DocumentoAnexadoWrapper> getDocumentosInternos() {
        return documentosInternos;
    }

    public void setDocumentosInternos(List<DocumentoAnexadoWrapper> documentosInternos) {
        this.documentosInternos = documentosInternos;
    }

    public DocumentoAnexadoWrapper getAnexoSelecionado() {
        return anexoSelecionado;
    }

    public void setAnexoSelecionado(DocumentoAnexadoWrapper anexoSelecionado) {
        this.anexoSelecionado = anexoSelecionado;
    }
    public DualListModel<KeyValueWrapper> getEtapasDualList() {
        return etapasDualList;
    }

    public void setEtapasDualList(DualListModel<KeyValueWrapper> etapasDualList) {
        this.etapasDualList = etapasDualList;
    }

    public List<KeyValueWrapper> getEtapaSource() {
        return etapaSource;
    }

    public void setEtapaSource(List<KeyValueWrapper> etapaSource) {
        this.etapaSource = etapaSource;
    }

    public List<KeyValueWrapper> getEtapaTarget() {
        return etapaTarget;
    }

    public void setEtapaTarget(List<KeyValueWrapper> etapaTarget) {
        this.etapaTarget = etapaTarget;
    }

    public LocalizarWrapper getLocalizarWrapper() {
        return localizarWrapper;
    }

    public void setLocalizarWrapper(LocalizarWrapper localizarWrapper) {
        this.localizarWrapper = localizarWrapper;
    }

    public DualListModel<SituacaoOficioMinisterioPublico> getSituacaoDualList() {
        return situacaoDualList;
    }

    public void setSituacaoDualList(DualListModel<SituacaoOficioMinisterioPublico> situacaoDualList) {
        this.situacaoDualList = situacaoDualList;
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

    public OficioMinisterioPublico getOficioMinisterioPublico() {
        return oficioMinisterioPublico;
    }

    public void setOficioMinisterioPublico(OficioMinisterioPublico oficioMinisterioPublico) {
        this.oficioMinisterioPublico = oficioMinisterioPublico;
    }

    public void reiniciarModel(){
        model = null;
        oficioMinisterioPublico = null;
        listOficiosComDiligencias = findOficiosComDiligencias();
    }

    public OficioMinisterioPublicoPrazoDilacaoWrapper getOficioMinisterioPublicoPrazoDilacaoWrapper() {
        return oficioMinisterioPublicoPrazoDilacaoWrapper;
    }

    public void setOficioMinisterioPublicoPrazoDilacaoWrapper(OficioMinisterioPublicoPrazoDilacaoWrapper oficioMinisterioPublicoPrazoDilacaoWrapper) {
        this.oficioMinisterioPublicoPrazoDilacaoWrapper = oficioMinisterioPublicoPrazoDilacaoWrapper;
    }

    public String getAvisoAoPrazoDeDilacaoEscolhido() {
        return avisoAoPrazoDeDilacaoEscolhido;
    }

    public void setAvisoAoPrazoDeDilacaoEscolhido(String avisoAoPrazoDeDilacaoEscolhido) {
        this.avisoAoPrazoDeDilacaoEscolhido = avisoAoPrazoDeDilacaoEscolhido;
    }

}