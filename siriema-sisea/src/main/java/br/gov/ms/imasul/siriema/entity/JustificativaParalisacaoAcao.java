
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que identifica a Justificativa de cancelamento/paralisação de uma Ação de Educação Ambiental.
 */
@Entity
@Table(name = "f_JustificativaParalisacaoAcao")
@Unique(attributes = "nome", message = "Esta Justificativa já está cadastrada no sistema.")
public class JustificativaParalisacaoAcao extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Nome da Justificativa de Paralisação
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
