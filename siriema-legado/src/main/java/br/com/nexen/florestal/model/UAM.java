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
 * Title: Model de representação da entidade UAM.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa o indexador para atualização monetária
 * UAM .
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
 */

@Entity
@Table(name = "f_UAM")
@NamedQueries( {
		@NamedQuery(name = "findAllUAMByData", query = "Select u From UAM u Where "
				+ "u.data = :data"),
		@NamedQuery(name = "findUAMByDateAndPkUAM", query = "Select u From UAM u Where "
				+ "u.data = :data and u.pkUAM <> :pkUAM"), })
public class UAM implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2715608926283947956L;

	/**
	 * .
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkUAM;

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
	 * Retorna o valor do pkUAM.
	 * 
	 * @return Integer
	 */
	public Integer getPkUAM() {
		return this.pkUAM;
	}

	/**
	 * Define o valor do atributo pkUAM.
	 * 
	 * @param pkUAM
	 *            Integer
	 */
	public void setPkUAM(Integer pkUAM) {
		this.pkUAM = pkUAM;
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
		return "pkUAM = [" + this.pkUAM + "], data = [" + this.data
				+ "], valor = [" + this.valor + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<UAM> findAll() {
		String order[] = { "data" };
		return QueryUtil.<UAM> findAll(UAM.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<UAM> findAll(Filter filter) {
		return new PageIterator<UAM>(UAM.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return UAM
	 */
	public static UAM findByPrimaryKey(Integer pk) {
		return (UAM) QueryUtil.find(UAM.class, pk);
	}

	public static List<UAM> findByData(Date data) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("data", data);
		return QueryUtil.<UAM> getResultListFromNamedQuery("findAllUAMByData",
				criteria);
	}

	public static List<UAM> findByData(Date data, EntityManager em) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("data", data);
		return QueryUtil.<UAM> getResultListFromNamedQuery("findAllUAMByData",
				criteria,em);
	}
	
	public static Iterator<UAM> findByDate(Date data) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("data", data);
		return QueryUtil.<UAM> getResultListFromNamedQuery("findAllUAMByData",
				criteria).listIterator();
	}

	public static Iterator<UAM> findByDateAndCodigo(Integer pkUAM, Date data) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("data", data);
		criteria.put("pkUAM", pkUAM);
		return QueryUtil.<UAM> getResultListFromNamedQuery(
				"findUAMByDateAndPkUAM", criteria).listIterator();
	}

}
