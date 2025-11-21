package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_aproveitamentoLenhosoAAVencida")
@AttributeOverride(name = "id", column = @Column(name = "pkAproveitamentoLenhosoAAVencida"))
@NamedQuery( name = "AproveitamentoLenhosoAAVencida.findByProcesso", query = "Select sv From AproveitamentoLenhosoAAVencida sv Where sv.processo.id = :pkProcesso" )
public class AproveitamentoLenhosoAAVencida extends BaseEntity implements IBlocoDetalhamento {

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
	private String objetivo;
		
	/**
	 * 
	 */
	private String tipoAproveitamento;
		
	/**
	 * 
	 */
	private String metodoCalculoVolume;
		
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
	public String getObjetivo() {
		return this.objetivo;
	}

	/**
	 * 
	 */
	public void setObjetivo(String objetivo) {
		this.objetivo = objetivo;
	}
		
	/**
	 * 
	 */
	public String getTipoAproveitamento() {
		return this.tipoAproveitamento;
	}

	/**
	 * 
	 */
	public void setTipoAproveitamento(String tipoAproveitamento) {
		this.tipoAproveitamento = tipoAproveitamento;
	}
		
	/**
	 * 
	 */
	public String getMetodoCalculoVolume() {
		return this.metodoCalculoVolume;
	}

	/**
	 * 
	 */
	public void setMetodoCalculoVolume(String metodoCalculoVolume) {
		this.metodoCalculoVolume = metodoCalculoVolume;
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
	@OneToMany(mappedBy = "aproveitamentoLenhosoAAVencida", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	public List<AproveitamentoLenhosoAAVencidaDestinoMaterial> aproveitamentoLenhosoAAVencidaDestinoMateriais = new ArrayList<AproveitamentoLenhosoAAVencidaDestinoMaterial>();
	
	/**
	 * 
	 */
	public List<AproveitamentoLenhosoAAVencidaDestinoMaterial> getAproveitamentoLenhosoAAVencidaDestinoMateriais() {
		return aproveitamentoLenhosoAAVencidaDestinoMateriais;
	}

	public void setAproveitamentoLenhosoAAVencidaDestinoMateriais(
			List<AproveitamentoLenhosoAAVencidaDestinoMaterial> aproveitamentoLenhosoAAVencidaDestinoMateriais) {
		this.aproveitamentoLenhosoAAVencidaDestinoMateriais = aproveitamentoLenhosoAAVencidaDestinoMateriais;
	}

	public Long getNumeroArt() {
		return numeroArt;
	}

	public void setNumeroArt(Long numeroArt) {
		this.numeroArt = numeroArt;
	}
}
		