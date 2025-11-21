
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os tipos de Corpos D'água.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "TipoCorpoDagua.findBySlug", query = "SELECT a from TipoCorpoDagua a Where a.slug = :slug"),
	@NamedQuery(name = "TipoCorpoDagua.findBySlugs", query = "SELECT a from TipoCorpoDagua a Where a.slug IN :slug")
})
@Table(name = "f_TipoCorpoDagua")
public class TipoCorpoDagua extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome do Tipo de Corpo D'água.
	 */
	private String nome;
		
	/**
	 * Identifica se o Tipo de Corpo D'água está mapeado no cadastro de Corpo D'água.
	 */
	private Boolean mapeado;
	
	private String slug;
		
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
	public Boolean getMapeado() {
		return this.mapeado;
	}

	/**
	 * 
	 */
	public void setMapeado(Boolean mapeado) {
		this.mapeado = mapeado;
	}

	public String getSlug() {
		return slug;
	}

	public void setSlug(String slug) {
		this.slug = slug;
	}
	
	public String getCodigo() {
		return getSlug();
	}
		
}
		