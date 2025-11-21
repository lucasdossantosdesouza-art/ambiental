package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.ArrayList;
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
 * Title: Model de representação da entidade TipoProcessoTipoEmpreendimento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre um tipo de processo e seus tipos de empreendimento.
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
 * @see TipoProcesso
 * @see TipoEmpreendimento
 */
@NamedQueries( {
		@NamedQuery( name = "TipoProcessoTipoEmpreendimento.getBlocoDetalhamento", query = "Select tpte From TipoProcessoTipoEmpreendimento tpte "
				+ " Where tpte.pkTipoProcessoTipoEmpreendimento = :fkTipoProcessoTipoEmpreendimento" ),

		@NamedQuery(name = "findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso", query = "Select tpte From TipoProcessoTipoEmpreendimento tpte "
				+ " Where tpte.tipoProcesso.pkTipoProcesso = :fkTipoProcesso"),

		@NamedQuery(name = "TipoProcessoTipoEmpreendimento.findTipoProcessoTipoEmpreendimentoByTipoProcessoTipoEmpreendimento", query = "Select tpte From TipoProcessoTipoEmpreendimento tpte "
						+ " Where tpte.tipoProcesso.pkTipoProcesso = :pkTipoProcesso and tpte.tipoEmpreendimento.pkTipoEmpreendimento = :pkTipoEmpreendimento "),
		
		@NamedQuery(name = "TipoProcessoTipoEmpreendimentoPorTipoEmpreendimento", query = "Select tpte From TipoProcessoTipoEmpreendimento tpte "
			+ " Where tpte.tipoEmpreendimento.pkTipoEmpreendimento = :pkTipoEmpreendimento")})
@Entity
@Table( name = "f_TipoProcessoTipoEmpreendimento" )
public class TipoProcessoTipoEmpreendimento implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 950492089538767657L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkTipoProcessoTipoEmpreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne
	@JoinColumn( name = "fkTipoProcesso" )
	private TipoProcesso tipoProcesso;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne
	@JoinColumn( name = "fkTipoEmpreendimento" )
	private TipoEmpreendimento tipoEmpreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Report.class )
	@JoinColumn( name = "fkReport" )
	private Report report;

	private int prazoValidadeLicenca;

	/**
	 * Retorna o valor do pkTipoProcessoTipoEmpreendimento.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoProcessoTipoEmpreendimento() {
		return this.pkTipoProcessoTipoEmpreendimento;
	}

	/**
	 * Define o valor do atributo pkTipoProcessoTipoEmpreendimento.
	 * 
	 * @param pkTipoProcessoTipoEmpreendimento
	 *            Integer
	 */
	public void setPkTipoProcessoTipoEmpreendimento( Integer pkTipoProcessoTipoEmpreendimento ) {
		this.pkTipoProcessoTipoEmpreendimento = pkTipoProcessoTipoEmpreendimento;
	}

	/**
	 * Define o valor do atributo/objeto tipoProcesso.
	 * 
	 * @param tipoProcesso
	 *            TipoProcesso
	 */
	public void setTipoProcesso( TipoProcesso tipoProcesso ) {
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
	 * Retorna o valor do objeto tipoEmpreendimento.
	 * 
	 * @return TipoEmpreendimento
	 */
	public TipoEmpreendimento getTipoEmpreendimento() {
		return this.tipoEmpreendimento;
	}

	/**
	 * Define o valor do atributo/objeto report.
	 * 
	 * @param report
	 *            Report
	 */
	public void setReport( Report report ) {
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
	 * Retorna o valor do objeto prazoValidadeLicenca.
	 * 
	 * @return int
	 */
	public int getPrazoValidadeLicenca() {
		return prazoValidadeLicenca;
	}

	/**
	 * Define o valor do atributo/objeto prazoValidadeLicenca.
	 * 
	 * @param int
	 *        prazoValidadeLicenca
	 */
	public void setPrazoValidadeLicenca( int prazoValidadeLicenca ) {
		this.prazoValidadeLicenca = prazoValidadeLicenca;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTipoProcessoTipoEmpreendimento = [" + this.pkTipoProcessoTipoEmpreendimento
				+ "], fkTipoProcesso = [" + tipoProcesso.getPkTipoProcesso() + "], fkTipoEmpreendimento = ["
				+ tipoEmpreendimento.getPkTipoEmpreendimento() + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoProcessoTipoEmpreendimento> findAll() {
		String order[] = { "pkTipoProcessoTipoEmpreendimento" };
		return QueryUtil.findAll( TipoProcessoTipoEmpreendimento.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<TipoProcessoTipoEmpreendimento> findAll( Filter filter ) {
		return new PageIterator<TipoProcessoTipoEmpreendimento>( TipoProcessoTipoEmpreendimento.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoProcessoTipoEmpreendimento
	 */
	public static TipoProcessoTipoEmpreendimento findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( TipoProcessoTipoEmpreendimento.class, pk );
	}

	/**
	 * Retorna todos os blocos de detalhamento deste tipo processo tipo
	 * empreendimento em formato de string.
	 * 
	 * @param processosEmpreendimentoDetalhamento
	 * @return String
	 */
	public String getBlocosDetalhamento( List<ProcessoEmpreendimentoDetalhamento> processosEmpreendimentoDetalhamento ) {
		Iterator<ProcessoEmpreendimentoDetalhamento> iProcessoEmpreendimentoDetalhamento =
				processosEmpreendimentoDetalhamento.iterator();
		String blocosDetalhamento = "";

		while ( iProcessoEmpreendimentoDetalhamento.hasNext() ) {
			ProcessoEmpreendimentoDetalhamento processoEmpreendimentoDetalhamento =
					iProcessoEmpreendimentoDetalhamento.next();
			if ( processoEmpreendimentoDetalhamento.getTipoProcessoTipoEmpreendimento().getTipoEmpreendimento().getPkTipoEmpreendimento().equals( tipoEmpreendimento.getPkTipoEmpreendimento() ) ) {
				if ( blocosDetalhamento.equals( "" ) ) {
					blocosDetalhamento = processoEmpreendimentoDetalhamento.getBlocoDetalhamento().getNome();
				} else {
					blocosDetalhamento =
							blocosDetalhamento + ", "
									+ processoEmpreendimentoDetalhamento.getBlocoDetalhamento().getNome();
				}
			}
		}
		return blocosDetalhamento;
	}

	/**
	 * Retorna todos os blocos de detalhamento deste tipo processo tipo
	 * empreendimento
	 * 
	 * @return Iterator
	 */
	public Iterator<BlocoDetalhamento> getBlocosDetalhamento() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "fkTipoProcessoTipoEmpreendimento", this.pkTipoProcessoTipoEmpreendimento );
		Iterator<ProcessoEmpreendimentoDetalhamento> iProcessoEmpreendimentoDetalhamento =
				QueryUtil.<ProcessoEmpreendimentoDetalhamento> getResultListFromNamedQuery( "TipoProcessoTipoEmpreendimento.getBlocoDetalhamento", map ).listIterator();
		List<BlocoDetalhamento> blocosDetalhamento = new ArrayList<BlocoDetalhamento>();
		while ( iProcessoEmpreendimentoDetalhamento.hasNext() ) {
			ProcessoEmpreendimentoDetalhamento processoEmpreendimentoDetalhamento =
					(ProcessoEmpreendimentoDetalhamento) iProcessoEmpreendimentoDetalhamento.next();
			blocosDetalhamento.add( processoEmpreendimentoDetalhamento.getBlocoDetalhamento() );
		}
		return blocosDetalhamento.iterator();
	}

	public void setTipoEmpreendimento( TipoEmpreendimento tipoEmpreendimento ) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}

	/**
	 * Retorna os TipoProcessoTipoEmpreendimento pela fkTipoProcesso
	 * 
	 * @param fkTipoProcesso
	 * @return Iterator<TipoProcessoTipoEmpreendimento>
	 */
	public static Iterator<TipoProcessoTipoEmpreendimento> findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso( Integer fkTipoProcesso ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "fkTipoProcesso", fkTipoProcesso );
		return QueryUtil.<TipoProcessoTipoEmpreendimento> getResultListFromNamedQuery( "findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso", map ).listIterator();
	}

	/**
	 * Retorna os TipoProcessoTipoEmpreendimento pela fkTipoProcesso
	 * 
	 * @param fkTipoProcesso
	 * @return Iterator<TipoProcessoTipoEmpreendimento>
	 */
	public static Iterator<TipoProcessoTipoEmpreendimento> findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso( Integer fkTipoProcesso, EntityManager em ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "fkTipoProcesso", fkTipoProcesso );
		return QueryUtil.<TipoProcessoTipoEmpreendimento> getResultListFromNamedQuery( "findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso", map, em ).listIterator();
	}
	
	
	public static List<TipoProcessoTipoEmpreendimento> findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso( TipoProcesso tipoProcesso) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "fkTipoProcesso", tipoProcesso.getPkTipoProcesso() );
		return QueryUtil.<TipoProcessoTipoEmpreendimento> getResultListFromNamedQuery( "findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso", map);
	}

	public static List<TipoProcessoTipoEmpreendimento> findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso( TipoProcesso tipoProcesso, EntityManager em ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "fkTipoProcesso", tipoProcesso.getPkTipoProcesso() );
		return QueryUtil.<TipoProcessoTipoEmpreendimento> getResultListFromNamedQuery( "findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso", map, em );
	}
	/**
	 * Busca no banco todos os
	 * 
	 * @param pkTipoEmpreendimento
	 *            TipoProcessoTipoEmpreendimento com pkTipoEmpreendimento igual ao passado no parametro
	 * @return
	 * @author jkuhnen
	 */
	public static List<TipoProcessoTipoEmpreendimento> findTipoProcessoTipoEmpreendimentoPorTipoEmpreendimento( Integer pkTipoEmpreendimento ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkTipoEmpreendimento", pkTipoEmpreendimento );
		return QueryUtil.<TipoProcessoTipoEmpreendimento> getResultListFromNamedQuery( "TipoProcessoTipoEmpreendimentoPorTipoEmpreendimento", map );
	}

	public static TipoProcessoTipoEmpreendimento findTipoProcessoTipoEmpreendimentoByTipoProcessoTipoEmpreendimento(TipoProcesso tipoProcesso, TipoEmpreendimento tipoEmpreendimento) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkTipoProcesso", tipoProcesso.getPkTipoProcesso());
		map.put("pkTipoEmpreendimento", tipoEmpreendimento.getPkTipoEmpreendimento());
		
		return QueryUtil.getSingleResultFromNamedQuery("TipoProcessoTipoEmpreendimento.findTipoProcessoTipoEmpreendimentoByTipoProcessoTipoEmpreendimento",map);
	}
	
	public static TipoProcessoTipoEmpreendimento findTipoProcessoTipoEmpreendimentoByProcesso(Processo processo) {
		return findTipoProcessoTipoEmpreendimentoByTipoProcessoTipoEmpreendimento(processo.getTipoProcesso(), processo.getEmpreendimento().getTipoEmpreendimento());
	}
}
