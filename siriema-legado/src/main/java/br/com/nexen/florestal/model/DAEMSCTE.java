package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade PagamentoCTE.
 * </p>
 * <p>
 * Description: Entidade responsável por registrar a impressão de DAEMS de
 * recolhimento do CTE, para posterior confirmação do pagamento.
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia Calmon
 * @version 1.0
 * 
 */
@Entity
@Table(name = "f_DAEMSCTE")
@NamedQueries ({
	@NamedQuery(name = "findAllDEMSCTEByCTE", query = "Select d From DAEMSCTE d" +
			" Where d.pagamentoCTE.cte.pkCte = :fkCte"),
			
	@NamedQuery(name = "findDAEMSCTEByNumeroDAEMS", query = "Select d From DAEMSCTE d" +
			" Where d.numeroDAEMS = :numeroDAEMS"),
			
	@NamedQuery(name = "findDAEMSCTEByPkPagamentoCTEAndPkDAEMSCTE", query = "Select d From DAEMSCTE d " +
			"Where d.pagamentoCTE.pkPagamentoCTE = :pkPagamentoCTE and d.pkDAEMSCTE <> :pkDAEMSCTE")
		
	
})
public class DAEMSCTE implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2579742731476795784L;

	/**
	 * Chave primária da entidade (artificial – seqüência)
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkDAEMSCTE;

	/**
	 * Representa o numero do documento do DAEMS a ser pago. Ele deve ser
	 * guardado para posterior confirmação do pagamento.
	 */
	private String numeroDAEMS;

	/**
	 * Define o objeto de referencia PagamentoCTE.
	 */
	@ManyToOne(targetEntity = PagamentoCTE.class)
	@JoinColumn(name = "fkPagamentoCTE")
	private PagamentoCTE pagamentoCTE;

	/**
	 * Representa o valor principal do DAEMS do pagamento do CTE.
	 */
	private String valorBase;

	/**
	 * Representa o valor em reais da multa do DAEMS do pagamento do CTE, quando
	 * houver.
	 */
	private String valorMulta;

	/**
	 * Representa o valor em reais dos juros do DAEMS do pagamento do CTE,
	 * quando houver.
	 */
	private String valorJuros;

	/**
	 * Representa o valor em percentual da multa do DAEMS do pagamento do CTE,
	 * quando houver.
	 */
	private String percentualMulta;

	/**
	 * Representa o valor em percentual dos juros do DAEMS do pagamento do CTE,
	 * quando houver.
	 */
	private String percentualJuros;

	public String getPercentualJuros() {
		return percentualJuros;
	}

	public void setPercentualJuros(String percentualJuros) {
		this.percentualJuros = percentualJuros;
	}

	public String getPercentualMulta() {
		return percentualMulta;
	}

	public void setPercentualMulta(String percentualMulta) {
		this.percentualMulta = percentualMulta;
	}

	public String getValorBase() {
		return valorBase;
	}

	public void setValorBase(String valorBase) {
		this.valorBase = valorBase;
	}

	public String getValorJuros() {
		return valorJuros;
	}

	public void setValorJuros(String valorJuros) {
		this.valorJuros = valorJuros;
	}

	public String getValorMulta() {
		return valorMulta;
	}

	public void setValorMulta(String valorMulta) {
		this.valorMulta = valorMulta;
	}

	public PagamentoCTE getPagamentoCTE() {
		return pagamentoCTE;
	}

	public void setPagamentoCTE(PagamentoCTE pagamentoCTE) {
		this.pagamentoCTE = pagamentoCTE;
	}

	public String getNumeroDAEMS() {
		return numeroDAEMS;
	}

	public void setNumeroDAEMS(String numeroDAEMS) {
		this.numeroDAEMS = numeroDAEMS;
	}

	public Integer getPkDAEMSCTE() {
		return pkDAEMSCTE;
	}

	public void setPkDAEMSCTE(Integer pkDAEMSCTE) {
		this.pkDAEMSCTE = pkDAEMSCTE;
	}

	/**
	 * Calcula o valor total do boleto, somando o valor base mais os juros e
	 * multas
	 * 
	 * @return
	 */
	public Double getValorCobrado() {
		return NumberUtil.convertToDouble(this.valorBase)
				+ NumberUtil.convertToDouble(this.valorMulta)
				+ NumberUtil.convertToDouble(this.valorJuros);
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkDAEMSCTE = [" + this.pkDAEMSCTE + "], numeroDAEMS = [ "
				+ this.numeroDAEMS + " ]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */

	public static Iterator<DAEMSCTE> findAll() {
		String order[] = { "cte.pkCte" };
		return QueryUtil.findAll(DAEMSCTE.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return DAEMSCTE
	 */

	public static DAEMSCTE findByPrimaryKey(Integer pk) {
		return QueryUtil.find(DAEMSCTE.class, pk);
	}

	/**
	 * Retorna todos os objetos dessa classe que contenha a fkCTE.
	 * 
	 * @param fkCTE
	 *            Integer
	 * @return Iterator
	 */
	public static Iterator<DAEMSCTE> findByCTE(Integer fkCTE) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkCTE", fkCTE);
		return QueryUtil.<DAEMSCTE> getResultListFromNamedQuery(
				"findAllDEMSCTEByCTE", criteria).listIterator();
	}

	public static PageIterator<DAEMSCTE> findAll(Filter filter) {
		return new PageIterator<DAEMSCTE>(DAEMSCTE.class, filter);
	}
	
	/**
	 * Retorna o objeto desta classe pelo numeroDAEMS.
	 * 
	 * @param String numeroDAEMS.
	 * 
	 * @return DAEMSCTE
	 */
	public static DAEMSCTE findDAEMSCTEByNumeroDAEMS(String numeroDAEMS) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("numeroDAEMS", numeroDAEMS);
		return QueryUtil.getSingleResultFromNamedQuery("findDAEMSCTEByNumeroDAEMS", map);
	}

	/**
	 * Retorna todos os objeto desta classe pela pkPagamentoCTE e pkDAEMSCTE.
	 * 
	 * @param pkPagamentoCTE
	 * @param pkDAEMSCTE
	 * @return DAEMSCTE
	 */
	public static Iterator<DAEMSCTE> findDAEMSCTEByPkPagamentoCTEAndPkDAEMSCTE(Integer pkPagamentoCTE, Integer pkDAEMSCTE) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkPagamentoCTE", pkPagamentoCTE);
		map.put("pkDAEMSCTE", pkDAEMSCTE);
		return QueryUtil.<DAEMSCTE>getResultListFromNamedQuery("findDAEMSCTEByPkPagamentoCTEAndPkDAEMSCTE", map).listIterator();
	}
}
