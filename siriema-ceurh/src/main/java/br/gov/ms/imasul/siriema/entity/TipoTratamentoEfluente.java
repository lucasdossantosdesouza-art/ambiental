
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Tipos de Tratamento utilizados no Efluente lançado no Ponto de Interferência.
 */
@Entity
@Table(name = "f_TipoTratamentoEfluente")
public class TipoTratamentoEfluente extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Tipo de Tratamento utilizado no Efluente.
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
	