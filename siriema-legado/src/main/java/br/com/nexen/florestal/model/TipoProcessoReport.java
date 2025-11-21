package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.model.Report;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TipoProcessoReport.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Entidade que representa a relacao entre um tipo de processo e
 * diversos relatórios .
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
 * @see Report
 * @see TipoProcesso
 */

@Entity
@Table(name = "f_tipoprocessoreport")
@NamedQueries( { @NamedQuery(name = "findAllByTipoProcesso", query = "Select tp From TipoProcessoReport tp " + " Where tp.tipoProcesso.pkTipoProcesso = :fkTipoProcesso ") })
public class TipoProcessoReport {

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkTipoProcessoReport;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Report.class)
	@JoinColumn(name = "fkreport")
	private Report report;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoProcesso.class)
	@JoinColumn(name = "fktipoProcesso")
	private TipoProcesso tipoProcesso;

	/**
	 * Retorna o valor do pkTipoProcessoReport.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoProcessoReport() {
		return this.pkTipoProcessoReport;
	}

	/**
	 * Define o valor do atributo pkTipoProcessoReport.
	 * 
	 * @param pkTipoProcessoReport
	 *            Integer
	 */
	public void setPkTipoProcessoReport(Integer pkTipoProcessoReport) {
		this.pkTipoProcessoReport = pkTipoProcessoReport;
	}

	/**
	 * Define o valor do atributo/objeto report.
	 * 
	 * @param report
	 *            Report
	 */
	public void setReport(Report report) {
		this.report = report;
	}

	/**
	 * Retorna o valor do objeto report.
	 * 
	 * @return Report
	 */
	public Report getReport() {
		return this.report;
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
	@Override
	public String toString() {
		return "pkTipoProcessoReport = [" + this.pkTipoProcessoReport + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoProcessoReport> findAll() {
		String order[] = { "report.name" };
		return QueryUtil.findAll(TipoProcessoReport.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<TipoProcessoReport> findAll(Filter filter) {
		return new PageIterator<TipoProcessoReport>(TipoProcessoReport.class, filter);
	}

	/**
	 * Retorna todos os objetos desta classe por Processo como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<TipoProcessoReport> findAllByProcesso(Filter filter) {
		String qry = "Select tp From TipoProcessoReport tp, Processo p " + " Where tp.tipoProcesso.pkTipoProcesso = p.tipoProcesso.pkTipoProcesso and " + " p.pkProcesso = :fkProcesso ";
		return new PageIterator<TipoProcessoReport>(TipoProcessoReport.class, filter, qry, "tp");
	}

	/**
	 * Retorna todos os objetos desta classe por Tipo Processo como um
	 * PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<TipoProcessoReport> findAllByTipoProcesso(Filter filter) {
		String qry = "Select tp From TipoProcessoReport tp " + " Where tp.tipoProcesso.pkTipoProcesso = :fkTipoProcesso ";

		return new PageIterator<TipoProcessoReport>(TipoProcessoReport.class, filter, qry, "tp");
	}

	/**
	 * Retorna todos os objetos desta classe por pkTipoProcesso como um
	 * PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static List<TipoProcessoReport> findAllByTipoProcesso(Integer pkTipoProcesso) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkTipoProcesso", pkTipoProcesso);
		return QueryUtil.<TipoProcessoReport> getResultListFromNamedQuery("findAllByTipoProcesso", criteria);
	}

	public static List<TipoProcessoReport> findAllByTipoProcesso(Integer pkTipoProcesso, EntityManager em) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkTipoProcesso", pkTipoProcesso);
		return QueryUtil.<TipoProcessoReport> getResultListFromNamedQuery("findAllByTipoProcesso", criteria, em);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoProcessoReport
	 */
	public static TipoProcessoReport findByPrimaryKey(Integer pk) {
		return QueryUtil.find(TipoProcessoReport.class, pk);
	}

}
