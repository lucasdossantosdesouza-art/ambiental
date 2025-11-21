package br.gov.ms.imasul.siriema.domain.wrapper;

import java.io.Serializable;
import java.util.Date;

public class DocumentoAnexadoWrapper implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer idOficio;
    private Integer idDocumento;
    private Integer idTecnicoResponsavel;
    private Integer idModeloDocumento;
    private String arquivo;
    private String descricao;
    private Date dataAnexo;
    private String nomeTecnicoResponsavel;
    private String nomeModeloDocumento;
    private Boolean inseridoNaAnalise;

    public DocumentoAnexadoWrapper() {
    }

    public DocumentoAnexadoWrapper(Integer idDocumento, Integer idModeloDocumento, String arquivo, String descricao, Date dataAnexo, String tecnicoResponsavel) {
        this.idDocumento = idDocumento;
        this.idModeloDocumento = idModeloDocumento;
        this.arquivo = arquivo;
        this.descricao = descricao;
        this.dataAnexo = dataAnexo;
        this.nomeTecnicoResponsavel = tecnicoResponsavel;
    }

    public Integer getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(Integer idDocumento) {
        this.idDocumento = idDocumento;
    }

    public Integer getIdModeloDocumento() {
        return idModeloDocumento;
    }

    public void setIdModeloDocumento(Integer idModeloDocumento) {
        this.idModeloDocumento = idModeloDocumento;
    }

    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Date getDataAnexo() {
        return dataAnexo;
    }

    public void setDataAnexo(Date dataAnexo) {
        this.dataAnexo = dataAnexo;
    }

    public Integer getIdOficio() {
        return idOficio;
    }

    public void setIdOficio(Integer idOficio) {
        this.idOficio = idOficio;
    }

    public Integer getIdTecnicoResponsavel() {
        return idTecnicoResponsavel;
    }

    public void setIdTecnicoResponsavel(Integer idTecnicoResponsavel) {
        this.idTecnicoResponsavel = idTecnicoResponsavel;
    }

    public String getNomeTecnicoResponsavel() {
        return nomeTecnicoResponsavel;
    }

    public void setNomeTecnicoResponsavel(String nomeTecnicoResponsavel) {
        this.nomeTecnicoResponsavel = nomeTecnicoResponsavel;
    }

    public String getNomeModeloDocumento() {
        return nomeModeloDocumento;
    }

    public void setNomeModeloDocumento(String nomeModeloDocumento) {
        this.nomeModeloDocumento = nomeModeloDocumento;
    }

    public Boolean getInseridoNaAnalise() {
        return inseridoNaAnalise;
    }

    public void setInseridoNaAnalise(Boolean inseridoNaAnalise) {
        this.inseridoNaAnalise = inseridoNaAnalise;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        DocumentoAnexadoWrapper that = (DocumentoAnexadoWrapper) o;

        if (idOficio != null ? !idOficio.equals(that.idOficio) : that.idOficio != null) return false;
        if (idDocumento != null ? !idDocumento.equals(that.idDocumento) : that.idDocumento != null) return false;
        if (idTecnicoResponsavel != null ? !idTecnicoResponsavel.equals(that.idTecnicoResponsavel) : that.idTecnicoResponsavel != null)
            return false;
        if (idModeloDocumento != null ? !idModeloDocumento.equals(that.idModeloDocumento) : that.idModeloDocumento != null)
            return false;
        if (arquivo != null ? !arquivo.equals(that.arquivo) : that.arquivo != null) return false;
        if (descricao != null ? !descricao.equals(that.descricao) : that.descricao != null) return false;
        if (dataAnexo != null ? !dataAnexo.equals(that.dataAnexo) : that.dataAnexo != null) return false;
        return nomeTecnicoResponsavel != null ? nomeTecnicoResponsavel.equals(that.nomeTecnicoResponsavel) : that.nomeTecnicoResponsavel == null;
    }

    @Override
    public int hashCode() {
        int result = idOficio != null ? idOficio.hashCode() : 0;
        result = 31 * result + (idDocumento != null ? idDocumento.hashCode() : 0);
        result = 31 * result + (idTecnicoResponsavel != null ? idTecnicoResponsavel.hashCode() : 0);
        result = 31 * result + (idModeloDocumento != null ? idModeloDocumento.hashCode() : 0);
        result = 31 * result + (arquivo != null ? arquivo.hashCode() : 0);
        result = 31 * result + (descricao != null ? descricao.hashCode() : 0);
        result = 31 * result + (dataAnexo != null ? dataAnexo.hashCode() : 0);
        result = 31 * result + (nomeTecnicoResponsavel != null ? nomeTecnicoResponsavel.hashCode() : 0);
        return result;
    }
}
