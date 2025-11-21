
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Enum que identifica a qual Bioma uma Ação de Educação Ambiental pode pertencer.
 */
@Entity
@Table(name = "f_Bioma")
@Unique(attributes = "nome", message = "Este Bioma já está cadastrado no sistema.")
@NamedQueries({
		@NamedQuery(name = "Bioma.getPantanal", query = "select b from Bioma b where b.nome = 'BIOMA PANTANAL'"),
		@NamedQuery(name = "Bioma.getCerrado", query = "select b from Bioma b where b.nome = 'BIOMA CERRADO'"),
		@NamedQuery(name = "Bioma.getMataAtlantica", query = "select b from Bioma b where b.nome = 'BIOMA MATA ATLÂNTICA'")

})
public class Bioma extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Atributo que representa o nome de uma Bioma.
	 */
	private String nome;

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

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
}
