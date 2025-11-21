package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Essa entidade representa um Conselho Profissional/Orgão de Classe.
 */

@Entity
@Table(name = "f_conselhoprofissional")
@AttributeOverride(name = "id", column = @Column(name = "pkConselhoProfissional"))
public class ConselhoProfissional extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Conselho Profissional
	 */
	private String nome;

	/**
	 * Sigla do Conselho Profissional
	 */
	private String sigla;

	/**
	 * @return the pkConselhoProfissional
	 */
	public Integer getPkConselhoProfissional() {
		return this.id;
	}

	/**
	 * @param pkConselhoProfissional
	 *            the pkConselhoProfissional to set
	 */
	public void setPkConselhoProfissional(Integer pkConselhoProfissional) {
		this.id = pkConselhoProfissional;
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
