
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Temáticas de uma ação de Educação Ambiental
 */
@Entity
@Table(name = "f_TematicaAcao")
@Unique(attributes = "nome", message = "Esta Temática já está cadastrada no sistema.")
public class TematicaAcao extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Nome da Temática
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
