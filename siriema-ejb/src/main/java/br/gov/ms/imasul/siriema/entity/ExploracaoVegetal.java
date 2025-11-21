package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_exploracaoVegetal")
@AttributeOverride(name = "id", column = @Column(name = "pkExploracaoVegetal"))
@NamedQuery( name = "ExploracaoVegetal.findByProcesso", query = "Select ev From ExploracaoVegetal ev Where ev.processo.id = :pkProcesso" )
public class ExploracaoVegetal extends BaseEntity implements IBlocoDetalhamento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double areaRemanescente;
		
	/**
	 * 
	 */
	private Double outrasAreas;
		
	/**
	 * 
	 */
	private String formacaoVegetalAutorizada;
		
	/**
	 * 
	 */
	private Double areaAutorizada;
		
	/**
	 * 
	 */
	private Double volumeTotalAutorizado;
		
	/**
	 * 
	 */
	private Integer distanciaImasul;

	private Long numeroArt;
		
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
	public Double getOutrasAreas() {
		return this.outrasAreas;
	}

	/**
	 * 
	 */
	public void setOutrasAreas(Double outrasAreas) {
		this.outrasAreas = outrasAreas;
	}
		
	/**
	 * 
	 */
	public String getFormacaoVegetalAutorizada() {
		return this.formacaoVegetalAutorizada;
	}

	/**
	 * 
	 */
	public void setFormacaoVegetalAutorizada(String formacaoVegetalAutorizada) {
		this.formacaoVegetalAutorizada = formacaoVegetalAutorizada;
	}
		
	/**
	 * 
	 */
	public Double getAreaAutorizada() {
		return this.areaAutorizada;
	}

	/**
	 * 
	 */
	public void setAreaAutorizada(Double areaAutorizada) {
		this.areaAutorizada = areaAutorizada;
	}
		
	/**
	 * 
	 */
	public Double getVolumeTotalAutorizado() {
		return this.volumeTotalAutorizado;
	}

	/**
	 * 
	 */
	public void setVolumeTotalAutorizado(Double volumeTotalAutorizado) {
		this.volumeTotalAutorizado = volumeTotalAutorizado;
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
					
	/**
	 * 
	 */
	@OneToMany(mappedBy = "exploracaoVegetal", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	public List<ExploracaoVegetalDestinoMaterial> exploracaoVegetalDestinoMateriais = new ArrayList<ExploracaoVegetalDestinoMaterial>();
	
	/**
	 * 
	 */
	public List<ExploracaoVegetalDestinoMaterial> getExploracaoVegetalDestinoMateriais() {
		return exploracaoVegetalDestinoMateriais;
	}

	public void setExploracaoVegetalDestinoMateriais(
			List<ExploracaoVegetalDestinoMaterial> exploracaoVegetalDestinoMateriais) {
		this.exploracaoVegetalDestinoMateriais = exploracaoVegetalDestinoMateriais;
	}

	public Long getNumeroArt() {
		return numeroArt;
	}

	public void setNumeroArt(Long numeroArt) {
		this.numeroArt = numeroArt;
	}
}
		