package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * <p>
 * Title: Model de representação da entidade Pais.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um país. .
 */

@Entity
@NamedQueries({
		@NamedQuery(name = "Pais.autocomplete", query = "SELECT p from Pais p Where p.nome LIKE :nome"),
		@NamedQuery(name = "Pais.findAllByLikeNome", query = "Select p From Pais p Where p.nome like :nome"),
		@NamedQuery(name = "Pais.findByNome", query = "Select p From Pais p Where p.nome = :nome") })
@Table(name = "f_Pais")
@AttributeOverride(name = "id", column = @Column(name = "pkPais"))
public class Pais extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do país..
	 */
	private String nome;

	/**
	 * Retorna o valor do pkPais.
	 * 
	 * @return Integer
	 */
	public Integer getPkPais() {
		return this.id;
	}

	/**
	 * Define o valor do atributo pkPais.
	 * 
	 * @param pkPais
	 *            Integer
	 */
	public void setPkPais(Integer pkPais) {
		this.id = pkPais;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            String
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

}
