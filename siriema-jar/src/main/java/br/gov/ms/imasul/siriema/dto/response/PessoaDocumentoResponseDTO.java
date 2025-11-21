package br.gov.ms.imasul.siriema.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

public class PessoaDocumentoResponseDTO {

    private String arquivo;
    private Long documentoId;
    private Long pessoaId;
    private String nomeArquivo = "docteste.pdf";

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }


    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    private Date dataDocumento;

    private Boolean atual;

    // Construtores
    public PessoaDocumentoResponseDTO() {
    }

    public PessoaDocumentoResponseDTO(String arquivo, Long documentoId, Long pessoaId, Date dataDocumento, Boolean atual) {
        this.arquivo = arquivo;
        this.documentoId = documentoId;
        this.pessoaId = pessoaId;
        this.dataDocumento = dataDocumento;
        this.atual = atual;
    }

    // Getters e Setters
    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public Long getDocumentoId() {
        return documentoId;
    }

    public void setDocumentoId(Long documentoId) {
        this.documentoId = documentoId;
    }

    public Long getPessoaId() {
        return pessoaId;
    }

    public void setPessoaId(Long pessoaId) {
        this.pessoaId = pessoaId;
    }

    public Date getDataDocumento() {
        return dataDocumento;
    }

    public void setDataDocumento(Date dataDocumento) {
        this.dataDocumento = dataDocumento;
    }

    public Boolean getAtual() {
        return atual;
    }

    public void setAtual(Boolean atual) {
        this.atual = atual;
    }

    private String nomeDocumentoTipo;  // preenchido com o nome vindo de f_documento

    private String nomeArquivoComTipo;

    // Equals, HashCode e ToString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        PessoaDocumentoResponseDTO that = (PessoaDocumentoResponseDTO) o;

        if (documentoId != null ? !documentoId.equals(that.documentoId) : that.documentoId != null) return false;
        return pessoaId != null ? pessoaId.equals(that.pessoaId) : that.pessoaId == null;
    }

    @Override
    public int hashCode() {
        int result = documentoId != null ? documentoId.hashCode() : 0;
        result = 31 * result + (pessoaId != null ? pessoaId.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "PessoaDocumentoResponseDTO{" +
                "arquivo='" + arquivo + '\'' +
                ", documentoId=" + documentoId +
                ", pessoaId=" + pessoaId +
                ", dataDocumento=" + dataDocumento +
                ", atual=" + atual +
                '}';
    }

    public String getNomeArquivoSimples() {
        if (arquivo == null) return "";
        return arquivo.contains("\\") ? arquivo.substring(arquivo.lastIndexOf("\\") + 1)
                : arquivo.contains("/") ? arquivo.substring(arquivo.lastIndexOf("/") + 1)
                : arquivo;
    }

    public String getNomeArquivoComTipo() {
        String nomeSimples = "";
        if (arquivo != null) {
            nomeSimples = arquivo.contains("\\") ? arquivo.substring(arquivo.lastIndexOf("\\") + 1)
                    : arquivo.contains("/") ? arquivo.substring(arquivo.lastIndexOf("/") + 1)
                    : arquivo;
        }
        if (nomeDocumentoTipo != null && !nomeDocumentoTipo.isEmpty()) {
            return "[" + nomeDocumentoTipo + "] " + nomeSimples;
        } else {
            return nomeSimples;
        }
    }

    public String getNomeDocumentoTipo() {
        return nomeDocumentoTipo;
    }

    public void setNomeDocumentoTipo(String nomeDocumentoTipo) {
        this.nomeDocumentoTipo = nomeDocumentoTipo;
    }
}