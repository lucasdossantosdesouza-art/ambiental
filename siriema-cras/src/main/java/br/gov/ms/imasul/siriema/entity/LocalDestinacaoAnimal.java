package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Locais de Destinação que o CRAS utiliza para soltura de Animais.
 */
@Entity
@Table(name = "f_LocalDestinacaoAnimal")
@Unique(attributes = "local", message = "Já existe um Local de Destinação com este nome.")
public class LocalDestinacaoAnimal extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Local de Destinação.
	 */
	private String local;
		
	/**
	 * 
	 */
	public String getLocal() {
		return this.local;
	}

	/**
	 * 
	 */
	public void setLocal(String local) {
		this.local = local;
	}
		
}
		