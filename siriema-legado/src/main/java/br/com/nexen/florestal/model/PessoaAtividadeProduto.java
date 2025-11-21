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
 * Title: Model de representação da entidade PessoaAtividadePoduto.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa classe representa a associação entre atividades de uma
 * pessoa física e seus produtos. Não é obrigatório que toda atividade possua
 * produtos associados. Os produtos possuem tipo, que pode ser: ENTRADA ou
 * SAÍDA. .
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
 * @see AtividadeProduto
 */

@Entity
@Table(name = "f_PessoaAtividadeProduto")
public class PessoaAtividadeProduto implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6228750294721983462L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkPessoaAtividadeProduto;

	/**
	 * Representa o volume do porte anual, para ativiades de consumo ou o porte
	 * mensal para atividades de produção.
	 */
	private Integer tipo;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = AtividadeProduto.class)
	@JoinColumn(name = "fkAtividadeProduto")
	private AtividadeProduto atividadeProduto;

	/**
	 * Retorna o valor do pkPessoaAtividadeProduto.
	 * 
	 * @return Integer
	 */
	public Integer getPkPessoaAtividadeProduto() {
		return this.pkPessoaAtividadeProduto;
	}

	/**
	 * Define o valor do atributo pkPessoaAtividadeProduto.
	 * 
	 * @param pkPessoaAtividadeProduto
	 *            Integer
	 */
	public void setPkPessoaAtividadeProduto(Integer pkPessoaAtividadeProduto) {
		this.pkPessoaAtividadeProduto = pkPessoaAtividadeProduto;
	}

	/**
	 * Retorna o valor do tipo.
	 * 
	 * @return Integer
	 */
	public Integer getTipo() {
		return this.tipo;
	}

	/**
	 * Define o valor do atributo tipo.
	 * 
	 * @param tipo
	 *            Integer
	 */
	public void setTipo(Integer tipo) {
		this.tipo = tipo;
	}

	/**
	 * Define o valor do atributo/objeto atividadeProduto.
	 * 
	 * @param atividadeProduto
	 *            AtividadeProduto
	 */
	public void setAtividadeProduto(AtividadeProduto atividadeProduto) {
		this.atividadeProduto = atividadeProduto;
	}

	/**
	 * Retorna o valor do objeto atividadeProduto.
	 * 
	 * @return AtividadeProduto
	 */
	public AtividadeProduto getAtividadeProduto() {
		return this.atividadeProduto;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkPessoaAtividadeProduto = [" + this.pkPessoaAtividadeProduto
				+ "], tipo = [" + this.tipo + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PessoaAtividadeProduto> findAll() {
		String order[] = { "pkPessoaAtividadeProduto" };
		return QueryUtil.<PessoaAtividadeProduto> findAll(
				PessoaAtividadeProduto.class, order).listIterator();
	}

	public static PageIterator<PessoaAtividadeProduto> findAll(Filter filter) {
		return new PageIterator<PessoaAtividadeProduto>(
				PessoaAtividadeProduto.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PessoaAtividadePoduto
	 */
	public static PessoaAtividadeProduto findByPrimaryKey(Integer pk) {
		return QueryUtil.find(PessoaAtividadeProduto.class, pk);
	}

}
