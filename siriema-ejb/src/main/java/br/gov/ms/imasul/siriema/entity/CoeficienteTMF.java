package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_CoeficienteTMF")
@AttributeOverride(name = "id", column = @Column(name = "pkCoeficienteTMF"))
public class CoeficienteTMF extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Temporal(TemporalType.TIMESTAMP)
	private java.util.Date dataCadastro;
		
	/**
	 * Preço da Pauta Inicial
	 */
	private double precoPautaInicial;
		
	/**
	 * Preço da Pauta Final
	 */
	private double precoPautaFinal;
		
	/**
	 * Percentual da TMF
	 */
	private double percentualTMF;
		
	/**
	 * 
	 */
	public java.util.Date getDataCadastro() {
		return this.dataCadastro;
	}

	/**
	 * 
	 */
	public void setDataCadastro(java.util.Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}
		
	/**
	 * 
	 */
	public double getPrecoPautaInicial() {
		return this.precoPautaInicial;
	}

	/**
	 * 
	 */
	public void setPrecoPautaInicial(double precoPautaInicial) {
		this.precoPautaInicial = precoPautaInicial;
	}
		
	/**
	 * 
	 */
	public double getPrecoPautaFinal() {
		return this.precoPautaFinal;
	}

	/**
	 * 
	 */
	public void setPrecoPautaFinal(double precoPautaFinal) {
		this.precoPautaFinal = precoPautaFinal;
	}
		
	/**
	 * 
	 */
	public double getPercentualTMF() {
		return this.percentualTMF;
	}

	/**
	 * 
	 */
	public void setPercentualTMF(double percentualTMF) {
		this.percentualTMF = percentualTMF;
	}
}
		