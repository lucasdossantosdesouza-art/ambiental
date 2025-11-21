package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * Entidade que representa a memória de cálculo de uma Declaração de Uso do tipo Barramento.
 */
@Entity
@Table(name = "f_MemoriaCalculoBarramento")
@DiscriminatorValue(value = "mcdhsupbarramento")
public class MemoriaCalculoBarramento extends MemoriaCalculoSuperficial {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public MemoriaCalculoBarramento(
			Double areaDrenagem,
			Double vazaoMediaLongoPeriodo, 
			Double vazaoMediaLongoPeriodoPonto, 
			Double vazaoTrechoReduzido, 
			Double vazaoDefluenteMedia,
			MetodologiaCalculo metodologiaCalculo,
			String consideracoes,
			String planilhaCalculo,
			Double vazaoReferencia,
			Double vazaoReferenciaPonto) {
		super();
		this.vazaoMediaLongoPeriodo = vazaoMediaLongoPeriodo;
		this.vazaoMediaLongoPeriodoPonto = vazaoMediaLongoPeriodoPonto;
		this.vazaoTrechoReduzido = vazaoTrechoReduzido;
		this.vazaoDefluenteMedia = vazaoDefluenteMedia;
		super.setMetodologiaCalculo(metodologiaCalculo);
		super.setConsideracoes(consideracoes);
		super.setPlanilhaCalculo(planilhaCalculo);
		super.setVazaoReferencia(vazaoReferencia);
		super.setVazaoReferenciaNoPonto(vazaoReferenciaPonto);
		super.setAreaDrenagem(areaDrenagem);
	}

	public MemoriaCalculoBarramento() {
		super();
	}

	/**
	 * 
	 */
	private Double vazaoMediaLongoPeriodo;
		
	/**
	 * 
	 */
	private Double vazaoMediaLongoPeriodoPonto;
		
	/**
	 * 
	 */
	private Double vazaoTrechoReduzido;
		
	/**
	 * 
	 */
	private Double vazaoDefluenteMedia;
				
	/**
	 * Entidade que representa que a Memória de Cálculo gerada automaticamente pelo sistema foi reprovada e o técnico preencheu os valores manualmente.
	 */
	@JoinColumn(name = "memoriaCalculoManual_id")
	@ManyToOne(targetEntity = MemoriaCalculoBarramento.class)
	private MemoriaCalculoSuperficial memoriaCalculoManual;
	
	/**
	 * 
	 */
	public Double getVazaoMediaLongoPeriodo() {
		return this.vazaoMediaLongoPeriodo;
	}

	/**
	 * 
	 */
	public void setVazaoMediaLongoPeriodo(Double vazaoMediaLongoPeriodo) {
		this.vazaoMediaLongoPeriodo = vazaoMediaLongoPeriodo;
	}
		
	/**
	 * 
	 */
	public Double getVazaoMediaLongoPeriodoPonto() {
		return this.vazaoMediaLongoPeriodoPonto;
	}

	/**
	 * 
	 */
	public void setVazaoMediaLongoPeriodoPonto(Double vazaoMediaLongoPeriodoPonto) {
		this.vazaoMediaLongoPeriodoPonto = vazaoMediaLongoPeriodoPonto;
	}
		
	/**
	 * 
	 */
	public Double getVazaoTrechoReduzido() {
		return this.vazaoTrechoReduzido;
	}

	/**
	 * 
	 */
	public void setVazaoTrechoReduzido(Double vazaoTrechoReduzido) {
		this.vazaoTrechoReduzido = vazaoTrechoReduzido;
	}
		
	/**
	 * 
	 */
	public Double getVazaoDefluenteMedia() {
		return this.vazaoDefluenteMedia;
	}

	/**
	 * 
	 */
	public void setVazaoDefluenteMedia(Double vazaoDefluenteMedia) {
		this.vazaoDefluenteMedia = vazaoDefluenteMedia;
	}

	public MemoriaCalculoSuperficial getMemoriaCalculoManual() {
		return memoriaCalculoManual;
	}

	public void setMemoriaCalculoManual(MemoriaCalculoSuperficial memoriaCalculoManual) {
		this.memoriaCalculoManual = memoriaCalculoManual;
	}
}
		