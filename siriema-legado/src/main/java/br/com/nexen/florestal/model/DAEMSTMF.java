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

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Classe responsável por registrar a impressão de DAEMS, para posterior
 * confirmação do pagamento
 * 
 * @author abrito
 * 
 */
@Entity
@Table(name = "f_DAEMSTMF")
@NamedQueries ({
	@NamedQuery(name = "findAllDEMSTMFByTMF", query = "Select d From DAEMSTMF d" +
		" Where d.tmf.pkTMF = :fkTMF"),
	
	@NamedQuery(name = "findDAEMSTMFByNumeroDAEMS", query = "Select d From DAEMSTMF d" +
			" Where d.numeroDAEMS like concat(concat('%',:numeroDAEMS),'%') "),

	@NamedQuery(name = "findAllDAEMSTMFByPkTMFAndNumeroDAEMS", query = "Select d From DAEMSTMF d " +
			" Where d.numeroDAEMS not like concat(concat('%',:numeroDAEMS),'%') and d.tmf.pkTMF = :pkTMF")
			
})

public class DAEMSTMF  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 358021618536885431L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkDAEMSTMF;

	@ManyToOne(targetEntity = TMF.class)
	@JoinColumn(name = "fkTMF")
	private TMF tmf;

	private String numeroDAEMS;

	public String getNumeroDAEMS() {
		return numeroDAEMS;
	}

	public void setNumeroDAEMS(String numeroDAEMS) {
		this.numeroDAEMS = numeroDAEMS;
	}

	public Integer getPkDAEMSTMF() {
		return pkDAEMSTMF;
	}

	public void setPkDAEMSTMF(Integer pkDAEMSTMF) {
		this.pkDAEMSTMF = pkDAEMSTMF;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkDAEMSTMF = [" + this.pkDAEMSTMF + "], numeroDAEMS = [ "
				+ this.numeroDAEMS + " ]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */

	public static Iterator<DAEMSTMF> findAll() {
		String order[] = { "fkTMF" };
		return QueryUtil.<DAEMSTMF> findAll(DAEMSTMF.class, order)
				.listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return DAEMSTMF
	 */

	public static DAEMSTMF findByPrimaryKey(Integer pk) {
		return QueryUtil.find(DAEMSTMF.class, pk);
	}

	/**
	 * Retorna todos os objetos dessa classe que contenha a fkTMF.
	 * 
	 * @param fkTMF
	 *            Integer.
	 * @return Iterator
	 */

	public static Iterator<DAEMSTMF> findByTMF(Integer fkTMF) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkTMF", fkTMF);
		return QueryUtil.<DAEMSTMF> getResultListFromNamedQuery(
				"findAllDEMSTMFByTMF", criteria).listIterator();
	}

	public TMF getTmf() {
		return tmf;
	}

	public void setTmf(TMF tmf) {
		this.tmf = tmf;
	}

	public static PageIterator<DAEMSTMF> findAll(Filter filter) {
		return new PageIterator<DAEMSTMF>(DAEMSTMF.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pelo numeroDAEMS.
	 * 
	 * @param String numeroDAEMS
	 *            
	 * @return DAEMSTMF
	 */
	public static DAEMSTMF findDAEMSTMFByNumeroDAEMS(String numeroDAEMS) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("numeroDAEMS", numeroDAEMS);
		return QueryUtil.getSingleResultFromNamedQuery("findDAEMSTMFByNumeroDAEMS", map);
	}
	
	/**
	 * Retorna os objetos desta classe pelo numeroDAEMS.
	 * 
	 * @param String numeroDAEMS
	 *            
	 * @return DAEMSTMF
	 */
	public static Iterator<DAEMSTMF> findAllDAEMSTMFByPkTMFAndNumeroDAEMS(Integer pkTMF, String numeroDAEMS) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkTMF", pkTMF);
		map.put("numeroDAEMS", numeroDAEMS);
		return QueryUtil.<DAEMSTMF>getResultListFromNamedQuery("findAllDAEMSTMFByPkTMFAndNumeroDAEMS", map).listIterator();
	}
}
