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
@Table(name = "f_tcp")
@AttributeOverride(name = "id", column = @Column(name = "pkTcp"))
public class Tcp extends BaseEntity implements IBlocoDetalhamento {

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
	private Double areaPosse;
		
	/**
	 * 
	 */
	private String uc;
		
	/**
	 * 
	 */
	private String ucMatricula;
		
	/**
	 * 
	 */
	private String ucFolha;
		
	/**
	 * 
	 */
	private String ucLivro;
		
	/**
	 * 
	 */
	private String ucComarca;
		
	/**
	 * 
	 */
	private Integer distanciaImasul;
		
	/**
	 * 
	 */
	private String tipoPosse;
		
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
	public Double getAreaPosse() {
		return this.areaPosse;
	}

	/**
	 * 
	 */
	public void setAreaPosse(Double areaPosse) {
		this.areaPosse = areaPosse;
	}
		
	/**
	 * 
	 */
	public String getUc() {
		return this.uc;
	}

	/**
	 * 
	 */
	public void setUc(String uc) {
		this.uc = uc;
	}
		
	/**
	 * 
	 */
	public String getUcMatricula() {
		return this.ucMatricula;
	}

	/**
	 * 
	 */
	public void setUcMatricula(String ucMatricula) {
		this.ucMatricula = ucMatricula;
	}
		
	/**
	 * 
	 */
	public String getUcFolha() {
		return this.ucFolha;
	}

	/**
	 * 
	 */
	public void setUcFolha(String ucFolha) {
		this.ucFolha = ucFolha;
	}
		
	/**
	 * 
	 */
	public String getUcLivro() {
		return this.ucLivro;
	}

	/**
	 * 
	 */
	public void setUcLivro(String ucLivro) {
		this.ucLivro = ucLivro;
	}
		
	/**
	 * 
	 */
	public String getUcComarca() {
		return this.ucComarca;
	}

	/**
	 * 
	 */
	public void setUcComarca(String ucComarca) {
		this.ucComarca = ucComarca;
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
	public String getTipoPosse() {
		return this.tipoPosse;
	}

	/**
	 * 
	 */
	public void setTipoPosse(String tipoPosse) {
		this.tipoPosse = tipoPosse;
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
		