package br.gov.ms.imasul.siriema.mb;


import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.consumer.ConsumerSolicitacaoServicoExterno;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.domain.wrapper.*;
import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.entity.TipoProcessoAdministrativo;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.EmailServicosUtil;
import br.gov.ms.imasul.siriema.util.jsf.ComponentsJsfUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseCDIMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.LazyDataModelServices;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.DualListModel;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.persistence.Persistence;
import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.util.*;

@Named
@ConversationScoped
public class SolicitacaoServicoExternoMB extends BaseCDIMB<SolicitacaoWrapper> implements Serializable{

    @Inject
    UploadMB uploadMB;

    @Inject
    SecurityMB securityMB;

    @Inject
    private ConsumerSolicitacaoServicoExterno consumerSolicitacaoServicoExterno;

    @Inject
    private EmailServicosUtil emailServicosUtil;


    private CategoriaServicoWrapper categoriaServicoWrapper;
    private TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitacaoServicoWrapper;
    private AreaInteresse areaInteresse;
    private List<AreaInteresse> areasInteresse;

    private String sourcePageTipoSolicitacao;
    private String sourcePageTipoSolicitacaoDadosGerais;
    private String sourcePageTipoSolicitacaoAnexos;
    private String sourcePageTipoSolicitacaoTramitacoes;

    private DualListModel<AreaInteresse> areasInteresseDualList;
    private List<AreaInteresse> areasInteresseSource;
    private List<AreaInteresse> areasInteresseTarget;

    private DualListModel<TipoSolicitacao> tipoSolicitacaoDualList;
    private List<TipoSolicitacao> tipoSolicitacaoSource;
    private List<TipoSolicitacao> tipoSolicitacaoTarget;


    private DetalhesSolicitacaoWrapper detalhesSolicitacaoWrapper;

    private Boolean edit;


    /**
     * Atributos para solicitação de Serviço CAR
     *
     **/

    private DetalhesSolicitacaoCARWrapper detalhesSolicitacaoCARWrapper;
    private String caminhoArquivoVisualizador;
    private DocumentoSolicitacaoWrapper documento;
    private TipoProcessoAdministrativo tipoProcessoAdministrativo;
    private List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumentos;
    private List<ProcessoAdministrativoDocumento> listDocumentosTecnicoSolicitacao;
    private List<EnquadramentoPrioridade> enquadramentosPrioridade;
    private List<CategoriaServicoWrapper> categoriaServicoWrappers;
    private List<TipoProcessoSolicitacaoServicoWrapper> tipoProcessoSolicitacaoServicoWrappers;
    private ProcessoAdministrativoDocumento processoAdministrativoDocumento;

    /**
     * Atributos para solicitação de Serviço Guia de Recolhimento de Pesca Comercial
     *
     **/
    private Municipio municipio = new Municipio();
    private DetalhesSolicitacaoPescaWrapper detalhesSolicitacaoPescaWrapper;

    @PostConstruct
    private void init() {
        model = new SolicitacaoWrapper();
        setBo(consumerSolicitacaoServicoExterno);
    }

    @Override
    public void loadLazyList() throws Exception {
        filters.put("ativo", true);
        filters.put("usuarioSolicitante.id", securityMB.getLoggedIn().getId());
        super.loadLazyList();
    }

    public SolicitacaoServicoExternoMB() {
        this.documento = new DocumentoSolicitacaoWrapper();

        this.areasInteresseSource = Arrays.asList(AreaInteresse.values());
        this.areasInteresseTarget =  new ArrayList<>();

        this.tipoSolicitacaoSource = Arrays.asList(TipoSolicitacao.values());
        this.tipoSolicitacaoTarget =  new ArrayList<>();

        setAreasInteresseDualList(new DualListModel<AreaInteresse>(areasInteresseSource, areasInteresseTarget));
        setTipoSolicitacaoDualList(new DualListModel<TipoSolicitacao>(tipoSolicitacaoSource, tipoSolicitacaoTarget));
    }

    @Override
    public LazyDataModelServices<SolicitacaoWrapper> getLazyList() {
        return super.getLazyList();
    }

    public void changeAreaInteresse() throws Exception {
        if(this.model.getAreaInteresse() == null) {
            limparCategoriaServico();
            limparTipoProcessoSolicitacaoServico();
            setSourcePageTipoSolicitacao(null);
            this.model = new SolicitacaoWrapper();
        } else {
            this.categoriaServicoWrappers = consumerSolicitacaoServicoExterno.getCategoriaByAreaInteresse(model);
        }
    }

    public void changeCategoria() throws Exception {
        if(this.model.getCategoriaServicoWrapper() == null) {
            limparTipoProcessoSolicitacaoServico();
            setSourcePageTipoSolicitacao(null);
            this.model = new SolicitacaoWrapper();
        } else {
            this.tipoProcessoSolicitacaoServicoWrappers = consumerSolicitacaoServicoExterno.getTipoSolicitacaoByCategoria(model);
        }
    }

    private void convertTipoSolicitacao() {
        for (TipoSolicitacao tipo : TipoSolicitacao.values()) {
            if (tipo.toString().equals(this.tipoProcessoSolicitacaoServicoWrapper.getSigla())){
                model.setTipoSolicitacao(tipo);
            }
        }
    }

    public void limparAreaDeinteresse() {
        this.areasInteresse = new ArrayList<>();
        this.model.setAreaInteresse(null);
    }

    public void limparCategoriaServico() {
        this.categoriaServicoWrappers = new ArrayList<>();
        this.model.setCategoriaServicoWrapper(null);
    }

    public void limparTipoProcessoSolicitacaoServico() {
        this.tipoProcessoSolicitacaoServicoWrappers = new ArrayList<>();
        this.tipoProcessoSolicitacaoServicoWrapper = null;
    }

    public void changeSourcePage() throws Exception {
        convertTipoSolicitacao();
        limparFormularios();
        setPathTipoSolicitacao(this.tipoProcessoSolicitacaoServicoWrapper);
    }

    private void limparFormularios() {
        switch (model.getAreaInteresse()) {
            case GRF:
                limparFormulariosSolicitacaoCar();
            case RECURSOS_PESQUEIROS:
                limparFormulariosSolicitacaoPesca();
        }
    }

    private void setPathTipoSolicitacao(TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitcao) {
        setSourcePageTipoSolicitacao("/solicitacao/externo/include/" + tipoProcessoSolicitcao.getPath() + "/new.xhtml");
    }

    private void setPathTipoSolicitacaoDetail(TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitcao) {
        setSourcePageTipoSolicitacaoDadosGerais("/solicitacao/externo/include/" + tipoProcessoSolicitcao.getPath() + "/includes/detail_dadosgerais.xhtml");
        setSourcePageTipoSolicitacaoAnexos("/solicitacao/externo/includes_detail/detail_anexos.xhtml");
        setSourcePageTipoSolicitacaoTramitacoes("/solicitacao/externo/includes_detail/detail_tramitacoes.xhtml");
    }

    @EnableClientResponseInterceptor
    public String lazySearch() {
        Date dataInicio = null;
        Date dataFim = null;
        if (filters.get("dataCriacao1") != null) {
            dataInicio = (Date) filters.get("dataCriacao1");
        }
        if (filters.get("dataCriacao2") != null) {
            dataFim = (Date) filters.get("dataCriacao2");
        }
        if (dataInicio !=null && dataFim !=null && dataFim.before(dataInicio)){
            this.facesUtil.addWarningMessage(null, "O período entre as datas é inválido. A data fim está com valor anterior à data início.");
            return null;
        }

        filters.put("ativo", true);
        filters.put("usuarioSolicitante.id", securityMB.getLoggedIn().getId());
        filters.put("tipoSolicitacao", tipoSolicitacaoDualList.getTarget());
        filters.put("tipoProcesso.categoriaServico.areaInteresse", generateAreaInteresseIdList());
        return super.lazySearch();
    }

    @Override
    public String viewNew() {
        model = new SolicitacaoWrapper();
        model.setDetalhesSolicitacaoWrapper(new DetalhesSolicitacaoWrapper());
        model.getDetalhesSolicitacaoWrapper().setDetalhesSolicitacaoCARWrapper(new DetalhesSolicitacaoCARWrapper());
        model.getDetalhesSolicitacaoWrapper().setDetalhesSolicitacaoPescaWrapper(new DetalhesSolicitacaoPescaWrapper());
        detalhesSolicitacaoWrapper = new DetalhesSolicitacaoWrapper();
        detalhesSolicitacaoCARWrapper = new DetalhesSolicitacaoCARWrapper();
        detalhesSolicitacaoPescaWrapper = new DetalhesSolicitacaoPescaWrapper();
        return facesUtil.redirectToPage("new.xhtml");
    }

    @Override
    public String viewEdit() {
        try {
            if (model == null) {
                this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
                return null;
            }
            if (!(SituacaoProcesso.PRE_PROCESSO.equals(model.getSituacaoProcesso()) && SituacaoSolicitacao.CRIADA.equals(model.getSituacaoSolicitacao()))){
                facesUtil.addWarningMessage(null, "Somente solicitações com a situação Criada podem ser alteradas.");
                return null;
            }
            this.edit = Boolean.TRUE;
            beginConversation();
            TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitacaoServicoWrapper = getTipoProcessoSolicitacaoServico(this.model.getTipoSolicitacao().toString());
            setPathTipoSolicitacao(tipoProcessoSolicitacaoServicoWrapper);
            carregaDocumentosSolicitacao(this.model);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return facesUtil.redirectToPage("edit.xhtml");
    }

    public TipoProcessoSolicitacaoServicoWrapper getTipoProcessoSolicitacaoServico(String siglaTipoSolicitacao) throws Exception {
        return tipoProcessoSolicitacaoServicoWrapper = consumerSolicitacaoServicoExterno.findTipoSolicitacaoBySigla(siglaTipoSolicitacao);
    }

    @Override
    public String viewDetail() {
        if (model == null) {
            this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        } else {
            try {
                return viewDetalhesExterno(model);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public String viewDetalhesExterno(SolicitacaoWrapper solicitacaoWrapper) throws Exception {
        if(solicitacaoWrapper != null) {
            beginConversation();
            TipoProcessoSolicitacaoServicoWrapper tipoProcessoSolicitacaoServicoWrapper = getTipoProcessoSolicitacaoServico(solicitacaoWrapper.getTipoSolicitacao().toString());
            carregaDetalhesSolicitacao();
            setPathTipoSolicitacaoDetail(tipoProcessoSolicitacaoServicoWrapper);
            return facesUtil.redirectToPage("/solicitacao/externo/detail.xhtml");
        }
        facesUtil.addWarningMessage(null, "Selecione um item para realizar a operação.");
        return null;
    }

    public void carregaDetalhesSolicitacao(){
        try {
            this.model = consumerSolicitacaoServicoExterno.getDetalhesSolicitacao(this.model);
            carregaDocumentosSolicitacao(this.model);
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
    }

    public String fechar() {
        return facesUtil.redirectToPage("default?faces-redirect=true");
    }

    public void carregaDocumentosSolicitacao(SolicitacaoWrapper solicitacaoWrapper) throws Exception {
        model.setDocumentos(consumerSolicitacaoServicoExterno.getDocumentosSolicitacaoBySolicitacao(solicitacaoWrapper));
    }

    public void uploadArquivoDocumento(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.model != null) {
                String path = uploadMB.doUpload(event);
                this.documento.setArquivo(path);
            }
        }

    }

    public void addDocumento() {
        try {
            adicionarDocumento(this.documento.getArquivo(), this.documento.getDescricao());
        } catch (SGIException e) {
            this.facesUtil.addErrorMessage(null, e.getMessage());
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar salvar o documento.");
            e.printStackTrace();
        }
    }

    private boolean nomeDocumentoPreenchido() {
        return !nomeDocumentoNaoPreenchido();
    }

    private boolean nomeDocumentoNaoPreenchido() {
        return (this.documento == null || this.documento.getDescricao() == null) || (StringUtils.EMPTY.equals(this.documento.getDescricao().trim()))
                || (this.documento.getArquivo() == null) || (StringUtils.EMPTY.equals(this.documento.getArquivo().trim()));
    }

    private void adicionarDocumento(String arquivo, String descricao) {
        this.documento = new DocumentoSolicitacaoWrapper(arquivo, descricao,securityMB.getLoggedIn().getPkPessoa(),new Date());
        boolean existeNaLista = verificaExisteNaLista(this.documento, this.model.getDocumentos());
        if (!existeNaLista && nomeDocumentoPreenchido()) {
            this.model.getDocumentos().add(this.documento);
        } else {
            this.facesUtil.addErrorMessage(null, "Documento - Preenchimento obrigatório.");
        }
        this.documento = new DocumentoSolicitacaoWrapper();
    }

    private boolean verificaExisteNaLista(DocumentoSolicitacaoWrapper documento, List<DocumentoSolicitacaoWrapper> lista) {
        for (DocumentoSolicitacaoWrapper doc : lista) {
            if (doc.getArquivo().equals(documento.getArquivo())) {
                return true;
            }
        }
        return false;
    }

    public String save(){
        if(!validaCamposObrigatorios()){
            return null;
        }

        try{
            registraSolicitante();
            model = consumerSolicitacaoServicoExterno.save(model);
            PessoaFisicaWrapper pessoaFisicaWrapper = consumerSolicitacaoServicoExterno.findPessoaFisicaById(model.getUsuarioSolicitante());
            emailServicosUtil.enviaEmailSolicitacaoServico(pessoaFisicaWrapper, model, "", "solicitacao/templates/emailnovasolicitacaoservico.html");

            if(TipoSolicitacao.PESCA_COMERCIAL.equals(model.getTipoSolicitacao())) {
                if (model.getBoletos() != null && !model.getBoletos().isEmpty()) {
                    Persistence.createEntityManagerFactory("xfweb").
                            getCache().evict(br.com.nexen.florestal.model.Boleto.class, model.getBoletos().get(0).getId());
                    facesUtil.redirectToPage(getUrlSolicitacaoPesca());
                }
            }
        }  catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            facesUtil.addWarningMessage(null, e.getMessage());
        }catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
            return null;
        }
        return redirectAfterSave();
    }

    public String redirectAfterSave(){
        endConversation();
        return facesUtil.redirectToPageWithMessage(viewDefaultSolicitacao(), "Sua solicitação foi enviada com sucesso.", SGIException.Level.INFO);
    }

    private boolean validaCamposObrigatorios() {
        boolean valido = true;
        if (AreaInteresse.GRF.equals(model.getAreaInteresse())) {
            valido = validaCamposObrigatoriosCAR(valido);
        } else {
            valido = validaCamposObrigatoriosPescaComercial(valido);
        }
        return valido;
    }

    private boolean validaCamposObrigatoriosPescaComercial(boolean valido) {
        if (!validaObrigatorioInformarTipoRequerimento()) {
            valido = false;
            facesUtil.addErrorMessage(null, "Preenchimento do campo Tipo Requerimento é obrigatório.");
        }
//        if (!validaObrigatorioInformarRios()) {
//            valido = false;
//            facesUtil.addErrorMessage(null, "Preenchimento do campo Informe os Rios da Atividade é obrigatório.");
//        }
//        if (!validaObrigatorioInformarMunicipios()) {
//            valido = false;
//            facesUtil.addErrorMessage(null, "Preenchimento do campo Municípios onde a atividade será exercida é obrigatório.");
//        }
        if (EnumSet.of(TipoRequerimento.SEGUNDA_VIA, TipoRequerimento.RENOVACAO).contains(model.getDetalhesSolicitacaoWrapper()
                .getDetalhesSolicitacaoPescaWrapper().getTipoRequerimento())) {
            if (!validaObrigatorioInformarNumeroAutorizacao()) {
                valido = false;
                facesUtil.addErrorMessage(null, "Preenchimento do campo Número da Autorização é obrigatório.");
            }
        }
        return valido;
    }

    private boolean validaCamposObrigatoriosCAR(boolean valido) {
        if (!validaDescricaoDocumento()) {
            valido = false;
            facesUtil.addErrorMessage(null, "Preenchimento do campo Descrição de Solicitação é obrigatório.");
        }
        if (!existemDocumentosAdicionados()) {
            valido = false;
            facesUtil.addErrorMessage(null, "Preenchimento de Documentos é obrigatório.");
        }
        if (!validaTamanhoNumeroCar()) {
            valido = false;
            facesUtil.addErrorMessage(null, "O número de CAR digitado está incompleto, certifique-se de que digitou todos os números e letras.");
        }
        return valido;
    }

    private boolean validaObrigatorioInformarTipoRequerimento() {
        return this.model.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoPescaWrapper().getTipoRequerimento() != null;
    }

    private boolean validaObrigatorioInformarNumeroAutorizacao() {
        return model.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoPescaWrapper().getNumeroAutorizacao() != null
                && !("").equals(model.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoPescaWrapper().getNumeroAutorizacao().trim());
    }

    private boolean validaObrigatorioInformarRios() {
        return StringUtils.isNotEmpty(this.model.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoPescaWrapper().getRios());
    }

    private boolean validaObrigatorioInformarMunicipios() {
        return CollectionUtils.isNotEmpty(this.model.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoPescaWrapper().getMunicipios());
    }

    private boolean validaTamanhoNumeroCar() {
        return this.model.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoCARWrapper().getCarOrigem().length() == 12;
    }

    private boolean validaDescricaoDocumento() {
        return this.model.getDetalhesSolicitacaoWrapper().getDescricaoSolicitacao() != null && !this.model.getDetalhesSolicitacaoWrapper().getDescricaoSolicitacao().isEmpty();
    }

    private void registraSolicitante() {
        if (!isPersistent()){
            model.setUsuarioSolicitante(securityMB.getLoggedIn().getPkPessoa());
            model.setNomeUsuarioSolicitante(securityMB.getLoggedIn().getNomePessoa());
        }
    }

    @Override
    public String cancel(){
        limparFormularioParaCancelar();
        return facesUtil.redirectToPage("default.xhtml");
    }

    public String cancelSearch() {
        atualizarDadosTelaLocalizar();
        return viewDefaultSolicitacao();
    }

    private void limparFormularioParaCancelar() {
        limparAreaDeinteresse();
        limparCategoriaServico();
        limparTipoProcessoSolicitacaoServico();
        setSourcePageTipoSolicitacao(null);
        model = new SolicitacaoWrapper();
    }

    private boolean existemDocumentosAdicionados() {
        return model.getDocumentos() != null && !model.getDocumentos().isEmpty();
    }

    public String viewDefaultSolicitacao() {
        endConversation();
        return "/solicitacao/externo/default.xhtml";
    }

    private void atualizarDadosTelaLocalizar() {
        areasInteresseTarget = new ArrayList<>();
        tipoSolicitacaoTarget = new ArrayList<>();
        filters = new HashMap<>();
        setAreasInteresseDualList(new DualListModel<AreaInteresse>(areasInteresseSource, areasInteresseTarget));
        setTipoSolicitacaoDualList(new DualListModel<TipoSolicitacao>(tipoSolicitacaoSource, tipoSolicitacaoTarget));
    }

    public void removerDocumento() {
        this.model.getDocumentos().remove(documento);
    }

    public String findFilters(){
        filters.put("ativo", true);
        filters.put("tipoProcesso.categoriaServico.areaInteresse", generateAreaInteresseIdList());
        filters.put("tipoSolicitacao", tipoSolicitacaoDualList.getTarget());
        return "default?faces-redirect=true";
    }

    public String limparFiltrados(){
        clearFilters();
        return findFilters();
    }

    public List<Integer> generateAreaInteresseIdList(){
        List<Integer> areasInteresseId = new ArrayList<>();
        if(areasInteresseDualList!=null) {
            List<AreaInteresse> areasInteresseList = areasInteresseDualList.getTarget();
            for (AreaInteresse areaInteresse : areasInteresseList) {
                areasInteresseId.add(areaInteresse.getId());
            }
        }
        return areasInteresseId;
    }

    public List<Integer> generateTipoSolicitacaoIdList(){
        List<Integer> tipoSolicitacaoId = new ArrayList<>();
        if(tipoSolicitacaoDualList!=null) {
            List<TipoSolicitacao> tipoSolicitacaoList = tipoSolicitacaoDualList.getTarget();
            for (TipoSolicitacao tipoSolicitacao : tipoSolicitacaoList) {
                tipoSolicitacaoId.add(tipoSolicitacao.getId());
            }
        }
        return tipoSolicitacaoId;
    }

    public List<CondicaoAnaliseSicar> getGrupoCancelados() {
        return CondicaoAnaliseSicar.getGrupoCancelados();
    }

    public void clearFilters() {
        super.clearFilters();
        filters.clear();
        setAreasInteresseDualList(new DualListModel<>(areasInteresseSource, areasInteresseTarget));
        setTipoSolicitacaoDualList(new DualListModel<TipoSolicitacao>(tipoSolicitacaoSource, tipoSolicitacaoTarget));
        ComponentsJsfUtil.clearComponent();
    }

    private void limparFormulariosSolicitacaoCar() {
        this.detalhesSolicitacaoCARWrapper.setCarOrigem(null);
        this.detalhesSolicitacaoCARWrapper.setCarDestino(null);
        this.detalhesSolicitacaoCARWrapper.setCondicaoAnaliseSicar(null);
        this.detalhesSolicitacaoWrapper.setEnquadramentoPrioridade(null);
        this.detalhesSolicitacaoWrapper.setDescricaoSolicitacao(null);
        this.model.setDocumentos(new ArrayList<DocumentoSolicitacaoWrapper>());
    }

    private void limparFormulariosSolicitacaoPesca() {
        this.detalhesSolicitacaoPescaWrapper.setRios(null);
        this.detalhesSolicitacaoPescaWrapper.setNumeroAutorizacao(null);
        this.detalhesSolicitacaoPescaWrapper.setTipoRequerimento(null);
        if (this.detalhesSolicitacaoPescaWrapper.getMunicipios() != null && !this.detalhesSolicitacaoPescaWrapper.getMunicipios().isEmpty()) {
            this.detalhesSolicitacaoPescaWrapper.getMunicipios().clear();
        }
        this.detalhesSolicitacaoWrapper.setDescricaoSolicitacao(null);
        this.detalhesSolicitacaoWrapper.setEnquadramentoPrioridade(null);

    }

    public void addMunicipioAutorizacaoPesca() {
        if (this.municipio == null) {
            facesUtil.addErrorMessage(null,"Município - Preenchimento obrigatório.");
            return;
        }
        try {
            if (!model.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoPescaWrapper().getMunicipios().isEmpty()) {
                for (Municipio municipioAdicionado : model.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoPescaWrapper().getMunicipios()) {
                    if (municipioAdicionado.equals(municipio)) {
                        facesUtil.addWarningMessage(null, "Este municipio ja foi adicionado.");
                        return;
                    }
                }
            }
            model.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoPescaWrapper().getMunicipios().add(this.municipio);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
    }

    public void deleteMunicipioAutorizacaoPesca(Municipio municipioSelecionado) {
        model.getDetalhesSolicitacaoWrapper().getDetalhesSolicitacaoPescaWrapper().getMunicipios().remove(municipioSelecionado);
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public DocumentoSolicitacaoWrapper getDocumento() {
        return documento;
    }

    public void setDocumento(DocumentoSolicitacaoWrapper documento) {
        this.documento = documento;
    }

    public TipoProcessoAdministrativo getTipoProcessoAdministrativo() {
        return tipoProcessoAdministrativo;
    }

    public void setTipoProcessoAdministrativo(TipoProcessoAdministrativo tipoProcessoAdministrativo) {
        this.tipoProcessoAdministrativo = tipoProcessoAdministrativo;
    }

    public List<ProcessoAdministrativoDocumento> getListProcessoAdministrativoDocumentos() {
        return listProcessoAdministrativoDocumentos;
    }

    public void setListProcessoAdministrativoDocumentos(List<ProcessoAdministrativoDocumento> listProcessoAdministrativoDocumentos) {
        this.listProcessoAdministrativoDocumentos = listProcessoAdministrativoDocumentos;
    }

    public ProcessoAdministrativoDocumento getProcessoAdministrativoDocumento() {
        return processoAdministrativoDocumento;
    }

    public void setProcessoAdministrativoDocumento(ProcessoAdministrativoDocumento processoAdministrativoDocumento) {
        this.processoAdministrativoDocumento = processoAdministrativoDocumento;
    }

    public List<ProcessoAdministrativoDocumento> getListDocumentosTecnicoSolicitacao() {
        return listDocumentosTecnicoSolicitacao;
    }

    public void setListDocumentosTecnicoSolicitacao(List<ProcessoAdministrativoDocumento> listDocumentosTecnicoSolicitacao) {
        this.listDocumentosTecnicoSolicitacao = listDocumentosTecnicoSolicitacao;
    }

    public List<SituacaoSolicitacao> getListSituacaoSolicitacao(){
        return Arrays.asList(SituacaoSolicitacao.values());
    }

    public DualListModel<AreaInteresse> getAreasInteresseDualList() {
        return areasInteresseDualList;
    }

    public void setAreasInteresseDualList(DualListModel<AreaInteresse> areasInteresseDualList) {
        this.areasInteresseDualList = areasInteresseDualList;
    }

    public DualListModel<TipoSolicitacao> getTipoSolicitacaoDualList() {
        return tipoSolicitacaoDualList;
    }
    public List<AreaInteresse> getAreasInteresse() {
        return carregaAreaInteresse();
    }

    public void setAreasInteresse(List<AreaInteresse> areasInteresse) {
        this.areasInteresse = areasInteresse;
    }


    public List<AreaInteresse> carregaAreaInteresse() {
        return Arrays.asList(AreaInteresse.values());
    }

    public List<CategoriaServicoWrapper> getCategoriaServicoWrappers() {
        return categoriaServicoWrappers;
    }

    public void setTipoSolicitacaoDualList(DualListModel<TipoSolicitacao> tipoSolicitacaoDualList) {
        this.tipoSolicitacaoDualList = tipoSolicitacaoDualList;
    }

    public void setCategoriaServicoWrappers(List<CategoriaServicoWrapper> categoriaServicoWrappers) {
        this.categoriaServicoWrappers = categoriaServicoWrappers;
    }

    public List<TipoProcessoSolicitacaoServicoWrapper> getTipoProcessoSolicitacaoServicoWrappers() {
        return tipoProcessoSolicitacaoServicoWrappers;
    }

    public CategoriaServicoWrapper getCategoriaServicoWrapper() {
        return categoriaServicoWrapper;
    }

    public void setCategoriaServicoWrapper(CategoriaServicoWrapper categoriaServicoWrapper) {
        this.categoriaServicoWrapper = categoriaServicoWrapper;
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

    public String getSourcePageTipoSolicitacao() {
        return sourcePageTipoSolicitacao;
    }

    public void setSourcePageTipoSolicitacao(String sourcePageTipoSolicitacao) {
        this.sourcePageTipoSolicitacao = sourcePageTipoSolicitacao;
    }

    public Boolean getEdit() {
        return edit;
    }

    public void setEdit(Boolean edit) {
        this.edit = edit;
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

    public AreaInteresse getAreaInteresse() {
        return areaInteresse;
    }

    public void setAreaInteresse(AreaInteresse areaInteresse) {
        this.areaInteresse = areaInteresse;
    }

    public List<EnquadramentoPrioridade> getEnquadramentosPrioridade() {
        return Arrays.asList(EnquadramentoPrioridade.values());
    }

    public void setEnquadramentosPrioridade(List<EnquadramentoPrioridade> enquadramentosPrioridade) {
        this.enquadramentosPrioridade = enquadramentosPrioridade;
    }

    public DetalhesSolicitacaoCARWrapper getDetalhesSolicitacaoCARWrapper() {
        return detalhesSolicitacaoCARWrapper;
    }

    public void setDetalhesSolicitacaoCARWrapper(DetalhesSolicitacaoCARWrapper detalhesSolicitacaoCARWrapper) {
        this.detalhesSolicitacaoCARWrapper = detalhesSolicitacaoCARWrapper;
    }

    public DetalhesSolicitacaoWrapper getDetalhesSolicitacaoWrapper() {
        return detalhesSolicitacaoWrapper;
    }

    public void setDetalhesSolicitacaoWrapper(DetalhesSolicitacaoWrapper detalhesSolicitacaoWrapper) {
        this.detalhesSolicitacaoWrapper = detalhesSolicitacaoWrapper;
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

    public DetalhesSolicitacaoPescaWrapper getDetalhesSolicitacaoPescaWrapper() {
        return detalhesSolicitacaoPescaWrapper;
    }

    public void setDetalhesSolicitacaoPescaWrapper(DetalhesSolicitacaoPescaWrapper detalhesSolicitacaoPescaWrapper) {
        this.detalhesSolicitacaoPescaWrapper = detalhesSolicitacaoPescaWrapper;
    }

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public TipoRequerimento[] getListTipoRequerimentos() {
        return TipoRequerimento.values();
    }

    public void emitirGuiaPescaComercial() throws SGIException{
        try {
            if (this.model != null && this.model.getId() != null) {
                if (model.getBoletos() != null && !model.getBoletos().isEmpty()) {
                    if (model.getBoletos().get(0).getDataVencimento().before(new Date())) {
                       facesUtil.addWarningMessage(null, "Não é possível imprimir o boleto após o prazo de validade.");
                       return;
                    }
                    imprimirGuia(model.getBoletos().get(0).getId(), "/servlet/xcontroller?XFWEB_FACADE=FacadeImprimirBoleto&XFWEB_OID=");
                }
            }
        } catch (SGIException e) {
            throw new SGIErrorException(e.getMessage());
        }
    }
    public void validaEmitirGuiaPescaComercial() throws SGIException{
        try {
            if (this.model != null && this.model.getId() != null) {
                if (CollectionUtils.isNotEmpty(model.getBoletos())) {
                    if (model.getBoletos().get(0).getDataVencimento().before(new Date())) {
                       facesUtil.addWarningMessage(null, "Não é possível imprimir o boleto após o prazo de validade.");
                    }
                }
            }
        } catch (SGIException e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    private void imprimirGuia(Integer idBoleto, String url) throws SGIException {
        try {
            String redirect = url + idBoleto;
            FacesUtil.getHttpServletResponse().sendRedirect(redirect);
        } catch (Exception e) {
            throw new SGIErrorException("Não foi possível solicitar a impressão do boleto.");
        }
    }

    public String situacaoGuiaPescaComercial() throws SGIException {
        return CollectionUtils.isNotEmpty(this.model.getBoletos())  &&
               this.model.getBoletos().get(0).getSituacaoBoleto() != null ?
               this.model.getBoletos().get(0).getSituacaoBoleto().getValor() : null;
    }

    public String getUrlSolicitacaoPesca(){
        if(model.getId()!= null) {
            return new MailSenderUtil("","").getHostName()
                    + "servlet/xcontroller?XFWEB_FACADE=FacadeImprimirBoleto&XFWEB_OID=" + model.getBoletos().get(0).getId();
        } else {
            return null;
        }
    }
}

