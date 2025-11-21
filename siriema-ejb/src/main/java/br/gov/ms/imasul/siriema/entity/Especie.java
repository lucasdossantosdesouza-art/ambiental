package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * @author lcmaia
 *
 */
@Entity
@Table(name="f_Especie")
@NamedQueries({
	@NamedQuery(name = "Especie.findAllByNome", query = "SELECT a from Especie a Where a.nome = :nome")
}) 
@Unique(attributes = "nome", message = "Já existe uma Espécie com o mesmo nome.")
public class Especie extends BaseEntity{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String nome;

	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * @param nome the nome to set
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

}
