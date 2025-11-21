package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Evento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade descreve um evento de mudanca de etapa .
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
 * @see Parametro
 * @see EtapaEvento
 */

@Entity
@Table(name = "f_Evento")
public class Evento implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 941576037231023445L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkEvento;

	/**
	 * Nome do evento..
	 */
	private String nome;

	/**
	 * Nome do Classe..
	 */
	private String classe;

	/**
	 * Retorna o valor do pkEvento.
	 * 
	 * @return Integer
	 */
	public Integer getPkEvento() {
		return this.pkEvento;
	}

	/**
	 * Define o valor do atributo pkEvento.
	 * 
	 * @param pkEvento
	 *            Integer
	 */
	public void setPkEvento(Integer pkEvento) {
		this.pkEvento = pkEvento;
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
	 * Retorna o valor do class.
	 * 
	 * @return String
	 */
	public String getClasse() {
		return this.classe;
	}

	/**
	 * Define o valor do atributo class.
	 * 
	 * @param class
	 *            String
	 */
	public void setClasse(String classe) {
		this.classe = classe;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkEvento = [" + this.pkEvento + "], nome = [" + this.nome
				+ "], class = [" + this.classe + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Evento> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Evento.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Evento> findAll(Filter filter) {
		return new PageIterator<Evento>(Evento.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Evento
	 */
	public static Evento findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Evento.class, pk);
	}
}
