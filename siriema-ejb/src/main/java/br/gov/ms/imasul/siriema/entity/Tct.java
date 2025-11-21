package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_tct")
@AttributeOverride(name = "id", column = @Column(name = "pkTct"))
public class Tct extends BaseEntity implements IBlocoDetalhamento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double cotas;
		
	/**
	 * 
	 */
	private String tituloDesmembramentoRetificacao;
		
	/**
	 * 
	 */
	private String tipologiaVegetal;
		
	/**
	 * 
	 */
	private Integer regime;
		
	/**
	 * 
	 */
	private Integer validade;
		
	/**
	 * 
	 */
	private String microbaciaImovel;
		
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
	public Double getCotas() {
		return this.cotas;
	}

	/**
	 * 
	 */
	public void setCotas(Double cotas) {
		this.cotas = cotas;
	}
		
	/**
	 * 
	 */
	public String getTituloDesmembramentoRetificacao() {
		return this.tituloDesmembramentoRetificacao;
	}

	/**
	 * 
	 */
	public void setTituloDesmembramentoRetificacao(String tituloDesmembramentoRetificacao) {
		this.tituloDesmembramentoRetificacao = tituloDesmembramentoRetificacao;
	}
		
	/**
	 * 
	 */
	public String getTipologiaVegetal() {
		return this.tipologiaVegetal;
	}

	/**
	 * 
	 */
	public void setTipologiaVegetal(String tipologiaVegetal) {
		this.tipologiaVegetal = tipologiaVegetal;
	}
		
	/**
	 * 
	 */
	public Integer getRegime() {
		return this.regime;
	}

	/**
	 * 
	 */
	public void setRegime(Integer regime) {
		this.regime = regime;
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
	public String getMicrobaciaImovel() {
		return this.microbaciaImovel;
	}

	/**
	 * 
	 */
	public void setMicrobaciaImovel(String microbaciaImovel) {
		this.microbaciaImovel = microbaciaImovel;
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
	@OneToMany(mappedBy = "tct", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	public List<TctImovelBeneficiado> tctImovelBeneficiados = new ArrayList<TctImovelBeneficiado>();
	
	/**
	 * 
	 */
	public List<TctImovelBeneficiado> getTctImovelBeneficiados() {
		return tctImovelBeneficiados;
	}

	public void setTctImovelBeneficiados(
			List<TctImovelBeneficiado> tctImovelBeneficiados) {
		this.tctImovelBeneficiados = tctImovelBeneficiados;
	}
		
}
		