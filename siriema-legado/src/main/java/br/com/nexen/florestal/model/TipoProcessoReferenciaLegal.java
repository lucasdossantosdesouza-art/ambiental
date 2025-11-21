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
 * Title: Model de representação da entidade TipoProcessoReferenciaLegal.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa o relacionamento entre o tipo de
 * processo e as referencias legais .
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
 * @see ReferenciaLegal
 * @see TipoProcesso
 */

@Entity
@Table(name = "f_TipoProcessoReferenciaLegal")
public class TipoProcessoReferenciaLegal implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3850083104213684520L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkTipoProcessoReferenciaLegal;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = ReferenciaLegal.class)
	@JoinColumn(name = "fkReferenciaLegal")
	private ReferenciaLegal referenciaLegal;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoProcesso.class)
	@JoinColumn(name = "fkTipoProcesso")
	private TipoProcesso tipoProcesso;

	/**
	 * Retorna o valor do pkTipoProcessoReferenciaLegal.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoProcessoReferenciaLegal() {
		return this.pkTipoProcessoReferenciaLegal;
	}

	/**
	 * Define o valor do atributo pkTipoProcessoReferenciaLegal.
	 * 
	 * @param pkTipoProcessoReferenciaLegal
	 *            Integer
	 */
	public void setPkTipoProcessoReferenciaLegal(
			Integer pkTipoProcessoReferenciaLegal) {
		this.pkTipoProcessoReferenciaLegal = pkTipoProcessoReferenciaLegal;
	}

	/**
	 * Define o valor do atributo/objeto referenciaLegal.
	 * 
	 * @param referenciaLegal
	 *            ReferenciaLegal
	 */
	public void setReferenciaLegal(ReferenciaLegal referenciaLegal) {
		this.referenciaLegal = referenciaLegal;
	}

	/**
	 * Retorna o valor do objeto referenciaLegal.
	 * 
	 * @return ReferenciaLegal
	 */
	public ReferenciaLegal getReferenciaLegal() {
		return this.referenciaLegal;
	}

	/**
	 * Define o valor do atributo/objeto tipoProcesso.
	 * 
	 * @param tipoProcesso
	 *            TipoProcesso
	 */
	public void setTipoProcesso(TipoProcesso tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}

	/**
	 * Retorna o valor do objeto tipoProcesso.
	 * 
	 * @return TipoProcesso
	 */
	public TipoProcesso getTipoProcesso() {
		return this.tipoProcesso;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTipoProcessoReferenciaLegal = ["
				+ this.pkTipoProcessoReferenciaLegal + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoProcessoReferenciaLegal> findAll() {
		String order[] = { "" };
		return QueryUtil.<TipoProcessoReferenciaLegal> findAll(
				TipoProcessoReferenciaLegal.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<TipoProcessoReferenciaLegal> findAll(
			Filter filter) {
		return new PageIterator<TipoProcessoReferenciaLegal>(
				TipoProcessoReferenciaLegal.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoProcessoReferenciaLegal
	 */
	public static TipoProcessoReferenciaLegal findByPrimaryKey(Integer pk) {
		return (TipoProcessoReferenciaLegal) QueryUtil.find(
				TipoProcessoReferenciaLegal.class, pk);
	}

}
