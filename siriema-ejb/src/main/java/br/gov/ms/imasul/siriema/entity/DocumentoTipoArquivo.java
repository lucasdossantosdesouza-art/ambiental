package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import org.codehaus.jackson.annotate.JsonIgnore;

/**
 * Entidade que representa os formatos possiveis de cada documento
 */
@Entity
@Table(name = "f_DocumentoTipoArquivo")
@NamedQueries({
        @NamedQuery(name = "DocumentoTipoArquivo.findAllByDocumento", query = "Select a1 From DocumentoTipoArquivo a1 Where a1.documento = :documento")
})
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id")
public class DocumentoTipoArquivo extends BaseEntity {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
     */
    @JoinColumn(name = "documento_id")
    @ManyToOne(targetEntity = Documento.class)
    //@JsonManagedReference(value = "docTipoArquivo_Documento")
    @JsonBackReference
    private Documento documento;

    /**
     * Entidade que representa os Tipos de Arquivo a serem entregues como Documentos pelo ÓRGÃO AMBIENTAL quando no cadastro de uma Pessoa, um Imóvel, um Empreendimento ou um Processo
     */
    @JoinColumn(name = "tipoArquivo_id")
    @ManyToOne(targetEntity = TipoArquivo.class)
    private TipoArquivo tipoArquivo;

    /**
     *
     */
    public DocumentoTipoArquivo() {
    }

    /**
     *
     */
    public DocumentoTipoArquivo(Documento documento, TipoArquivo tipoArquivo) {
        this.documento = documento;
        this.tipoArquivo = tipoArquivo;
    }

    /**
     *
     */
    public Documento getDocumento() {
        return this.documento;
    }

    /**
     *
     */
    public void setDocumento(Documento documento) {
        this.documento = documento;
    }

    /**
     *
     */
    public TipoArquivo getTipoArquivo() {
        return this.tipoArquivo;
    }

    /**
     *
     */
    public void setTipoArquivo(TipoArquivo tipoArquivo) {
        this.tipoArquivo = tipoArquivo;
    }

    /**
     * CollectionBuilder pattern
     */
    public static class CollectionBuilder {

        private Documento owner;
        private List<TipoArquivo> members;

        public CollectionBuilder owner(Documento owner) {
            this.owner = owner;
            return this;
        }

        public CollectionBuilder members(List<TipoArquivo> members) {
            this.members = members;
            return this;
        }

        public List<DocumentoTipoArquivo> build() {
            List<DocumentoTipoArquivo> list = new ArrayList<DocumentoTipoArquivo>();
            for (TipoArquivo member : this.members) {
                list.add(new DocumentoTipoArquivo(owner, member));
            }
            return list;
        }

    }

}
