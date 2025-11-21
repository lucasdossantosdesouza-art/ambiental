package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_aproveitamentoLenhoso")
@AttributeOverride(name = "id", column = @Column(name = "pkAproveitamentoLenhoso"))
@NamedQuery( name = "AproveitamentoLenhoso.findByProcesso", query = "Select sv From AproveitamentoLenhoso sv Where sv.processo.id = :pkProcesso" )
public class AproveitamentoLenhoso extends BaseEntity implements IBlocoDetalhamento {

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
	private Integer origemMaterial;
		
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
	public Integer getOrigemMaterial() {
		return this.origemMaterial;
	}

	/**
	 * 
	 */
	public void setOrigemMaterial(Integer origemMaterial) {
		this.origemMaterial = origemMaterial;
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
	@OneToMany(mappedBy = "aproveitamentoLenhoso", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	public List<AproveitamentoLenhosoDestinoMaterial> aproveitamentoLenhosoDestinoMateriais = new ArrayList<AproveitamentoLenhosoDestinoMaterial>();
	
	/**
	 * 
	 */
	public List<AproveitamentoLenhosoDestinoMaterial> getAproveitamentoLenhosoDestinoMateriais() {
		return aproveitamentoLenhosoDestinoMateriais;
	}

	public void setAproveitamentoLenhosoDestinoMateriais(
			List<AproveitamentoLenhosoDestinoMaterial> aproveitamentoLenhosoDestinoMateriais) {
		this.aproveitamentoLenhosoDestinoMateriais = aproveitamentoLenhosoDestinoMateriais;
	}

	public Long getNumeroArt() {
		return numeroArt;
	}

	public void setNumeroArt(Long numeroArt) {
		this.numeroArt = numeroArt;
	}
}
		