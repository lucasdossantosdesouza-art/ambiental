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
 * Title: Model de representação da entidade PapelEmpreendimentoImovel.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa os papeis que um imovel pode assumir em
 * um empreendimento .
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
 * @see EmpreendimentoImovel
 */

@Entity
@Table(name = "f_PapelEmpreendimentoImovel")
public class PapelEmpreendimentoImovel implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8783434018318071257L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkPapelEmpreendimentoImovel;

	/**
	 * Nome do papel do empreendimento do imóvel..
	 */
	private String nome;

	/**
	 * Descrição do papel do empreendimento do imóvel..
	 */
	private String descricao;

	/**
	 * Retorna o valor do pkPapelEmpreendimentoImovel.
	 * 
	 * @return Integer
	 */
	public Integer getPkPapelEmpreendimentoImovel() {
		return this.pkPapelEmpreendimentoImovel;
	}

	/**
	 * Define o valor do atributo pkPapelEmpreendimentoImovel.
	 * 
	 * @param pkPapelEmpreendimentoImovel
	 *            Integer
	 */
	public void setPkPapelEmpreendimentoImovel(
			Integer pkPapelEmpreendimentoImovel) {
		this.pkPapelEmpreendimentoImovel = pkPapelEmpreendimentoImovel;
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
		return "pkPapelEmpreendimentoImovel = ["
				+ this.pkPapelEmpreendimentoImovel + "], nome = [" + this.nome
				+ "], descricao = [" + this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PapelEmpreendimentoImovel> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(PapelEmpreendimentoImovel.class, order)
				.listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<PapelEmpreendimentoImovel> findAll(Filter filter) {
		return new PageIterator<PapelEmpreendimentoImovel>(
				PapelEmpreendimentoImovel.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PapelEmpreendimentoImovel
	 */
	public static PapelEmpreendimentoImovel findByPrimaryKey(Integer pk) {
		return QueryUtil.find(PapelEmpreendimentoImovel.class, pk);
	}

}
