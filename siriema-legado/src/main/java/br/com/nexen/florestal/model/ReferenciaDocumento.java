package br.com.nexen.florestal.model;


import com.fasterxml.jackson.annotation.JsonManagedReference;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import static javax.persistence.GenerationType.IDENTITY;

/**
 * Entidade que representa os DocumentoReferente que estão envolvidos em um Documento
 */
@Entity
@Table(name = "f_ReferenciaDocumento")
@NamedQueries({
        @NamedQuery(name = "ReferenciaDocumento.findAllByDocumento", query = "Select a1 From ReferenciaDocumento a1 Where a1.documento = :documento"),
        @NamedQuery(name = "ReferenciaDocumento.findAllByDocumentoReferente", query = "Select a1 From ReferenciaDocumento a1 Where a1.documentoReferente = :documentoReferente"),
        @NamedQuery(name = "ReferenciaDocumento.findDocumentoByDocumentoReferenteAndRequeridoPF",
                query = "Select a1 From ReferenciaDocumento a1 Where a1.documentoReferente = :documentoReferente And a1.documento.requeridoPF = :requeridoPF"),
        @NamedQuery(name = "ReferenciaDocumento.findDocumentoByDocumentoReferenteAndRequeridoPJ",
                query = "Select a1 From ReferenciaDocumento a1 Where a1.documentoReferente = :documentoReferente And a1.documento.requeridoPJ = :requeridoPJ")
})
public class ReferenciaDocumento implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Chave primária da entidade (artificial – seqüência).
     */
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Integer id;

    /**
     * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
     */
    @JoinColumn(name = "documento_id")
    @ManyToOne(targetEntity = Documento.class)
    @JsonManagedReference(value = "referenciaDocumento_Documento")
    private Documento documento;

    /**
     *
     */
    @Column(name = "documentoReferente_id")
    @Enumerated(EnumType.ORDINAL)
    private DocumentoReferente documentoReferente;

    /**
     *
     */
    public ReferenciaDocumento() {
    }

    /**
     *
     */
    public ReferenciaDocumento(Documento documento, DocumentoReferente documentoReferente) {
        this.documento = documento;
        this.documentoReferente = documentoReferente;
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
    public DocumentoReferente getDocumentoReferente() {
        return this.documentoReferente;
    }

    /**
     *
     */
    public void setDocumentoReferente(DocumentoReferente documentoReferente) {
        this.documentoReferente = documentoReferente;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * CollectionBuilder pattern
     */
    public static class CollectionBuilder {

        private Documento owner;
        private List<DocumentoReferente> members;

        public CollectionBuilder owner(Documento owner) {
            this.owner = owner;
            return this;
        }

        public CollectionBuilder members(List<DocumentoReferente> members) {
            this.members = members;
            return this;
        }

        public List<ReferenciaDocumento> build() {
            List<ReferenciaDocumento> list = new ArrayList<ReferenciaDocumento>();
            for (DocumentoReferente member : this.members) {
                list.add(new ReferenciaDocumento(owner, member));
            }
            return list;
        }

    }

}
