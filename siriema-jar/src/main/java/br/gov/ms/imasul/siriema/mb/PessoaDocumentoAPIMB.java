package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.IDocumentoBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IPessoaDocumentoBO;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.PessoaDocumentoServiceClient;
import br.gov.ms.imasul.siriema.dto.response.PessoaDocumentoResponseDTO;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.IPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.imasul.siriema.util.MultipartUploader;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;

import org.apache.commons.io.IOUtils;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.UploadedFile;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.*;
import java.util.*;
import javax.faces.model.SelectItem;

@Named
@ConversationScoped
public class PessoaDocumentoAPIMB extends BaseMB<PessoaDocumento> implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;


    @Inject
    @PessoaLoggedIn
    IPessoa loggedIn;

    @Inject
    private UploadMB uploadMB;

    @EJB
    IPessoaDocumentoBO pessoaDocumentoBO;

    @EJB
    IPessoaBO pessoaBO;

    @EJB
    IDocumentoBO documentoBO;

    @Inject
    private PessoaDocumentoServiceClient pessoaDocumentoServiceClient;

    private UploadedFile uploadedFile;

    private String nomeArquivo = "documento.teste.pdf";

    private UploadedFile uploadedFileApi;

    private List<PessoaDocumentoResponseDTO> documentos;
    private boolean erroConexao = false;
    private boolean documentosCarregados = false;

    private Long documentoIdSelecionado;
    private Integer pkDocumentoSelecionado = 0;
    private List<SelectItem> listaDocumentos;
    private String descricaoDocumento;

    private boolean documentosCarregadosPJ = false;
    private List<PessoaDocumentoResponseDTO> documentosPJ;
    private Long documentoIdSelecionadoPJ;
    private Integer pkDocumentoSelecionadoPJ = 0;
    private List<SelectItem> listaDocumentosPJ;
    private String descricaoDocumentoPJ;

    private boolean novoDocumentoAtivo = false;

    @PostConstruct
    public void init() {
        atualizaListaDocumentos();
    }

    public void atualizaListaDocumentos() {
        /**
         * pessoa f'isica e passaporte
         */
        listaDocumentos = new ArrayList<>();
        for (Documento doc : documentoBO.getDocumentoByRequeridoPFAndDocumentoReferente()) {
            listaDocumentos.add(new SelectItem(doc.getPkDocumento(), doc.getNome()));
        }
        Map<Long, String> mapaDocumentos = new HashMap<>();
        for (SelectItem item : listaDocumentos) {
            mapaDocumentos.put(Long.valueOf(item.getValue().toString()), item.getLabel());
        }

        /**
         * pesso juridica e identificao estrangeria
         *
         */
        listaDocumentosPJ = new ArrayList<>();
        for (Documento doc : documentoBO.getDocumentoByRequeridoPJAndDocumentoReferente()) {
            listaDocumentosPJ.add(new SelectItem(doc.getPkDocumento(), doc.getNome()));
        }
        Map<Long, String> mapaDocumentosPJ = new HashMap<>();
        for (SelectItem item : listaDocumentosPJ) {
            mapaDocumentosPJ.put(Long.valueOf(item.getValue().toString()), item.getLabel());
        }

    }

    public boolean isNovoDocumentoAtivo() {
        return novoDocumentoAtivo;
    }

    public void ativarNovoDocumento() {
        this.novoDocumentoAtivo = true;
    }

    public void desativarNovoDocumento() {
        this.novoDocumentoAtivo = false;
    }

    public void onSelecionarTipoDocumento() {
        if (this.getPkDocumentoSelecionado() != null) {
            Documento doc = documentoBO.findById(Documento.class, this.getPkDocumentoSelecionado());
            if (doc != null) {
                this.descricaoDocumento = doc.getDescricao();
            } else {
                addMensagemErro("Nenhum documento selecionado!!!.");
            }

        }
    }

    public String getDescricaoDocumento() {
        return descricaoDocumento;
    }

    public void setDescricaoDocumento(String descricaoDocumento) {
        this.descricaoDocumento = descricaoDocumento;
    }

    public Integer getPkDocumentoSelecionado() {
        return pkDocumentoSelecionado;
    }

    public void setPkDocumentoSelecionado(Integer pkDocumentoSelecionado) {
        this.pkDocumentoSelecionado = pkDocumentoSelecionado;
    }

    public List<SelectItem> getListaDocumentos() {
        return listaDocumentos;
    }

    public Long getDocumentoIdSelecionado() {
        return documentoIdSelecionado;
    }

    public void setDocumentoIdSelecionado(Long documentoIdSelecionado) {
        this.documentoIdSelecionado = documentoIdSelecionado;
    }

    public void setListaDocumentos(List<SelectItem> listaDocumentos) {
        this.listaDocumentos = listaDocumentos;
    }

    public void onSelecionarTipoDocumentoPJ() {
        if (this.getPkDocumentoSelecionadoPJ() != null) {
            Documento doc = documentoBO.findById(Documento.class, this.getPkDocumentoSelecionadoPJ());
            this.setPkDocumentoSelecionado(this.getPkDocumentoSelecionadoPJ());
            if (doc != null) {
                this.descricaoDocumentoPJ = doc.getDescricao();
            } else {
                addMensagemErro("Nenhum documento selecionado!!!.");
            }

        }
    }

    public String getDescricaoDocumentoPJ() {
        return descricaoDocumentoPJ;
    }

    public void setDescricaoDocumentoPJ(String descricaoDocumentoPJ) {
        this.descricaoDocumentoPJ = descricaoDocumentoPJ;
    }

    public Integer getPkDocumentoSelecionadoPJ() {
        return this.pkDocumentoSelecionadoPJ;
    }

    public void setPkDocumentoSelecionadoPJ(Integer pkDocumentoSelecionadoPJ) {
        this.pkDocumentoSelecionadoPJ = pkDocumentoSelecionadoPJ;
    }

    public List<SelectItem> getListaDocumentosPJ() {
        return listaDocumentosPJ;
    }

    public Long getDocumentoIdSelecionadoPJ() {
        return documentoIdSelecionadoPJ;
    }

    public void setDocumentoIdSelecionadoPJ(Long documentoIdSelecionadoPJ) {
        this.documentoIdSelecionadoPJ = documentoIdSelecionadoPJ;
    }

    public void setListaDocumentosPJ(List<SelectItem> listaDocumentosPJ) {

        this.listaDocumentosPJ = listaDocumentosPJ;
    }

    public void setUploadedFileApi(UploadedFile uploadedFileApi) {
        System.out.println("setUploadedFileApi chamado: " +
                (uploadedFileApi != null ? "arquivo recebido: " + uploadedFileApi.getFileName() : "arquivo nulo"));
        this.uploadedFileApi = uploadedFileApi;
    }

    public UploadedFile getUploadedFileApi() {
        return uploadedFileApi;
    }

    public UploadedFile getUploadedFile() {
        return this.uploadedFile;
    }

    public void setUploadedFile(UploadedFile uploadedFile) {
        this.uploadedFile = uploadedFile;
    }

    public String getNomeArquivo() {

        return nomeArquivo;
    }

    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public List<PessoaDocumento> listPessoaDocumento() {

        return pessoaBO.getDocumentosAtuais((Pessoa) loggedIn);
    }

    public List<PessoaDocumentoResponseDTO> buscarDocumentosPorPessoa() {
        try {
            // Obter ID da pessoa logada
            Long pessoaId = loggedIn != null ? loggedIn.getPkPessoa().longValue() : null;
            if (pessoaId == null) {
                throw new SGIException("Usuario não identificado!", SGIException.Level.ERROR);
            }
            List<PessoaDocumentoResponseDTO> pessoaDocList = pessoaDocumentoServiceClient.getPessoasDocumentosPorPessoa(pessoaId);
            return pessoaDocList;
        } catch (Exception e) {
            throw new SGIException("Não foi possivel trazer os documentos da pessoa: " + e.getMessage(), SGIException.Level.ERROR);

        }
    }

    public byte[] download(Long pessoaId, Long documentoId) {
        try {
            if (pessoaId == null || documentoId == null) {
                throw new SGIException("ID da pessoa ou do documento não fornecidos", SGIException.Level.ERROR);
            }
            Response response = pessoaDocumentoServiceClient.download(pessoaId, documentoId);

            if (response == null ) {
                throw new SGIException("Arquivo não encontrado ou vazio", SGIException.Level.ERROR);
            }

            return IOUtils.toByteArray(response.body().asInputStream());

        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            throw new SGIException("Erro ao fazer download do documento: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public void downloadArquivoParaSalvar(Long pessoaId, Long documentoId, String nomeArquivo) {
        try {
            byte[] arquivoBytes = download(pessoaId, documentoId);
            if (arquivoBytes == null || arquivoBytes.length == 0) {
                addMensagemErro("Arquivo n o encontrado ou vazio");
                return;
            }
            FacesContext facesContext = FacesContext.getCurrentInstance();
            ExternalContext externalContext = facesContext.getExternalContext();

            // Configurando a resposta HTTP
            externalContext.responseReset();
            externalContext.setResponseContentType("application/octet-stream");
            externalContext.setResponseContentLength(arquivoBytes.length);
            externalContext.setResponseHeader("Content-Disposition", "attachment; filename=\"" + nomeArquivo + "\"");

            // Enviando os bytes para o navegador
            OutputStream outputStream = externalContext.getResponseOutputStream();
            outputStream.write(arquivoBytes);
            outputStream.flush();
            facesContext.responseComplete();
        } catch (Exception e) {
            addMensagemErro("Erro ao baixar o arquivo: " + e.getMessage());
        }
    }

    public void uploadDocumentoPessoa(FileUploadEvent event) throws SGIException{
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            Integer index = (Integer) event.getComponent().getAttributes().get("uploadAttribute");
            String path = event.getFile().getFileName();

            this.uploadDocumentoPessoaApi(event);

            documentosCarregados = false;
            atualizaListaDocumentos();
            this.getDocumentosPessoaSafe();
            this.documentosCarregados = false;

        }
    }

    public void uploadDocumentoPessoaPJ(FileUploadEvent event) throws SGIException{
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            Integer index = (Integer) event.getComponent().getAttributes().get("uploadAttribute");
            String path = event.getFile().getFileName();

            this.uploadDocumentoPessoaApi(event);

            documentosCarregadosPJ = false;
            atualizaListaDocumentos();
            this.getDocumentosPessoaSafePJ();
            this.documentosCarregadosPJ = false;

        }
    }

    public void uploadDocumentoPessoaInclusao(FileUploadEvent event) {
        try {
            UploadedFile file = event.getFile();
            if (file != null && pkDocumentoSelecionado != null) {
                this.uploadedFileApi = file;
                this.nomeArquivo = file.getFileName();
                addMensagemInfo("Arquivo selecionado: " + file.getFileName());

            } else {
                addMensagemErro("Nenhum arquivo foi selecionado.");
            }
        } catch (Exception e) {
            addMensagemErro("Erro no upload: " + e.getMessage());
        }
    }

    public void uploadDocumentoPessoaInclusaoPJ(FileUploadEvent event) {
        try {
            UploadedFile file = event.getFile();
            if (file != null && pkDocumentoSelecionadoPJ != null) {
                this.uploadedFileApi = file;
                this.nomeArquivo = file.getFileName();
                addMensagemInfo("Arquivo selecionado: " + file.getFileName());

            } else {
                addMensagemErro("Nenhum arquivo foi selecionado.");
            }
        } catch (Exception e) {
            addMensagemErro("Erro no upload: " + e.getMessage());
        }
    }

    private byte[] getBytesFromInputStream(InputStream is) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int read;

        while ((read = is.read(buffer)) != -1) {
            baos.write(buffer, 0, read);
        }
        return baos.toByteArray();
    }

    public void limparCamposInclusao() {
        this.pkDocumentoSelecionado = null;
        this.descricaoDocumento = null;
        this.nomeArquivo = null;
        this.uploadedFileApi = null;
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Campos limpos", "Os campos foram reiniciados."));
    }

    public void excluirDocumento(Long pessoaId, Long documentoId) {
        try {
            if (pessoaId == null || documentoId == null) {
                addMensagemErro("ID da pessoa ou do documento não fornecido.");
                return;
            }
            pessoaDocumentoServiceClient.excluir(pessoaId, documentoId);
            addMensagemInfo("Documento excluído com sucesso!");
            // Atualizar a lista
            documentosCarregados = false;
            documentosCarregadosPJ = false;
            getDocumentosPessoaSafe();
        } catch (Exception e) {
            addMensagemErro("Erro ao excluir documento: " + e.getMessage());
        }
    }

    private void addMensagemErro(String mensagem) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, mensagem, null));
    }

    private void addMensagemInfo(String mensagem) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, mensagem, null));
    }

    public String prepararUpload(Long documentoId) {
        this.setDocumentoIdSelecionado(documentoId);
        return null; // Permanece na mesma pagina
    }

    public String prepararUploadPJ(Long documentoId) {
        this.setDocumentoIdSelecionadoPJ(documentoId);
        return null; // Permanece na mesma pagina
    }

    public void uploadDocumentoPessoaApi(FileUploadEvent event) {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            try {
                this.setUploadedFileApi(event.getFile());
                UploadedFile file = this.getUploadedFileApi();

                byte[] fileBytes = getBytesFromInputStream(file.getInputstream());
                Long pessoaId = loggedIn.getPkPessoa().longValue();
                Long documentoIdLocal = (this.getDocumentoIdSelecionado() != null) ? this.getDocumentoIdSelecionado() : 18L;
                String responseJson = MultipartUploader.uploadArquivo(
                        HostClient.HOST_URL_AMBIENTAL_PESSOA_SERVICE,
                        pessoaId,
                        documentoIdLocal,
                        "arquivo",
                        file.getFileName(),
                        fileBytes,
                        file.getContentType()
                );

                ObjectMapper mapper = new ObjectMapper();
                PessoaDocumentoResponseDTO responseDTO = mapper.readValue(responseJson, PessoaDocumentoResponseDTO.class);
                this.setNomeArquivo(responseDTO.getNomeArquivo());
                addMensagemInfo("Upload via API realizado com sucesso.");
                this.documentosCarregados = false;

            } catch (Exception e) {
                addMensagemErro("Erro ao fazer upload via API: " + e.getMessage());
            }
        }
    }

    public void uploadDocumentoPessoaApiPJ(FileUploadEvent event) {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            try {
                this.setUploadedFileApi(event.getFile());
                UploadedFile file = this.getUploadedFileApi();

                byte[] fileBytes = getBytesFromInputStream(file.getInputstream());
                Long pessoaId = loggedIn.getPkPessoa().longValue();
                Long documentoIdLocal = (this.getDocumentoIdSelecionadoPJ() != null) ? this.getDocumentoIdSelecionadoPJ() : 18L;
                String responseJson = MultipartUploader.uploadArquivo(
                        HostClient.HOST_URL_AMBIENTAL_PESSOA_SERVICE,
                        pessoaId,
                        documentoIdLocal,
                        "arquivo",
                        file.getFileName(),
                        fileBytes,
                        file.getContentType()
                );

                ObjectMapper mapper = new ObjectMapper();
                PessoaDocumentoResponseDTO responseDTO = mapper.readValue(responseJson, PessoaDocumentoResponseDTO.class);
                this.setNomeArquivo(responseDTO.getNomeArquivo());
                addMensagemInfo("Upload via API realizado com sucesso.");
                this.documentosCarregados = false;

            } catch (Exception e) {
                addMensagemErro("Erro ao fazer upload via API: " + e.getMessage());
            }
        }
    }

    public void confirmarInclusaoDocumento() {
        try {
            UploadedFile file = this.getUploadedFileApi();
            if (file == null) {
                addMensagemErro("Nenhum arquivo selecionado.");
                return;
            }
            if (pkDocumentoSelecionado == null) {
                addMensagemErro("Tipo de documento não selecionado.");
                return;
            }
            byte[] fileBytes = getBytesFromInputStream(file.getInputstream());
            Long pessoaId = loggedIn.getPkPessoa().longValue();
            Long documentoId = pkDocumentoSelecionado.longValue();
            String responseJson = MultipartUploader.uploadArquivo(
                    HostClient.HOST_URL_AMBIENTAL_PESSOA_SERVICE,
                    pessoaId,
                    documentoId,
                    "arquivo",
                    file.getFileName(),
                    fileBytes,
                    file.getContentType()
            );
            ObjectMapper mapper = new ObjectMapper();
            PessoaDocumentoResponseDTO responseDTO = mapper.readValue(responseJson, PessoaDocumentoResponseDTO.class);
            this.setNomeArquivo(responseDTO.getNomeArquivo());
            addMensagemInfo("Upload realizado com sucesso!.");
            documentosCarregados = false;
            atualizaListaDocumentos();
            this.getDocumentosPessoaSafe();


        } catch (Exception e) {
            addMensagemErro("Erro ao realizar upload de documento pessoa física: " + e.getMessage());
        }
    }

    public void confirmarInclusaoDocumentoPJ() {
        try {
            UploadedFile file = this.getUploadedFileApi();
            if (file == null) {
                addMensagemErro("Nenhum arquivo selecionado!.");
                return;
            }
            if (pkDocumentoSelecionadoPJ == null) {
                addMensagemErro("Tipo de documento não selecionado!.");
                return;
            }
            byte[] fileBytes = getBytesFromInputStream(file.getInputstream());
            Long pessoaId = loggedIn.getPkPessoa().longValue();
            Long documentoId = pkDocumentoSelecionadoPJ.longValue();
            String responseJson = MultipartUploader.uploadArquivo(
                    HostClient.HOST_URL_AMBIENTAL_PESSOA_SERVICE,
                    pessoaId,
                    documentoId,
                    "arquivo",
                    file.getFileName(),
                    fileBytes,
                    file.getContentType()
            );
            ObjectMapper mapper = new ObjectMapper();
            PessoaDocumentoResponseDTO responseDTO = mapper.readValue(responseJson, PessoaDocumentoResponseDTO.class);
            this.setNomeArquivo(responseDTO.getNomeArquivo());
            addMensagemInfo("Upload realizado com sucesso.");
            documentosCarregadosPJ = false;
            atualizaListaDocumentos();
            this.getDocumentosPessoaSafePJ();

        } catch (Exception e) {
            addMensagemErro("Erro ao realizar upload de documento pessoa jurídica: " + e.getMessage());
        }
    }

    public List<PessoaDocumentoResponseDTO> getDocumentosPessoaSafe() {
        if (!documentosCarregados) {
            try {
                documentos = buscarDocumentosPorPessoa();
                if (documentos == null) {
                    documentosCarregados = false;
                    documentos = Collections.emptyList();
                    return documentos;
                }
                Map<Long, String> mapaTipos = new HashMap<>();
                for (SelectItem item : listaDocumentos) {
                    mapaTipos.put(Long.valueOf(item.getValue().toString()), item.getLabel());
                }

                for (PessoaDocumentoResponseDTO dto : documentos) {
                    if (dto.getDocumentoId() != null) {
                        dto.setNomeDocumentoTipo(mapaTipos.get(dto.getDocumentoId()));
                    }
                }
                documentosCarregados = true;
            } catch (Exception e) {
                documentosCarregados = false;
                erroConexao = true;
                FacesContext.getCurrentInstance().addMessage("fieldSetDocumentosAtuaisPreFuncional",
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                "Falha ao acessar o servico de documentos!",
                                "Não foi possivel acessar o servidor de documentos. Verifique sua conexão ou tente novamente mais tarde."));
                documentos = Collections.emptyList();
                return documentos;
            }
        }
        return documentos;
    }

    public List<PessoaDocumentoResponseDTO> getDocumentosPessoaSafePJ() {
        if (!documentosCarregadosPJ) {
            try {
                documentosPJ = buscarDocumentosPorPessoa();
                if (documentosPJ == null) {
                    documentosCarregadosPJ = false;
                    documentosPJ = Collections.emptyList();
                    return documentosPJ;
                }

                Map<Long, String> mapaTiposPJ = new HashMap<>();
                for (SelectItem item : listaDocumentosPJ) {
                    mapaTiposPJ.put(Long.valueOf(item.getValue().toString()), item.getLabel());
                }

                for (PessoaDocumentoResponseDTO dto : documentosPJ) {
                    if (dto.getDocumentoId() != null) {
                        dto.setNomeDocumentoTipo(mapaTiposPJ.get(dto.getDocumentoId()));
                    }
                }
                documentosCarregadosPJ = true;
            } catch (Exception e) {
                documentosCarregadosPJ = false;
                erroConexao = true;
                FacesContext.getCurrentInstance().addMessage("fieldSetDocumentosAtuaisPreFuncional",
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                "Falha ao acessar o serviço de documentos!",
                                "Não foi possível acessar o servidor de documentos. Verifique sua conexão ou tente novamente mais tarde."));
                documentosPJ = Collections.emptyList();
            }
        }
        return documentosPJ;
    }

    public boolean isErroConexao() {
        return erroConexao;
    }

    public boolean isSemDocumentos() {
        boolean resultado = documentosCarregados && !erroConexao && (documentos == null || documentos.isEmpty());
        if (resultado) {
            FacesContext.getCurrentInstance().addMessage("fieldSetDocumentosAtuaisPreFuncional",
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Documentos não encontrados",
                            "Nenhum documento foi localizado para esta pessoa."));
        }
        return resultado;
    }

}