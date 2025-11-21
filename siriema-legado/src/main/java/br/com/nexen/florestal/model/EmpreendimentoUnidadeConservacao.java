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
 * Title: Model de representação da entidade EmpreendimentoUnidadeConservacao.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre Unidade de Conservacao
 * e um empreendimento .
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
 * @see Empreendimento
 */

@Entity
@Table(name = "f_EmpreendimentoUnidadeConservacao")
public class EmpreendimentoUnidadeConservacao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7940484492100847602L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkEmpreendimentoUnidadeConservacao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = UnidadeConservacao.class)
	@JoinColumn(name = "fkUnidadeConservacao")
	private UnidadeConservacao unidadeConservacao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Empreendimento.class)
	@JoinColumn(name = "fkEmpreendimento")
	private Empreendimento empreendimento;

	/**
	 * Retorna o valor do pkEmpreendimentoUnidadeConservacao.
	 * 
	 * @return Integer
	 */
	public Integer getPkEmpreendimentoUnidadeConservacao() {
		return this.pkEmpreendimentoUnidadeConservacao;
	}

	/**
	 * Define o valor do atributo pkEmpreendimentoUnidadeConservacao.
	 * 
	 * @param pkEmpreendimentoUnidadeConservacao
	 *            Integer
	 */
	public void setPkEmpreendimentoUnidadeConservacao(
			Integer pkEmpreendimentoUnidadeConservacao) {
		this.pkEmpreendimentoUnidadeConservacao = pkEmpreendimentoUnidadeConservacao;
	}

	/**
	 * Define o valor do atributo/objeto unidadeConservacao.
	 * 
	 * @param unidadeConservacao
	 *            UnidadeConservacao
	 */
	public void setUnidadeConservacao(UnidadeConservacao unidadeConservacao) {
		this.unidadeConservacao = unidadeConservacao;
	}

	/**
	 * Retorna o valor do objeto unidadeConservacao.
	 * 
	 * @return UnidadeConservacao
	 */
	public UnidadeConservacao getUnidadeConservacao() {
		return this.unidadeConservacao;
	}

	/**
	 * Define o valor do atributo/objeto empreendimento.
	 * 
	 * @param empreendimento
	 *            Empreendimento
	 */
	public void setEmpreendimento(Empreendimento empreendimento) {
		this.empreendimento = empreendimento;
	}

	/**
	 * Retorna o valor do objeto empreendimento.
	 * 
	 * @return Empreendimento
	 */
	public Empreendimento getEmpreendimento() {
		return this.empreendimento;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkEmpreendimentoUnidadeConservacao = ["
				+ this.pkEmpreendimentoUnidadeConservacao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<EmpreendimentoUnidadeConservacao> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(EmpreendimentoUnidadeConservacao.class, order)
				.listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return EmpreendimentoUnidadeConservacao
	 */
	public static EmpreendimentoUnidadeConservacao findByPrimaryKey(Integer pk) {
		return QueryUtil.find(EmpreendimentoUnidadeConservacao.class, pk);
	}

	public static PageIterator<EmpreendimentoUnidadeConservacao> findAll(
			Filter filter) {
		return new PageIterator<EmpreendimentoUnidadeConservacao>(
				EmpreendimentoUnidadeConservacao.class, filter);
	}

}
