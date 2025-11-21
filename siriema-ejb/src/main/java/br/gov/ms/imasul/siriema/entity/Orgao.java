package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_Orgao")
@AttributeOverride(name = "id", column = @Column(name = "pkOrgao"))
public class Orgao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * .
	 */
	@Column(length=250)
	private String nome;

	/**
	 * @return the pkOrgao
	 */
	public Integer getPkOrgao() {
		return this.id;
	}

	/**
	 * @param pkOrgao the pkOrgao to set
	 */
	public void setPkOrgao(Integer pkOrgao) {
		this.id = pkOrgao;
	}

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