package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Lob;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Title: Model de representação da entidade TipoUnidadeConservacao.
 */

@Entity
@Table(name = "f_TipoUnidadeConservacao")
@AttributeOverride(name = "id", column = @Column(name = "pkTipoUnidadeConservacao"))
public class TipoUnidadeConservacao extends BaseEntity{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do tipo da unidade de conservação
	 */
	@Column(length = 250)
	private String nome;

	/**
	 * Descrição do tipo da unidade de conservação
	 */
	@Lob
	@Basic(fetch = FetchType.EAGER)
	private String descricao;

	public Integer getPkTipoUnidadeConservacao() {
		return id;
	}

	public void setPkTipoUnidadeConservacao(Integer pkTipoUnidadeConservacao) {
		this.id = pkTipoUnidadeConservacao;
	}

	public String getNome() {
		return nome;
	}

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
