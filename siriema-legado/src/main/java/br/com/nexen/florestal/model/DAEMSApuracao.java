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
@Table(name = "f_DAEMSApuracao")
@NamedQueries ({
	@NamedQuery(name = "findAllDAEMSApuracaoByApuracao", query = "Select d From DAEMSApuracao d " +
			" Where d.apuracao.pkApuracao = :fkApuracao"),
			
	@NamedQuery(name = "findDAEMSApuracaoByNumeroDAEMS", query = "Select d From DAEMSApuracao d " +
			" Where d.numeroDAEMS = :numeroDAEMS"),
			
	@NamedQuery(name = "findAllDAEMSApuracaoByFkApuracaoAndNumeroDAEMS", query = "Select d From DAEMSApuracao d " +
			" Where d.apuracao.numeroDAEMS <> :numeroDAEMS and d.apuracao.pkApuracao = :fkApuracao"),
			
})

public class DAEMSApuracao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3502697637355004733L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkDAEMSApuracao;

	@ManyToOne(targetEntity = Apuracao.class)
	@JoinColumn(name = "fkApuracao")
	private Apuracao apuracao;

	private String numeroDAEMS;

	public String getNumeroDAEMS() {
		return numeroDAEMS;
	}

	public void setNumeroDAEMS(String numeroDAEMS) {
		this.numeroDAEMS = numeroDAEMS;
	}

	public Integer getPkDAEMSApuracao() {
		return pkDAEMSApuracao;
	}

	public void setPkDAEMSApuracao(Integer pkDAEMSApuracao) {
		this.pkDAEMSApuracao = pkDAEMSApuracao;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkDAEMSApuracao = [" + this.pkDAEMSApuracao
				+ "], numeroApuracao = [ " + this.numeroDAEMS + " ]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */

	public static Iterator<DAEMSApuracao> findAll() {
		String order[] = { "fkApuracao" };
		return QueryUtil.<DAEMSApuracao> findAll(DAEMSApuracao.class, order)
				.listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return DAEMSTMF
	 */

	public static DAEMSApuracao findByPrimaryKey(Integer pk) {
		return QueryUtil.find(DAEMSApuracao.class, pk);
	}

	/**
	 * Retorna todos os objetos dessa classe que contenha a fkTMF.
	 * 
	 * @param fkTMF
	 *            Integer.
	 * @return Iterator
	 */

	public static Iterator<DAEMSApuracao> findByApuracao(Integer fkApuracao) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkApuracao", fkApuracao);
		return QueryUtil.<DAEMSApuracao> getResultListFromNamedQuery(
				"findAllDAEMSApuracaoByApuracao", criteria).listIterator();
	}

	public Apuracao getApuracao() {
		return apuracao;
	}

	public void setApuracao(Apuracao apuracao) {
		this.apuracao = apuracao;
	}

	public static PageIterator<DAEMSApuracao> findAll(Filter filter) {
		return new PageIterator<DAEMSApuracao>(DAEMSApuracao.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pelo numero DAEMS. 
	 * 
	 * @param numeroDAEMS
	 * @return DAEMSApuracao
	 */
	public static DAEMSApuracao findDAEMSApuracaoByNumeroDAEMS(String numeroDAEMS) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("numeroDAEMS", numeroDAEMS);
		return QueryUtil.<DAEMSApuracao>getSingleResultFromNamedQuery("findDAEMSApuracaoByNumeroDAEMS", map);
	}
	
	/**
	 * Retorna todos os objetos dessa classe pela pkApuracao e numeroDAEMS.
	 * 
	 * @param pkApuracao
	 * @param numeroDAEMS
	 * @return
	 */
	public static Iterator<DAEMSApuracao> findAllDAEMSApuracaoByFkApuracaoAndNumeroDAEMS(Integer pkApuracao, String numeroDAEMS) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkApuracao", pkApuracao);
		map.put("numeroDAEMS", numeroDAEMS);
		return QueryUtil.<DAEMSApuracao>getResultListFromNamedQuery("findAllDAEMSApuracaoByFkApuracaoAndNumeroDAEMS", map).listIterator();
	}
	
}
