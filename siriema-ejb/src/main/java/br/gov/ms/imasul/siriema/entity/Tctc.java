package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_tctc")
@AttributeOverride(name = "id", column = @Column(name = "pkTctc"))
public class Tctc extends BaseEntity implements IBlocoDetalhamento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double areaReservaLegal;
		
	/**
	 * 
	 */
	private Double areaInexistenteReservaLegal;
		
	/**
	 * 
	 */
	private String tct;
		
	/**
	 * 
	 */
	private Integer validade;
		
	/**
	 * 
	 */
	private Integer distanciaImasul;
		
	/**
	 * 
	 */
	@JoinColumn(name = "fklicenca")
	@ManyToOne(targetEntity = Licenca.class)
	private Licenca licenca;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkprocesso")
	@ManyToOne(targetEntity = Processo.class)
	private Processo processo;
				
	/**
	 * 
	 */
	public Double getAreaReservaLegal() {
		return this.areaReservaLegal;
	}

	/**
	 * 
	 */
	public void setAreaReservaLegal(Double areaReservaLegal) {
		this.areaReservaLegal = areaReservaLegal;
	}
		
	/**
	 * 
	 */
	public Double getAreaInexistenteReservaLegal() {
		return this.areaInexistenteReservaLegal;
	}

	/**
	 * 
	 */
	public void setAreaInexistenteReservaLegal(Double areaInexistenteReservaLegal) {
		this.areaInexistenteReservaLegal = areaInexistenteReservaLegal;
	}
		
	/**
	 * 
	 */
	public String getTct() {
		return this.tct;
	}

	/**
	 * 
	 */
	public void setTct(String tct) {
		this.tct = tct;
	}
		
	/**
	 * 
	 */
	public Integer getValidade() {
		return this.validade;
	}

	/**
	 * 
	 */
	public void setValidade(Integer validade) {
		this.validade = validade;
	}
		
	/**
	 * 
	 */
	public Integer getDistanciaImasul() {
		return this.distanciaImasul;
	}

	/**
	 * 
	 */
	public void setDistanciaImasul(Integer distanciaImasul) {
		this.distanciaImasul = distanciaImasul;
	}
		
	/**
	 * 
	 */
	public Licenca getLicenca() {
		return this.licenca;
	}

	/**
	 * 
	 */
	public void setLicenca(Licenca licenca) {
		this.licenca = licenca;
	}
					
	/**
	 * 
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	/**
	 * 
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
	}
					
}
		