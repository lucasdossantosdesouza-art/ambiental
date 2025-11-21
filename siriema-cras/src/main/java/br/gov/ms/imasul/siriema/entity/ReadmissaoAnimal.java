package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Entidade que representa o Manejo de Animais do tipo Readmissão.
 */
@Entity
@Table(name = "f_ReadmissaoAnimal")
@DiscriminatorValue(value = "readm")
public class ReadmissaoAnimal extends ManejoAnimal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
}
		