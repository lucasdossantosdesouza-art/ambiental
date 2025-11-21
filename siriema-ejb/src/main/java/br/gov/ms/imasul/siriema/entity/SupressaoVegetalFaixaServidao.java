package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_supressaoVegetalFaixaServidao")
@AttributeOverride(name = "id", column = @Column(name = "pkSupressaoVegetalFaixaServidao"))
@NamedQuery( name = "SupressaoVegetalFaixaServidao.findByProcesso", query = "Select sv From SupressaoVegetalFaixaServidao sv Where sv.processo.id = :pkProcesso" )
public class SupressaoVegetalFaixaServidao extends BaseEntity implements IBlocoDetalhamento{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double areaAutorizada;
		
	/**
	 * 
	 */
	private Integer ucZonaAmortecimento;
		
	/**
	 * 
	 */
	private String latPI;
		
	/**
	 * 
	 */
	private String longPI;
		
	/**
	 * 
	 */
	private String latPF;
		
	/**
	 * 
	 */
	private String longPF;
		
	/**
	 * 
	 */
	private String descricaoAtividade;
		
	/**
	 * 
	 */
	private String informacaoComplementar;
		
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
	public Integer getUcZonaAmortecimento() {
		return this.ucZonaAmortecimento;
	}

	/**
	 * 
	 */
	public void setUcZonaAmortecimento(Integer ucZonaAmortecimento) {
		this.ucZonaAmortecimento = ucZonaAmortecimento;
	}
		
	/**
	 * 
	 */
	public String getLatPI() {
		return this.latPI;
	}

	/**
	 * 
	 */
	public void setLatPI(String latPI) {
		this.latPI = latPI;
	}
		
	/**
	 * 
	 */
	public String getLongPI() {
		return this.longPI;
	}

	/**
	 * 
	 */
	public void setLongPI(String longPI) {
		this.longPI = longPI;
	}
		
	/**
	 * 
	 */
	public String getLatPF() {
		return this.latPF;
	}

	/**
	 * 
	 */
	public void setLatPF(String latPF) {
		this.latPF = latPF;
	}
		
	/**
	 * 
	 */
	public String getLongPF() {
		return this.longPF;
	}

	/**
	 * 
	 */
	public void setLongPF(String longPF) {
		this.longPF = longPF;
	}
		
	/**
	 * 
	 */
	public String getDescricaoAtividade() {
		return this.descricaoAtividade;
	}

	/**
	 * 
	 */
	public void setDescricaoAtividade(String descricaoAtividade) {
		this.descricaoAtividade = descricaoAtividade;
	}
		
	/**
	 * 
	 */
	public String getInformacaoComplementar() {
		return this.informacaoComplementar;
	}

	/**
	 * 
	 */
	public void setInformacaoComplementar(String informacaoComplementar) {
		this.informacaoComplementar = informacaoComplementar;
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
	@OneToMany(mappedBy = "supressaoVegetalFaixaServidao", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<SupressaoVegetalFaixaServidaoDestinoMaterial> supressaoVegetalFaixaServidaoDestinoMateriais = new ArrayList<SupressaoVegetalFaixaServidaoDestinoMaterial>();
	
	/**
	 * 
	 */
	public List<SupressaoVegetalFaixaServidaoDestinoMaterial> getSupressaoVegetalFaixaServidaoDestinoMateriais() {
		return supressaoVegetalFaixaServidaoDestinoMateriais;
	}
	
	public void setSupressaoVegetalFaixaServidaoDestinoMateriais(
			List<SupressaoVegetalFaixaServidaoDestinoMaterial> supressaoVegetalFaixaServidaoDestinoMateriais) {
		this.supressaoVegetalFaixaServidaoDestinoMateriais = supressaoVegetalFaixaServidaoDestinoMateriais;
	}

	public Long getNumeroArt() {
		return numeroArt;
	}

	public void setNumeroArt(Long numeroArt) {
		this.numeroArt = numeroArt;
	}
}
		