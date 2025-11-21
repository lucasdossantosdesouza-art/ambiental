
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * Entidade que representa a Finalidade de Uso do tipo Estação de Tratamento de Esgoto (ETE).
 */
@Entity
@Table(name = "f_EstacaoTratamentoEsgoto")
@DiscriminatorValue(value = "estac")
public class EstacaoTratamentoEsgoto extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Consumo de litros por habitante por dia.
	 */
	private Double consumo;

	/**
	 * População Atual Atendida.
	 */
	private Double populacaoAtual;

	/**
	 * População Final de Plano.
	 */
	private Double populacaoFinal;

	/**
	 * Vazão do Efluente Bruto Atual.
	 */
	private Double vazaoEfluenteBrutoAtual;

	/**
	 * Vazão do Efluente Bruto Final de Plano.
	 */
	private Double vazaoEfluenteBrutoFinal;

	/**
	 * Unidade de medida referente à Vazão do Efluente Bruto Atual.
	 */
	@JoinColumn(name = "unidadeVazaoAtual_id")
	@ManyToOne(targetEntity = Unidade.class)
	private Unidade unidadeVazaoAtual;
		
	/**
	 * Unidade de medida referente à Vazão do Efluente Bruto Final de Plano.
	 */
	@JoinColumn(name = "unidadeVazaoFinal_id")
	@ManyToOne(targetEntity = Unidade.class)
	private Unidade unidadeVazaoFinal;
	
	/**
	 * Tipo de Tratamento utilizado no Efluente lançado no Ponto de Interferência.
	 */
	@JoinColumn(name = "tipoTratamento_id")
	@ManyToOne(targetEntity = TipoTratamentoEfluente.class)
	private TipoTratamentoEfluente tipoTratamento;
		
	/**
	 * 
	 */
	public Double getConsumo() {
		return this.consumo;
	}

	/**
	 * 
	 */
	public void setConsumo(Double consumo) {
		this.consumo = consumo;
	}

	/**
	 * 
	 */
	public Double getPopulacaoAtual() {
		return this.populacaoAtual;
	}

	/**
	 * 
	 */
	public void setPopulacaoAtual(Double populacaoAtual) {
		this.populacaoAtual = populacaoAtual;
	}

	/**
	 * 
	 */
	public Double getPopulacaoFinal() {
		return this.populacaoFinal;
	}

	/**
	 * 
	 */
	public void setPopulacaoFinal(Double populacaoFinal) {
		this.populacaoFinal = populacaoFinal;
	}

	/**
	 * 
	 */
	public Double getVazaoEfluenteBrutoAtual() {
		return this.vazaoEfluenteBrutoAtual;
	}

	/**
	 * 
	 */
	public void setVazaoEfluenteBrutoAtual(Double vazaoEfluenteBrutoAtual) {
		this.vazaoEfluenteBrutoAtual = vazaoEfluenteBrutoAtual;
	}

	/**
	 * 
	 */
	public Double getVazaoEfluenteBrutoFinal() {
		return this.vazaoEfluenteBrutoFinal;
	}

	/**
	 * 
	 */
	public void setVazaoEfluenteBrutoFinal(Double vazaoEfluenteBrutoFinal) {
		this.vazaoEfluenteBrutoFinal = vazaoEfluenteBrutoFinal;
	}

	/**
	 * 
	 */
	public Unidade getUnidadeVazaoAtual() {
		return this.unidadeVazaoAtual;
	}

	/**
	 * 
	 */
	public void setUnidadeVazaoAtual(Unidade unidadeVazaoAtual) {
		this.unidadeVazaoAtual = unidadeVazaoAtual;
	}
		
	/**
	 * 
	 */
	public Unidade getUnidadeVazaoFinal() {
		return this.unidadeVazaoFinal;
	}

	/**
	 * 
	 */
	public void setUnidadeVazaoFinal(Unidade unidadeVazaoFinal) {
		this.unidadeVazaoFinal = unidadeVazaoFinal;
	}

	public TipoTratamentoEfluente getTipoTratamento() {
		return tipoTratamento;
	}

	public void setTipoTratamento(TipoTratamentoEfluente tipoTratamento) {
		this.tipoTratamento = tipoTratamento;
	}
		
}
	