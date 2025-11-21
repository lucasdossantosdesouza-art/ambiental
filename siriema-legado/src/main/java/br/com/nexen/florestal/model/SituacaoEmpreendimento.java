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
 * Title: Model de representação da entidade SituacaoEmpreendimento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa as possíveis situações de um
 * empreendimento .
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
 * @see Empreendimento
 */

@Entity
@Table(name = "f_SituacaoEmpreendimento")
public class SituacaoEmpreendimento implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7465691296385551519L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkSituacaoEmpreendimento;

	/**
	 * Nome da situacao de empreendimento..
	 */
	private String nome;

	/**
	 * Descrição da situacao de empreendimento..
	 */
	private String descricao;

	/**
	 * Retorna o valor do pkSituacaoEmpreendimento.
	 * 
	 * @return Integer
	 */
	
	public Integer getPkSituacaoEmpreendimento() {
		return this.pkSituacaoEmpreendimento;
	}

	/**
	 * Define o valor do atributo pkSituacaoEmpreendimento.
	 * 
	 * @param pkSituacaoEmpreendimento
	 *            Integer
	 */
	public void setPkSituacaoEmpreendimento(Integer pkSituacaoEmpreendimento) {
		this.pkSituacaoEmpreendimento = pkSituacaoEmpreendimento;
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
		return "pkSituacaoEmpreendimento = [" + this.pkSituacaoEmpreendimento
				+ "], nome = [" + this.nome + "], descricao = ["
				+ this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<SituacaoEmpreendimento> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<SituacaoEmpreendimento> findAll(
				SituacaoEmpreendimento.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<SituacaoEmpreendimento> findAll(Filter filter) {
		return new PageIterator<SituacaoEmpreendimento>(SituacaoEmpreendimento.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return SituacaoEmpreendimento
	 */
	public static SituacaoEmpreendimento findByPrimaryKey(Integer pk) {
		return (SituacaoEmpreendimento) QueryUtil.find(
				SituacaoEmpreendimento.class, pk);
	}

}
