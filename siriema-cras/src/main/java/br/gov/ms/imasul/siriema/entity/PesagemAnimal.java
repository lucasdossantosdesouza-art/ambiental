package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Entidade que representa o Manejo de Animais do tipo Pesagem.
 */
@Entity
@Table(name = "f_PesagemAnimal")
@DiscriminatorValue(value = "pesag")
public class PesagemAnimal extends ManejoAnimal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Peso do Animal.
	 */
	private Double peso;
		
	/**
	 * 
	 */
	public Double getPeso() {
		return this.peso;
	}

	/**
	 * 
	 */
	public void setPeso(Double peso) {
		this.peso = peso;
	}
		
}
		