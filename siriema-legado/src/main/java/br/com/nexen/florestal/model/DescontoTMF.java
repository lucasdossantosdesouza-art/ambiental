package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade DescontoTMF.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa o desconto dado a uma pessoa para
 * emissão de TMF .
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
 * @see DescontoSolicitadoTMF
 * @see TMF
 */

@Entity
@Table(name = "f_DescontoTMF")
@NamedQueries( {
		@NamedQuery(name = "findAllDescontoTMFByTMF", query = "Select d From DescontoTMF d"
				+ " Where d.tMF.pkTMF = :fkTmf"),

		@NamedQuery(name = "findDescontoTMFByFkDescontoSolicitadoTMF", query = "Select d From DescontoTMF d"
				+ " Where d.descontoSolicitadoTMF.pkDescontoSolicitadoTMF = :fkDescontoSolicitadoTMF"),
		@NamedQuery(name = "findTotalDescontoTMFByFkDescontoSolicitadoTMF", query = "Select SUM(d.valor) From DescontoTMF d"
				+ " Where d.descontoSolicitadoTMF.pkDescontoSolicitadoTMF = :fkDescontoSolicitadoTMF"),
		@NamedQuery(name = "findTotalDescontoTMFByFkDescontoSolicitadoTMFAndTMF", query = "Select SUM(d.valor) From DescontoTMF d"
				+ " Where d.descontoSolicitadoTMF.pkDescontoSolicitadoTMF = :fkDescontoSolicitadoTMF and d.tMF.pkTMF is not null") })
public class DescontoTMF implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3583843630661005492L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkDescontoTMF;

	/**
	 * .
	 */
	private Double valor;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = DescontoSolicitadoTMF.class)
	@JoinColumn(name = "fkDescontoSolicitadoTMF")
	private DescontoSolicitadoTMF descontoSolicitadoTMF;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TMF.class)
	@JoinColumn(name = "fkTMF")
	private TMF tMF;

	/**
	 * Retorna o valor do pkDescontoTMF.
	 * 
	 * @return Integer
	 */
	public Integer getPkDescontoTMF() {
		return this.pkDescontoTMF;
	}

	/**
	 * Define o valor do atributo pkDescontoTMF.
	 * 
	 * @param pkDescontoTMF
	 *            Integer
	 */
	public void setPkDescontoTMF(Integer pkDescontoTMF) {
		this.pkDescontoTMF = pkDescontoTMF;
	}

	/**
	 * Retorna o valor do valor.
	 * 
	 * @return String
	 */
	public Double getValor() {
		return this.valor;
	}

	/**
	 * Define o valor do atributo valor.
	 * 
	 * @param valor
	 *            String
	 */
	public void setValor(Double valor) {
		this.valor = valor;
	}

	/**
	 * Define o valor do atributo/objeto descontoSolicitadoTMF.
	 * 
	 * @param descontoSolicitadoTMF
	 *            DescontoSolicitadoTMF
	 */
	public void setDescontoSolicitadoTMF(
			DescontoSolicitadoTMF descontoSolicitadoTMF) {
		this.descontoSolicitadoTMF = descontoSolicitadoTMF;
	}

	/**
	 * Retorna o valor do objeto descontoSolicitadoTMF.
	 * 
	 * @return DescontoSolicitadoTMF
	 */
	public DescontoSolicitadoTMF getDescontoSolicitadoTMF() {
		return this.descontoSolicitadoTMF;
	}

	/**
	 * Define o valor do atributo/objeto tMF.
	 * 
	 * @param tMF
	 *            TMF
	 */
	public void setTMF(TMF tMF) {
		this.tMF = tMF;
	}

	/**
	 * Retorna o valor do objeto tMF.
	 * 
	 * @return TMF
	 */
	public TMF getTMF() {
		return this.tMF;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkDescontoTMF = [" + this.pkDescontoTMF + "], valor = ["
				+ this.valor + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<DescontoTMF> findAll() {
		String order[] = { "valor" };
		return QueryUtil.findAll(DescontoTMF.class, order).listIterator();
	}

	public static PageIterator<DescontoTMF> findAll(Filter filter) {
		return new PageIterator<DescontoTMF>(DescontoTMF.class, filter);
	}

	/**
	 * Retorna todos os objetos dessa classe que contenha a fkTMF.
	 * 
	 * @param fkTMF
	 *            Integer.
	 * @return Iterator
	 */
	public static DescontoTMF findByPrimaryKey(Integer pk) {
		return QueryUtil.find(DescontoTMF.class, pk);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return DescontoTMF
	 */
	public static List<DescontoTMF> findByTMF(Integer fkTMF) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkTmf", fkTMF);
		return QueryUtil.<DescontoTMF> getResultListFromNamedQuery(
				"findAllDescontoTMFByTMF", criteria);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return DescontoTMF
	 */
	public static List<DescontoTMF> findDescontosTMFByTMF(Integer fkTMF) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkTmf", fkTMF);
		return QueryUtil.<DescontoTMF> getResultListFromNamedQuery(
				"findAllDescontoTMFByTMF", criteria);
	}

	/**
	 * Retorna os DescontoTMF pelo fkDescontoSolicitadoTMF
	 * 
	 * @param fkDescontoSolicitadoTMF
	 * @return, Iterator DescontoTMF
	 */
	public static Double findTotalDescontoTMFByFkDescontoSolicitadoTMF(
			Integer fkDescontoSolicitadoTMF, Integer pkTMF) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkDescontoSolicitadoTMF", fkDescontoSolicitadoTMF);
		if (pkTMF != null) {
			map.put("pkTMF", pkTMF);
			return QueryUtil.<Double> getSingleResultFromNamedQuery(
					"findTotalDescontoTMFByFkDescontoSolicitadoTMFAndTMF", map);
		} else {
			return QueryUtil.<Double> getSingleResultFromNamedQuery(
					"findTotalDescontoTMFByFkDescontoSolicitadoTMF", map);
		}
	}

	/**
	 * Retorna os DescontoTMF pelo fkDescontoSolicitadoTMF
	 * 
	 * @param fkDescontoSolicitadoTMF
	 * @return, Iterator DescontoTMF
	 */
	public static Iterator<DescontoTMF> findDescontoTMFByFkDescontoSolicitadoTMF(
			Integer fkDescontoSolicitadoTMF) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkDescontoSolicitadoTMF", fkDescontoSolicitadoTMF);
		return QueryUtil.<DescontoTMF> getResultListFromNamedQuery(
				"findDescontoTMFByFkDescontoSolicitadoTMF", map).listIterator();
	}
}
