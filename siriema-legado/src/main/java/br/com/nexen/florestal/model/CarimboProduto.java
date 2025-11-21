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
 * Title: Model de representação da entidade CarimboProduto.
 * </p>
 * <p>
 * Project: CFLORESTAL - Sistema de Controle Florestal. SEMARH - Sistema de
 * Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa os produtos cujos transporte são
 * autorizados em um único carimbo .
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
 * @see Produto
 * @see CarimboEletronico
 */
@Entity
@Table(name = "f_CarimboProduto")
@NamedQueries( {
		@NamedQuery(name = "findAllCarimboProdutoByCarimboEletronicoAndCarimboProdutoAndStatus", query = "Select cp From CarimboProduto cp "
				+ " Where cp.carimboEletronico.pkCarimboEletronico = :pkCarimboEletronico "
				+ "   And cp.pkCarimboProduto = :pkCarimboProduto"
				+ "   And cp.status != :status "),
		@NamedQuery(name = "findAllCarimboProdutoByCarimboEletronico", query = "Select cp From CarimboProduto cp Where cp.carimboEletronico.pkCarimboEletronico = :pkCarimboEletronico and cp.quantidade >= 0"),
		@NamedQuery(name = "findAllCarimboProdutoByCarimboEletronicoExtornado", query = "Select cp From CarimboProduto cp Where cp.carimboEletronico.pkCarimboEletronico = :pkCarimboEletronico " +
				"  and cp.carimboEletronico.status = :status " +
				"  and cp.quantidade < 0") })
public class CarimboProduto implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4490052336823058704L;

	/**
	 * Esse campo representa a chave primária da entidade.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkCarimboProduto;

	/**
	 * Esse campo representa a quantidade de material.
	 */
	private Double quantidade;

	/**
	 * Esse campo representa a unidade de medida.
	 */
	@ManyToOne(targetEntity=Unidade.class)
	@JoinColumn(name="fkUnidade")
	private Unidade unidade;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Produto.class)
	@JoinColumn(name = "fkProduto")
	private Produto produto;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = CarimboEletronico.class)
	@JoinColumn(name = "fkCarimboEletronico")
	private CarimboEletronico carimboEletronico;

	/**
	 * Define o status atual do CarimboProduto
	 */
	private Integer status;

	@ManyToOne(targetEntity = CarimboProduto.class)
	@JoinColumn(name = "fkCarimboProduto")
	private CarimboProduto carimboProdutoEstornado;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Essencia.class)
	@JoinColumn(name = "fkEssencia")
	private Essencia essencia;
	
	public static final Integer PENDENTE = new Integer(0);

	public static final Integer APROVADO = new Integer(1);

	public static final Integer CANCELADO = new Integer(2);

	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkEntidadeEstorno")
	private Pessoa entidadeEstorno;

	/**
	 * Retorna o valor do pkCarimboProduto.
	 * 
	 * @return Integer
	 */
	public Integer getPkCarimboProduto() {
		return this.pkCarimboProduto;
	}

	/**
	 * Define o valor do atributo pkCarimboProduto.
	 * 
	 * @param pkCarimboProduto
	 *            Integer
	 */
	public void setPkCarimboProduto(Integer pkCarimboProduto) {
		this.pkCarimboProduto = pkCarimboProduto;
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
	 * Define o valor do atributo/objeto carimboEletronico.
	 * 
	 * @param carimboEletronico
	 *            CarimboEletronico
	 */
	public void setCarimboEletronico(CarimboEletronico carimboEletronico) {
		this.carimboEletronico = carimboEletronico;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * Retorna o valor do objeto carimboEletronico.
	 * 
	 * @return CarimboEletronico
	 */
	public CarimboEletronico getCarimboEletronico() {
		return this.carimboEletronico;
	}

	public Integer getStatus() {
		return status;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkCarimboProduto = [" + this.pkCarimboProduto
				+ "], quantidade = [" + this.quantidade + "], unidade = ["
				+ this.unidade + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CarimboProduto> findAll() {
		String order[] = { "quantidade" };
		return QueryUtil.<CarimboProduto> findAll(CarimboProduto.class, order)
				.listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CarimboProduto
	 */
	public static CarimboProduto findByPrimaryKey(Integer pk) {
		return QueryUtil.find(CarimboProduto.class, pk);
	}

	public CarimboProduto getCarimboProdutoEstornado() {
		return carimboProdutoEstornado;
	}

	public void setCarimboProdutoEstornado(
			CarimboProduto carimboProdutoEstornado) {
		this.carimboProdutoEstornado = carimboProdutoEstornado;
	}

	public void setEntidadeEstorno(Pessoa entidadeEstorno) {
		this.entidadeEstorno = entidadeEstorno;
	}

	public Pessoa getEntidadeEstorno() {
		return entidadeEstorno;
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

	public static List<CarimboProduto> findByCarimboEletronicoCarimboProdutoStatus(
			CarimboEletronico carimboEletronico, CarimboProduto carimboProduto,
			Integer status) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pkCarimboEletronico", carimboEletronico
				.getPkCarimboEletronico());
		criteria.put("pkCarimboProduto", carimboProduto.getPkCarimboProduto());
		criteria.put("status", status);

		return QueryUtil
				.getResultListFromNamedQuery(
						"findAllCarimboProdutoByCarimboEletronicoAndCarimboProdutoAndStatus",
						criteria);
	}

	public static List<CarimboProduto> findByCarimboEletronico(
			CarimboEletronico carimboEletronico) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pkCarimboEletronico", carimboEletronico
				.getPkCarimboEletronico());

		return QueryUtil
				.getResultListFromNamedQuery(
						"findAllCarimboProdutoByCarimboEletronico",
						criteria);
	}

	public static List<CarimboProduto> findByCarimboEletronicoExtornado(
			CarimboEletronico carimboEletronico) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("carimboEletronico.pkCarimboEletronico", carimboEletronico
				.getPkCarimboEletronico());

		return QueryUtil
				.getResultListFromNamedQuery(
						"findAllCarimboProdutoByCarimboEletronico",
						criteria);
	}
	
	public static PageIterator<CarimboProduto> findAll(Filter filter) {
		return new PageIterator<CarimboProduto>(CarimboProduto.class, filter);
	}
}
