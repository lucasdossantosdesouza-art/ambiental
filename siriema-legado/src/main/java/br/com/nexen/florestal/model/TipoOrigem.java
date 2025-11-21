package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TipoOrigem.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa classe representa um tipo de origem, com os dados básicos..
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
 */
@NamedQuery(name = "findTipoOrigemByNomeAndPrimaryKey", query = "Select to From TipoOrigem to "
		+ "Where to.nome = :nome and to.pkTipoOrigem <> :pkTipoOrigem")
@Entity
@Table(name = "f_TipoOrigem")
public class TipoOrigem implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7376290041351096839L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkTipoOrigem;

	/**
	 * Representa o nome do tipo de origem.
	 */
	private String nome;

	/**
	 * Representa a sigla a ser atribuida ao tipo de origem.
	 */
	private String sigla;

	/**
	 * Representa se o tipo de origem e um tipo de reposição ou não.
	 */
	private Integer reposicao;

	/**
	 * Reposicao
	 */
	public static final int NAO = 0;

	/**
	 * Reposicao
	 */
	public static final int SIM = 1;

	public static Integer OBRIGATORIA = 0;

	public static Integer OPCIONAL = 1;

	/**
	 * Representa o descricao do tipo de origem.
	 */
	private String descricao;

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */

	public String getNome() {
		return nome;
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            String
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do getPkTipoOrigem().
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoOrigem() {
		return pkTipoOrigem;
	}

	/**
	 * Define o valor do atributo pkTipoOrigem.
	 * 
	 * @param pkTipoOrigem
	 *            Integer
	 */
	public void setPkTipoOrigem(Integer pkTipoOrigem) {
		this.pkTipoOrigem = pkTipoOrigem;
	}

	/**
	 * Retorna o valor da reposicao.
	 * 
	 * @return Integer
	 */
	public Integer getReposicao() {
		return reposicao;
	}

	public String getValorReposicao() {
		String valorReposicao = null;
		switch (this.reposicao.intValue()) {
		case 0: {
			valorReposicao = "NÃO";
			break;
		}
		case 1: {
			valorReposicao = "SIM";
			break;
		}
		}

		return valorReposicao;
	}

	/**
	 * Define o valor do atributo reposicao.
	 * 
	 * @param reposicao
	 *            Integer
	 */
	public void setReposicao(Integer reposicao) {
		this.reposicao = reposicao;
	}

	/**
	 * Retorna o valor da sigal do tipo de origem.
	 * 
	 * @return String
	 */
	public String getSigla() {
		return sigla;
	}

	/**
	 * Define o valor do atributo sigla.
	 * 
	 * @param sigla
	 *            String
	 */
	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoOrigem
	 */
	public static TipoOrigem findByPrimaryKey(Integer pk) {
		return QueryUtil.find(TipoOrigem.class, pk);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoOrigem> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(TipoOrigem.class, order).listIterator();
	}

	public static PageIterator<TipoOrigem> findAll(Filter filter) {
		return new PageIterator<TipoOrigem>(TipoOrigem.class, filter);
	}

	public static PageIterator<TipoOrigem> findAllPlus(Filter filter) {
		String qry = "Select to From TipoOrigem to";
		Map<String, FilterCriteria> parameters = filter.getParameters();
		FilterCriteria filterProduto = parameters.get("fkProduto");
		FilterCriteria filterUnidade = parameters.get("fkUnidade");
		if (filterProduto != null && filterUnidade != null) {
			qry = qry + " Where to.pkTipoOrigem in ("
					+ " Select c.tipoOrigem.pkTipoOrigem From ConfiguracaoTMF c"
					+ " Where c.produtoUnidade.produto.pkProduto = :fkProduto"
					+ " And c.produtoUnidade.unidade.pkUnidade = :fkUnidade" + ")";
		}
		return new PageIterator<TipoOrigem>(TipoOrigem.class, filter, qry, "to");
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkTipoOrigem = [" + this.pkTipoOrigem + "], sigla = [" + this.sigla + "], nome = ["
				+ this.nome + "], reposicao = [" + this.reposicao + "], descricao = ["
				+ this.descricao + "]";
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	/**
	 * Verifica se existe um outro tipo origem com o mesmo nome .
	 * 
	 * @param nome
	 * @param pk
	 * @return TipoOrigem
	 */
	public static Iterator<TipoOrigem> findTipoOrigemByNomeAndPrimaryKey(String nome, Integer pk) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		map.put("pkTipoOrigem", pk);
		return QueryUtil.<TipoOrigem> getResultListFromNamedQuery(
				"findTipoOrigemByNomeAndPrimaryKey", map).listIterator();
	}

}
