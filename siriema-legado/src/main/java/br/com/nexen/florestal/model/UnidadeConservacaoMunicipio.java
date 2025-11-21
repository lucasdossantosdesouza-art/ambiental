package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade EmpreendimentoBacia.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre empreendimento e bacia
 * .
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
 * @see Bacia
 * @see Empreendimento
 */

@Entity
@Table(name = "f_UnidadeConservacaoMunicipio")
public class UnidadeConservacaoMunicipio implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4306083978651780155L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkUnidadeConservacaoMunicipio;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Municipio.class)
	@JoinColumn(name = "fkMunicipio")
	private Municipio municipio;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = UnidadeConservacao.class)
	@JoinColumn(name = "fkunidadeconservacao")
	private UnidadeConservacao unidadeConservacao;

	/**
	 * Retorna o valor do pkUnidadeConservacaoMunicipio.
	 * 
	 * @return Integer
	 */
	public Integer getPkUnidadeConservacaoMunicipio() {
		return this.pkUnidadeConservacaoMunicipio;
	}

	/**
	 * Define o valor do atributo pkUnidadeConservacaoMunicipio.
	 * 
	 * @param pkUnidadeConservacaoMunicipio
	 *            Integer
	 */
	public void setPkUnidadeConservacaoMunicipio(
			Integer pkUnidadeConservacaoMunicipio) {
		this.pkUnidadeConservacaoMunicipio = pkUnidadeConservacaoMunicipio;
	}

	/**
	 * Define o valor do atributo/objeto municipio.
	 * 
	 * @param municipio
	 *            Municipio
	 */
	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}

	/**
	 * Retorna o valor do objeto municipio.
	 * 
	 * @return Municipio
	 */
	public Municipio getMunicipio() {
		return this.municipio;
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
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkUnidadeConservacaoMunicipio = ["
				+ this.pkUnidadeConservacaoMunicipio + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<UnidadeConservacaoMunicipio> findAll() {
		String order[] = { "" };
		return QueryUtil.<UnidadeConservacaoMunicipio> findAll(UnidadeConservacaoMunicipio.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return UnidadeConservacaoMunicipio
	 */
	public static UnidadeConservacaoMunicipio findByPrimaryKey(Integer pk) {
		return (UnidadeConservacaoMunicipio) QueryUtil.find(
				UnidadeConservacaoMunicipio.class, pk);
	}

	public static PageIterator<UnidadeConservacaoMunicipio> findAll(Filter filter) {
		return new PageIterator<UnidadeConservacaoMunicipio>(UnidadeConservacaoMunicipio.class, filter);
	}

}
