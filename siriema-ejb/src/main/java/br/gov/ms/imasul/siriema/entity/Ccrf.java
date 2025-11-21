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
@Table(name = "f_ccrf")
@AttributeOverride(name = "id", column = @Column(name = "pkCcrf"))
public class Ccrf extends BaseEntity implements IBlocoDetalhamento {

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
	private Integer sistemaSilvicultural;
		
	/**
	 * 
	 */
	private Double numeroArvoreHectare;
		
	/**
	 * 
	 */
	private String objetivo;
		
	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicioPlantio;
		
	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataFimPlantio;
		
	/**
	 * 
	 */
	private Integer clone;
		
	/**
	 * 
	 */
	private String procedenciaClone;
		
	/**
	 * 
	 */
	private Integer semente;
		
	/**
	 * 
	 */
	private String procedenciaMelhoramento;
		
	/**
	 * 
	 */
	private Integer desbaste;
		
	/**
	 * 
	 */
	private Double numeroArvoreDesbaste;
		
	/**
	 * 
	 */
	private Double tempoRotacao;
		
	/**
	 * 
	 */
	private String informacaoComplementar;
		
	/**
	 * 
	 */
	private Double numeroArvoreProjeto;
		
	/**
	 * 
	 */
	private Double volumetriaCCRF;
		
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
	public Date getDataInicioPlantio() {
		return this.dataInicioPlantio;
	}

	/**
	 * 
	 */
	public void setDataInicioPlantio(Date dataInicioPlantio) {
		this.dataInicioPlantio = dataInicioPlantio;
	}
		
	/**
	 * 
	 */
	public Date getDataFimPlantio() {
		return this.dataFimPlantio;
	}

	/**
	 * 
	 */
	public void setDataFimPlantio(Date dataFimPlantio) {
		this.dataFimPlantio = dataFimPlantio;
	}
		
	/**
	 * 
	 */
	public Integer getClone() {
		return this.clone;
	}

	/**
	 * 
	 */
	public void setClone(Integer clone) {
		this.clone = clone;
	}
		
	/**
	 * 
	 */
	public String getProcedenciaClone() {
		return this.procedenciaClone;
	}

	/**
	 * 
	 */
	public void setProcedenciaClone(String procedenciaClone) {
		this.procedenciaClone = procedenciaClone;
	}
		
	/**
	 * 
	 */
	public Integer getSemente() {
		return this.semente;
	}

	/**
	 * 
	 */
	public void setSemente(Integer semente) {
		this.semente = semente;
	}
		
	/**
	 * 
	 */
	public String getProcedenciaMelhoramento() {
		return this.procedenciaMelhoramento;
	}

	/**
	 * 
	 */
	public void setProcedenciaMelhoramento(String procedenciaMelhoramento) {
		this.procedenciaMelhoramento = procedenciaMelhoramento;
	}
		
	/**
	 * 
	 */
	public Integer getDesbaste() {
		return this.desbaste;
	}

	/**
	 * 
	 */
	public void setDesbaste(Integer desbaste) {
		this.desbaste = desbaste;
	}
		
	/**
	 * 
	 */
	public Double getNumeroArvoreDesbaste() {
		return this.numeroArvoreDesbaste;
	}

	/**
	 * 
	 */
	public void setNumeroArvoreDesbaste(Double numeroArvoreDesbaste) {
		this.numeroArvoreDesbaste = numeroArvoreDesbaste;
	}
		
	/**
	 * 
	 */
	public Double getTempoRotacao() {
		return this.tempoRotacao;
	}

	/**
	 * 
	 */
	public void setTempoRotacao(Double tempoRotacao) {
		this.tempoRotacao = tempoRotacao;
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
	public Double getNumeroArvoreProjeto() {
		return this.numeroArvoreProjeto;
	}

	/**
	 * 
	 */
	public void setNumeroArvoreProjeto(Double numeroArvoreProjeto) {
		this.numeroArvoreProjeto = numeroArvoreProjeto;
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
					
}
		