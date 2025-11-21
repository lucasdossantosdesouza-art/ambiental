package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.SituacaoLaudoTecnicoGRF;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import org.apache.commons.collections.CollectionUtils;
import org.primefaces.event.FileUploadEvent;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.text.DecimalFormat;
import java.util.*;

/**
 *
 */
@Named
@ConversationScoped
public class LaudoTecnicoGRFMB extends BaseMB<LaudoTecnicoGRF> {

    @EJB
    private ILaudoTecnicoGRFBO laudoTecnicoGRFBO;

    @EJB
    ISecretariaBO secretariaBO;

    @Inject
    ProcessoBO processoBO;

    @EJB
    IEmpreendimentoBO empreendimentoBO;

    @EJB
    IDocumentoSateliteBO documentoSateliteBO;

    @Inject
    TipoEmpreendimentoBO tipoEmpreendimentoBO;

    @EJB
    IRelatorioFotograficoBO relatorioFotograficoBO;

    @Inject
    @PessoaLoggedIn
    IPessoa pessoa;

    @Inject
    EmpreendimentoMB empreendimentoMB;

    @Inject
    SecurityMB security;

    @EJB
    ICarBO carBO;

    @Inject
    private CacheBO cacheBO;

    @Inject
    private SearchPessoaMB searchPessoaMB;

    @Inject
    UploadMB uploadMB;

    @EJB
    IAreaImovelBO areaImovelBO;

    @EJB
    IImovelBO imovelBO;

    @Resource(lookup = "java:app/data/root")
    private String pathTemp = null;

    private Integer id;
    private Processo processo;

    private String responsavelTecnico;

    private String requerente;

    private String documentoSatelite;

    private String descricaoImagemSatelite;

    private String formacaoVegetal;

    private Double volumeTotal;

    private String caminhoArquivoVisualizador;

    private String descricaoRelatorioFotografico;

    private String arquivoRelatorioFotografico;

    private Integer concluir;

    private RelatorioFotografico relatorioFotografico = new RelatorioFotografico();

    private RelatorioFotografico relatorioFotograficoSelecionado;

    private DocumentoSatelite documentoSateliteSelecionado;
    private List<RelatorioFotografico> relatorioFotograficos = new ArrayList<>();
    private List<DocumentoSatelite> documentoSatelites = new ArrayList<>();

    @Inject
    private PessoaProcessoBO pessoaProcessoBO;

    public LaudoTecnicoGRFMB() {
    }

    @Override
    public String viewNew() {
        this.model = getModelInstance();
        this.model.setProcesso( processo );
        relatorioFotograficos.clear();
        documentoSatelites.clear();
        return "/gpla/laudotecnico/new?faces-redirect=true";
    }

    @Override
    public String viewEdit() {
        if (model == null) {
            facesUtil.addErrorMessage( null, "Favor selecionar um Laudo Técnico. " );
            return null;
        }
        if (!SituacaoLaudoTecnicoGRF.CRIADO.equals( model.getSituacaoLaudoTecnicoGRF() )) {
            facesUtil.addErrorMessage( null, "Não é possível editar um Laudo Técnico " + "de um processo que já foi encaminhado. Se necessário, crie um novo Laudo" );
            return null;
        }

        beginConversation();
        relatorioFotograficos.clear();
        relatorioFotograficos.addAll(model.getRelatoriosFotografico());
        ordenaListaRelatorioFotograficoPelaDataCriacao();
        documentoSatelites.clear();
        documentoSatelites.addAll(model.getDocumentosSatelite());
        ordenaListaDocumentoSatelitePelaDataCriacao();
        return super.viewEdit();
    }

    @Override
    public LaudoTecnicoGRF getModelInstance() {
        return super.getModelInstance();
    }

    @Override
    public String viewDetail() {
        if (model == null) {
            facesUtil.addErrorMessage( null, "Favor selecionar um Laudo Técnico. " );
            return null;
        }

        beginConversation();
        return super.viewDetail();
    }

    @Override
    public void loadList() {
        if (security.getProfile().equals( TipoPessoa.TECNICO )) {
            list = laudoTecnicoGRFBO.findAll( LaudoTecnicoGRF.class, orderListBy );
        } else {
            //list = iLaudoTecnicoGRFBO.findAllByPessoa((Pessoa) pessoaLoggedIn);
        }
    }

    @Override
    public void loadLazyList() throws Exception {

    }

    @Override
    public String viewFilter() {
        if (!security.getProfile().equals( TipoPessoa.TECNICO )) {
            //filters.put("pessoa:IN:PessoaEmpreendimento:empreendimento:pessoa", pessoaLoggedIn);
        }
        return super.viewFilter();
    }

    @Override
    public void clearFilters() {
        super.clearFilters();
        searchPessoaMB.setAutoCompleteSelected( null );
        searchPessoaMB.setPessoaFisica( null );
        searchPessoaMB.setPessoaJuridica( null );
        if (!security.getProfile().equals( TipoPessoa.TECNICO )) {
            //filters.put("pessoa:IN:PessoaEmpreendimento:empreendimento:pessoa", pessoaLoggedIn);
        }
    }

    @Override
    public String save(Boolean endConversation) {
        try {

            if (buscarPrataFormoso().equals( "Sim" ) && model.getManejoConservacao() == null) {
                validacaoUtil.assertRequired( model.getManejoConservacao(), "Plano de " + "manejo e conservação do solo e água / Câmara Técnica" + " - Preenchimento obrigatório" );
            }
            if (model.getManejoConservacao() != null && model.getManejoConservacao()) {
                if (model.getFolhas() == null || model.getFolhas().isEmpty()) {
                    validacaoUtil.assertRequired( model.getFolhas(), "Folhas - Preenchimento obrigatório" );
                }

            }

            if (model.getEspecieProtegida() == null) {
                validacaoUtil.assertRequired( model.getEspecieProtegida(), "Espécies Protegidas" + " - Preenchimento obrigatório" );
            }
            if (model.getEspecieProtegida() != null && model.getEspecieProtegida()) {
                if (model.getEspecies() == null || model.getEspecies().isEmpty()) {
                    validacaoUtil.assertRequired( model.getEspecies(), "Espécies - Preenchimento obrigatório" );
                }

            }

            if (model.getEspeciePreservada() == null) {
                validacaoUtil.assertRequired( model.getEspeciePreservada(), "As espécies serão Preservadas?" + " - Preenchimento obrigatório" );
            }

            if (model.getEspeciePreservada() != null && !model.getEspeciePreservada()) {
                if (model.getTermoCompromisso() == null) {
                    validacaoUtil.assertRequired( model.getTermoCompromisso(), "Termo de compromisso de espécies " + "protegidas apresentado?" + " - Preenchimento obrigatório" );
                }
            }
            if (model.getProjetoManejo() == null) {
                validacaoUtil.assertRequired( model.getProjetoManejo(), "Projeto de Manejo e Conservação do Solo e Água?" + " - Preenchimento obrigatório" );
            }

            if (model.getEspeciePreservada() != null && !model.getEspeciePreservada()) {
                validacaoUtil.assertRequired( model.getEspeciePreservada(), "Termo de compromisso de espécies " + "protegidas apresentado?" + " - Preenchimento obrigatório" );
            }

            if (model.getParecerfavoravel() == null) {
                validacaoUtil.assertRequired( model.getParecerfavoravel(), "Seu parecer é Favorável?" + " - Preenchimento obrigatório" );
            }

            if (estaEmUnidadeDeConservacao() && (model.getDadosOficio() == null || model.getDadosOficio().isEmpty())) {
                validacaoUtil.assertRequired( model.getDadosOficio(), "Dados do ofício enviado ao órgão gestor - Preenchimento obrigatório" );
            }

            if (model.getTecnicoPrincipal() != null) {
                if (model.getArt() == null || model.getArt().isEmpty()) {
                    validacaoUtil.assertRequired( model.getArt(), "Número da anotação de responsabilidade " + "técnica - ART" + " - Preenchimento obrigatório" );
                }
            }
            if(model.getRelatorioFotograficoTecnico() != null && model.getRelatorioFotograficoTecnico()){
                if(CollectionUtils.isEmpty( relatorioFotograficos )){
                    validacaoUtil.assertRequired( model.getArt(), "Relatório Fotográfico " + " - Preenchimento obrigatório" );
                }
            }

            if (!validacaoUtil.isValid()) return null;

            if (!model.isPersistent()) {

                model.setDataCriacao( new Date() );
                model.setAutor( (Pessoa) pessoa );
                if (model.getNumero() == null) {
                    model.setNumero( this.geraNumeroLaudo() );
                }

                model.setSituacaoLaudoTecnicoGRF( SituacaoLaudoTecnicoGRF.CRIADO );
            }
            model.setDataAlteracao( new Date() );
            salvaRelatorioFotografico( model, relatorioFotograficos );
            salvaImagensSatelite( model, documentoSatelites );
            model = laudoTecnicoGRFBO.save( model );
            laudoTecnicoGRFBO.evictLaudoTecnicoCache( model );
            laudoTecnicoGRFBO.evictCache( model.getProcesso().getId() );
            list = null;
            relatorioFotograficos.clear();
            cacheBO.clearCache();
        } catch (SGIException e) {
            this.facesUtil.addMessage( e );
            return null;
        }
        this.facesUtil.addInfoMessage( null, "Laudo Técnico salvo com sucesso." );
        return viewDefault();
    }

        private void salvaRelatorioFotografico (LaudoTecnicoGRF
        model, List < RelatorioFotografico > relatorioFotograficos){
            laudoTecnicoGRFBO.deletaRelatoriosFotograficos( model );
            model.getRelatoriosFotografico().addAll( relatorioFotograficos );
        }

        private void salvaImagensSatelite (LaudoTecnicoGRF model, List < DocumentoSatelite > documentoSatelites){
            laudoTecnicoGRFBO.deletaDocumentosSatelite( model );
            model.getDocumentosSatelite().addAll( documentoSatelites );
        }

        private String geraNumeroLaudo () {
            return laudoTecnicoGRFBO.gerarNumeroLaudo();
        }

        @Override public String delete () {
            model.setSituacaoLaudoTecnicoGRF( SituacaoLaudoTecnicoGRF.EXCLUIDO );
            laudoTecnicoGRFBO.save( model );
            laudoTecnicoGRFBO.evictLaudoTecnicoCache( model );
            laudoTecnicoGRFBO.evictCache( model.getProcesso().getId() );
            list = null;
            cacheBO.clearCache();
            return viewDefault();
        }

        public void validaLiberarExclusao () {

            if (model == null) {
                this.facesUtil.addWarningMessage( null, "Selecione um item para essa operação" );
            } else if (!pessoa.equals( model.getAutor() )) {
                this.facesUtil.addWarningMessage( null, "Somente o autor do laudo pode excluí-lo" );
            } else if (!SituacaoLaudoTecnicoGRF.CRIADO.equals( model.getSituacaoLaudoTecnicoGRF() )) {
                this.facesUtil.addWarningMessage( null, "Não é possível excluir um Laudo Técnico " + "de um processo que já foi encaminhado. Se necessário, crie um novo Laudo." );
            }
        }

        @Override public String search () {
            if (searchPessoaMB.getAutoCompleteSelected() != null) {
                //filters.put("pessoa:IN:PessoaEmpreendimento:empreendimento:pessoa", searchPessoaMB.getAutoCompleteSelected());
            }
            if (!filters.isEmpty()) {
                beginConversation();

                try {
                    list = laudoTecnicoGRFBO.findFiltered( LaudoTecnicoGRF.class, filters, orderListBy );
                    if (FacesUtil.getFacesContext().getMessageList().size() != 0) return null;
                } catch (Exception e) {
                    this.facesUtil.addErrorMessage( null, e.getMessage() );
                    return null;
                }
                return "default?faces-redirect=true";
            }
            return viewDefault();
        }

        @Override public String lazySearch () {
            if (searchPessoaMB.getAutoCompleteSelected() != null) {
                // filters.put("pessoa:IN:PessoaEmpreendimento:empreendimento:pessoa", searchPessoaMB.getAutoCompleteSelected());
            }
            return super.lazySearch();
        }

        @Override @SuppressWarnings({"unchecked", "rawtypes"}) public void lazySearchList () throws Exception {
            if (!filters.isEmpty()) {
                lazyList = new FilteredLazyDataModel( LaudoTecnicoGRF.class, laudoTecnicoGRFBO, filters );
            }
        }

        public List<LaudoTecnicoGRF> getListVisaoInterna () {
            laudoTecnicoGRFBO.evictCache( processo.getId() );
            if (CollectionUtils.isEmpty( list )) {
                list = laudoTecnicoGRFBO.buscarLaudosPorProcesso( processo.getId() );
            }
            return list;
        }


        @Override public void preRenderView () {

            processo = processoBO.findById( Processo.class, getId() );
            TipoEmpreendimento tipoEmpreendimento = tipoEmpreendimentoBO.findByTipo( "9.8.2" );

            if (concluir != null && concluir == 1) {
                concluirLaudosAtivos();
                FacesUtil.getNavigationHandler().performNavigation( "/jsp/core/CloseWindow.jsp" );
            }
            if (concluir != null && concluir == 0) {
                if (processo.getEmpreendimento().getTipoEmpreendimento().getPkTipoEmpreendimento() == tipoEmpreendimento.getPkTipoEmpreendimento()) {
                    beginConversation();
                    super.preRenderView();
                    getResponsavelTecnicoProcesso();
                } else {
                    facesUtil.addLegacyMessage( "Não é possível emitir um Laudo Técnico para este tipo " + "de processo. Neste caso, crie um Parecer.", SGIException.Level.WARNING );
                    FacesUtil.getNavigationHandler().performNavigation( "/jsp/core/CloseWindow.jsp" );
                }
            } else {
                FacesUtil.getNavigationHandler().performNavigation( "/jsp/core/CloseWindow.jsp" );
            }

        }

        public String getRequerente () {
            for (PessoaProcesso participe : model.getProcesso().getProcessoAdministrativoParticipes()) {
                if (Papel.REQUERENTE.equals( participe.getPapel().getNome() )) {
                    requerente = participe.getPessoa().getNomeCompleto();
                }
            }
            return requerente;
        }

    public Double getVolumeTotal() {
        return laudoTecnicoGRFBO.obterVolumetriaMaterialLenhoso(model);
    }

    public String getFormacaoVegetal() {
        return laudoTecnicoGRFBO.obterFitofisonomia(model);
    }

        public boolean getResponsavelTecnicoProcesso () {
            boolean responsavel = false;
            if (ObjectUtil.allNotNull(processo, processo.getCaminho(), processo.getCaminho().getTecnico())) {
                if (processo.getCaminho().getTecnico().getPkPessoa().equals( pessoa.getPkPessoa() )) {
                    responsavel = true;
                }
            }
            return responsavel;
        }

        public void setVolumeTotal (Double volumeTotal){
            this.volumeTotal = volumeTotal;
        }

        public void setFormacaoVegetal (String formacaoVegetal){
            this.formacaoVegetal = formacaoVegetal;
        }

        public void setResponsavelTecnico (String responsavelTecnico){
            this.responsavelTecnico = responsavelTecnico;
        }

        public void setRequerente (String requerente){
            this.requerente = requerente;
        }

        public Integer getId () {
            return id;
        }

        public void setId (Integer id){
            this.id = id;
            if (id != null) {
                laudoTecnicoGRFBO.evictCache( id );
            }
        }

        public Processo getProcesso () {
            return processo;
        }

        public void setProcesso (Processo processo){
            this.processo = processo;
        }

        public boolean possuiArea142ECARAprovado () {
            if (model.getProcesso().getEmpreendimento().getCar() != null) {
                if (contemClasse142() || SituacaoCar.APROVADO.equals( model.getProcesso().getEmpreendimento().getCar().getSituacaoCar() )) {
                    return true;
                }
                return false;
            }
            return false;
        }

        private boolean contemClasse142 () {
            for (AreaImovel areaImovel : model.getProcesso().getEmpreendimento().getCar().getAreaImoveis()) {
                if (ClasseAreaImovel.RESERVA_LEGAL_AVERBADA.equals( areaImovel.getClasse() )) {
                    return true;
                }
            }
            return false;
        }

        public void uploadArquivoDocumento (FileUploadEvent event) throws SGIException {
            if (!PhaseId.INVOKE_APPLICATION.equals( event.getPhaseId() )) {
                event.setPhaseId( PhaseId.INVOKE_APPLICATION );
                event.queue();
            } else {
                if (this.model != null) {
                    String path = uploadMB.doUpload( event );
                    this.setDocumentoSatelite( path );
                }
            }
        }

        public String getDocumentoSatelite () {
            return documentoSatelite;
        }

        public void setDocumentoSatelite (String documentoSatelite){
            this.documentoSatelite = documentoSatelite;
        }

        public String getDescricaoImagemSatelite () {
            return descricaoImagemSatelite;
        }

        public void setDescricaoImagemSatelite (String descricaoImagemSatelite){
            this.descricaoImagemSatelite = descricaoImagemSatelite;
        }

        public void addDocumento () {
            try {
                if (this.documentoSatelite == null) {
                    this.facesUtil.addErrorMessage( null, "Arquivo de imagem de satelite - Preenchimento obrigatório." );
                    return;
                }
                adicionarDocumento(this.documentoSatelite, this.descricaoImagemSatelite);
            } catch (SGIException e) {
                this.facesUtil.addErrorMessage( null, e.getMessage() );
            } catch (Exception e) {
                this.facesUtil.addErrorMessage( null, "Ocorreu um erro ao tentar salvar o documento." );
                e.printStackTrace();
            }
        }

        private void adicionarDocumento (String arquivo, String descricao){
            if (descricao == null) {
                this.facesUtil.addErrorMessage( null, "Descrição - Preenchimento obrigatório." );
                return;
            }
            DocumentoSatelite documentoSatelite = new DocumentoSatelite();
            documentoSatelite.setArquivo(arquivo);
            documentoSatelite.setDescricao(descricao);
            documentoSatelite.setLaudoTecnicoGRF(model);
            documentoSatelite.setDataCriacao(new Date());
            documentoSatelites.add(documentoSatelite);
            this.documentoSatelite = null;
            this.descricaoImagemSatelite = null;
            cacheBO.clearCache();
        }

        public String getCaminhoArquivoVisualizador () {
            return caminhoArquivoVisualizador;
        }

        public void setCaminhoArquivoVisualizador (String caminhoArquivoVisualizador){
            this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
        }

        public void removerDocumento (DocumentoSatelite documentoParam){
            try {
                this.model.getDocumentosSatelite().remove( documentoParam );
                this.documentoSatelites.remove( documentoParam );
                documentoSateliteBO.delete( documentoParam );
                cacheBO.clearCache();
            } catch (Exception e) {
                this.facesUtil.addErrorMessage( null, "Ocorreu um erro ao tentar remover o documento." );
            }
        }

        public String getDescricaoRelatorioFotografico () {
            return descricaoRelatorioFotografico;
        }

        public void setDescricaoRelatorioFotografico (String descricaoRelatorioFotografico){
            this.descricaoRelatorioFotografico = descricaoRelatorioFotografico;
        }

        public String getArquivoRelatorioFotografico () {
            return arquivoRelatorioFotografico;
        }

        public void setArquivoRelatorioFotografico (String arquivoRelatorioFotografico){
            this.arquivoRelatorioFotografico = arquivoRelatorioFotografico;
        }

        public void uploadArquivoRelatorioFotografico (FileUploadEvent event) throws SGIException {
            if (!PhaseId.INVOKE_APPLICATION.equals( event.getPhaseId() )) {
                event.setPhaseId( PhaseId.INVOKE_APPLICATION );
                event.queue();
            } else {
                if (this.model != null) {
                    String path = uploadMB.doUpload( event );
                    this.setArquivoRelatorioFotografico( path );
                }
            }
        }

        public void addDocumentoRelatorioFotografico () {
            try {
                if (descricaoRelatorioFotografico == null) {
                    this.facesUtil.addErrorMessage( null, "Descrição - Preenchimento obrigatório." );
                    return;
                }
                if (arquivoRelatorioFotografico == null) {
                    this.facesUtil.addErrorMessage( null, "Anexar Foto - Preenchimento obrigatório." );
                    return;
                }

                RelatorioFotografico documentoRelatorio = new RelatorioFotografico();
                documentoRelatorio.setArquivo(arquivoRelatorioFotografico);
                documentoRelatorio.setDescricao(descricaoRelatorioFotografico);
                documentoRelatorio.setLaudoTecnicoGRFFot(model);
                documentoRelatorio.setDataCriacao(new Date());
                documentoRelatorio.setResponsavelRelatorioFotografico(this.relatorioFotografico.getResponsavelRelatorioFotografico());
                relatorioFotograficos.add(documentoRelatorio);
                this.arquivoRelatorioFotografico = null;
                this.descricaoRelatorioFotografico = null;

            } catch (SGIException e) {
                this.facesUtil.addErrorMessage(null, e.getMessage());
            } catch (Exception e) {
                this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar salvar o relatório.");
                e.printStackTrace();
            }
        }

        public void removerDocumentoRelatorioFotografico (RelatorioFotografico relatorioParam){
            try {
                this.model.getRelatoriosFotografico().remove( relatorioParam );
                this.relatorioFotograficos.remove( relatorioParam );
                relatorioFotograficoBO.delete( relatorioParam );
                cacheBO.clearCache();
            } catch (Exception e) {
                this.facesUtil.addErrorMessage( null, "Ocorreu um erro ao tentar remover o documento." );
            }
        }

    public String buscarZonaAmortecimento () {
        if (ObjectUtil.allNotNull(model, model.getProcesso())) {
            return empreendimentoBO.obterZonaAmortecimentoCruzamento(model.getProcesso().getEmpreendimento());
        }
        return null;
    }


    public String buscarRioTaquari () {
        if (ObjectUtil.allNotNull(model, model.getProcesso())) {
            return empreendimentoBO.obterRioTaquariCruzamento(model.getProcesso().getEmpreendimento());
        }
        return null;
    }

    public String buscarPrataFormoso () {
        if (ObjectUtil.allNotNull(model, model.getProcesso())) {
            return empreendimentoBO.obterPrataFormosoCruzamento(model.getProcesso().getEmpreendimento());
        }
        return null;
    }

        @Override public void beginConversation () {
            super.beginConversation();
        }

        @Override public String viewDefault () {
            return "/gpla/laudotecnico/default?faces-redirect=true";
        }

        @Override public String cancel () {
            return viewDefault();
        }

        public double getAreaDeRecomposicaoDeApp () {
            if (model.getProcesso().getEmpreendimento().getCar() != null) {
                return carBO.getAreaDeRecomposicaoDeApp( model.getProcesso().getEmpreendimento().getCar() );
            }
            return 0.00d;
        }

        public void imprimirRelatorioLaudoTecnico () {
            try {
                byte[] pdf = imprimirParecerTecnicoLaudo();
                if (pdf != null) {
                    ReportUtil.view( "LAUDO TÉCNICO", pdf );
                }
            } catch (Exception e) {
                facesUtil.addErrorMessage( null, "ERRO AO GERAR LAUDO TÉCNICO" );
            }
        }

    public byte[] imprimirParecerTecnicoLaudo () throws IOException {
        if (model == null) {
            facesUtil.addErrorMessage( null, "Favor selecionar um Laudo Técnico. " );
            return null;
        }

        ReportUtil reportUtil = new ReportUtil();

        try {
            Map<String, Object> params = new HashMap<>();
            params.put( "idLaudo", model.getId() );
            params.put( "profissao", ((((PessoaFisica) model.getAutor()).getProfissao()) != null ? " / " + (((PessoaFisica) model.getAutor()).getProfissao()) : " ") );
            params.put( "textoParecer", getTextoParecer() );
            params.put( "secretaria", secretariaBO.getSecretaria() );
            params.put( "requerenteLaudo", getRequerente() );
            params.put( "imovelNome", model.getProcesso().getEmpreendimento().
                    getEmpreendimentoImoveis().isEmpty() ? model.getProcesso().getEmpreendimento().getCar().getImovel().getNome() : model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().getNome() );

            params.put( "municipio", model.getProcesso().getEmpreendimento().getEmpreendimentoMunicipiosFormatados() );

            params.put( "areaImovelVersao0", (!model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().isEmpty() && (model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().getVersao() == 0 || model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().getVersao() == null)) ? model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().getAreaTotal() : null );

            params.put( "areaImovelVersao1", (!model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().isEmpty() && (model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().getVersao() == 1)) ? model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().getAreaTotalCalculada() : null );

            params.put( "reservaLegalAprovada", possuiArea142ECARAprovado() ? "Sim" : "Não" );

            params.put( "areaPassivoReservaLegal", model.getProcesso().getEmpreendimento().getCar() != null ? calculaDeficitReservaLegal() : null );

            params.put( "alternativaReservaLegal", alternativaReservaLegal() );

            params.put( "alternativaAPP", alternativaAPP() );


            params.put( "biomasCAR", model.getProcesso().getEmpreendimento().
                    getCar() == null ? null : model.getProcesso().getEmpreendimento().getCar().getImovel().getImovelBiomasFormatados() );

            params.put( "areaReservaLegal", model.getProcesso().getEmpreendimento().
                    getCar() == null ? null : getAreaPropostaReservaLegal() );

            params.put( "biomasImovel", model.getProcesso().getEmpreendimento().
                    getEmpreendimentoImoveis().isEmpty() ? null : model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().
                    getImovelBiomasFormatados() );

            params.put( "baciasHidrograficas", model.getProcesso().getEmpreendimento().getEmpreendimentoBaciasFormatados() );

            params.put( "unidadesConservacaoCAR", model.getProcesso().getEmpreendimento().
                    getCar() == null ? null : (model.getProcesso().getEmpreendimento().getCar().
                    getImovel().getImovelUnidadesConservacaoFormatados().equals( "---" ) ? "Não" :
                    model.getProcesso().getEmpreendimento().getCar().
                            getImovel().getImovelUnidadesConservacaoFormatados()) );

            params.put( "unidadesConservacaoImovel", model.getProcesso().getEmpreendimento().
                    getEmpreendimentoImoveis().isEmpty() ? null :
                    (model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().
                            getImovelUnidadesConservacaoFormatados().equals("---" ) ? "Não" :
                            model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().
                                    getImovelUnidadesConservacaoFormatados()) );

            params.put( "terraIndigena", model.getProcesso().getEmpreendimento().
                    getEmpreendimentoImoveis().isEmpty() ? (
                    model.getProcesso().getEmpreendimento().getCar().getImovel().getTerrasIndigenas().equals( "---" ) ||
                            model.getProcesso().getEmpreendimento().getCar().getImovel().getTerrasIndigenas().equals( "--" )
                            ? "Não" : model.getProcesso().getEmpreendimento().getCar().getImovel().
                            getTerrasIndigenas() ) :
                    (model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().
                            getTerrasIndigenas().equals( "---" ) ? "Não" :
                            model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().getTerrasIndigenas()
                    ));

            params.put( "zonasAmortecimento", buscarZonaAmortecimento() );
            params.put( "entornoRioTaquari", buscarRioTaquari() );
            params.put( "baciaFormosoRioPrata", buscarPrataFormoso() );
            params.put( "fitofisonomia", getFormacaoVegetal() );
            params.put( "volumetriaMaterialLenhoso", new DecimalFormat("0.0000").format(laudoTecnicoGRFBO.obterVolumetriaMaterialLenhoso(model)));
            if(model.getProcesso().getEmpreendimento().getCar() != null) {
                params.put( "possuiPassivoAppParam",
                        (model.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoApp() != null &&
                                model.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoApp().getPossuiPassivoApp() != null &&
                                model.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoApp().getPossuiPassivoApp())
                                ? "Sim" : "Não" );
            }else if(CollectionUtils.isNotEmpty( model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis() )
                    && model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().getVersao() != 1){
                params.put( "possuiPassivoAppParam", "Não" );
            }else if(CollectionUtils.isNotEmpty( model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis() )
                    && model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ).getImovel().getVersao() == 1){
                params.put( "possuiPassivoAppParam", "Cálculo não realizado para este tipo de imóvel" );
            }
            params.put( "pAPP", new DecimalFormat( "0.0000" ).format( getAreaDeRecomposicaoDeApp() ) );
            params.put("relatorioCaminho", pathTemp);
            params.put( "temRelatorioFotografico", model.getRelatoriosFotografico().isEmpty() ? false : true );
            params.put( "temImagemSatelite", model.getDocumentosSatelite().isEmpty() ? false : true );


            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace( request.getRequestURI(), "/resources/img/" );
            params.put( "IMAGE_DIR", imageDir );
            String port = String.valueOf( request.getServerPort() );
            String serverName = request.getScheme() + "://" + request.getServerName();
            params.put( "SERVER_NAME", serverName + (port.equals( "80" ) ? "/" : ":" + port + "/") );


            byte[] documentoLaudo = JasperUtil.export( reportUtil.getCaminhoArquivo() + "/laudoTecnicoGRF.jasper", params );

            return documentoLaudo;
        } catch (SGIException e) {
            facesUtil.addMessage( e );
        } catch (FileNotFoundException e) {
            facesUtil.addErrorMessage( null, "Erro ao gerar Laudo Tecnico." );
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

        public String getTextoParecer () {
            String texto = "";
            String nomeTecnico = ((model.getTecnicoPrincipal() != null && model.getTecnicoPrincipal().getNomePessoa() != null) ? model.getTecnicoPrincipal().getNomePessoa() : "--");
            String profissaoTecnico = ((model.getTecnicoPrincipal() != null && ((PessoaFisica) model.getTecnicoPrincipal()).getProfissao() != null) ? " / " + (((PessoaFisica) model.getTecnicoPrincipal()).getProfissao()) : "");
            Boolean parecer = model.getParecerfavoravel() == null || !model.getParecerfavoravel()? false : true;
            texto = "Uma vez analisado " + "e/ou vistoriado o projeto, bem como o presente processo, " + "não havendo impedimentos ou restrições de ordem técnica " + "na análise, emitimos parecer técnico " + (parecer ? "FAVORÁVEL" : "NÃO FAVORÁVEL") + " à concessão " + "da Autorização Ambiental para Corte de árvores Nativas Isoladas " + "em Área Convertidas para Uso Alternativo do Solo - CANI.Documentos " + "anexados no sistema digital (SIRIEMA), conforme Portaria " + "IMASUL n. 688, de 05 de junho de 2019.A área técnica reserva-se ao " + "direito de não adentrar na análise jurídica, cabendo à mesma, caso assim entender, " + "promover a solicitação de outros se necessário for.Os dados informados para análise " + "técnica deste processo (mapas, projetos técnicos, memoriais descritivos, etc.) " + "são de responsabilidade do técnico responsável " + nomeTecnico + profissaoTecnico + " conforme anotação de responsabilidade técnica ART N° " + (model.getArt() != null ? model.getArt() : " --- ") + " Este é o nosso parecer técnico que submetemos à apreciação.";
            return texto;
        }

        private String alternativaAPP () {
            String stringFormatada = "";
            if (this.model.getProcesso().getEmpreendimento().getCar() != null &&
                    this.model.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoApp() != null &&
                    this.model.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoApp().getPossuiPassivoApp() != null &&
                    this.model.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoApp().getPossuiPassivoApp()) {

                stringFormatada += this.model.getProcesso().getEmpreendimento().getCar().
                        getRegularizacaoPassivoApp().getRecomposicao()  != null && this.model.getProcesso().getEmpreendimento().getCar().
                        getRegularizacaoPassivoApp().getRecomposicao().equals( true ) ? "Recomposição " : "";

                stringFormatada += this.model.getProcesso().getEmpreendimento().getCar().
                        getRegularizacaoPassivoApp().getRegeracaoVegetacaoNativa()  != null &&
                        this.model.getProcesso().getEmpreendimento().getCar().
                        getRegularizacaoPassivoApp().getRegeracaoVegetacaoNativa().equals( true ) ? "Regeneração" : "";

            }
            return stringFormatada;
        }

        private String alternativaReservaLegal () {
            String stringFormatada = "";
            if (this.model.getProcesso().getEmpreendimento().getCar() != null && this.model.getProcesso().
                    getEmpreendimento().getCar().getRegularizacaoPassivoRL() != null &&
                    this.model.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoRL().getPossuiPassivoRL() != null
                && this.model.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoRL().getPossuiPassivoRL()) {

                stringFormatada += this.model.getProcesso().getEmpreendimento().getCar().
                        getRegularizacaoPassivoRL().getRecomposicao() != null && this.model.getProcesso().getEmpreendimento().getCar().
                        getRegularizacaoPassivoRL().getRecomposicao().equals( true ) ? "Recomposição " : "";

                stringFormatada += this.model.getProcesso().getEmpreendimento().getCar().
                        getRegularizacaoPassivoRL().getCompensacao() != null && this.model.getProcesso().getEmpreendimento().getCar().
                        getRegularizacaoPassivoRL().getCompensacao().equals( true ) ? "Compensação " : "";

                stringFormatada += this.model.getProcesso().getEmpreendimento().getCar().
                        getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa() != null && this.model.getProcesso().getEmpreendimento().getCar().
                        getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa().equals( true ) ? "Regeneração" : "";

            }
            return stringFormatada;
        }

    public Double getAreaPropostaReservaLegal () {
        try {
            if (ObjectUtil.allNotNull(model.getProcesso(), model.getProcesso().getEmpreendimento())) {
                return areaImovelBO.obterAreaPropostaReservaLegalPeloCAR(model.getProcesso().getEmpreendimento().getCar());
            }
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addMessage( e );
        }
        return null;
    }
    public String getBiomasEmpreendimento () {
        return empreendimentoMB.getBiomasEmpreendimento( model.getProcesso().getEmpreendimento().getCar() );
    }

        public Double calculaDeficitReservaLegal () {
            if (this.model.getProcesso().getEmpreendimento().getCar() != null &&
                    this.model.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoRL() != null &&
                    this.model.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoRL().getPossuiPassivoRL() != null) {
                return carBO.getDeficitReservaLegal( this.model.getProcesso().getEmpreendimento().getCar() );
            }
            return 0.0;
        }

        public Double getAreaTotalImovel () {
            Double valorAreaImovel = 0.0;
            if (model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get( 0 ) != null) {
                for (AreaImovelLicenciamento areaImovelLicenciamento : model.getProcesso().getEmpreendimento().
                        getEmpreendimentoImoveis().get( 0 ).getImovel().getAreaImoveisLicenciamento()) {
                    if (areaImovelLicenciamento.getClasse().equals( 1 )) {
                        valorAreaImovel = areaImovelLicenciamento.getArea();
                        break;
                    }
                }
            }
            return valorAreaImovel;
        }

        public void concluirLaudosAtivos () {
            List<LaudoTecnicoGRF> laudoTecnicoGRFS = laudoTecnicoGRFBO.buscarLaudosPorProcesso( processo.getId() );
            if (laudoTecnicoGRFS != null) {
                for (LaudoTecnicoGRF laudoTecnicoGRF : laudoTecnicoGRFS) {
                    if (SituacaoLaudoTecnicoGRF.CRIADO.equals( laudoTecnicoGRF.getSituacaoLaudoTecnicoGRF() )) {
                        laudoTecnicoGRF.setSituacaoLaudoTecnicoGRF( SituacaoLaudoTecnicoGRF.CONCLUIDO );
                        laudoTecnicoGRFBO.save( laudoTecnicoGRF );
                    }
                }
            }
        }

        public Integer getConcluir () {
            return concluir;
        }

        public void setConcluir (Integer concluir){
            this.concluir = concluir;
        }

        public boolean estaEmUnidadeDeConservacao () {
           return empreendimentoBO.estaEmUnidadeConservacao( model.getProcesso().getEmpreendimento() );
        }


        public List<Pessoa> tecnicosProcesso () {
            List<Pessoa> pessoas = new ArrayList<>();
            for (PessoaProcesso participe : model.getProcesso().getProcessoAdministrativoParticipes()) {
                if (Papel.RESPONSAVEL_TECNICO.equals( participe.getPapel().getNome() )) {
                    pessoas.add( participe.getPessoa() );
                }
            }
            return pessoas;
        }

        public RelatorioFotografico getRelatorioFotografico () {
            return relatorioFotografico;
        }

        public void setRelatorioFotografico (RelatorioFotografico relatorioFotografico){
            this.relatorioFotografico = relatorioFotografico;
        }

        public RelatorioFotografico getRelatorioFotograficoSelecionado () {
            return relatorioFotograficoSelecionado;
        }

        public void setRelatorioFotograficoSelecionado (RelatorioFotografico relatorioFotograficoSelecionado){
            this.relatorioFotograficoSelecionado = relatorioFotograficoSelecionado;
        }

        public List<RelatorioFotografico> getRelatorioFotograficos () {
            return relatorioFotograficos;
        }

        public void setRelatorioFotograficos (List < RelatorioFotografico > relatorioFotograficos) {
            this.relatorioFotograficos = relatorioFotograficos;
        }

        public void removeUploadedImage () throws SGIException {
            if (relatorioFotograficos.contains( relatorioFotograficoSelecionado )) {
                relatorioFotograficos.remove( relatorioFotograficoSelecionado );
            }
        }

        public void removeUploadedImageSatelite () throws SGIException {
            if (documentoSatelites.contains( documentoSateliteSelecionado )) {
                documentoSatelites.remove( documentoSateliteSelecionado );
            }
        }

        public List<DocumentoSatelite> getDocumentoSatelites () {
            return documentoSatelites;
        }

        public void setDocumentoSatelites (List < DocumentoSatelite > documentoSatelites) {
            this.documentoSatelites = documentoSatelites;
        }

        public DocumentoSatelite getDocumentoSateliteSelecionado () {
            return documentoSateliteSelecionado;
        }

        public void setDocumentoSateliteSelecionado (DocumentoSatelite documentoSateliteSelecionado){
            this.documentoSateliteSelecionado = documentoSateliteSelecionado;
        }

        private void ordenaListaDocumentoSatelitePelaDataCriacao() {
            if (!this.documentoSatelites.isEmpty()) {
                Collections.sort(this.documentoSatelites, new Comparator<DocumentoSatelite>() {
                    public int compare(DocumentoSatelite documento1, DocumentoSatelite documento2) {
                        if (documento1.getDataCriacao() == null || documento2.getDataCriacao() == null)
                            return 0;
                        return documento1.getDataCriacao().compareTo(documento2.getDataCriacao());
                    }
                });
            }
        }

        private void ordenaListaRelatorioFotograficoPelaDataCriacao() {
            if (!this.relatorioFotograficos.isEmpty()) {
                Collections.sort(this.relatorioFotograficos, new Comparator<RelatorioFotografico>() {
                    public int compare(RelatorioFotografico relatorio1, RelatorioFotografico relatorio2) {
                        if (relatorio1.getDataCriacao() == null || relatorio2.getDataCriacao() == null)
                            return 0;
                        return relatorio1.getDataCriacao().compareTo(relatorio2.getDataCriacao());
                    }
                });
            }
        }

        public boolean verificaProcessoPossuiEmpreendimentoAreaReservaLegal() {
            if(ObjectUtil.allNotNull(this.model.getProcesso(), this.model.getProcesso().getEmpreendimento(),
                    this.model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis(),
                    this.model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel(),
                    this.model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getAreaReservaLegal())) {
                return true;
            }
            return false;
        }

        public boolean verificaProcessoPossuiEmpreendimentoAreaTotalApp() {
            if(ObjectUtil.allNotNull(this.model.getProcesso(), this.model.getProcesso().getEmpreendimento(),
                    this.model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis(),
                    this.model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel(),
                    this.model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getAreaTotalApp())) {
                return true;
            }
            return false;
        }

        public boolean verificaProcessoPossuiEmpreendimentoAreaPreservacaoPermanente() {
            if(ObjectUtil.allNotNull(this.model.getProcesso(), this.model.getProcesso().getEmpreendimento(),
                    this.model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis(),
                    this.model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel(),
                    this.model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getAreaPreservacaoPermanente())) {
                return true;
            }
            return false;
        }

        public String verificaProcessoPossuiEmpreendimentoCARAreaTotalAppOuAreaPreservacaoPermanente(){

            if(ObjectUtil.allNotNull(this.model.getProcesso(), this.model.getProcesso().getEmpreendimento(),
                    this.model.getProcesso().getEmpreendimento().getCar(), this.model.getProcesso().getEmpreendimento().getCar().getAreaTotalApp())) {
               return this.model.getProcesso().getEmpreendimento().getCar().getAreaTotalApp().toString();
            }

            if(ObjectUtil.allNotNull(this.model.getProcesso(), this.model.getProcesso().getEmpreendimento(),
                    this.model.getProcesso().getEmpreendimento().getCar(), this.model.getProcesso().getEmpreendimento().getCar().getImovel(),
                    this.model.getProcesso().getEmpreendimento().getCar().getImovel().getAreaPreservacaoPermanente())){
                return this.model.getProcesso().getEmpreendimento().getCar().getImovel().getAreaPreservacaoPermanente().toString();
            }
            return "---";
        }
    }

