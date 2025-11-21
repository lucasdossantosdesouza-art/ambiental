package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_TipoOrigem")
@AttributeOverride(name = "id", column = @Column(name = "pkTipoorigem"))
public class TipoOrigem extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome do Tipo de Origem
	 */
	private String nome;
		
	/**
	 * Representa a Sigla do Tipo de Origem
	 */
	private String sigla;
		
	/**
	 * Representa a obrigatoriedade da reposição a partir desse tipo de origem
	 */
	private boolean reposicao;
		
	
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
	public String getSigla() {
		return this.sigla;
	}

	/**
	 * 
	 */
	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public boolean isReposicao() {
		return reposicao;
	}

	public void setReposicao(boolean reposicao) {
		this.reposicao = reposicao;
	}
		
		
}
		