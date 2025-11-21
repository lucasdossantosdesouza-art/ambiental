
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Substâncias Minerais extraídas na Mineração.
 */
@Entity
@Table(name = "f_SubstanciaMineral")
public class SubstanciaMineral extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome da Substância Mineral.
	 */
	private String nome;

	private Boolean ativo;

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

	public Boolean getAtivo() {
		return this.ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}
}
	