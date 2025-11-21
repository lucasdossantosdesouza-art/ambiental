package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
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
 * Title: Model de representação da entidade AtividadeProdutoOriginado.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade relaciona as atividades de categoria PRODUCAO com
 * os produtos que essa atividade pode produzir(originar).
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Arilson Brito
 * @version 1.0
 * @see Atividade
 * @see Produto
 */
@Entity
@Table(name = "f_AtividadeProdutoOriginado")
@NamedQueries( {
		@NamedQuery(name = "findAtividadeProdutoOriginadoByAtividadeAndProduto", query = "Select ap From AtividadeProdutoOriginado ap "
				+ "Where ap.atividade.pkAtividade = :pkAtividade "
				+ " And ap.produto.pkProduto = :pkProduto "),

		@NamedQuery(name = "findAtividadeProdutoOriginadoByFkAtividadeAndPkAtividadeProdutoOriginado", query = "Select ap From AtividadeProdutoOriginado ap "
				+ "Where ap.atividade.pkAtividade = :fkAtividade "
				+ " And ap.pkAtividadeProdutoOriginado <> :pkAtividadeProdutoOriginado ")

})
public class AtividadeProdutoOriginado implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3961387048809153778L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkAtividadeProdutoOriginado;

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
	 * Retorna o valor do pkAtividadeProdutoOriginado.
	 * 
	 * @return Integer
	 */
	public Integer getPkAtividadeProdutoOriginado() {
		return this.pkAtividadeProdutoOriginado;
	}

	/**
	 * Define o valor do atributo pkAtividadeProdutoOriginado.
	 * 
	 * @param pkAtividadeProdutoOriginado
	 *            Integer
	 */
	public void setPkAtividadeProdutoOriginado(Integer pkAtividadeProdutoOriginado) {
		this.pkAtividadeProdutoOriginado = pkAtividadeProdutoOriginado;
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
		return "pkAtividadeProdutoOriginado = [" + this.pkAtividadeProdutoOriginado + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AtividadeProdutoOriginado> findAll() {
		String order[] = { "tipo" };
		return QueryUtil.findAll(AtividadeProdutoOriginado.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AtividadeProdutoOriginado
	 */
	public static AtividadeProdutoOriginado findByPrimaryKey(Integer pk) {
		return QueryUtil.find(AtividadeProdutoOriginado.class, pk);
	}

	public static PageIterator<AtividadeProdutoOriginado> findAll(Filter filter) {
		String qry = "Select ap From AtividadeProdutoOriginado ap ";

		Map<String, FilterCriteria> parameters = filter.getParameters();

		if (parameters.get("fkAtividade") != null && !"".equals(parameters.get("fkAtividade"))) {
			qry = qry + " Where ap.produto.pkProduto in (" + " Select p.pkProduto From Produto p "
					+ " Where p.active = 1" + ") and ap.atividade.pkAtividade = :fkAtividade ";

		}
		return new PageIterator<AtividadeProdutoOriginado>(AtividadeProdutoOriginado.class, filter,
				qry, "ap");
	}

	public static AtividadeProdutoOriginado findByAtividadeProdutoOriginado(Integer fkAtividade,
			Integer fkProduto) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkAtividade", fkAtividade);
		map.put("fkProduto", fkProduto);

		return QueryUtil.<AtividadeProdutoOriginado> getSingleResultFromNamedQuery(
				"findAtividadeProdutoOriginadoByAtividadeAndProduto", map);
	}

	/**
	 * Retorna os objetos da classe de acordo com o parametro informado no
	 * filter
	 * 
	 * @param filter
	 * @return PagetIterator
	 */
	public static PageIterator<AtividadeProdutoOriginado> findByAtividade(Filter filter) {
		return new PageIterator<AtividadeProdutoOriginado>(AtividadeProdutoOriginado.class, filter);
	}

	public static Iterator<AtividadeProdutoOriginado> findAtividadeProdutoOriginadoByFkAtividadeAndPkAtividadeProdutoOriginado(
			Integer fkAtividade, Integer pkAtividadeProdutoOriginado) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkAtividade", fkAtividade);
		map.put("pkAtividadeProdutoOriginado", pkAtividadeProdutoOriginado);
		return QueryUtil.<AtividadeProdutoOriginado> getResultListFromNamedQuery(
				"findAtividadeProdutoOriginadoByFkAtividadeAndPkAtividadeProdutoOriginado", map)
				.listIterator();
	}
}
