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
 * Title: Model de representação da entidade AtividadeProdutoConsumido.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade relaciona as atividades de categoria CONSUMO com
 * os produtos que essa atividade pode consumir.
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
@Table(name = "f_AtividadeProdutoConsumido")
@NamedQueries( {
		@NamedQuery(name = "findAtividadeProdutoConsumidoByAtividadeAndProduto", query = "Select apc From AtividadeProdutoConsumido apc "
				+ "Where apc.atividade.pkAtividade = :pkAtividade "
				+ " And apc.produto.pkProduto = :pkProduto "),

		@NamedQuery(name = "findAtividadeProdutoConsumidoByAtividadeAndAtividadeProdutoConsumido", query = "Select apc From AtividadeProdutoConsumido apc "
				+ "Where apc.atividade.pkAtividade = :pkAtividade "
				+ " And apc.pkAtividadeProdutoConsumido <> :pkAtividadeProdutoConsumido ")

})
public class AtividadeProdutoConsumido implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4209934814710880213L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkAtividadeProdutoConsumido;

	/**
	 * Define o objeto de referencia.
	 */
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
	 * Retorna o valor do pkAtividadeProdutoConsumido.
	 * 
	 * @return Integer
	 */
	public Integer getPkAtividadeProdutoConsumido() {
		return this.pkAtividadeProdutoConsumido;
	}

	/**
	 * Define o valor do atributo pkAtividadeProdutoConsumido.
	 * 
	 * @param pkAtividadeProdutoConsumido
	 *            Integer
	 */
	public void setPkAtividadeProdutoConsumido(Integer pkAtividadeProdutoConsumido) {
		this.pkAtividadeProdutoConsumido = pkAtividadeProdutoConsumido;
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
		return "pkAtividadeProdutoConsumido = [" + this.pkAtividadeProdutoConsumido + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AtividadeProdutoConsumido> findAll() {
		String order[] = { "tipo" };
		return QueryUtil.findAll(AtividadeProdutoConsumido.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AtividadeProdutoConsumido
	 */
	public static AtividadeProdutoConsumido findByPrimaryKey(Integer pk) {
		return QueryUtil.find(AtividadeProdutoConsumido.class, pk);
	}

	public static PageIterator<AtividadeProdutoConsumido> findAll(Filter filter) {
		String qry = " Select apc From AtividadeProdutoConsumido apc ";

		Map<String, FilterCriteria> parameters = filter.getParameters();

		if (parameters.get("fkAtividade") != null && !"".equals(parameters.get("fkAtividade"))) {
			qry = qry + " Where apc.produto.pkProduto in (" + " Select p.pkProduto From Produto p "
					+ " Where p.active = 1" + ") and apc.atividade.pkAtividade = :fkAtividade ";

		}

		return new PageIterator<AtividadeProdutoConsumido>(AtividadeProdutoConsumido.class, filter,
				qry, "apc");
	}

	public static AtividadeProdutoConsumido findByAtividadeProdutoConsumido(Integer fkAtividade,
			Integer fkProduto) {

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkAtividade", fkAtividade);
		map.put("fkProduto", fkProduto);

		return QueryUtil.<AtividadeProdutoConsumido> getSingleResultFromNamedQuery(
				"findAtividadeProdutoConsumidoByAtividadeAndProduto", map);
	}

	/**
	 * Retorna os objetos da classe de acordo com o parametro informado no
	 * filter
	 * 
	 * @param filter
	 * @return PagetIterator
	 */
	public static PageIterator<AtividadeProdutoConsumido> findByAtividade(Filter filter) {
		return new PageIterator<AtividadeProdutoConsumido>(AtividadeProdutoConsumido.class, filter);
	}

	public static Iterator<AtividadeProdutoConsumido> findAtividadeProdutoConsumidoByAtividadeAndAtividadeProdutoConsumido(
			Integer fkAtividade, Integer pkAtividadeProdutoConsumido) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkAtividade", fkAtividade);
		map.put("pkAtividadeProdutoConsumido", pkAtividadeProdutoConsumido);

		return QueryUtil.<AtividadeProdutoConsumido> getResultListFromNamedQuery(
				"findAtividadeProdutoConsumidoByAtividadeAndAtividadeProdutoConsumido", map)
				.listIterator();
	}
}
