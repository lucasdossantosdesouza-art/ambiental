package br.gov.ms.imasul.siriema.entity;

import com.vividsolutions.jts.geom.Geometry;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

/**
 * Entidade que representa a memória de cálculo de uma Declaração de Uso Superficial.
 */
@MappedSuperclass
public abstract class MemoriaCalculoSuperficial extends MemoriaCalculoDisponibilidadeHidrica {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Vazão do ponto (q95), valor da vazão em que o ponto se encontra no mapa.
	 */
	private Double vazaoReferenciaNoPonto;
		
	/**
	 *  Valor da área de drenagem em km² multiplicado pela vazão do ponto (q95).
	 */
	private Double vazaoReferencia;
		
	/**
	 * Considerações do tecnico sobre uma disponibilidade Hídrica.
	 */
	private String consideracoes;
		
	/**
	 * Anexo da planilha de cálculo.
	 */
	private String planilhaCalculo;
	
	/**
	 * Anexo do Shape da Área de Drenagem.
	 */
	private String arquivoAreaDrenagem;
	
	/**
	 *  Área de Drenagem em km².
	 */
	private Double areaDrenagem;
	
	/**
	 *  Atributo que indica se a Memória de Calculo foi Reprovada.
	 */
	private Boolean memoriaCalculoReprovada;

	/**
	 *  Soma da Vazão Indisponível de todas as DURHs a montante.
	 */
	private Double vazaoIndisponivel;
		
	private Double somaVazaoIndisponivelMontante;
	
	private Double comprometimentoColetivoQuantitativo;
	
	private Double vazaoRemanescente;
	
	/**
	 * 
	 */
	private Double ceperm;
	
	/**
	 * Projeçãp do Arquivo da Área de Drenagem.
	 */
	@JoinColumn(name = "projecaoArquivoAreaDrenagem_id")
	@ManyToOne(targetEntity = Projecao.class)
	private Projecao projecaoArquivoAreaDrenagem;
		
	/**
	 * Metodologia de Cálculo de uma Disponibilidade Hídrica.
	 */
	@JoinColumn(name = "metodologiaCalculo_id")
	@ManyToOne(targetEntity = MetodologiaCalculo.class)
	private MetodologiaCalculo metodologiaCalculo;
	
	/**
	 * 
	 */
	@OneToMany(mappedBy = "memoriaCalculoSuperficial", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<DeclaracaoUsoImpeditivaCalculoAjusante> declaracaoUsoImpeditivaCalculoAjusantes = new ArrayList<DeclaracaoUsoImpeditivaCalculoAjusante>();
	
	/**
	 * 
	 */

	@Transient
	private Geometry geometry;

	public List<DeclaracaoUsoImpeditivaCalculoAjusante> getDeclaracaoUsoImpeditivaCalculoAjusantes() {
		return declaracaoUsoImpeditivaCalculoAjusantes;
	}	
				
	/**
	 * 
	 */
	public Double getVazaoReferenciaNoPonto() {
		return this.vazaoReferenciaNoPonto;
	}

	/**
	 * 
	 */
	public void setVazaoReferenciaNoPonto(Double vazaoReferenciaNoPonto) {
		this.vazaoReferenciaNoPonto = vazaoReferenciaNoPonto;
	}
		
	/**
	 * 
	 */
	public Double getVazaoReferencia() {
		return this.vazaoReferencia;
	}

	/**
	 * 
	 */
	public void setVazaoReferencia(Double vazaoReferencia) {
		this.vazaoReferencia = vazaoReferencia;
	}
		
	/**
	 * 
	 */
	public String getConsideracoes() {
		return this.consideracoes;
	}

	/**
	 * 
	 */
	public void setConsideracoes(String consideracoes) {
		this.consideracoes = consideracoes;
	}
		
	/**
	 * 
	 */
	public String getPlanilhaCalculo() {
		return this.planilhaCalculo;
	}

	/**
	 * 
	 */
	public void setPlanilhaCalculo(String planilhaCalculo) {
		this.planilhaCalculo = planilhaCalculo;
	}
	
	/**
	 * 
	 */
	public String getArquivoAreaDrenagem() {
		return arquivoAreaDrenagem;
	}
	
	/**
	 * 
	 */
	public void setArquivoAreaDrenagem(String arquivoAreaDrenagem) {
		this.arquivoAreaDrenagem = arquivoAreaDrenagem;
	}
	
	/**
	 * 
	 */
	public Double getAreaDrenagem() {
		return areaDrenagem;
	}

	/**
	 * 
	 */
	public void setAreaDrenagem(Double areaDrenagem) {
		this.areaDrenagem = areaDrenagem;
	}
		
	/**
	 * 
	 */
	public MetodologiaCalculo getMetodologiaCalculo() {
		return this.metodologiaCalculo;
	}

	/**
	 * 
	 */
	public void setMetodologiaCalculo(MetodologiaCalculo metodologiaCalculo) {
		this.metodologiaCalculo = metodologiaCalculo;
	}
	
	/**
	 * 
	 */
	public Projecao getProjecaoArquivoAreaDrenagem() {
		return this.projecaoArquivoAreaDrenagem;
	}

	/**
	 * 
	 */
	public void setProjecaoArquivoAreaDrenagem(Projecao projecaoArquivoAreaDrenagem) {
		this.projecaoArquivoAreaDrenagem = projecaoArquivoAreaDrenagem;
	}

	/**
	 * 
	 */
	public Boolean getMemoriaCalculoReprovada() {
		return memoriaCalculoReprovada;
	}

	/**
	 * 
	 */
	public void setMemoriaCalculoReprovada(Boolean memoriaCalculoReprovada) {
		this.memoriaCalculoReprovada = memoriaCalculoReprovada;
	}

	public Double getVazaoIndisponivel() {
		return vazaoIndisponivel;
	}

	public void setVazaoIndisponivel(Double vazaoIndisponivel) {
		this.vazaoIndisponivel = vazaoIndisponivel;
	}

	public Double getVazaoRemanescente() {
		return vazaoRemanescente;
	}

	public void setVazaoRemanescente(Double vazaoRemanescente) {
		this.vazaoRemanescente = vazaoRemanescente;
	}

	public Double getSomaVazaoIndisponivelMontante() {
		return somaVazaoIndisponivelMontante;
	}

	public void setSomaVazaoIndisponivelMontante(
			Double somaVazaoIndisponivelMontante) {
		this.somaVazaoIndisponivelMontante = somaVazaoIndisponivelMontante;
	}

	public Double getComprometimentoColetivoQuantitativo() {
		return comprometimentoColetivoQuantitativo;
	}

	public void setComprometimentoColetivoQuantitativo(
			Double comprometimentoColetivoQuantitativo) {
		this.comprometimentoColetivoQuantitativo = comprometimentoColetivoQuantitativo;
	}

	public Double getCeperm() {
		return ceperm;
	}

	public void setCeperm(Double ceperm) {
		this.ceperm = ceperm;
	}
	
	public Boolean isReprovada() {
		return this.memoriaCalculoReprovada != null && this.memoriaCalculoReprovada;
	}

	public Geometry getGeometry() {
		return geometry;
	}

	public void setGeometry(Geometry geometry) {
		this.geometry = geometry;
	}
}
		