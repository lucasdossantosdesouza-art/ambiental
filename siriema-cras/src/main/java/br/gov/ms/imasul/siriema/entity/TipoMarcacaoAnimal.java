package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as diversas formas de marcação utilizada no CRAS para identificação dos Animais admitidos.
 */
@Entity
@Table(name = "f_TipoMarcacaoAnimal")
@Unique(attributes = "nome", message = "Já existe um Tipo de Marcação com este nome.")
public class TipoMarcacaoAnimal extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome do Tipo da Marcação.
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
		