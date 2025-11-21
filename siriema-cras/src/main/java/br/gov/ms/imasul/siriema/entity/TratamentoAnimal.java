package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * Entidade que representa o Manejo de Animais do tipo Tratamento.
 */
@Entity
@Table(name = "f_TratamentoAnimal")
@DiscriminatorValue(value = "trata")
public class TratamentoAnimal extends ManejoAnimal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Identifica as alterações realizadas na alimentação dos Animais durante o tratamento.
	 */
	private String alimentacao;
		
	/**
	 * Identifica os medicamento aplicados nos Animais durante o tratamento.
	 */
	private String medicamento;
		
	/**
	 * Identifica o Tipo de Tratamento realizado no Animal.
	 */
	@JoinColumn(name = "tipoTratamento_id")
	@ManyToOne(targetEntity = TipoTratamentoAnimal.class)
	private TipoTratamentoAnimal tipoTratamento;
				
	/**
	 * 
	 */
	public String getAlimentacao() {
		return this.alimentacao;
	}

	/**
	 * 
	 */
	public void setAlimentacao(String alimentacao) {
		this.alimentacao = alimentacao;
	}
		
	/**
	 * 
	 */
	public String getMedicamento() {
		return this.medicamento;
	}

	/**
	 * 
	 */
	public void setMedicamento(String medicamento) {
		this.medicamento = medicamento;
	}
		
	/**
	 * 
	 */
	public TipoTratamentoAnimal getTipoTratamento() {
		return this.tipoTratamento;
	}

	/**
	 * 
	 */
	public void setTipoTratamento(TipoTratamentoAnimal tipoTratamento) {
		this.tipoTratamento = tipoTratamento;
	}
					
}
		