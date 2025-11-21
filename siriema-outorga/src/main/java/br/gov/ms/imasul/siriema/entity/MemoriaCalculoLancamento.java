package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.util.NumberUtil;

/**
 * Entidade que representa a memória de cálculo de uma Declaração de Uso do tipo Lancamento.
 */
@Entity
@Table(name = "f_MemoriaCalculoLancamento")
@DiscriminatorValue(value = "mcdhsuplancamento")
public class MemoriaCalculoLancamento extends MemoriaCalculoSuperficial {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double cnat;
		
	/**
	 * 
	 */
	private Double temperatura;
		
	/**
	 * 
	 */
	private Double vazaoDiluicaoDBO;
		
	/**
	 * 
	 */
	private Double vazaoDiluicaoTemperatura;
		
	/**
	 * 
	 */
	private Double vazaoDiluicaoConsiderada;
		
	/**
	 * 
	 */
	private Double comprometimentoIndividual;
	
	/**
	 * 
	 */
	private Double comprometimentoColetivo;
	
	/**
	 * 
	 */
	private Double vazaoMedia;
	
	/**
	 * Entidade que representa que a Memória de Cálculo gerada automaticamente pelo sistema foi reprovada e o técnico preencheu os valores manualmente.
	 */
	@JoinColumn(name = "memoriaCalculoManual_id")
	@ManyToOne(targetEntity = MemoriaCalculoLancamento.class, cascade={CascadeType.PERSIST, CascadeType.MERGE})
	private MemoriaCalculoSuperficial memoriaCalculoManual;
	
	/**
	 * 
	 */
	private Double concentracaoEfluente;
	
	@Transient
	private Double tempoDeslocamento;
	
	@Transient
	private Double coeficienteDesoxigenacao;
	
	@Transient
	private Double concentracaoDBO;
	
	@Transient
	private Double coeficienteDiluicao;
	
	@Transient
	private Double vazaoIndisponivel;
	
	@Transient
	private Double vazaoIndisponivelTotal;
	
	public MemoriaCalculoLancamento() {
		this.cnat = 1D;
	}
	
	public MemoriaCalculoLancamento(Double comprometimentoIndividual2,
			MetodologiaCalculo metodologiaCalculo, String consideracoes,
			String planilhaCalculo, Double vazaoReferencia, Double cnat,
			Double areaDrenagem, Double vazaoDiluicaoDBO, 
			Double vazaoDiluicaoTemperatura) {
		this();
		this.comprometimentoIndividual = comprometimentoIndividual2;
		this.setMetodologiaCalculo(metodologiaCalculo);
		this.setConsideracoes(consideracoes);
		this.setPlanilhaCalculo(planilhaCalculo);
		this.setVazaoReferencia(vazaoReferencia);
		this.cnat = cnat;
		this.setAreaDrenagem(areaDrenagem);
		this.vazaoDiluicaoDBO = vazaoDiluicaoDBO;
		this.vazaoDiluicaoTemperatura = vazaoDiluicaoTemperatura;
		setVazaoDiluicaoConsiderada(vazaoDiluicaoDBO, vazaoDiluicaoTemperatura);
	}

	public MemoriaCalculoLancamento(PessoaFisica tecnico) {
		this();
		setDataCriacao(new Date());
		setTecnico(tecnico);
	}

	/**
	 * 
	 */
	public Double getCnat() {
		return this.cnat;
	}

	/**
	 * 
	 */
	public void setCnat(Double cnat) {
		this.cnat = cnat;
	}
		
	/**
	 * 
	 */
	public Double getTemperatura() {
		return this.temperatura;
	}

	/**
	 * 
	 */
	public void setTemperatura(Double temperatura) {
		this.temperatura = temperatura;
	}
		
	/**
	 * 
	 */
	public Double getVazaoDiluicaoDBO() {
		return this.vazaoDiluicaoDBO;
	}

	/**
	 * 
	 */
	public void setVazaoDiluicaoDBO(Double vazaoDiluicaoDBO) {
		this.vazaoDiluicaoDBO = vazaoDiluicaoDBO;
	}
		
	/**
	 * 
	 */
	public Double getVazaoDiluicaoTemperatura() {
		return this.vazaoDiluicaoTemperatura;
	}

	/**
	 * 
	 */
	public void setVazaoDiluicaoTemperatura(Double vazaoDiluicaoTemperatura) {
		this.vazaoDiluicaoTemperatura = vazaoDiluicaoTemperatura;
	}
		
	/**
	 * 
	 */
	public Double getVazaoDiluicaoConsiderada() {
		return this.vazaoDiluicaoConsiderada;
	}

	/**
	 * 
	 */
	public void setVazaoDiluicaoConsiderada(Double vazaoDiluicaoConsiderada) {
		this.vazaoDiluicaoConsiderada = vazaoDiluicaoConsiderada;
	}
		
	/**
	 * 
	 */
	public Double getComprometimentoIndividual() {
		return this.comprometimentoIndividual;
	}

	/**
	 * 
	 */
	public void setComprometimentoIndividual(Double comprometimentoIndividual) {
		this.comprometimentoIndividual = comprometimentoIndividual;
	}

	public void setVazaoDiluicaoConsiderada(Double v1, Double v2) {
		v1 = NumberUtil.getDoubleOrZero(v1);
		v2 = NumberUtil.getDoubleOrZero(v2);
		setVazaoDiluicaoConsiderada(v1 > v2 ? v1 : v2);
	}

	public Double getTempoDeslocamento() {
		return tempoDeslocamento;
	}

	public void setTempoDeslocamento(Double tempoDeslocamento) {
		this.tempoDeslocamento = tempoDeslocamento;
	}

	public Double getCoeficienteDesoxigenacao() {
		return coeficienteDesoxigenacao;
	}

	public void setCoeficienteDesoxigenacao(Double coeficienteDesoxigenacao) {
		this.coeficienteDesoxigenacao = coeficienteDesoxigenacao;
	}

	public Double getConcentracaoDBO() {
		return concentracaoDBO;
	}

	public void setConcentracaoDBO(Double concentracaoDBO) {
		this.concentracaoDBO = concentracaoDBO;
	}

	public Double getVazaoMedia() {
		return vazaoMedia;
	}

	public void setVazaoMedia(Double vazaoMedia) {
		this.vazaoMedia = vazaoMedia;
	}

	public Double getCoeficienteDiluicao() {
		return coeficienteDiluicao;
	}

	public void setCoeficienteDiluicao(Double coeficienteDiluicao) {
		this.coeficienteDiluicao = coeficienteDiluicao;
	}

	public Double getVazaoIndisponivel() {
		return vazaoIndisponivel;
	}

	public void setVazaoIndisponivel(Double vazaoIndisponivel) {
		this.vazaoIndisponivel = vazaoIndisponivel;
	}

	public Double getComprometimentoColetivo() {
		return comprometimentoColetivo;
	}

	public void setComprometimentoColetivo(Double comprometimentoColetivo) {
		this.comprometimentoColetivo = comprometimentoColetivo;
	}

	public Double getConcentracaoEfluente() {
		return concentracaoEfluente;
	}

	public void setConcentracaoEfluente(Double concentracaoEfluente) {
		this.concentracaoEfluente = concentracaoEfluente;
	}

	public Double getVazaoIndisponivelTotal() {
		return vazaoIndisponivelTotal;
	}

	public void setVazaoIndisponivelTotal(Double vazaoIndisponivelTotal) {
		this.vazaoIndisponivelTotal = vazaoIndisponivelTotal;
	}
	
	public MemoriaCalculoLancamento getNewInstance() {
		return new MemoriaCalculoLancamento();
	}

	public MemoriaCalculoSuperficial getMemoriaCalculoManual() {
		return memoriaCalculoManual;
	}

	public void setMemoriaCalculoManual(MemoriaCalculoSuperficial memoriaCalculoManual) {
		this.memoriaCalculoManual = memoriaCalculoManual;
	}
}
		