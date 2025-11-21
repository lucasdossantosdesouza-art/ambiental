package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.AttributeOverride;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_prade")
@AttributeOverride(name = "id", column = @Column(name = "pkPrade"))
public class Prade extends BaseEntity implements IBlocoDetalhamento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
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
					
}
		