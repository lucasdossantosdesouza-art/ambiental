package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_supressaoVegetal")
@AttributeOverride(name = "id", column = @Column(name = "pkSupressaoVegetal"))
@NamedQuery( name = "SupressaoVegetal.findByProcesso", query = "Select sv From SupressaoVegetal sv Where sv.processo.id = :pkProcesso" )
public class SupressaoVegetal extends BaseEntity implements IBlocoDetalhamento {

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
	private Double areaSapecagem;
		
	/**
	 * 
	 */
	private Double areaSupressaoCincoAnos;
		
	/**
	 * 
	 */
	private Double volumeTotalAutorizado;
		
	/**
	 * 
	 */
	private Integer distanciaImasul;

	private Double areaVegetacaoArborea;

	private Double areaSubstituicaoPastagem;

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
	public Double getAreaSapecagem() {
		return this.areaSapecagem;
	}

	/**
	 * 
	 */
	public void setAreaSapecagem(Double areaSapecagem) {
		this.areaSapecagem = areaSapecagem;
	}
		
	/**
	 * 
	 */
	public Double getAreaSupressaoCincoAnos() {
		return this.areaSupressaoCincoAnos;
	}

	/**
	 * 
	 */
	public void setAreaSupressaoCincoAnos(Double areaSupressaoCincoAnos) {
		this.areaSupressaoCincoAnos = areaSupressaoCincoAnos;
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

	public Double getAreaVegetacaoArborea() {
		return areaVegetacaoArborea;
	}

	public void setAreaVegetacaoArborea(Double areaVegetacaoArborea) {
		this.areaVegetacaoArborea = areaVegetacaoArborea;
	}

	public Double getAreaSubstituicaoPastagem() {
		return areaSubstituicaoPastagem;
	}

	public void setAreaSubstituicaoPastagem(Double areaSubstituicaoPastagem) {
		this.areaSubstituicaoPastagem = areaSubstituicaoPastagem;
	}

	/**
	 * 
	 */
	@OneToMany(mappedBy = "supressaoVegetal", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	public List<SupressaoVegetalDestinoMaterial> supressaoVegetalDestinoMateriais = new ArrayList<SupressaoVegetalDestinoMaterial>();
	
	/**
	 * 
	 */
	public List<SupressaoVegetalDestinoMaterial> getSupressaoVegetalDestinoMateriais() {
		return supressaoVegetalDestinoMateriais;
	}

	public void setSupressaoVegetalDestinoMateriais(
			List<SupressaoVegetalDestinoMaterial> supressaoVegetalDestinoMateriais) {
		this.supressaoVegetalDestinoMateriais = supressaoVegetalDestinoMateriais;
	}

	public Long getNumeroArt() {
		return numeroArt;
	}

	public void setNumeroArt(Long numeroArt) {
		this.numeroArt = numeroArt;
	}
}
		