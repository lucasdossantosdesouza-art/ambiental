package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Entidade que representa o Manejo de Animais do tipo Arrancar Penas.
 */
@Entity
@Table(name = "f_ArrancamentoPenas")
@DiscriminatorValue(value = "arran")
public class ArrancamentoPenas extends ManejoAnimal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
}
		