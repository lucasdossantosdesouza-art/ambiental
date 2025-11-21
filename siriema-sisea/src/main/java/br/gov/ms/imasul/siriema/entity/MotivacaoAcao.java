
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a Motivação de uma ação de Educação Ambiental
 */
@Entity
@Table(name = "f_MotivacaoAcao")
@Unique(attributes = "nome", message = "Esta Motivação já está cadastrada no sistema.")
public class MotivacaoAcao extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Nome da Motivação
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
