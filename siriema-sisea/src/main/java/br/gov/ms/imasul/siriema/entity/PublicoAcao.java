
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa o Público Alvo de uma ação de Educação Ambiental
 */
@Entity
@Table(name = "f_PublicoAcao")
@Unique(attributes = "nome", message = "Este Público Alvo já está cadastrado no sistema.")
public class PublicoAcao extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Nome do Publico Alvo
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
