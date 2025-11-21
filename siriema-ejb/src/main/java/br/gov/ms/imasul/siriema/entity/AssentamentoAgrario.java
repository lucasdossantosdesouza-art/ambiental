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
@Table(name = "f_assentamentoAgrario")
@AttributeOverride(name = "id", column = @Column(name = "pkAssentamentoAgrario"))
public class AssentamentoAgrario extends BaseEntity implements IBlocoDetalhamento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Integer numeroFamilia;
		
	/**
	 * 
	 */
	private String projetoAssentamento;
		
	/**
	 * 
	 */
	private Integer distanciaImasul;
		
	/**
	 * 
	 */
	private Double areaRemanescente;
		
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
	public Integer getNumeroFamilia() {
		return this.numeroFamilia;
	}

	/**
	 * 
	 */
	public void setNumeroFamilia(Integer numeroFamilia) {
		this.numeroFamilia = numeroFamilia;
	}
		
	/**
	 * 
	 */
	public String getProjetoAssentamento() {
		return this.projetoAssentamento;
	}

	/**
	 * 
	 */
	public void setProjetoAssentamento(String projetoAssentamento) {
		this.projetoAssentamento = projetoAssentamento;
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
	public Double getAreaRemanescente() {
		return this.areaRemanescente;
	}

	/**
	 * 
	 */
	public void setAreaRemanescente(Double areaRemanescente) {
		this.areaRemanescente = areaRemanescente;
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
		