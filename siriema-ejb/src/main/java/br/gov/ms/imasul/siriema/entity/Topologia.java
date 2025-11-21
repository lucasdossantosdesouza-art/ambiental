package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * <p>
 * Title: Model de representação da entidade Topologia.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a topologia que os tipos de
 * empreendimento pode conter .
 * </p>
 */

@Entity
@Table(name = "f_Topologia")
@AttributeOverride(name = "id", column = @Column(name = "pkTopologia"))
public class Topologia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome da Topologia.
	 */
	private String nome;

	/**
	 * Descrição da Topologia.
	 */
	private String descricao;

	/**
	 * Retorna o valor da pkTopologia.
	 * 
	 * @return Integer
	 */
	public Integer getPkTopologia() {
		return this.id;
	}

	/**
	 * Define o valor do atributo pkTopologia.
	 * 
	 * @param pkTopologia
	 *            Integer
	 */
	public void setPkTopologia(Integer pkTopologia) {
		this.id = pkTopologia;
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

	/**
	 * Retorna o valor do descricao.
	 * 
	 * @return String
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * Define o valor do atributo descricao.
	 * 
	 * @param descricao
	 *            String
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

}
