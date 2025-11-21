package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TipoUnidadeConservacao.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa os tipos possíveis de unidade de
 * conservação .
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
 * @see UnidadeConservacao
 */

@Entity
@Table(name = "f_TipoUnidadeConservacao")
public class TipoUnidadeConservacao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3046246583954477772L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkTipoUnidadeConservacao;

	/**
	 * Nome do tipo da unidade de conservação
	 */
	@Column(length = 250)
	private String nome;

	/**
	 * Descrição do tipo da unidade de conservação
	 */
	@Lob
	@Basic(fetch = FetchType.EAGER)
	private String descricao;

	/**
	 * Retorna o valor do pkTipoUnidadeConservacao.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoUnidadeConservacao() {
		return this.pkTipoUnidadeConservacao;
	}

	/**
	 * Define o valor do atributo pkTipoEmpreendimentoImovel.
	 * 
	 * @param pkTipoEmpreendimentoImovel
	 *            Integer
	 */
	public void setPkTipoUnidadeConservacao(Integer pkTipoUnidadeConservacao) {
		this.pkTipoUnidadeConservacao = pkTipoUnidadeConservacao;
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
		return "pkTipoEmpreendimento = [" + this.pkTipoUnidadeConservacao
				+ "], nome = [" + this.nome + "], descricao = ["
				+ this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoUnidadeConservacao> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<TipoUnidadeConservacao> findAll(
				TipoUnidadeConservacao.class, order).listIterator();
	}

	public static PageIterator<TipoUnidadeConservacao> findAll(Filter filter) {
		return new PageIterator<TipoUnidadeConservacao>(
				TipoUnidadeConservacao.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoUnidadeConservacao
	 */
	public static TipoUnidadeConservacao findByPrimaryKey(Integer pk) {
		return (TipoUnidadeConservacao) QueryUtil.find(
				TipoUnidadeConservacao.class, pk);
	}

}
