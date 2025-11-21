package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Entidade que representa o Manejo de Animais do tipo Óbito.
 */
@Entity
@Table(name = "f_Obito")
@DiscriminatorValue(value = "obito")
public class Obito extends ManejoAnimal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	

	
}
		