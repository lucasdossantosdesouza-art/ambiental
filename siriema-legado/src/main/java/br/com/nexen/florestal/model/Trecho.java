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
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Trecho.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Gabriela
 * @version 1.0
 * @see Rota
 * @see Municipio
 * @see Municipio
 * @see PostoFiscal
 */
@Entity
@Table(name = "f_Trecho")
public class Trecho implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4154186850776833153L;

	/**
	 * .
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkTrecho;

	/**
	 * Nome do trecho.
	 */
	private String nome;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Municipio.class)
	@JoinColumn(name = "fkMunicipioOrigem")
	private Municipio municipioOrigem;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Municipio.class)
	@JoinColumn(name = "fkMunicipioDestino")
	private Municipio municipioDestino;

	/**
	 * Retorna o valor do pkTrecho.
	 * 
	 * @return Integer
	 */
	public Integer getPkTrecho() {
		return this.pkTrecho;
	}

	/**
	 * Define o valor do atributo pkTrecho.
	 * 
	 * @param pkTrecho
	 *            Integer
	 */
	public void setPkTrecho(Integer pkTrecho) {
		this.pkTrecho = pkTrecho;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Define o valor do atributo/objeto municipioDestino.
	 * 
	 * @param municipioDestino
	 *            Municipio
	 */
	public void setMunicipioDestino(Municipio municipioDestino) {
		this.municipioDestino = municipioDestino;
	}

	/**
	 * Retorna o valor do objeto municipioDestino.
	 * 
	 * @return Municipio
	 */
	public Municipio getMunicipioDestino() {
		return this.municipioDestino;
	}

	/**
	 * Define o valor do atributo/objeto municipioOrigem.
	 * 
	 * @param municipioOrigem
	 *            Municipio
	 */
	public void setMunicipioOrigem(Municipio municipioOrigem) {
		this.municipioOrigem = municipioOrigem;
	}

	/**
	 * Retorna o valor do objeto municipioOrigem.
	 * 
	 * @return Municipio
	 */
	public Municipio getMunicipioOrigem() {
		return this.municipioOrigem;
	}

	public String getNomeMunicipioOrigem() {
		return this.municipioOrigem.getNome();
	}

	public String getNomeMunicipioDestino() {
		return this.municipioDestino.getNome();
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTrecho = [" + this.pkTrecho + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Trecho> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Trecho.class, order).listIterator();
	}

	public static PageIterator<Trecho> findAll(Filter filter) {
		return new PageIterator<Trecho>(Trecho.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Trecho
	 */
	public static Trecho findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Trecho.class, pk);
	}

	public static Trecho findByOrigemDestino(Municipio origem, Municipio destino) {
		Map<String, Object> nCriteria = new HashMap<String, Object>();
		nCriteria.put("municipioOrigem", origem);
		nCriteria.put("municipioDestino", destino);

		return QueryUtil.find(Trecho.class, nCriteria);
	}

}
