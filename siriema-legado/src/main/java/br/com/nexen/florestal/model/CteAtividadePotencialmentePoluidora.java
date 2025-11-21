package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade
 * CteAtividadePotencialmentePoluidora.
 * </p>
 * <p>
 * Description: Essa classe representa a associação entre o CTE e suas
 * atividades potencialmente poluidoras. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia Calmon.
 * @version 1.0
 * @see Cte
 * @see AtividadePotencialmentePoluidora
 */
@Entity
@Table(name = "f_CteAtividadePotencialmentePoluidora")
@NamedQuery(name = "findAllCteAtividadePotencialmentePoluidoraByCte", query = "Select capp From CteAtividadePotencialmentePoluidora capp "
		+ "Where capp.cte.pkCte = :pkCte ")
public class CteAtividadePotencialmentePoluidora implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6375721968973686641L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkCteAtividadePotencialmentePoluidora;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Cte.class)
	@JoinColumn(name = "fkCte")
	private Cte cte;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = AtividadePotencialmentePoluidora.class)
	@JoinColumn(name = "fkAtividadePotencialmentePoluidora")
	private AtividadePotencialmentePoluidora atividadePotencialmentePoluidora;

	/**
	 * Data de início da atividade de acordo com os dados do IBAMA
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicioAtividadeDeclaradaIBAMA;

	/**
	 * Data de fim da atividade de acordo com os dados do IBAMA
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataFimAtividadeDeclaradaIBAMA;

	/**
	 * Data de início da vistoria da atividade de acordo com os dados do IBAMA
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicioAtividadeVistoriadaIBAMA;

	/**
	 * Data de fim da vistoria da atividade de acordo com os dados do IBAMA
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataFimAtividadeVistoriadaIBAMA;

	/**
	 * Retorna o valor do pkCteAtividadePotencialmentePoluidora.
	 * 
	 * @return Integer
	 */
	public Integer getPkCteAtividadePotencialmentePoluidora() {
		return this.pkCteAtividadePotencialmentePoluidora;
	}

	/**
	 * Define o valor do atributo pkCteAtividadePotencialmentePoluidora.
	 * 
	 * @param pkCteAtividadePotencialmentePoluidora
	 *            Integer
	 */
	public void setPkCteAtividadePotencialmentePoluidora(
			Integer pkCteAtividadePotencialmentePoluidora) {
		this.pkCteAtividadePotencialmentePoluidora = pkCteAtividadePotencialmentePoluidora;
	}

	/**
	 * Define o valor do atributo/objeto cte.
	 * 
	 * @param cte
	 *            Cte
	 */
	public void setCte(Cte cte) {
		this.cte = cte;
	}

	/**
	 * Retorna o valor do objeto cte.
	 * 
	 * @return Cte
	 */
	public Cte getCte() {
		return this.cte;
	}

	/**
	 * Define o valor do atributo/objeto atividadePotencialmentePoluidora.
	 * 
	 * @param atividadePotencialmentePoluidora
	 *            AtividadePotencialmentePoluidora
	 */
	public void setAtividadePotencialmentePoluidora(
			AtividadePotencialmentePoluidora atividadePotencialmentePoluidora) {
		this.atividadePotencialmentePoluidora = atividadePotencialmentePoluidora;
	}

	/**
	 * Retorna o valor do objeto atividadePotencialmentePoluidora.
	 * 
	 * @return AtividadePotencialmentePoluidora
	 */
	public AtividadePotencialmentePoluidora getAtividadePotencialmentePoluidora() {
		return this.atividadePotencialmentePoluidora;
	}

	/**
	 * Retorna o valor do atributo dataInicioAtividadeVistoriadaIBAMA.
	 * 
	 * @return String
	 */
	public Date getDataInicioAtividadeVistoriadaIBAMA() {
		return dataInicioAtividadeVistoriadaIBAMA;
	}

	/**
	 * Define o valor do atributo dataInicioAtividadeVistoriadaIBAMA.
	 * 
	 * @param dataAtividadeVistoriadaIBAMA
	 *            String
	 */
	public void setDataInicioAtividadeVistoriadaIBAMA(Date dataInicioAtividadeVistoriadaIBAMA) {
		this.dataInicioAtividadeVistoriadaIBAMA = dataInicioAtividadeVistoriadaIBAMA;
	}

	/**
	 * Retorna o valor do atributo dataFimAtividadeVistoriadaIBAMA.
	 * 
	 * @return String
	 */
	public Date getDataFimAtividadeVistoriadaIBAMA() {
		return dataFimAtividadeVistoriadaIBAMA;
	}

	/**
	 * Define o valor do atributo dataFimAtividadeVistoriadaIBAMA.
	 * 
	 * @param dataFimAtividadeVistoriadaIBAMA
	 *            String
	 */
	public void setDataFimAtividadeVistoriadaIBAMA(Date dataFimAtividadeVistoriadaIBAMA) {
		this.dataFimAtividadeVistoriadaIBAMA = dataFimAtividadeVistoriadaIBAMA;
	}

	/**
	 * Retorna o valor do atributo dataFimAtividadeDeclaradaIBAMA.
	 * 
	 * @return String
	 */
	public Date getDataFimAtividadeDeclaradaIBAMA() {
		return dataFimAtividadeDeclaradaIBAMA;
	}

	/**
	 * Define o valor do atributo dataFimAtividadeDeclaradaIBAMA.
	 * 
	 * @param dataFimAtividadeDeclaradaIBAMA
	 *            String
	 */
	public void setDataFimAtividadeDeclaradaIBAMA(Date dataFimAtividadeIBAMA) {
		this.dataFimAtividadeDeclaradaIBAMA = dataFimAtividadeIBAMA;
	}

	/**
	 * Retorna o valor do atributo dataInicioAtividadeDeclaradaIBAMA.
	 * 
	 * @return String
	 */
	public Date getDataInicioAtividadeDeclaradaIBAMA() {
		return dataInicioAtividadeDeclaradaIBAMA;
	}

	/**
	 * Define o valor do atributo dataInicioAtividadeDeclaradaIBAMA.
	 * 
	 * @param dataInicioAtividadeDeclaradaIBAMA
	 *            String
	 */
	public void setDataInicioAtividadeDeclaradaIBAMA(Date dataInicioAtividadeIBAMA) {
		this.dataInicioAtividadeDeclaradaIBAMA = dataInicioAtividadeIBAMA;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkCteAtividadePotencialmentePoluidora = ["
				+ this.pkCteAtividadePotencialmentePoluidora + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CteAtividadePotencialmentePoluidora> findAll() {
		String order[] = { "pkCteAtividadePotencialmentePoluidora" };
		return QueryUtil.findAll(CteAtividadePotencialmentePoluidora.class, order).listIterator();
	}

	public static PageIterator<CteAtividadePotencialmentePoluidora> findAll(Filter filter) {
		Map<String, FilterCriteria> parameters = filter.getParameters();
		FilterCriteria fkCte = parameters.get("fkCte");
		FilterCriteria data = parameters.get("data");
		boolean where = false;

		String qry = "Select cap From CteAtividadePotencialmentePoluidora cap";
		if (data != null) {

			/**
			 * ATIVIDADES QUE INICIARAM ANTES OU NA DA DATA ATUAL E QUE NÃO
			 * POSSUEM DATA FIM *
			 */
			qry = qry + " Where (cap.dataInicioAtividadeDeclaradaIBAMA <= :data"
					+ " And cap.dataFimAtividadeDeclaradaIBAMA is null)";

			/**
			 * ATIVIDADES QUE INICIARAM ANTES OU NA DA DATA ATUAL E QUE POSSUEM
			 * DATA FIM DEPOIS OU NA DATA ATUAL*
			 */
			qry = qry + " Or (cap.dataInicioAtividadeDeclaradaIBAMA <= :data"
					+ " And cap.dataFimAtividadeDeclaradaIBAMA >= :data)";
			where = true;
		}

		if (fkCte != null) {
			if (!where) {
				qry = qry + " Where cap.cte.pkCte = :fkCte ";
			} else {
				qry = qry + " And cap.cte.pkCte = :fkCte ";
			}
		}

		return new PageIterator<CteAtividadePotencialmentePoluidora>(
				CteAtividadePotencialmentePoluidora.class, filter, qry, "cap");
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CteAtividadePotencialmentePoluidora
	 */
	public static CteAtividadePotencialmentePoluidora findByPrimaryKey(Integer pk) {
		return QueryUtil.find(CteAtividadePotencialmentePoluidora.class, pk);
	}

	/**
	 * 
	 * @param pessoa
	 * @return
	 */
	public static List<CteAtividadePotencialmentePoluidora> findByCte(Cte cte) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkCte", cte.getPkCte());
		return QueryUtil.getResultListFromNamedQuery(
				"findAllCteAtividadePotencialmentePoluidoraByCte", map);
	}
}
