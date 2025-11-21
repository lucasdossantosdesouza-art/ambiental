package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.consumer.ConsumerDocumentosAnexadosOficio;
import br.gov.ms.imasul.siriema.domain.wrapper.DocumentoAnexadoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.KeyValueWrapper;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.mb.util.DocumentoMbUtil;
import br.gov.ms.imasul.siriema.mb.util.ValidaTramitacaoMbUtil;
import br.gov.ms.imasul.siriema.util.FileDownloadUtil;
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
import java.util.List;

@Named
@ConversationScoped
public class DocumentosAnexadosMB extends BaseCDIMB<ProcessoAdministrativoDocumento> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private SecurityMB securityMB;

    @Inject
    private UploadMB uploadMB;

    @Inject
    DocumentoMbUtil documentoMbUtil;

    @Inject
    ValidaTramitacaoMbUtil centroInformacaoMbUtil;

    @Inject
    FileDownloadUtil fileDownloadUtil;

    @Inject
    private OficioMinisterioPublicoInternoMB oficioMpInterMB;

    @Inject
    private ConsumerDocumentosAnexadosOficio consumerDocumentoAnexo;

    private DocumentoAnexadoWrapper documentoAnexo;
    private List<DocumentoAnexadoWrapper> documentosAnexados;
    private DocumentoAnexadoWrapper anexoSelecionado;
    private OficioMinisterioPublico oficio;
    private String caminhoArquivoVisualizador;
    private List<KeyValueWrapper> keyValueModelosDeDocumento;
    private boolean editando;

    public DocumentosAnexadosMB() {
        documentoAnexo = new DocumentoAnexadoWrapper();
    }

    @PostConstruct
    public void init(){
        documentoAnexo = new DocumentoAnexadoWrapper();

    }

    public String viewDocumentosAnexados(){
        oficio = oficioMpInterMB.getModel();
        carregaDocumentosInternos();
        return facesUtil.redirectToPage("documentos_anexados.xhtml");
    }

    @Override
    public String save(){
        try {
            if(isValidAnexo()) {
                consumerDocumentoAnexo.save(buildDocumentoAnexado());
                carregaDocumentosInternos();
                return facesUtil.redirectToPageWithMessage("documentos_anexados.xhtml",
                        "Documento anexado com sucesso", SGIException.Level.INFO);
            }
            facesUtil.addErrorMessage(null, "Documento Digitalizado - Preenchimento obrigatório");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, e.getMessage());
            return null;
        }
    }

    public void deleteDocumento(){
        try {
            consumerDocumentoAnexo.deleteDocumento(documentoAnexo);
            facesUtil.addInfoMessage(null, "Documento excluido com sucesso ");
            carregaDocumentosInternos();
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, e.getMessage());
        }
    }

    public void carregaDocumentosInternos() {
        if (oficio != null) {
            this.documentosAnexados = documentoMbUtil.carregaAnexosOficio(oficio);
        }
    }


    public void uploadArquivoAnexo(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.oficio != null) {
                String path = uploadMB.doUpload(event);
                this.documentoAnexo.setArquivo(path);
            }
        }
    }

    public void carregaModelosDeDocumento(){
        try {
            this.keyValueModelosDeDocumento = consumerDocumentoAnexo.getModelosDeDocumento();
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao buscar os modelos de documento necessários. ");
        }
    }

    public void validaExclusao(){
        if(isAnexoSelecionado()) {
            if (!getTecnicoLogado().getId().equals(documentoAnexo.getIdTecnicoResponsavel())) {
                facesUtil.addWarningMessage(null, "Somente o técnico que criou esse Anexo pode excluí-lo. ");
                return;
            }
        } else {
            facesUtil.addWarningMessage(null, "Selecione um item para essa ação. ");
            return;
        }
    }

    public String viewDetalhes(){
        if(documentoAnexo == null){
            facesUtil.addWarningMessage(null, "Selecione um item para essa ação. ");
            return null;
        }
        return facesUtil.redirectToPage("documentos_detail.xhtml");
    }

    public String viewNovo(){
        documentoAnexo = new DocumentoAnexadoWrapper();
        carregaModelosDeDocumento();
        setEditando(false);
        return facesUtil.redirectToPage("documentos_new.xhtml");
    }

    public String viewEditar() {
        if(isAnexoSelecionado()) {
            if (getTecnicoLogado().getId().equals(documentoAnexo.getIdTecnicoResponsavel())) {
                carregaModelosDeDocumento();
                setEditando(true);
                return facesUtil.redirectToPage("documentos_new.xhtml");
            }
            facesUtil.addWarningMessage(null, "Somente o autor que criou esse Anexo pode editá-lo");
            return null;
        }
        facesUtil.addWarningMessage(null, "Selecione um item para essa ação. ");
        return null;
    }

    private DocumentoAnexadoWrapper buildDocumentoAnexado(){
        if(isDocumentoNovo()) {
            documentoAnexo.setIdOficio(oficio.getId());
            documentoAnexo.setIdTecnicoResponsavel(getTecnicoLogado().getId());
        }
        return documentoAnexo;
    }

    public List<String> getArquivosParaGaleria() {
        List<String> arquivos = new ArrayList<>();
        for (DocumentoAnexadoWrapper documento : documentosAnexados) {
            arquivos.add(documento.getArquivo());
        }

        return arquivos;
    }

    private boolean isValidAnexo(){
        return documentoAnexo.getArquivo() != null &&
                !"".equals(documentoAnexo.getArquivo());
    }

    private Pessoa getTecnicoLogado(){
        return securityMB.getLoggedIn();
    }

    private boolean isDocumentoNovo(){
        return documentoAnexo.getIdDocumento() == null;
    }

    private boolean isAnexoSelecionado(){
        return documentoAnexo != null;
    }

    @Override
    public String cancel(){
        return facesUtil.redirectToPage("documentos_anexados.xhtml");
    }

    public String fecharAnexos(){
        return facesUtil.redirectToPage("analisar.xhtml");
    }

    public List<DocumentoAnexadoWrapper> getDocumentosAnexados() {
        return documentosAnexados;
    }

    public void setDocumentosAnexados(List<DocumentoAnexadoWrapper> documentosAnexados) {
        this.documentosAnexados = documentosAnexados;
    }

    public DocumentoAnexadoWrapper getAnexoSelecionado() {
        return anexoSelecionado;
    }

    public void setAnexoSelecionado(DocumentoAnexadoWrapper anexoSelecionado) {
        this.anexoSelecionado = anexoSelecionado;
    }

    public DocumentoAnexadoWrapper getDocumentoAnexo() {
        return documentoAnexo;
    }

    public void setDocumentoAnexo(DocumentoAnexadoWrapper documentoAnexo) {
        this.documentoAnexo = documentoAnexo;
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public List<KeyValueWrapper> getKeyValueModelosDeDocumento() {
        return keyValueModelosDeDocumento;
    }

    public void setKeyValueModelosDeDocumento(List<KeyValueWrapper> keyValueModelosDeDocumento) {
        this.keyValueModelosDeDocumento = keyValueModelosDeDocumento;
    }

    public boolean isEditando() {
        return editando;
    }

    public void setEditando(boolean editando) {
        this.editando = editando;
    }
}
