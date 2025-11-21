
package br.gov.ms.imasul.siriema.entity;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Tipos de Tratamentos realizados nos Animais admitidos.
 */
@Entity
@Table(name = "f_TipoTratamentoAnimal")
@Unique(attributes = "nome", message = "Já existe um Tipo de Tratamento com este nome.")
public class TipoTratamentoAnimal extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome do Tipo da Tratamento.
	 */
	private String nome;
		
	/**
	 * Descrição do Tipo de Tratamento.
	 */
	private String descricao;
		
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
		
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
}
		