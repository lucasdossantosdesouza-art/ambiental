package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * <p>
 * Title: Model de representação da entidade Unidade.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma unidade métrica. .
 */

@Entity
@Table(name = "f_Unidade")
@AttributeOverride(name = "id", column = @Column(name = "pkUnidade"))
public class Unidade extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome da unidade de medida.
	 */
	private String nome;

	/**
	 * Símbolo da unidade de medida.
	 */
	private String simbolo;

	/**
	 * Descrição da unidade de medida.
	 */
	private String descricao;

	/**
	 * Retorna o valor do pkUnidade.
	 * 
	 * @return Integer
	 */
	public Integer getPkUnidade() {
		return id;
	}

	/**
	 * Define o valor do atributo pkUnidade.
	 * 
	 * @param pkUnidade
	 *            Integer
	 */
	public void setPkUnidade(Integer pkUnidade) {
		this.id = pkUnidade;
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
	 * Retorna o valor do simbolo.
	 * 
	 * @return String
	 */
	public String getSimbolo() {
		return this.simbolo;
	}

	/**
	 * Define o valor do atributo simbolo.
	 * 
	 * @param simbolo
	 *            String
	 */
	public void setSimbolo(String simbolo) {
		this.simbolo = simbolo;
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

	public String getNomeSimbolo () {
		return this.nome + " ("+this.simbolo+")";
	}
	
}
