
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Combustíveis utilizados pela Termelétrica.
 */
@Entity
@Table(name = "f_Combustivel")
public class Combustivel extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Combustível.
	 */
	private String nome;

	/**
	 * 
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * 
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

}
	