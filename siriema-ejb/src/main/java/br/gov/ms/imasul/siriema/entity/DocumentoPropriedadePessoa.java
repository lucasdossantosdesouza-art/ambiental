package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import org.apache.commons.lang.builder.HashCodeBuilder;

import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que relaciona pessoa e documento 
 */
@Entity
@Table(name = "f_DocumentoPropriedadePessoa")
@NamedQueries({
		@NamedQuery(name = "DocumentoPropriedadePessoa.findAllByDocumentoPropriedadeImovel",
				query = "Select a1 From DocumentoPropriedadePessoa a1 Where a1.documentoPropriedadeImovel = :documentoPropriedadeImovel"),
		@NamedQuery(name = "DocumentoPropriedadePessoa.findAllProprietariosByCAR",
				query = "Select p From Pessoa p, DocumentoPropriedadeImovel dpi, DocumentoPropriedadePessoa dpp " +
						"Where dpp.pessoa = p " +
						"And dpp.documentoPropriedadeImovel = dpi " +
						"And dpi.cAR = :car")
})

public class DocumentoPropriedadePessoa extends BaseEntity implements DiffAsValueObject {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Entidade que representa um documento que comprova a propriedade, posse ou concessão do Imóvel
	 */
	@JoinColumn(name = "documentoPropriedadeImovel_id")
	@ManyToOne(targetEntity = DocumentoPropriedadeImovel.class)
	private DocumentoPropriedadeImovel documentoPropriedadeImovel;

	/**
	 * Entidade que representa a Pessoa, seja ela Física ou Jurídica, que possue relação com ÓRGÃO AMBIENTAL.
	 */
	@JoinColumn(name = "pessoa_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoa;

	@Transient
	private boolean excluido;

	/**
	 *
	 */
	public DocumentoPropriedadePessoa() {
	}

	public DocumentoPropriedadePessoa(DocumentoPropriedadePessoa documentoPropriedadePessoa) {

		this.documentoPropriedadeImovel = documentoPropriedadePessoa.getDocumentoPropriedadeImovel();
		this.pessoa = documentoPropriedadePessoa.getPessoa();
	}

	/**
	 *
	 */
	public DocumentoPropriedadePessoa(DocumentoPropriedadeImovel documentoPropriedadeImovel, Pessoa pessoa) {
		this.documentoPropriedadeImovel = documentoPropriedadeImovel;
		this.pessoa = pessoa;
	}

	/**
	 *
	 */
	public DocumentoPropriedadeImovel getDocumentoPropriedadeImovel() {
		return this.documentoPropriedadeImovel;
	}

	/**
	 *
	 */
	public void setDocumentoPropriedadeImovel(DocumentoPropriedadeImovel documentoPropriedadeImovel) {
		this.documentoPropriedadeImovel = documentoPropriedadeImovel;
	}

	/**
	 *
	 */
	public Pessoa getPessoa() {
		return this.pessoa;
	}

	/**
	 *
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public boolean isExcluido() {
		return excluido;
	}

	public void setExcluido(boolean excluido) {
		this.excluido = excluido;
	}

	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {

		private DocumentoPropriedadeImovel owner;
		private List<Pessoa> members;

		public CollectionBuilder owner(DocumentoPropriedadeImovel owner) {
			this.owner = owner;
			return this;
		}

		public CollectionBuilder members(List<Pessoa> members) {
			this.members = members;
			return this;
		}

		public List<DocumentoPropriedadePessoa> build() {
			List<DocumentoPropriedadePessoa> list = new ArrayList<DocumentoPropriedadePessoa>();
			for (Pessoa member : this.members) {
				list.add(new DocumentoPropriedadePessoa(owner, member));
			}
			return list;
		}

	}

	/**
	 * @see br.gov.ms.sgi.crud.diff.DiffAsValueObject#diffsum()
	 */
	@Override
	public int diffsum() {
		return new HashCodeBuilder()
				.append(pessoa)
				.toHashCode();
	}

}
		