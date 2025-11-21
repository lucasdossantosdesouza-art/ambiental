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
 * Title: Model de representação da entidade AtividadeAtividadeIBAMA.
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
 * @see AtividadePotencialmentePoluidora
 * @see AtividadeIBAMA
 */
@Entity
@Table(name = "f_AtividadeAtividadeIBAMA")
public class AtividadeAtividadeIBAMA implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6719111725180344150L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkAtividadeAtividadeIBAMA;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = AtividadePotencialmentePoluidora.class)
	@JoinColumn(name = "fkAtividadePotencialmentePoluidora")
	private AtividadePotencialmentePoluidora atividadePotencialmentePoluidora;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = AtividadeIBAMA.class)
	@JoinColumn(name = "fkAtividadeIBAMA")
	private AtividadeIBAMA atividadeIBAMA;

	/**
	 * Retorna o valor do pkAtividadeAtividadeIBAMA.
	 * 
	 * @return Integer
	 */
	public Integer getPkAtividadeAtividadeIBAMA() {
		return this.pkAtividadeAtividadeIBAMA;
	}

	/**
	 * Define o valor do atributo pkAtividadeAtividadeIBAMA.
	 * 
	 * @param pkAtividadeAtividadeIBAMA
	 *            Integer
	 */
	public void setPkAtividadeAtividadeIBAMA(Integer pkAtividadeAtividadeIBAMA) {
		this.pkAtividadeAtividadeIBAMA = pkAtividadeAtividadeIBAMA;
	}

	/**
	 * Define o valor do atributo/objeto atividadePotencialmentePoluidora.
	 * 
	 * @param atividadePotencialmentePoluidora
	 *            AtividadePotencialmentePoluidora
	 */
	public void setAtividadePotencialmentePoluidora(
			AtividadePotencialmentePoluidora atividadePotencialmentePoluidora) {
		this.atividadePotencialmentePoluidora = atividadePotencialmentePoluidora;
	}

	/**
	 * Retorna o valor do objeto atividadePotencialmentePoluidora.
	 * 
	 * @return AtividadePotencialmentePoluidora
	 */
	public AtividadePotencialmentePoluidora getAtividadePotencialmentePoluidora() {
		return this.atividadePotencialmentePoluidora;
	}

	/**
	 * Define o valor do atributo/objeto atividadeIBAMA.
	 * 
	 * @param atividadeIBAMA
	 *            AtividadeIBAMA
	 */
	public void setAtividadeIBAMA(AtividadeIBAMA atividadeIBAMA) {
		this.atividadeIBAMA = atividadeIBAMA;
	}

	/**
	 * Retorna o valor do objeto atividadeIBAMA.
	 * 
	 * @return AtividadeIBAMA
	 */
	public AtividadeIBAMA getAtividadeIBAMA() {
		return this.atividadeIBAMA;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkAtividadeAtividadeIBAMA = [" + this.pkAtividadeAtividadeIBAMA
				+ "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AtividadeAtividadeIBAMA> findAll() {
		return QueryUtil.findAll(AtividadeAtividadeIBAMA.class, "")
				.listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AtividadeAtividadeIBAMA
	 */
	public static AtividadeAtividadeIBAMA findByPrimaryKey(Integer pk) {
		return QueryUtil.<AtividadeAtividadeIBAMA> find(
				AtividadeAtividadeIBAMA.class, pk);
	}
	
	public static PageIterator<AtividadeAtividadeIBAMA> findAll(
			Filter filter) {
		return new PageIterator<AtividadeAtividadeIBAMA>(
				AtividadeAtividadeIBAMA.class, filter);
	}

}
