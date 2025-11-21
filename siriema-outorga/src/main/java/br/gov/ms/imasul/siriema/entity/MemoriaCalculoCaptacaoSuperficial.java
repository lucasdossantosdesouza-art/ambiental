package br.gov.ms.imasul.siriema.entity;

import com.google.gson.annotations.Expose;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 * Entidade que representa a memória de cálculo de uma Declaração de Uso do tipo Captação Superficial.
 */
@Entity
@Table(name = "f_MemoriaCalculoCaptacaoSuperficial")
@DiscriminatorValue(value = "mcdhsupcapsup")
public class MemoriaCalculoCaptacaoSuperficial extends MemoriaCalculoSuperficial {

	public MemoriaCalculoCaptacaoSuperficial() {
		super();
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double vazaoDisponivelIndividual;
		
	/**
	 * 
	 */
	private Double vazaoRequerida;
		
	/**
	 * 
	 */
	private Double comprometimentoIndividual;
	
	/**
	 * Entidade que representa que a Memória de Cálculo gerada automaticamente pelo sistema foi reprovada e o técnico preencheu os valores manualmente.
	 */
	@JoinColumn(name = "memoriaCalculoManual_id")
	@ManyToOne(targetEntity = MemoriaCalculoCaptacaoSuperficial.class)
	private MemoriaCalculoSuperficial memoriaCalculoManual;
	
	/**
	 * 
	 */
	public Double getVazaoDisponivelIndividual() {
		return this.vazaoDisponivelIndividual;
	}

	/**
	 * 
	 */
	public void setVazaoDisponivelIndividual(Double vazaoDisponivelIndividual) {
		this.vazaoDisponivelIndividual = vazaoDisponivelIndividual;
	}
		
	/**
	 * 
	 */
	public Double getVazaoRequerida() {
		return this.vazaoRequerida;
	}

	/**
	 * 
	 */
	public void setVazaoRequerida(Double vazaoRequerida) {
		this.vazaoRequerida = vazaoRequerida;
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

	public MemoriaCalculoSuperficial getMemoriaCalculoManual() {
		return memoriaCalculoManual;
	}

	public void setMemoriaCalculoManual(MemoriaCalculoSuperficial memoriaCalculoManual) {
		this.memoriaCalculoManual = memoriaCalculoManual;
	}	
}
		