package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Parametro.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa os parâmetros de cada evento a ser
 * executado. (ex: template de envio de e-mail, etc) .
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
 * @see Evento
 */


@Entity
@Table(name = "f_Parametro")
public class Parametro implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 9137222473028927488L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkParametro;

	/**
	 * Nome do parâmetro..
	 */
	private String nome;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Evento.class)
	@JoinColumn(name = "fkEvento")
	private Evento evento;

	/**
	 * Retorna o valor do pkParametro.
	 * 
	 * @return Integer
	 */
	public Integer getPkParametro() {
		return this.pkParametro;
	}

	/**
	 * Define o valor do atributo pkParametro.
	 * 
	 * @param pkParametro
	 *            Integer
	 */
	public void setPkParametro(Integer pkParametro) {
		this.pkParametro = pkParametro;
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
	 * Define o valor do atributo/objeto evento.
	 * 
	 * @param evento
	 *            Evento
	 */
	public void setEvento(Evento evento) {
		this.evento = evento;
	}

	/**
	 * Retorna o valor do objeto evento.
	 * 
	 * @return Evento
	 */
	public Evento getEvento() {
		return this.evento;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkParametroEventoEtapa = [" + this.pkParametro + "], nome = ["
				+ this.nome + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Parametro> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<Parametro>findAll(Parametro.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Parametro
	 */
	public static Parametro findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Parametro.class, pk);
	}

	public static PageIterator<Parametro> findAll(Filter filter) {
		return new PageIterator<Parametro>(Parametro.class, filter);
	}

}
