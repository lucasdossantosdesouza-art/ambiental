package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.DocumentoReferente;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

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
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class ReferenciaDocumento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
	 */
	@JoinColumn(name = "documento_id")
	@ManyToOne(targetEntity = Documento.class)
	//@JsonManagedReference(value = "referenciaDocumento_Documento")
	@JsonBackReference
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
		