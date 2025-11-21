package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Essa entidade representa uma essência florestal. Ex: Eucalípto, Pinho, etc.
 */
@Entity
@Table(name = "f_Essencia")
@AttributeOverride(name = "id", column = @Column(name = "pkEssencia"))
public class Essencia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome da essência
	 */
	private String nome;
		
	/**
	 * Nome científico
	 */
	private String nomeCientifico;
		
	/**
	 * Descrição da essência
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
	public String getNomeCientifico() {
		return this.nomeCientifico;
	}

	/**
	 * 
	 */
	public void setNomeCientifico(String nomeCientifico) {
		this.nomeCientifico = nomeCientifico;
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
		