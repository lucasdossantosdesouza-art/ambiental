package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Entidade que representa o Manejo de Animais do tipo Outros.
 */
@Entity
@Table(name = "f_OutroTipoManejo")
@DiscriminatorValue(value = "outro")
public class OutroTipoManejo extends ManejoAnimal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
}
		