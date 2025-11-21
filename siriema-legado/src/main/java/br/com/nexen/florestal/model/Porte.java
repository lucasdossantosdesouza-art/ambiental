package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Porte.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa o porte da pessoa jurídica. Ex:
 * Entidade Associativa sem fins lucrativos, Microempresa, Empresa de Grande
 * Porte, etc.
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia
 * @version 1.0
 */
@Entity
@Table(name = "f_Porte")
@NamedQuery(name = "findPorteByCodigo", query = "SELECT p FROM Porte p WHERE p.codigo = :codigo")
public class Porte implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1987429135280256428L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkPorte;

	/**
	 * Esse campo representa o código da porte, correspondente ao código no
	 * IBAMA.
	 */
	private String codigo;

	/**
	 * Nome do porte.
	 */
	private String nome;

	/**
	 * o limite consumo 
	 */
	private Double limiteConsumo;

	/**
	 * unidade de medida.
	 */
	@ManyToOne(targetEntity = Unidade.class)
	@JoinColumn(name = "fkUnidade")
	private Unidade unidade;

	/**
	 * Retorna o valor do pkPorte.
	 * 
	 * @return Integer
	 */

	public Integer getPkPorte() {
		return pkPorte;
	}

	/**
	 * Define o valor do atributo pkPorte.
	 * 
	 * @param pkPorte
	 *            Integer
	 */
	public void setPkPorte(Integer pkPorte) {
		this.pkPorte = pkPorte;
	}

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
	 * Retorna o valor do codigo.
	 * 
	 * @return String
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Define o valor do atributo codigo.
	 * 
	 * @param codigo
	 *            String
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public void setLimiteConsumo(Double limiteConsumo) {
		this.limiteConsumo = limiteConsumo;
	}

	public Double getLimiteConsumoMDC() {
		return limiteConsumo;
	}

	public void setUnidade(Unidade unidade) {
		this.unidade = unidade;
	}

	public Unidade unidade() {
		return unidade;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkPorte = [" + this.pkPorte + "], codigo = [" + this.codigo
				+ "], nome = [" + this.nome + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Porte> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<Porte> findAll(Porte.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return PageIterator
	 */
	public static PageIterator<Porte> findAll(Filter filter) {
		return new PageIterator<Porte>(Porte.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Porte
	 */
	public static Porte findByPrimaryKey(Integer pk) {
		return (Porte) QueryUtil.find(Porte.class, pk);
	}

	/**
	 * Recupera o objeto Porte a partir do código passado.
	 * 
	 * @param codigo
	 *            Integer
	 * @return Porte
	 */
	public static Porte findByCodigo(String codigo) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("codigo", codigo);

		return QueryUtil.<Porte> getSingleResultFromNamedQuery(
				"findPorteByCodigo", map);

	}
}
