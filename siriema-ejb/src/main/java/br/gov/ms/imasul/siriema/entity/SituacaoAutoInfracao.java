package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.util.Slugify;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Situações que um Auto de Infração pode assumir.
 */
@Entity
@Table(name = "f_SituacaoAutoInfracao")
@Unique(attributes = "nome", message = "Este Nome já está cadastrado no sistema.")
@NamedQueries({
	@NamedQuery(name = "SituacaoAutoInfracao.findByCodigo", query = "Select a1 From SituacaoAutoInfracao a1 Where a1.codigo = :codigo")
})
public class SituacaoAutoInfracao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome da Situação do Auto de Infração.
	 */
	private String nome;
		
	/**
	 * Descrição da Situação do Auto de Infração.
	 */
	private String descricao;
		
	/**
	 * Identifica se a Situação do Auto de Infração implica que o mesmo é uma inadimplência frente ao ÓRGÃO AMBIENTAL.
	 */
	private boolean implicaInadimplencia;
		
	/**
	 * Identifica se a Situação do Auto de Infração implica que o autuado tomou ciência de uma movimentação do Auto.
	 */
	private boolean implicaCiencia;
		
	/**
	 * Identificação Única da Situação
	 */
	private String codigo;
		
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
		
	/**
	 * 
	 */
	public boolean getImplicaInadimplencia() {
		return this.implicaInadimplencia;
	}

	/**
	 * 
	 */
	public void setImplicaInadimplencia(boolean implicaInadimplencia) {
		this.implicaInadimplencia = implicaInadimplencia;
	}
		
	/**
	 * 
	 */
	public boolean getImplicaCiencia() {
		return this.implicaCiencia;
	}

	/**
	 * 
	 */
	public void setImplicaCiencia(boolean implicaCiencia) {
		this.implicaCiencia = implicaCiencia;
	}
		
	/**
	 * 
	 */
	public String getCodigo() {
		return this.codigo;
	}

	/**
	 * 
	 */
	@PrePersist
	private void setCodigo() {
		this.codigo = Slugify.toUpperSlug(this.nome, "_");
	}
		
}
		