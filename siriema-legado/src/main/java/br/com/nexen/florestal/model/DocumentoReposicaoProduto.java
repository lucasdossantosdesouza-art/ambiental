package br.com.nexen.florestal.model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name = "f_DocumentoReposicaoProduto")

public class DocumentoReposicaoProduto implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5087173975277219758L;

	/**
	 * Define a chave primaria da entidade.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkDocumentoReposicaoProduto;

	/**
	 * Define os objetos de referencia.
	 */
	@ManyToOne(targetEntity = Produto.class)
	@JoinColumn(name = "fkProduto")
	private Produto produto;

	@ManyToOne(targetEntity = DocumentoReposicao.class)
	@JoinColumn(name = "fkDocumentoReposicao")
	private DocumentoReposicao documentoReposicao;

	/**
	 * Retorna o valor do pkDocumentoReposicaoProduto.
	 * 
	 * @return Integer
	 */
	public Integer getPkDocumentoReposicaoProduto() {
		return pkDocumentoReposicaoProduto;
	}

	/**
	 * Define o valor do atributo pkDocumentoReposicaoProduto.
	 * 
	 * @param pkDocumentoReposicaoProduto
	 *            Integer
	 */
	public void setPkDocumentoReposicaoProduto(
			Integer pkDocumentoReposicaoProduto) {
		this.pkDocumentoReposicaoProduto = pkDocumentoReposicaoProduto;
	}

	/**
	 * Retorna o valor do produto.
	 * 
	 * @return Produto
	 */
	public Produto getProduto() {
		return produto;
	}

	/**
	 * Define o valor do atributo produto.
	 * 
	 * @param produto
	 *            Produto
	 */
	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	/**
	 * Retorna o valor do documentoReposicao.
	 * 
	 * @return DocumentoReposicao
	 */
	public DocumentoReposicao getDocumentoReposicao() {
		return documentoReposicao;
	}

	/**
	 * Define o valor do atributo documentoReposicao.
	 * 
	 * @param documentoReposicao
	 *            DocumentoReposicao
	 */
	public void setDocumentoReposicao(DocumentoReposicao documentoReposicao) {
		this.documentoReposicao = documentoReposicao;
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<DocumentoReposicaoProduto> findAll(Filter filter) {
		return new PageIterator<DocumentoReposicaoProduto>(DocumentoReposicaoProduto.class,
				filter);
	}

}
