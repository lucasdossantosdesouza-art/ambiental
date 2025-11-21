package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * Entidade que representa o Manejo de Animais do tipo Troca de Recinto.
 */
@Entity
@Table(name = "f_TrocaRecintoAnimal")
@DiscriminatorValue(value = "troca")
public class TrocaRecintoAnimal extends ManejoAnimal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Recinto de destino dos Animais.
	 */
	@JoinColumn(name = "recintoDestino_id")
	@ManyToOne(targetEntity = RecintoAnimal.class)
	private RecintoAnimal recintoDestino;
				
	/**
	 * 
	 */
	public RecintoAnimal getRecintoDestino() {
		return this.recintoDestino;
	}

	/**
	 * 
	 */
	public void setRecintoDestino(RecintoAnimal recintoDestino) {
		this.recintoDestino = recintoDestino;
	}
					
}
		