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
 * Title: Model de representação da entidade Unidade.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma unidade métrica. .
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
 * @see ProdutoUnidade
 */

@Entity
@Table(name = "f_Unidade")
public class Unidade implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5143967803672217818L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkUnidade;

	/**
	 * Nome da unidade de medida.
	 */
	private String nome;

	/**
	 * Símbolo da unidade de medida.
	 */
	private String simbolo;

	/**
	 * Descrição da unidade de medida.
	 */
	private String descricao;
	
	/**
	 * Retorna o valor do pkUnidade.
	 * 
	 * @return Integer
	 */
	public Integer getPkUnidade() {
		return this.pkUnidade;
	}

	/**
	 * Define o valor do atributo pkUnidade.
	 * 
	 * @param pkUnidade
	 *            Integer
	 */
	public void setPkUnidade(Integer pkUnidade) {
		this.pkUnidade = pkUnidade;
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
	 * Retorna o valor do simbolo.
	 * 
	 * @return String
	 */
	public String getSimbolo() {
		return this.simbolo;
	}

	/**
	 * Define o valor do atributo simbolo.
	 * 
	 * @param simbolo
	 *            String
	 */
	public void setSimbolo(String simbolo) {
		this.simbolo = simbolo;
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
		return "pkUnidade = [" + this.pkUnidade + "], nome = [" + this.nome
				+ "], simbolo = [" + this.simbolo + "], descricao = ["
				+ this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Unidade> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<Unidade> findAll(Unidade.class, order).listIterator();
	}

	public static PageIterator<Unidade> findAll(Filter filter) {
		return new PageIterator<Unidade>(Unidade.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Unidade
	 */
	public static Unidade findByPrimaryKey(Integer pk) {
		return (Unidade) QueryUtil.find(Unidade.class, pk);
	}
}
