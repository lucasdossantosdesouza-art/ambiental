package br.com.nexen.florestal.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import org.apache.commons.lang.ObjectUtils;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.log4j.Logger;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade que representa os formatos possiveis de cada documento
 */
@Entity
@Table(name = "f_DocumentoTipoArquivo")
@NamedQueries({
	@NamedQuery(name = "DocumentoTipoArquivo.findAllByDocumento", query = "Select a1 From DocumentoTipoArquivo a1 Where a1.documento.pkDocumento = :documento")
})
public class DocumentoTipoArquivo implements Serializable {

	protected static final Logger log = Logger.getRootLogger();

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected Integer id;

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
	 */
	@JoinColumn(name = "documento_id")
	@ManyToOne(targetEntity = Documento.class)
	@JsonManagedReference(value = "docTipoArquivo_Documento")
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

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public boolean isPersistent() {
		return (id != null);
	}

	public boolean equalsIgnoreId(DocumentoTipoArquivo obj) {
		return this.toString().equals(obj.toString());
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) {
			return false;
		}

		if (this.getClass() != obj.getClass()) {
			return false;
		}

		DocumentoTipoArquivo that = (DocumentoTipoArquivo) obj;
		return (this.isPersistent() && that.isPersistent())
				? ObjectUtils.equals(this.getId(), that.getId())
				: equalsIgnoreId(that);
	}

	@Override
	public int hashCode() {
		if (this.id == null) {
			return HashCodeBuilder.reflectionHashCode(this);
		}
		return id.hashCode();
	}
	
}
		