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
 * Title: Model de representação da entidade Estado.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um Estado de um determinado país. .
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
 * @see Municipio
 * @see Pais
 */

@Entity
@Table(name = "f_Estado")
@NamedQueries( {
		@NamedQuery(name = "findEstadoByUF", query = "Select e From Estado e Where e.uf = :uf"),
		@NamedQuery(name = "findEstadoByNomeAndPais", query = "Select e From Estado e Where e.nome = :nome"
				+ " And e.pais.pkPais = :fkPais") })
public class Estado implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2287401787486587885L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkEstado;

	/**
	 * Nome do estado..
	 */
	private String nome;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pais.class)
	@JoinColumn(name = "fkPais")
	private Pais pais;

	/**
	 * Uf do estado..
	 */
	private String uf;

	/**
	 * Retorna o valor do pkEstado.
	 * 
	 * @return int
	 */
	public Integer getPkEstado() {
		return this.pkEstado;
	}

	/**
	 * Define o valor do atributo pkEstado.
	 * 
	 * @param pkEstado
	 *            int
	 */
	public void setPkEstado(Integer pkEstado) {
		this.pkEstado = pkEstado;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return int
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return int
	 */
	public String getNomePais() {
		return this.pais.getNome();
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            int
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Define o valor do atributo/objeto pais.
	 * 
	 * @param pais
	 *            Pais
	 */
	public void setPais(Pais pais) {
		this.pais = pais;
	}

	/**
	 * Retorna o valor do atributo uf.
	 * 
	 * @return String
	 */
	public String getUf() {
		return uf;
	}

	/**
	 * Define o valor do atributo uf.
	 * 
	 * @param uf
	 *            String
	 */
	public void setUf(String uf) {
		this.uf = uf;
	}

	/**
	 * Retorna o valor do objeto pais.
	 * 
	 * @return Pais
	 */
	public Pais getPais() {
		return this.pais;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkEstado = [" + this.pkEstado + "], nome = [" + this.nome + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Estado> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Estado.class, order).listIterator();
	}

	public static PageIterator<Estado> findAll(Filter filter) {
		return new PageIterator<Estado>(Estado.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Estado
	 */
	public static Estado findByPrimaryKey(Integer pk) {
		return (Estado) QueryUtil.find(Estado.class, pk);
	}
	public static Estado findByPrimaryKey(Integer pk, EntityManager em) {
		return (Estado) QueryUtil.find(Estado.class, pk, em);
	}
	
	public static Estado findByNomePais(String nome, Integer fkPais) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		map.put("fkPais", fkPais);

		return QueryUtil.<Estado> getSingleResultFromNamedQuery(
				"findEstadoByNomeAndPais", map);
	}

	public static Estado findByUF(String uf) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("uf", uf);

		return QueryUtil.<Estado> getSingleResultFromNamedQuery(
				"findEstadoByUF", map);
	}

}
