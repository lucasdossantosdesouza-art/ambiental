package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * <p>
 * Title: Model de representação da entidade SituacaoEmpreendimento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa as possíveis situações de um
 * empreendimento .
 * </p>
 */

@Entity
@Table(name = "f_SituacaoEmpreendimento")
@AttributeOverride(name = "id", column = @Column(name = "pkSituacaoEmpreendimento"))
public class SituacaoEmpreendimento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome da situacao de empreendimento..
	 */
	private String nome;

	/**
	 * Descrição da situacao de empreendimento..
	 */
	private String descricao;

	/**
	 * Retorna o valor do pkSituacaoEmpreendimento.
	 * 
	 * @return Integer
	 */

	public Integer getPkSituacaoEmpreendimento() {
		return this.id;
	}

	/**
	 * Define o valor do atributo pkSituacaoEmpreendimento.
	 * 
	 * @param pkSituacaoEmpreendimento
	 *            Integer
	 */
	public void setPkSituacaoEmpreendimento(Integer pkSituacaoEmpreendimento) {
		this.id = pkSituacaoEmpreendimento;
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
