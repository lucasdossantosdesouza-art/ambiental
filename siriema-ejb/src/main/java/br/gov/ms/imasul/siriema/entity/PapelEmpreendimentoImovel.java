
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os papéis que um Imovel pode assumir em um Empreendimento.
 */
@Entity
@Table(name = "f_PapelEmpreendimentoImovel")
@AttributeOverride(name = "id", column = @Column(name = "pkPapelEmpreendimentoImovel"))
public class PapelEmpreendimentoImovel extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public Integer getPkPapelEmpreendimentoImovel() {
		return this.id;
	}
	/**
	 * Nome do Papel do Imóvel no Empreendimento.
	 */
	private String nome;
		
	/**
	 * Descrição do Papel do Imóvel no Empreendimento
	 */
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
		
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
}
		