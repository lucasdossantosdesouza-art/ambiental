package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade UFERMS.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa o indexador economico UFERMS, através
 * do qual a taxa TMF é calculada. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Ronaldo Florence
 * @version 1.0
 * @see TMF
 */

@Entity
@Table(name = "f_UFERMS")
@NamedQueries ( {
	@NamedQuery (name="findAllUFERMSByData", query="Select u from UFERMS u WHERE u.data = :data"),
	@NamedQuery (name = "findUFERMSByDateAndPkUFERMS", query = "Select u From UFERMS u Where "
				+ "u.data = :data and u.pkUFERMS <> :pkUFERMS"), })
				
public class UFERMS implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 9155029376677762184L;

	/**
	 * .
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkUFERMS;

	/**
	 * .
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;

	/**
	 * .
	 */
	private Double valor;

	/**
	 * Retorna o valor do pkUFERMS.
	 * 
	 * @return Integer
	 */
	public Integer getPkUFERMS() {
		return this.pkUFERMS;
	}

	/**
	 * Define o valor do atributo pkUFERMS.
	 * 
	 * @param pkUFERMS
	 *            Integer
	 */
	public void setPkUFERMS(Integer pkUFERMS) {
		this.pkUFERMS = pkUFERMS;
	}

	/**
	 * Retorna o valor do data.
	 * 
	 * @return String
	 */
	public Date getData() {
		return this.data;
	}

	/**
	 * Define o valor do atributo data.
	 * 
	 * @param data
	 *            String
	 */
	public void setData(Date data) {
		this.data = data;
	}

	/**
	 * Retorna o valor do valor.
	 * 
	 * @return Float
	 */
	public Double getValor() {
		return this.valor;
	}

	/**
	 * Define o valor do atributo valor.
	 * 
	 * @param valor
	 *            Float
	 */
	public void setValor(Double valor) {
		this.valor = valor;
	}

	/**
	 * Retorna o valor da data Formatado para dd/mm/yyyy.
	 * 
	 * @return String
	 */
	public String getStringDataFormatada() {
		SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy");
		String dataFormatada;
		if (getData() != null) {
			dataFormatada = dfDate.format(data);
		}else{
			dataFormatada = "";
		}
		return dataFormatada;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkUFERMS = [" + this.pkUFERMS + "], data = [" + this.data
				+ "], valor = [" + this.valor + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<UFERMS> findAll() {
		String order[] = { "data" };
		return QueryUtil.<UFERMS> findAll(UFERMS.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<UFERMS> findAll(Filter filter) {
		return new PageIterator<UFERMS>(UFERMS.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return UFERMS
	 */
	public static UFERMS findByPrimaryKey(Integer pk) {
		return (UFERMS) QueryUtil.find(UFERMS.class, pk);
	}

	public static List<UFERMS> findByData(Date data) {	
		Map<String, Object> criteria = new HashMap<String,Object>();
		criteria.put("data", data);
		return QueryUtil.<UFERMS>getResultListFromNamedQuery("findAllUFERMSByData", criteria);
	}

	public static UFERMS findByData(Date data, EntityManager em) {
		Map<String, Object> criteria = new HashMap<String,Object>();
		criteria.put("data", data);
		return QueryUtil.getSingleResultFromNamedQuery("findAllUFERMSByData", criteria);
	}

	public static Iterator<UFERMS> findByDateAndCodigo(Integer pkUFERMS, Date data) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("data", data);
		criteria.put("pkUFERMS", pkUFERMS);
		return QueryUtil.<UFERMS> getResultListFromNamedQuery(
				"findUFERMSByDateAndPkUFERMS", criteria).listIterator();
	}

}
