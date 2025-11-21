
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Tipos de Espécies.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "TipoEspecie.findAll", query = "SELECT a from TipoEspecie a ORDER BY a.nome")
})
@Table(name = "f_TipoEspecie")
public class TipoEspecie extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Tipo de Espécie.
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
	