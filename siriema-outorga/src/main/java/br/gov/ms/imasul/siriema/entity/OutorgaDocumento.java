package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class OutorgaDocumento extends BaseEntity{

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Identifica se o Documento é obrigatório
     */
    private Boolean obrigatorio;

    /**
     * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
     */
    @JoinColumn(name = "documento_id")
    @ManyToOne(targetEntity = Documento.class)
    private Documento documento;

    public Boolean getObrigatorio() {
        return this.obrigatorio;
    }

    public void setObrigatorio(Boolean obrigatorio) {
        this.obrigatorio = obrigatorio;
    }

    public Documento getDocumento() {
        return this.documento;
    }

    public void setDocumento(Documento documento) {
        this.documento = documento;
    }
}
