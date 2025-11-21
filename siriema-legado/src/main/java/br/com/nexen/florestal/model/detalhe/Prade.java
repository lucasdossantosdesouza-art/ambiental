package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Prade.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a atividade de PRADA - Projeto para Recuperação de Áreas Degradadas ou Alteradas .
 * </p>
 * <p>
 * Copyright: SGI/Órgão Ambiental - 2011
 * </p>
 * <p>
 * Company: SGI/Imasul
 * </p>
 * 
 * @author Marcelo C. Souza
 * @version 1.0
 * @see Licenca
 * @see Processo
 */

@Entity
@Table( name = "f_prade" )
public class Prade implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkPrade;

	/**
	 * Área do Projeto (ha).
	 */

	private Double areaProjeto;

	/**
	 * Descreve o Objetivo do Projeto.
	 */
	
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String objetivoProjeto;

	/**
	 * Descreve os Métodos e Técnicas a Serem Utilizados no PRADE.
	 */
	
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String descricaoProjeto;

	/**
	 * Descreve a Duração da Execução do PRADE, exemplo: 05 anos; 06 meses...
	 */
	
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String cronogramaExecucao;

	/**
	 * Descreva as Informações Complementares da queima controlada.
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String informacaoComplementar;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Licenca.class )
	@JoinColumn( name = "fklicenca" )
	private Licenca licenca;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkprocesso" )
	private Processo processo;

	/**
	 * Data de Previsão de Início de Execução do Prade
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date previsaoInicio;

	/**
	 * Data de Previsão de Término de Execução do Prade
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date previsaoFim;

	/**
	 * Retorna o valor do pkPrade.
	 * 
	 * @return int
	 */
	public Integer getPkPrade() {
		return this.pkPrade;
	}

	/**
	 * Define o valor do atributo pkPrade.
	 * 
	 * @param pkPrade
	 *            int
	 */
	public void setPkPrade( Integer pkPrade ) {
		this.pkPrade = pkPrade;
	}

	/**
	 * Retorna o valor da areaProjeto.
	 * 
	 * @return double
	 */
	public Double getAreaProjeto() {
		return this.areaProjeto;
	}

	/**
	 * Define o valor do atributo areaProjeto.
	 * 
	 * @param areaProjeto
	 *            double
	 */
	public void setAreaProjeto( Double areaProjeto ) {
		this.areaProjeto = areaProjeto;
	}

	/**
	 * Retorna o valor de cronogramaExecucao.
	 * 
	 * @return java.lang.String
	 */
	public String getCronogramaExecucao() {
		return this.cronogramaExecucao;
	}

	/**
	 * Define o valor do atributo cronogramaExecucao.
	 * 
	 * @param cronogramaExecucao
	 *            java.lang.String
	 */
	public void setCronogramaExecucao( String cronogramaExecucao ) {
		this.cronogramaExecucao = cronogramaExecucao;
	}

	/**
	 * Retorna o valor do objetivoProjeto.
	 * 
	 * @return java.lang.String
	 */
	public java.lang.String getObjetivoProjeto() {
		return this.objetivoProjeto;
	}

	/**
	 * Define o valor do atributo objetivoProjeto.
	 * 
	 * @param objetivoProjeto
	 *            java.lang.String
	 */
	public void setObjetivoProjeto( String objetivoProjeto ) {
		this.objetivoProjeto = objetivoProjeto;
	}

	/**
	 * Retorna o valor de descricaoProjeto.
	 * 
	 * @return java.lang.String
	 */
	public String getDescricaoProjeto() {
		return this.descricaoProjeto;
	}

	/**
	 * Define o valor do atributo descricaoProjeto.
	 * 
	 * @param descricaoProjeto
	 *            java.lang.String
	 */
	public void setDescricaoProjeto( String descricaoProjeto ) {
		this.descricaoProjeto = descricaoProjeto;
	}

	public String getInformacaoComplementar() {
		return informacaoComplementar;
	}

	public void setInformacaoComplementar(String informacaoComplementar) {
		this.informacaoComplementar = informacaoComplementar;
	}

	public Date getPrevisaoInicio() {
		return previsaoInicio;
	}

	public void setPrevisaoInicio(Date previsaoInicio) {
		this.previsaoInicio = previsaoInicio;
	}

	public Date getPrevisaoFim() {
		return previsaoFim;
	}

	public void setPrevisaoFim(Date previsaoFim) {
		this.previsaoFim = previsaoFim;
	}

	/**
	 * Define o valor do atributo/objeto licenca.
	 * 
	 * @param licenca
	 *            Licenca
	 */
	public void setLicenca( Licenca licenca ) {
		this.licenca = licenca;
	}

	/**
	 * Retorna o valor do objeto licenca.
	 * 
	 * @return Licenca
	 */
	public Licenca getLicenca() {
		return this.licenca;
	}

	/**
	 * @return the processo
	 */
	public Processo getProcesso() {
		return processo;
	}

	/**
	 * @param processo
	 *            the processo to set
	 */
	public void setProcesso( Processo processo ) {
		this.processo = processo;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkPrade = [" + this.pkPrade + "], areaProjeto = [" + this.areaProjeto
				+ "], cronogramaExecucao = [" + this.cronogramaExecucao + "], objetivoProjeto = ["
				+ this.objetivoProjeto + "], descricaoProjeto = [" + this.descricaoProjeto + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Prade> findAll() {
		String order[] = { "areaProjeto" };
		return QueryUtil.findAll( Prade.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Prade> findAll( Filter filter ) {
		return new PageIterator<Prade>( Prade.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Prade
	 */
	public static Prade findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Prade.class, pk );
	}

	/**
	 * Retorna o detalhe de Prade de um processo
	 * 
	 * @param processo
	 * @return
	 */
	public static Prade findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new HashMap<String, Object>( 1 );
		map.put( "processo.pkProcesso", processo.getPkProcesso() );
		return QueryUtil.find( Prade.class, map, em );
	}

}
