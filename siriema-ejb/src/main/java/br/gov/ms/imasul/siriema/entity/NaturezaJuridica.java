package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

@Entity
@Table(name = "f_NaturezaJuridica")
@AttributeOverride(name = "id", column = @Column(name = "pkNaturezaJuridica"))
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class NaturezaJuridica extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome da natureza juridica..
	 */
	private String nome;

	/**
	 * Sigla da natureza juridica..
	 */
	private String sigla;

	/**
	 * @return the pkNaturezaJuridica
	 */
	public Integer getPkNaturezaJuridica() {
		return this.id;
	}

	/**
	 * @param pkNaturezaJuridica
	 *            the pkNaturezaJuridica to set
	 */
	public void setPkNaturezaJuridica(Integer pkNaturezaJuridica) {
		this.id = pkNaturezaJuridica;
	}

	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * @param nome
	 *            the nome to set
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * @return the sigla
	 */
	public String getSigla() {
		return sigla;
	}

	/**
	 * @param sigla
	 *            the sigla to set
	 */
	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

}
