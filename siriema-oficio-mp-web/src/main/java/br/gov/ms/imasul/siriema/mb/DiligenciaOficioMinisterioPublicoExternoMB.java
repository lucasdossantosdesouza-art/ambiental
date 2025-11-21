package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.consumer.ConsumerDiligenciaOficioMinisterioPublicoExterno;
import br.gov.ms.imasul.siriema.domain.wrapper.DiligenciaDocumentoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.DiligenciaWrapper;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseCDIMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import org.primefaces.event.FileUploadEvent;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Named
@ConversationScoped
public class DiligenciaOficioMinisterioPublicoExternoMB extends BaseCDIMB<DiligenciaWrapper> implements Serializable {


    @Inject
    UploadMB uploadMB;

    @Inject
    SecurityMB securityMB;

    @Inject
    private OficioMinisterioPublicoMB oficioMPMB;

    @Inject
    private ConsumerDiligenciaOficioMinisterioPublicoExterno consumerDiligencia;

    @Inject SecurityMB security;

    private OficioMinisterioPublico oficio;

    private List<DiligenciaWrapper> diligencias;

    private String caminhoArquivoVisualizador;

    private String arquivoDiligencia;

    private DiligenciaDocumentoWrapper diligenciaDocumentoWrapper;

    public DiligenciaOficioMinisterioPublicoExternoMB() {
        this.diligencias = new ArrayList<>();
    }

    @PostConstruct
    private void init() {
        oficio = oficioMPMB.getModel();
        findDiligencias();
    }

    public String viewDetail(){
        if(!foiSelecionadaUmaDiligencia()){
            return null;
        }
        model.setOficioMinisterioPublico(getOficio());
        return "/oficio/externo/detalhes_diligencia.xhtml?faces-redirect=true";
    }

    public String viewConfirmar(){
        if(!foiSelecionadaUmaDiligencia()){
            return null;
        }
        diligenciaDocumentoWrapper = new DiligenciaDocumentoWrapper();
        if(consumerDiligencia.iniciarConfirmacao(model.getId())) {
            model = consumerDiligencia.findById(model.getId());
            model.setOficioMinisterioPublico(getOficio());
            findDiligencias();
            return "/oficio/externo/confirmar_diligencia.xhtml?faces-redirect=true";
        }
        facesUtil.addWarningMessage(null, "Esta diligência não pode ser confirmada.");
        return null;
    }

    public String confirmarDiligencia(){
        try {
            model.setDataRespostaMinisterioPublico(new Date());
            model.setIdUsuarioRespostaMinisterioPublico(security.getLoggedIn().getPkPessoa());
            if (consumerDiligencia.confirmarDiligencia(model)) {
                return facesUtil.redirectToPageWithMessage(viewDefault(), "Diligência respondida e enviada com sucesso.", SGIException.Level.INFO);
            }
            facesUtil.addWarningMessage(null, "Esta diligência não pôde ser confirmada.");
        }catch (Exception e){
            facesUtil.addErrorMessage(null, e.getMessage());
        }
        return null;
    }

    public String viewDefaultDiligencias(){
        return "/oficio/externo/diligencias.xhtml?faces-redirect=true";
    }

    private boolean foiSelecionadaUmaDiligencia() {
        if(model == null || model.getId() == null){
            facesUtil.addErrorMessage(null, "Favor selecionar uma diligência para esta operação.");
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

    public void anexarDocumentoDiligencia() {
        try{
            if(validarDescricaoDocumento() && verificaSeFoiFeitoUploadDoArquivo()){
                anexarDocumento();
            }
        }catch (SGIException e) {
            this.facesUtil.addErrorMessage(null, e.getMessage());
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar salvar o documento.");
            e.printStackTrace();
        }

    }

    private boolean verificaSeFoiFeitoUploadDoArquivo() {
        if(diligenciaDocumentoWrapper != null){
            if(diligenciaDocumentoWrapper.getArquivo() == null || diligenciaDocumentoWrapper.getArquivo().trim().isEmpty()){
                facesUtil.addErrorMessage(null, "É obrigatório anexar um arquivo ao adicionar um documento.");
                return false;
            }
        }
        return true;
    }

    private boolean validarDescricaoDocumento() {
        if(diligenciaDocumentoWrapper.getDescricaoDocumento() == null
           || diligenciaDocumentoWrapper.getDescricaoDocumento().trim().isEmpty()){
            facesUtil.addErrorMessage(null, "Preenchimento da descrição do documento é obrigatório.");
            return false;
        }
        return true;
    }

    private void anexarDocumento() {
        diligenciaDocumentoWrapper = new DiligenciaDocumentoWrapper(model.getId(),diligenciaDocumentoWrapper.getArquivo(), new Date(), securityMB.getLoggedIn().getId(), diligenciaDocumentoWrapper.getDescricaoDocumento(), securityMB.getLoggedIn().getNomePessoa());
        if (diligenciaDocumentoWrapper != null) {
            model.getDocumentos().add(diligenciaDocumentoWrapper);
        } else {
            this.facesUtil.addErrorMessage(null, "Documento - Preenchimento obrigatório.");
        }
        diligenciaDocumentoWrapper = new DiligenciaDocumentoWrapper();

    }

    public void removerDocumentoDiligencia() {
        model.getDocumentos().remove(diligenciaDocumentoWrapper);
        diligenciaDocumentoWrapper = new DiligenciaDocumentoWrapper();
    }

    public void uploadDocumentoDiligencia(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
                diligenciaDocumentoWrapper.setArquivo(uploadMB.doUpload(event));
        }
    }

    public Boolean esteDocumentoPodeSerExcluido(DiligenciaDocumentoWrapper diligenciaDocumentoWrapper){
       return security.getLoggedIn().getId().equals(diligenciaDocumentoWrapper.getIdPessoa());
    }

    private void findDiligencias(){
        diligencias = consumerDiligencia.findDiligenciaByOficio(oficio.getId());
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

}