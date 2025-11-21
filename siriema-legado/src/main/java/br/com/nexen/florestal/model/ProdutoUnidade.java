package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade ProdutoUnidade.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa as unidades métricas que podem ser
 * utilizadas em um determinado produto. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Marcela
 * @version 1.0
 * @see Produto
 * @see Unidade
 * @see ImovelAtividadeProduto
 */

@Entity
@Table(name = "f_ProdutoUnidade")
@NamedQueries( {
		@NamedQuery(name = "findProdutoUnidadeByFkProdutoAndPkProdutoUnidade", query = "select pu from ProdutoUnidade pu "
				+ " where pu.produto.pkProduto = :fkProduto"
				+ " and pu.pkProdutoUnidade <> :pkProdutoUnidade"),

		@NamedQuery(name = "findProdutoUnidadeByProdutoAndUnidade", query = "Select pu From ProdutoUnidade pu "
				+ " Where pu.unidade.pkUnidade = :fkUnidade"
				+ " And pu.produto.pkProduto =:fkProduto"),
		@NamedQuery(name = "findAllProdutoUnidadeByProduto", query = "Select pu From ProdutoUnidade pu Where pu.produto.pkProduto = :pkProduto") })
public class ProdutoUnidade implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6646003966313454048L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkProdutoUnidade;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Produto.class)
	@JoinColumn(name = "fkProduto")
	private Produto produto;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Unidade.class)
	@JoinColumn(name = "fkUnidade")
	private Unidade unidade;

	/**
	 * Retorna o valor do pkProdutoUnidade.
	 * 
	 * @return Integer
	 */
	public Integer getPkProdutoUnidade() {
		return this.pkProdutoUnidade;
	}

	/**
	 * Define o valor do atributo pkProdutoUnidade.
	 * 
	 * @param pkProdutoUnidade
	 *            Integer
	 */
	public void setPkProdutoUnidade(Integer pkProdutoUnidade) {
		this.pkProdutoUnidade = pkProdutoUnidade;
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
	 * Define o valor do atributo/objeto unidade.
	 * 
	 * @param unidade
	 *            Unidade
	 */
	public void setUnidade(Unidade unidade) {
		this.unidade = unidade;
	}

	/**
	 * Retorna o valor do objeto unidade.
	 * 
	 * @return Unidade
	 */
	public Unidade getUnidade() {
		return this.unidade;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkProdutoUnidade = [" + this.pkProdutoUnidade + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ProdutoUnidade> findAll() {
		String order[] = { "" };
		return QueryUtil.<ProdutoUnidade> findAll(ProdutoUnidade.class, order)
				.listIterator();
	}

	public static PageIterator<ProdutoUnidade> findAll(Filter filter) {
		return new PageIterator<ProdutoUnidade>(ProdutoUnidade.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ProdutoUnidade
	 */
	public static ProdutoUnidade findByPrimaryKey(Integer pk) {
		return QueryUtil.find(ProdutoUnidade.class, pk);
	}

	public static ProdutoUnidade findByProdutoUnidade(Integer fkProduto,
			Integer fkUnidade) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkProduto", fkProduto);
		criteria.put("fkUnidade", fkUnidade);
		return QueryUtil.getSingleResultFromNamedQuery(
				"findProdutoUnidadeByProdutoAndUnidade", criteria);
	}

	public static Iterator<ProdutoUnidade> findProdutoUnidadeByFkProdutoAndPkProdutoUnidade(
			Integer fkProduto, Integer pkProdutoUnidade) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkProduto", fkProduto);
		criteria.put("pkProdutoUnidade", pkProdutoUnidade);
		return QueryUtil.<ProdutoUnidade> getResultListFromNamedQuery(
				"findProdutoUnidadeByFkProdutoAndPkProdutoUnidade", criteria)
				.listIterator();
	}

	public static PageIterator<ProdutoUnidade> findByProdutoUnidade(
			Filter filter) {
		return new PageIterator<ProdutoUnidade>(ProdutoUnidade.class, filter);
	}

	public static ProdutoUnidade findByProduto(Integer fkProduto) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkProduto", fkProduto);
		return QueryUtil
				.getSingleResult(
						"select pu from ProdutoUnidade pu where pu.produto.pkProduto = :fkProduto",
						criteria);
	}

	/**
	 * Retorna todos os objetos da classe ProdutoUnidade associados ao Produto passado.
	 * @param produto Produto associado ao ProdutosUnidade retornados
	 * @return 
	 */
	public static List<ProdutoUnidade> findAllProdutoUnidadeByProduto(
			Produto produto) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pkProduto", produto.getPkProduto());
		return QueryUtil.<ProdutoUnidade> getResultListFromNamedQuery(
				"findAllProdutoUnidadeByProduto", criteria);
	}
}
