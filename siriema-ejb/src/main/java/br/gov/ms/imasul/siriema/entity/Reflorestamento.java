package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_reflorestamento")
@AttributeOverride(name = "id", column = @Column(name = "pkReflorestamento"))
public class Reflorestamento extends BaseEntity implements IBlocoDetalhamento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double areaProjetoReflorestamento;
		
	/**
	 * 
	 */
	private Double areaCorte;
		
	/**
	 * 
	 */
	private Integer sistemaSilvicultural;
	
	/**
	 * 
	 */
	private Integer unidadeMedida;
		
	/**
	 * 
	 */
	private Double numeroArvoreHectare;
		
	/**
	 * 
	 */
	private Double numeroArvoreAreaCorte;
		
	/**
	 * 
	 */
	private Double volumeMensurado;
		
	/**
	 * 
	 */
	private Double dapMedio;
		
	/**
	 * 
	 */
	private Double alturaMedia;
		
	/**
	 * 
	 */
	private Integer tipoExploracao;
		
	/**
	 * 
	 */
	private Double porcentagemCorte;
		
	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicioCorte;
		
	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataFimCorte;
		
	/**
	 * 
	 */
	private String informacaoComplementar;
		
	/**
	 * 
	 */
	private Double areaAutorizadaCorte;
		
	/**
	 * 
	 */
	private Double volumetriaCCRF;
		
	/**
	 * 
	 */
	private Double volumetriaCorte;
		
	/**
	 * 
	 */
	private Double areaVegetacaoRemanescente;
		
	/**
	 * 
	 */
	private String numeroInformativoPlantio;
		
	/**
	 * 
	 */
	private Integer distanciaImasul;
		
	/**
	 * 
	 */
	@JoinColumn(name = "fkEssencia")
	@ManyToOne(targetEntity = Essencia.class)
	private Essencia especieFlorestal;
				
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
	public Double getAreaProjetoReflorestamento() {
		return this.areaProjetoReflorestamento;
	}

	/**
	 * 
	 */
	public void setAreaProjetoReflorestamento(Double areaProjetoReflorestamento) {
		this.areaProjetoReflorestamento = areaProjetoReflorestamento;
	}
		
	/**
	 * 
	 */
	public Double getAreaCorte() {
		return this.areaCorte;
	}

	/**
	 * 
	 */
	public void setAreaCorte(Double areaCorte) {
		this.areaCorte = areaCorte;
	}
		
	/**
	 * 
	 */
	public Integer getSistemaSilvicultural() {
		return this.sistemaSilvicultural;
	}

	/**
	 * 
	 */
	public void setSistemaSilvicultural(Integer sistemaSilvicultural) {
		this.sistemaSilvicultural = sistemaSilvicultural;
	}
		
	/**
	 * 
	 */
	public Double getNumeroArvoreHectare() {
		return this.numeroArvoreHectare;
	}

	/**
	 * 
	 */
	public void setNumeroArvoreHectare(Double numeroArvoreHectare) {
		this.numeroArvoreHectare = numeroArvoreHectare;
	}
		
	/**
	 * 
	 */
	public Double getNumeroArvoreAreaCorte() {
		return this.numeroArvoreAreaCorte;
	}

	/**
	 * 
	 */
	public void setNumeroArvoreAreaCorte(Double numeroArvoreAreaCorte) {
		this.numeroArvoreAreaCorte = numeroArvoreAreaCorte;
	}
		
	/**
	 * 
	 */
	public Double getVolumeMensurado() {
		return this.volumeMensurado;
	}

	/**
	 * 
	 */
	public void setVolumeMensurado(Double volumeMensurado) {
		this.volumeMensurado = volumeMensurado;
	}
		
	/**
	 * 
	 */
	public Double getDapMedio() {
		return this.dapMedio;
	}

	/**
	 * 
	 */
	public void setDapMedio(Double dapMedio) {
		this.dapMedio = dapMedio;
	}
		
	/**
	 * 
	 */
	public Double getAlturaMedia() {
		return this.alturaMedia;
	}

	/**
	 * 
	 */
	public void setAlturaMedia(Double alturaMedia) {
		this.alturaMedia = alturaMedia;
	}
		
	/**
	 * 
	 */
	public Integer getTipoExploracao() {
		return this.tipoExploracao;
	}

	/**
	 * 
	 */
	public void setTipoExploracao(Integer tipoExploracao) {
		this.tipoExploracao = tipoExploracao;
	}
		
	/**
	 * 
	 */
	public Double getPorcentagemCorte() {
		return this.porcentagemCorte;
	}

	/**
	 * 
	 */
	public void setPorcentagemCorte(Double porcentagemCorte) {
		this.porcentagemCorte = porcentagemCorte;
	}
		
	/**
	 * 
	 */
	public Date getDataInicioCorte() {
		return this.dataInicioCorte;
	}

	/**
	 * 
	 */
	public void setDataInicioCorte(Date dataInicioCorte) {
		this.dataInicioCorte = dataInicioCorte;
	}
		
	/**
	 * 
	 */
	public Date getDataFimCorte() {
		return this.dataFimCorte;
	}

	/**
	 * 
	 */
	public void setDataFimCorte(Date dataFimCorte) {
		this.dataFimCorte = dataFimCorte;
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
	public Double getAreaAutorizadaCorte() {
		return this.areaAutorizadaCorte;
	}

	/**
	 * 
	 */
	public void setAreaAutorizadaCorte(Double areaAutorizadaCorte) {
		this.areaAutorizadaCorte = areaAutorizadaCorte;
	}
		
	/**
	 * 
	 */
	public Double getVolumetriaCCRF() {
		return this.volumetriaCCRF;
	}

	/**
	 * 
	 */
	public void setVolumetriaCCRF(Double volumetriaCCRF) {
		this.volumetriaCCRF = volumetriaCCRF;
	}
		
	/**
	 * 
	 */
	public Double getVolumetriaCorte() {
		return this.volumetriaCorte;
	}

	/**
	 * 
	 */
	public void setVolumetriaCorte(Double volumetriaCorte) {
		this.volumetriaCorte = volumetriaCorte;
	}
		
	/**
	 * 
	 */
	public Double getAreaVegetacaoRemanescente() {
		return this.areaVegetacaoRemanescente;
	}

	/**
	 * 
	 */
	public void setAreaVegetacaoRemanescente(Double areaVegetacaoRemanescente) {
		this.areaVegetacaoRemanescente = areaVegetacaoRemanescente;
	}
		
	/**
	 * 
	 */
	public String getNumeroInformativoPlantio() {
		return this.numeroInformativoPlantio;
	}

	/**
	 * 
	 */
	public void setNumeroInformativoPlantio(String numeroInformativoPlantio) {
		this.numeroInformativoPlantio = numeroInformativoPlantio;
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
	public Essencia getEspecieFlorestal() {
		return this.especieFlorestal;
	}

	/**
	 * 
	 */
	public void setEspecieFlorestal(Essencia especieFlorestal) {
		this.especieFlorestal = especieFlorestal;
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

	public Integer getUnidadeMedida() {
		return unidadeMedida;
	}

	public void setUnidadeMedida(Integer unidadeMedida) {
		this.unidadeMedida = unidadeMedida;
	}
					
}
		