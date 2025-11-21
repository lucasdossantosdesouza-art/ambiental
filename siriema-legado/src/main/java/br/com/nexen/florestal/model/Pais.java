package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.jfree.util.Log;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Pais.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um país. .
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
 * @see Estado
 */

@Entity
@Table(name = "f_Pais")
@NamedQuery(name = "findPaisByNome", query = "Select p From Pais p " + " Where p.nome = :nome ")
public class Pais implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5323831904371020165L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkPais;

	/**
	 * Nome do país..
	 */
	private String nome;

	/**
	 * Retorna o valor do pkPais.
	 * 
	 * @return Integer
	 */
	public Integer getPkPais() {
		return this.pkPais;
	}

	/**
	 * Define o valor do atributo pkPais.
	 * 
	 * @param pkPais
	 *            Integer
	 */
	public void setPkPais(Integer pkPais) {
		this.pkPais = pkPais;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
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
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkPais = [" + this.pkPais + "], nome = [" + this.nome + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Pais> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Pais.class, order).listIterator();
	}

	public static PageIterator<Pais> findAll(Filter filter) {
		return new PageIterator<Pais>(Pais.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Pais
	 */
	public static Pais findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Pais.class, pk);
	}

	public static Pais findByPrimaryKey(Integer pk, EntityManager em) {
		return QueryUtil.find(Pais.class, pk, em);
	}

	/**
	 * Método para recuperar o país pelo nome
	 * 
	 * @param filter
	 * @return Pais
	 */
	public static Pais findByName(String nome) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("nome", nome);
		return QueryUtil.<Pais> getSingleResultFromNamedQuery("findPaisByNome", criteria);
	}

	/**
	 * Método para recuperar o país pelo nome
	 * 
	 * @param filter
	 * @return Pais
	 */
	public static Pais findByName(Filter filter) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		if (parametros != null && parametros.get("nome") != null) {
			Map<String, Object> map = new HashMap<String, Object>();
			map.put("nome", parametros.get("nome").toString());
			return QueryUtil.<Pais> getSingleResultFromNamedQuery("findPaisByNome", map);
		} else {
			Log.error("[PAÍS] O campo [nome] do país não foi encontrado no filtro.");
			return null;
		}
	}
}
