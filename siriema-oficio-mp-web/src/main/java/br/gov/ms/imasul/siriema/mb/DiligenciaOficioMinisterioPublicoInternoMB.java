package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.consumer.ConsumerDiligenciaOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.consumer.ConsumerDocumentoDiligenciaOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublicoDiligencia;
import br.gov.ms.imasul.siriema.domain.wrapper.DiligenciaDocumentoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.DiligenciaWrapper;
import br.gov.ms.imasul.siriema.domain.TipoDiligencia;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.view.mb.BaseCDIMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;

import com.sun.org.apache.xpath.internal.operations.Bool;
import org.primefaces.event.FileUploadEvent;

import javax.inject.Inject;
import javax.inject.Named;
import javax.xml.bind.PropertyException;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Named
@ConversationScoped
public class DiligenciaOficioMinisterioPublicoInternoMB extends BaseCDIMB<DiligenciaWrapper> implements Serializable {


    @Inject
    UploadMB uploadMB;

    @Inject
    SecurityMB securityMB;

    @Inject
    private OficioMinisterioPublicoInternoMB oficioMPInternoMB;

    @Inject
    private ConsumerDiligenciaOficioMinisterioPublico consumerDiligencia;

    @Inject
    private ConsumerDocumentoDiligenciaOficioMinisterioPublico consumerDocumentoDiligencia;

    @Inject SecurityMB security;

    private OficioMinisterioPublico oficio;

    private String arquivoDiligencia;

    private String passoDaAnaliseDaDiligencia = "";

    private String mensagemValidarDiligencia = "";

    private TipoDiligencia tipoDiligencia;
    private DiligenciaDocumentoWrapper diligenciaDocumentoWrapper;
    private String caminhoArquivoVisualizador;

    private List<DiligenciaWrapper> diligencias;
    private List<TipoDiligencia> tiposDiligencia;
    private List<DiligenciaDocumentoWrapper> diligenciasDocumentoWrapper;

    private String mensagemExclusaoDiligencia = "";

    public DiligenciaOficioMinisterioPublicoInternoMB() {
    }

    @PostConstruct
    private void init() {
        setBo(consumerDiligencia);
        oficio = oficioMPInternoMB.getModel();
        this.diligencias = consumerDiligencia.findDiligenciaByOficio(oficio.getId());
        this.diligenciaDocumentoWrapper = new DiligenciaDocumentoWrapper();
        this.tiposDiligencia = new ArrayList<TipoDiligencia>();
    }

    @Override
    public DiligenciaWrapper getModelInstance() {
        return new DiligenciaWrapper();
    }

    public String carregarDiligencias() {
        try {
            findDiligencias();
            return facesUtil.redirectToPage("diligencias.xhtml");
        } catch (SGIInfoException e) {
            facesUtil.redirectToPageWithMessage(e.getMessage(), "diligencias.xhtml?faces-redirect=true",
                    SGIException.Level.WARNING);
            facesUtil.addWarningMessage(null, e.getMessage());
            return "#";
        }
    }

    private void findDocumentosDiligencia() {
        model.documentos = consumerDocumentoDiligencia.findDocumentosByDiligencia(model.getId());
    }

    public String saveDiligencia() {
        if (model.getDocumentos().isEmpty()) {
            facesUtil.addErrorMessage(null, "É obrigatório adicionar documentos à diligência. ");
            return null;
        }
        if(model.getDescricaoDeSolicitacao() == null || model.getDescricaoDeSolicitacao().trim().isEmpty()){
            facesUtil.addErrorMessage(null, "O campo 'Descrição' é obrigatório. ");
            return null;
        }
        try {

            if (contemDocumentos() && !validaDescricaoDeSolicitacao()){
                buildDadosOficio(model);
                registraSolicitante();
                setSituacaoAberta();
                setDiligenciaAtivo();
                model.setDataSolicitacao(new Date());
                model = consumerDiligencia.save(model);
                return carregarDiligencias();

            }

        }catch (SGIException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            e.printStackTrace();
        }
        return null;

    }


    private boolean validaDescricaoDeSolicitacao() {
        if(model.getDescricaoDeSolicitacao().trim().isEmpty() || model.getDescricaoDeSolicitacao() == null) {
            facesUtil.addErrorMessage(null, "Preenchimento obrigatório. ");
            return true;
        }
        return false;
    }

    private boolean contemDocumentos() {
        return model.getDocumentos() != null || !model.getDocumentos().isEmpty();
    }


    private void buildDadosOficio(DiligenciaWrapper model) {
        model.setIdOficio(oficioMPInternoMB.getModel().getId());
    }

    private void registraSolicitante() {
        if (!isPersistent()) {
            model.setIdUsuarioSolicitante(securityMB.getLoggedIn().getId());
        }
    }


    private void setSituacaoAberta() {
        model.setSituacaoOficioMinisterioPublicoDiligencia(SituacaoOficioMinisterioPublicoDiligencia.ABERTA);
    }

    private void setDiligenciaAtivo() {
        if(!isPersistent()) {
            model.setAtivo(true);
        }
    }

    @Override
    public String viewNew() {
        beginConversation();
        this.model =  new DiligenciaWrapper();
        oficio = new OficioMinisterioPublico();
        diligenciaDocumentoWrapper = new DiligenciaDocumentoWrapper();
        return "/oficio/analise/new_diligencia?faces-redirect=true";
    }

    @Override
    public String viewEdit() throws IOException, PropertyException {
        beginConversation();
        if(!foiSelecionadaUmaDiligencia()){
            facesUtil.addWarningMessage(null, "Selecione um item para esta operaçao. ");
        } else {
            if(!SituacaoOficioMinisterioPublicoDiligencia.ABERTA.equals(model.getSituacaoOficioMinisterioPublicoDiligencia())) {
                facesUtil.addWarningMessage(null, "Só é permitido editar uma diligência com situação ABERTA. ");
            }
            diligenciaDocumentoWrapper = new DiligenciaDocumentoWrapper();
            findDocumentosDiligencia();
            return "/oficio/analise/edit_diligencia?faces-redirect=true";
        }
        return null;
    }

    public String viewDefaultDiligencias() {
        endConversation();
        beginConversation();
        return "/oficio/analise/diligencias.xhtml?faces-redirect=true";
    }

    public String fechar(){
        return facesUtil.redirectToPage("diligencias.xhtml");
    }

    public String fecharDiligencia(){
        return facesUtil.redirectToPage("analisar.xhtml");
    }

    public void excluirDocumentoDiligencia() {
        if(model.getDocumentos() != null) {
            try {
                removerDocumentoDiligencia(diligenciaDocumentoWrapper);
            } catch (SGIException e) {
                this.facesUtil.addMessage(e);
            } catch (Exception e) {
                this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar remover o documento.");
                e.printStackTrace();
            }
        }
    }

    public String viewDefaultOficioMinisterioPublico(){
        return facesUtil.redirectToPageWithMessage("/oficio/analise/minha_pauta.xhtml?faces-redirect=true", mensagemValidarDiligencia, SGIException.Level.INFO);
    }

    public void uploadDocumentoDiligencia(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            String path = uploadMB.doUpload(event);
            diligenciaDocumentoWrapper.setArquivo(path);
        }
    }

    public void anexarDocumentoDiligencia() {
        try{
            if(validarDescricaoDocumento() && verificaSeFoiFeitoUploadDoArquivo()){
                anexarDocumento(diligenciaDocumentoWrapper.getArquivo(), diligenciaDocumentoWrapper.getDescricaoDocumento());
            }
        }catch (SGIException e) {
            this.facesUtil.addMessage(e);
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar salvar o documento.");
            e.printStackTrace();
        }

    }

    private boolean verificaSeFoiFeitoUploadDoArquivo(){
        if(diligenciaDocumentoWrapper.getArquivo() == null || diligenciaDocumentoWrapper.getArquivo().trim().isEmpty()){
            facesUtil.addErrorMessage(null, "É obrigatório anexar um arquivo para adicionar um documento.");
            return false;
        }
        return true;
    }

    private boolean validarDescricaoDocumento() {
        if(diligenciaDocumentoWrapper.getDescricaoDocumento() == null || diligenciaDocumentoWrapper.getDescricaoDocumento().trim().isEmpty()){
            facesUtil.addErrorMessage(null, "Preenchimento da Descrição do Documento é obrigatório.");
            return false;
        }

        return true;
    }

    public Boolean esteDocumentoPodeSerExcluido(DiligenciaDocumentoWrapper diligenciaDocumentoWrapper){
        return security.getLoggedIn().getId().equals(diligenciaDocumentoWrapper.getIdPessoa());
    }

    private void anexarDocumento(String arquivo, String descricaoDocumento) {

        diligenciaDocumentoWrapper = new DiligenciaDocumentoWrapper(model.getId(),arquivo, new Date(), securityMB.getLoggedIn().getId(), descricaoDocumento, securityMB.getLoggedIn().getNomePessoa());
        if (diligenciaDocumentoWrapper != null) {
            model.getDocumentos().add(diligenciaDocumentoWrapper);
        } else {
          this.facesUtil.addErrorMessage(null, "Documento - Preenchimento obrigatório.");
        }
        diligenciaDocumentoWrapper = new DiligenciaDocumentoWrapper();

    }


    public void removerDocumentoDiligencia(DiligenciaDocumentoWrapper diligenciaDocumentoWrapper) {
        model.getDocumentos().remove(diligenciaDocumentoWrapper);
    }


    private void findDiligencias(){
        diligencias = new ArrayList<>();
        diligencias = consumerDiligencia.findDiligenciaByOficio(oficioMPInternoMB.getModel().getId());
    }

    public String analisarDiligencia(){
        if(!aDiligenciaSelecionadaPodeSerAnalisada()){
            return null;
        }
        beginConversation();
        model.setOficioMinisterioPublico(getOficio());
        return "/oficio/analise/includes/validar_diligencia.xhtml?faces-redirect=true";
    }

    public Boolean aDiligenciaSelecionadaPodeSerAnalisada(){
        if (!foiSelecionadaUmaDiligencia()) return false;

        switch(model.getSituacaoOficioMinisterioPublicoDiligencia()){
            case ABERTA:
                passoDaAnaliseDaDiligencia = "Encaminhar para o Ministério Público";
                break;
            case RESPONDIDA:
                passoDaAnaliseDaDiligencia = "Marcar esta diligência como resolvida";
                break;
            default:
                facesUtil.addErrorMessage(null, "Esta diligência não pode ser analisada.");
                return false;
        }

        return true;
    }

    public Boolean existeRespostaDoMinisterioPublico(){
        if(model != null){
            return model.getDescricaoRespostaMinisterioPublico() != null;
        }
        return false;
    }

    public String concluirAnaliseDaDiligencia() {
        consumerDiligencia.analisarDiligencia(model.getId());
        switch (model.getSituacaoOficioMinisterioPublicoDiligencia()) {
            case ABERTA:
                mensagemValidarDiligencia = "Diligência enviada para o Ministério Público com sucesso.";
                break;
            case RESPONDIDA:
                mensagemValidarDiligencia = "Diligência marcada como Resolvida com sucesso.";
                break;
        }
        return viewDefaultOficioMinisterioPublico();
    }

    public void validarExcluirDiligencia(){
        try {
            if (!foiSelecionadaUmaDiligencia()) return;
            Integer pkPessoaLogada = security.getLoggedIn().getPkPessoa();
            model.setPessoaLogadaId(pkPessoaLogada);
            if(consumerDiligencia.validaDeleteDiligencia(model)) {

                switch (model.getSituacaoOficioMinisterioPublicoDiligencia()) {
                    case ABERTA:
                        mensagemExclusaoDiligencia = "Deseja excluir esta diligência?";
                        return;
                    case RESPONDIDA:
                        mensagemExclusaoDiligencia = "Esta diligência já está Respondida pelo Ministério Público, deseja Cancelar a diligência mesmo assim?";
                }
            }
        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    private boolean foiSelecionadaUmaDiligencia() {
        if(model == null || model.getId() == null){
            facesUtil.addErrorMessage(null, "Favor selecionar uma diligência para esta operação.");
            return false;
        }
        return true;
    }

    public void excluirDiligencia(){
        try {
            if(model != null && model.getSituacaoOficioMinisterioPublicoDiligencia() != null) {
                mensagemExclusaoDiligencia = "";
                switch (model.getSituacaoOficioMinisterioPublicoDiligencia()) {
                    case ABERTA:
                        mensagemExclusaoDiligencia = "Diligência excluída com sucesso";
                        removerDocumentosDiligencia();
                        consumerDiligencia.delete(model.getId());
                        break;
                    case RESPONDIDA:
                        model.setSituacaoOficioMinisterioPublicoDiligencia(SituacaoOficioMinisterioPublicoDiligencia.CANCELADA);
                        model.setDataExclusao(new Date());
                        model.setIdUsuarioExclusao(securityMB.getLoggedIn().getPkPessoa());
                        consumerDiligencia.save(model);
                        if(mensagemExclusaoDiligencia.isEmpty()) {
                            mensagemExclusaoDiligencia = "Diligência cancelada com sucesso";
                        }
                        break;
                    default:
                        facesUtil.addErrorMessage(null, "Esta diligência não pode ser excluída. Contate o suporte.");
                        return;
                }
                findDiligencias();
                facesUtil.addInfoMessage(null, mensagemExclusaoDiligencia);
            }
        } catch (Exception e) {
            log.error(e.getCause());
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public String viewAnaliseDetail() {
        return "/oficio/analise/analise?faces-redirect=true";
    }

    private void removerDocumentosDiligencia() {
        if(SituacaoOficioMinisterioPublicoDiligencia.ABERTA.equals(model.getSituacaoOficioMinisterioPublicoDiligencia())){
            for (DiligenciaDocumentoWrapper documento : model.getDocumentos()) {
                uploadMB.removeFile(documento.getArquivo());
            }
        }
    }

    public String viewDetail(){
        oficio = oficioMPInternoMB.getModel();
        this.model.setOficioMinisterioPublico(oficio);
        return "/oficio/analise/includes/detalhes_diligencia.xhtml?faces-redirect=true";
    }

    public OficioMinisterioPublico getOficio() {
        return oficio;
    }

    public void setOficio(OficioMinisterioPublico oficio) {
        this.oficio = oficio;
    }

    public List<DiligenciaWrapper> getDiligencias() {
        return diligencias;
    }

    public void setDiligencias(List<DiligenciaWrapper> diligencias) {
        this.diligencias = diligencias;
    }

    public String getArquivoDiligencia() {
        return arquivoDiligencia;
    }

    public void setArquivoDiligencia(String arquivoDiligencia) {
        this.arquivoDiligencia = arquivoDiligencia;
    }

    public String getMensagemExclusaoDiligencia() {
        return mensagemExclusaoDiligencia;
    }

    public void setMensagemExclusaoDiligencia(String mensagemExclusaoDiligencia) {
        this.mensagemExclusaoDiligencia = mensagemExclusaoDiligencia;
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public DiligenciaDocumentoWrapper getDiligenciaDocumentoWrapper() {
       return diligenciaDocumentoWrapper;
    }

    public void setDiligenciaDocumentoWrapper(DiligenciaDocumentoWrapper diligenciaDocumentoWrapper) {
        this.diligenciaDocumentoWrapper = diligenciaDocumentoWrapper;
    }

    public List<DiligenciaDocumentoWrapper> getDiligenciasDocumentoWrapper() {
        return diligenciasDocumentoWrapper;
    }

    public void setDiligenciasDocumentoWrapper(List<DiligenciaDocumentoWrapper> diligenciasDocumentoWrapper) {
        this.diligenciasDocumentoWrapper = diligenciasDocumentoWrapper;
    }

    public TipoDiligencia getTipoDiligencia() {
        return tipoDiligencia;
    }

    public void setTipoDiligencia(TipoDiligencia tipoDiligencia) {
        this.tipoDiligencia = tipoDiligencia;
    }

    public List<TipoDiligencia> getTiposDiligencia() {
        return carregaTiposDiligencia();
    }

    public void setTiposDiligencia(List<TipoDiligencia> tiposDiligencia) {
        this.tiposDiligencia = tiposDiligencia;
    }

    public List<TipoDiligencia> carregaTiposDiligencia() {
        return Arrays.asList(TipoDiligencia.values());
    }

    public String getPassoDaAnaliseDaDiligencia() {
        return passoDaAnaliseDaDiligencia;
    }

    public void setPassoDaAnaliseDaDiligencia(String passoDaAnaliseDaDiligencia) {
        this.passoDaAnaliseDaDiligencia = passoDaAnaliseDaDiligencia;
    }

    public String getMensagemValidarDiligencia() {
        return mensagemValidarDiligencia;
    }

    public void setMensagemValidarDiligencia(String mensagemValidarDiligencia) {
        this.mensagemValidarDiligencia = mensagemValidarDiligencia;
    }
}
