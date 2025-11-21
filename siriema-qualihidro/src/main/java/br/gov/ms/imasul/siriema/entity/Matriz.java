package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Matrizes, definidas como os possíveis tipos de
 * materiais sumetidos a Análise laboratorial.
 */
@Entity
@Table(name = "f_Matriz")
@Unique(attributes = "nome", message = "Já existe uma Matriz com o mesmo nome.")
public class Matriz extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome da Matriz.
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
