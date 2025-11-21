package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade DocumentoProduto.
 * </p>
 * <p>
 * Project: CFLORESTAL - Sistema de Controle Florestal. SEMARH - Sistema de
 * Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa os produtos contidos no documento de
 * produção .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Danilo Mota, Ronaldo Florence, Weber Souza
 * @version 1.0
 * @see DocumentoProducao
 * @see Produto
 */
@Entity
@Table(name = "f_DocumentoProducaoProduto")
public class DocumentoProducaoProduto implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5754782339916211526L;

	/**
	 * Esse campo representa a chave primária da entidade.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkDocumentoProduto;

	/**
	 * Esse campo representa a quantidade de material.
	 */
	private Double quantidade;

	/**
	 * Esse campo representa a unidade de medida.
	 */
	@ManyToOne(targetEntity = Unidade.class)
	@JoinColumn(name = "fkUnidade")
	private Unidade unidade;

	/**
	 * Esse campo representa se o produto documento está restrito ao porte ou nao
	 */
	private Integer restrito;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = DocumentoProducao.class)
	@JoinColumn(name = "fkDocumentoProducao")
	private DocumentoProducao documentoProducao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Produto.class)
	@JoinColumn(name = "fkProduto")
	private Produto produto;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Essencia.class)
	@JoinColumn(name = "fkEssencia")
	private Essencia essencia;

	
	public static final int LIVRE = 0;
	public static final int RESTRITO = 1;

	public Integer getPkDocumentoProduto() {
		return this.pkDocumentoProduto;
	}

	/**
	 * Define o valor do atributo pkDocumentoProduto.
	 * 
	 * @param pkDocumentoProduto
	 *            Integer
	 * 
	 */
	public void setPkDocumentoProduto(Integer pkDocumentoProduto) {
		this.pkDocumentoProduto = pkDocumentoProduto;
	}

	/**
	 * Retorna o valor do quantidade.
	 * 
	 * @return String
	 */
	public Double getQuantidade() {
		return this.quantidade;
	}

	/**
	 * Define o valor do atributo quantidade.
	 * 
	 * @param quantidade
	 *            String
	 */
	public void setQuantidade(Double quantidade) {
		this.quantidade = quantidade;
	}

	/**
	 * Retorna o valor do unidade.
	 * 
	 * @return Integer
	 */
	public Unidade getUnidade() {
		return this.unidade;
	}

	/**
	 * Define o valor do atributo unidade.
	 * 
	 * @param unidade
	 *            Integer
	 */
	public void setUnidade(Unidade unidade) {
		this.unidade = unidade;
	}

	/**
	 * Define o valor do atributo/objeto documentoProducao.
	 * 
	 * @param documentoProducao
	 *            DocumentoProducao
	 */
	public void setDocumentoProducao(DocumentoProducao documentoProducao) {
		this.documentoProducao = documentoProducao;
	}

	/**
	 * Retorna o valor do objeto documentoProducao.
	 * 
	 * @return DocumentoProducao
	 */
	public DocumentoProducao getDocumentoProducao() {
		return this.documentoProducao;
	}

	/**
	 * Define o valor do atributo/objeto produto.
	 * 
	 * @param produto
	 *            Produto
	 */
	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	/**
	 * Retorna o valor do objeto produto.
	 * 
	 * @return Produto
	 */
	public Produto getProduto() {
		return this.produto;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkDocumentoProduto = [" + this.pkDocumentoProduto
				+ "], quantidade = [" + this.quantidade + "], unidade = ["
				+ this.unidade + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<DocumentoProducaoProduto> findAll() {
		String order[] = { "quantidade" };
		return QueryUtil.findAll(DocumentoProducaoProduto.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return DocumentoProduto
	 */
	public static DocumentoProducaoProduto findByPrimaryKey(Integer pk) {
		return QueryUtil.find(DocumentoProducaoProduto.class, pk);
	}

	/**
	 * Define o valor do atributo/objeto essencia.
	 * 
	 * @param essencia
	 *            Essencia
	 */
	public void setEssencia(Essencia essencia) {
		this.essencia = essencia;
	}

	/**
	 * Retorna o valor do objeto essencia.
	 * 
	 * @return Essencia
	 */
	public Essencia getEssencia() {
		return this.essencia;
	}

	/**
	 * @return Returns the restrito.
	 */
	public Integer getRestrito() {
		return restrito;
	}

	/**
	 * @param restrito
	 *            The restrito to set.
	 */
	public void setRestrito(Integer restrito) {
		this.restrito = restrito;
	}

	public static DocumentoProducaoProduto findByProdutoUnidadeDocumentoProducao(
			Integer pkProduto, Integer unidade, Integer pkDocumentoProducao) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("produto.pkProduto", pkProduto);
		criteria.put("unidade", unidade);
		criteria.put("documentoProducao.pkDocumentoProducao",
				pkDocumentoProducao);
		return QueryUtil.find(DocumentoProducaoProduto.class, criteria);
	}
	
	public static DocumentoProducaoProduto findByProduto(
			Produto produto) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("produto.pkProduto", produto.getPkProduto());
		return QueryUtil.find(DocumentoProducaoProduto.class, criteria);
	}
	
	public static DocumentoProducaoProduto findByProdutoUnidadeDocumentoProducao(Produto produto, Unidade unidade, DocumentoProducao documentoProducao){
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("produto.pkProduto", produto.getPkProduto());
		criteria.put("unidade.pkUnidade", unidade.getPkUnidade());
		criteria.put("documentoProducao.pkDocumentoProducao", documentoProducao
				.getPkDocumentoProducao());
		
		return QueryUtil.find(DocumentoProducaoProduto.class, criteria);
		
	}
	
	public static List<DocumentoProducaoProduto> findByDocumentoProducao(DocumentoProducao documentoProducao){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("documentoProducao.pkDocumentoProducao", documentoProducao.getPkDocumentoProducao());
		
		return QueryUtil.findAll(DocumentoProducaoProduto.class, map, "documentoProducao.numero");
	}
	
	public static List<DocumentoProducaoProduto> findByDocumentoProducao(DocumentoProducao documentoProducao, EntityManager em){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("documentoProducao.pkDocumentoProducao", documentoProducao.getPkDocumentoProducao());
		
		return QueryUtil.findAll(DocumentoProducaoProduto.class, map, em, "documentoProducao.numero");
	}
	public static PageIterator<DocumentoProducaoProduto> findAll(Filter filter){
		return new PageIterator<DocumentoProducaoProduto> (DocumentoProducaoProduto.class,filter);
	}

}
