package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade AtividadeProduto.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade relaciona os produto/essência que podem ser
 * trabalhados por uma determinada atividade. .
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
 * @see PessoaAtividadeProduto
 * @see Atividade
 * @see ImovelAtividadeProduto
 * @see Produto
 */

@Entity
@Table(name = "f_AtividadeProduto")
@NamedQueries( {
		@NamedQuery(name = "findAtividadeProdutoByAtividadeAndProduto", query = "Select ap From AtividadeProduto ap "
				+ "Where ap.atividade.pkAtividade = :pkAtividade "
				+ " And ap.produto.pkProduto = :pkProduto "),

		@NamedQuery(name = "findAtividadeProdutoByAtividade", query = "Select ap From AtividadeProduto ap "
				+ "Where ap.atividade.pkAtividade = :pkAtividade "),

		@NamedQuery(name = "findAtividadeProdutoByAtividadeAndAtividadeProduto", query = "Select ap From AtividadeProduto ap "
				+ "Where ap.atividade.pkAtividade = :fkAtividade and ap.pkAtividadeProduto <> :pkAtividadeProduto")

})
public class AtividadeProduto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4218433185977364476L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkAtividadeProduto;

	@ManyToOne(targetEntity = Atividade.class)
	@JoinColumn(name = "fkAtividade")
	private Atividade atividade;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Produto.class)
	@JoinColumn(name = "fkProduto")
	private Produto produto;

	/**
	 * Retorna o valor do pkAtividadeProduto.
	 * 
	 * @return Integer
	 */
	public Integer getPkAtividadeProduto() {
		return this.pkAtividadeProduto;
	}

	/**
	 * Define o valor do atributo pkAtividadeProduto.
	 * 
	 * @param pkAtividadeProduto
	 *            Integer
	 */
	public void setPkAtividadeProduto(Integer pkAtividadeProduto) {
		this.pkAtividadeProduto = pkAtividadeProduto;
	}

	/**
	 * Define o valor do atributo/objeto atividade.
	 * 
	 * @param atividade
	 *            Atividade
	 */
	public void setAtividade(Atividade atividade) {
		this.atividade = atividade;
	}

	/**
	 * Retorna o valor do objeto atividade.
	 * 
	 * @return Atividade
	 */
	public Atividade getAtividade() {
		return this.atividade;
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
	@Override
	public String toString() {
		return "pkAtividadeProduto = [" + this.pkAtividadeProduto + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AtividadeProduto> findAll() {
		String order[] = { "tipo" };
		return QueryUtil.findAll(AtividadeProduto.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AtividadeProduto
	 */
	public static AtividadeProduto findByPrimaryKey(Integer pk) {
		return QueryUtil.find(AtividadeProduto.class, pk);
	}

	public static PageIterator<AtividadeProduto> findAll(Filter filter) {
		String qry = "Select ap From AtividadeProduto ap ";

		Map<String, FilterCriteria> parameters = filter.getParameters();

		if (parameters.get("fkAtividade") != null && !"".equals(parameters.get("fkAtividade"))) {
			qry = qry + " Where ap.produto.pkProduto in (" + " Select p.pkProduto From Produto p "
					+ " Where p.active = 1" + ") and ap.atividade.pkAtividade = :fkAtividade ";

		}
		return new PageIterator<AtividadeProduto>(AtividadeProduto.class, filter, qry, "ap");
	}

	public static AtividadeProduto findByAtividadeProduto(Integer fkAtividade, Integer fkProduto) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkAtividade", fkAtividade);
		map.put("fkProduto", fkProduto);

		return QueryUtil.<AtividadeProduto> getSingleResultFromNamedQuery(
				"findAtividadeProdutoByAtividadeAndProduto", map);
	}

	public static Collection<AtividadeProduto> findByAtividade(Integer fkAtividade) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkAtividade", fkAtividade);

		return QueryUtil.<AtividadeProduto> getResultListFromNamedQuery(
				"findAtividadeProdutoByAtividade", map);
	}

	public static Iterator<AtividadeProduto> findAtividadeProdutoByAtividadeAndAtividadeProduto(
			Integer fkAtividade, Integer pkAtividadeProduto) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkAtividade", fkAtividade);
		map.put("pkAtividadeProduto", pkAtividadeProduto);
		return QueryUtil.<AtividadeProduto> getResultListFromNamedQuery(
				"findAtividadeProdutoByAtividadeAndAtividadeProduto", map).listIterator();
	}
}
