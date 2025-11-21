package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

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
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade ConfiguracaoTMF.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa classe representa a associação entre o tipo de origem e os
 * produtos de cada atividade de um imovel. Define o valor da taxa a ser cobrada
 * de acordo com o tipo da origem do produto..
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Arilson Brito, Daniel Pires Martins
 * @version 1.0
 * @see TipoOrigem
 * @see Produto
 */
@Entity
@Table(name = "f_ConfiguracaoTMF")
@NamedQueries( {
		@NamedQuery(name = "findConfiguracaoTMFByProdutoUnidadeAndTipoOrigem", query = "Select c From ConfiguracaoTMF c "
				+ " Where c.produtoUnidade.pkProdutoUnidade = :fkProdutoUnidade"
				+ " And c.tipoOrigem.pkTipoOrigem = :fkTipoOrigem"),
		@NamedQuery(name = "findConfiguracaoTMFByProdutoUnidadeTipoOrigem", query = "Select c From ConfiguracaoTMF c "
				+ " Where c.produtoUnidade.produto.pkProduto = :pkProduto And c.produtoUnidade.unidade.pkUnidade = :pkUnidade "
				+ " And c.tipoOrigem.pkTipoOrigem = :pkTipoOrigem") })
public class ConfiguracaoTMF implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6357609045710073720L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkConfiguracaoTMF;

	/**
	 * Define o atributo de referencia para o objeto TipoOrigem
	 */
	@ManyToOne(targetEntity = TipoOrigem.class)
	@JoinColumn(name = "fkTipoOrigem")
	private TipoOrigem tipoOrigem;

	/**
	 * Define o atributo de referencia para o objeto ProdutoUnidade
	 */
	@ManyToOne(targetEntity = ProdutoUnidade.class)
	@JoinColumn(name = "fkProdutoUnidade")
	private ProdutoUnidade produtoUnidade;

	/**
	 * Representa o valor a ser atribuido a ConfiguracaoTMF.
	 */
	private Double valor;

	private Double coeficienteTMFAtual;

	/**
	 * Retorna o valor do getPkConfiguracaoTMF().
	 * 
	 * @return Integer
	 */
	public Integer getPkConfiguracaoTMF() {
		return pkConfiguracaoTMF;
	}

	/**
	 * Define o valor do atributo pkConfiguracaoTMF.
	 * 
	 * @param pkConfiguracaoTMF
	 *            Integer
	 */
	public void setPkConfiguracaoTMF(Integer pkConfiguracaoTMF) {
		this.pkConfiguracaoTMF = pkConfiguracaoTMF;
	}

	/**
	 * Retorna o valor da ConfiguracaoTMF().
	 * 
	 * @return String
	 */
	public Double getValor() {
		return valor;
	}

	/**
	 * Define o valor da ConfiguracaoTMF.
	 * 
	 * @param valor
	 *            String
	 */
	public void setValor(Double valor) {
		this.valor = valor;
	}

	/**
	 * Retorna o valor do objeto produto.
	 * 
	 * @return ProdutoUnidade
	 */
	public ProdutoUnidade getProdutoUnidade() {
		return produtoUnidade;
	}

	/**
	 * Define o valor do atributo/objeto produtoUnidade.
	 * 
	 * @param produtoUnidade
	 *            ProdutoUnidade
	 */
	public void setProdutoUnidade(ProdutoUnidade produtoUnidade) {
		this.produtoUnidade = produtoUnidade;
	}

	/**
	 * Retorna o valor do objeto tipoOrigem.
	 * 
	 * @return TipoOrigem
	 */
	public TipoOrigem getTipoOrigem() {
		return tipoOrigem;
	}

	/**
	 * Define o valor do atributo/objeto tipoOrigem.
	 * 
	 * @param TipoOrigem
	 *            tipoOrigem
	 */
	public void setTipoOrigem(TipoOrigem tipoOrigem) {
		this.tipoOrigem = tipoOrigem;
	}

	/**
	 * @return the coeficienteTMFAtual
	 */
	public Double getCoeficienteTMFAtual() {
		return coeficienteTMFAtual;
	}

	/**
	 * @param coeficienteTMFAtual
	 *            the coeficienteTMFAtual to set
	 */
	public void setCoeficienteTMFAtual(Double coeficienteTMFAtual) {
		this.coeficienteTMFAtual = coeficienteTMFAtual;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ConfiguracaoTMF
	 */
	public static ConfiguracaoTMF findByPrimaryKey(Integer pk) {
		return QueryUtil.find(ConfiguracaoTMF.class, pk);
	}

	/**
	 * Retorna o objeto desta classe pelas chaves fkProduto e fkTipoOrigem.
	 * 
	 * @param fkProduto
	 *            , fkTipoOrigem Integer Identificador do objeto.
	 * @return ConfiguracaoTMF
	 */
	public static ConfiguracaoTMF findByProdutoUnidadeTipoOrigem(Integer fkProdutoUnidade,
			Integer fkTipoOrigem) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkProdutoUnidade", fkProdutoUnidade);
		criteria.put("fkTipoOrigem", fkTipoOrigem);
		return QueryUtil.getSingleResultFromNamedQuery(
				"findConfiguracaoTMFByProdutoUnidadeAndTipoOrigem", criteria);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ConfiguracaoTMF> findAll() {
		String order[] = { "" };
		return QueryUtil.<ConfiguracaoTMF> findAll(ConfiguracaoTMF.class, order).listIterator();
	}

	public static PageIterator<ConfiguracaoTMF> findAll(Filter filter) {
		return new PageIterator<ConfiguracaoTMF>(ConfiguracaoTMF.class, filter);
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkTaxaProduto = [" + this.pkConfiguracaoTMF + "], valor = [" + this.valor + "]";
	}

	/**
	 * Método para recuperar a configuração da TMF pelo produto, unidade e tipo
	 * de origem
	 * 
	 * @param pkProduto
	 * @param pkUnidade
	 * @param pkTipoOrigem
	 * @return ConfiguracaoTMF
	 */
	public static ConfiguracaoTMF findByProdutoUnidadeTipoOrigem(Integer pkProduto,
			Integer pkUnidade, Integer pkTipoOrigem) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("pkProduto", pkProduto);
		parameters.put("pkUnidade", pkUnidade);
		parameters.put("pkTipoOrigem", pkTipoOrigem);
		return QueryUtil.<ConfiguracaoTMF> getSingleResultFromNamedQuery(
				"findConfiguracaoTMFByProdutoUnidadeTipoOrigem", parameters);
	}

	/**
	 * Método para recuperar a configuração da TMF pelo produto, unidade e tipo
	 * de origem
	 * 
	 * @param listaProduto
	 * @param listaUnidade
	 * @param listaTipoOrigem
	 * @return ConfiguracaoTMF
	 */
	public static List<ConfiguracaoTMF> findByListaProdutoUnidadeTipoOrigem(
			Set<Integer> listaProduto, Set<Integer> listaUnidade, Set<Integer> listaTipoOrigem) {
		String query = "Select c From ConfiguracaoTMF c Where "
				+ "c.produtoUnidade.produto.pkProduto in (" + getInFromSet(listaProduto) + ") And "
				+ "c.produtoUnidade.unidade.pkUnidade in (" + getInFromSet(listaUnidade) + ") And "
				+ "c.tipoOrigem.pkTipoOrigem in (" + getInFromSet(listaTipoOrigem) + ")";
		return QueryUtil.getResultList(query, null);
	}

	/**
	 * Método para gerar uma string no formato IN (de banco de dados) a partir
	 * de uma lista de inteiros
	 * 
	 * @param lista
	 * @return
	 */
	private static String getInFromSet(Set<Integer> lista) {
		Iterator<Integer> iterator = lista.iterator();
		String in = "";
		while (iterator.hasNext()) {
			Integer codigo = iterator.next();
			in += codigo + ",";
		}
		return in.substring(0, in.length() - 1);
	}
}
