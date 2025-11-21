package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Topologia.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a topologia que os tipos de
 * empreendimento pode conter .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Isis do Val
 * @version 1.0
 * @see TipoEmpreendimento
 */

@Entity
@Table(name = "f_Topologia")
public class Topologia implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8372094622180967671L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkTopologia;

	/**
	 * Nome da Topologia.
	 */
	private String nome;

	/**
	 * Descrição da Topologia.
	 */
	private String descricao;

	/**
	 * Retorna o valor da pkTopologia.
	 * 
	 * @return Integer
	 */
	public Integer getPkTopologia() {
		return this.pkTopologia;
	}

	/**
	 * Define o valor do atributo pkTopologia.
	 * 
	 * @param pkTopologia
	 *            Integer
	 */
	public void setPkTopologia(Integer pkTopologia) {
		this.pkTopologia = pkTopologia;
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
	 * Retorna o valor do descricao.
	 * 
	 * @return String
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * Define o valor do atributo descricao.
	 * 
	 * @param descricao
	 *            String
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTopologia = [" + this.pkTopologia + "], nome = [" + this.nome
				+ "], descricao = [" + this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Topologia> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<Topologia> findAll(Topologia.class, order)
				.listIterator();
	}

	public static PageIterator<Topologia> findAll(Filter filter) {
		return new PageIterator<Topologia>(Topologia.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Topologia
	 */
	public static Topologia findByPrimaryKey(Integer pk) {
		return (Topologia) QueryUtil.find(Topologia.class, pk);
	}

}
