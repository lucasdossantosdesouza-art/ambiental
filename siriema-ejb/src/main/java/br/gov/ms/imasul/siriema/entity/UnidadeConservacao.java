package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.DominioUnidadeConservacao;
import br.gov.ms.imasul.siriema.domain.GrupoUnidadeConservacao;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_UnidadeConservacao")
@AttributeOverride(name = "id", column = @Column(name = "pkUnidadeConservacao"))
@NamedQueries({
	@NamedQuery(name = "UnidadeConservacao.findUnidadeConservacaoByNome", query = "Select u From UnidadeConservacao u where u.nome = :nome"),
	@NamedQuery(name = "UnidadeConservacao.findAllByDominioAndGrupo", query = "Select u From UnidadeConservacao u where u.dominioUnidadeConservacao = :dominio"
																			+ " And u.grupoUnidadeConservacao = :grupo")
})
public class UnidadeConservacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public UnidadeConservacao() {
		super();
	}

	public UnidadeConservacao(String nome, String descricao,
			DominioUnidadeConservacao dominioUnidadeConservacao,
			GrupoUnidadeConservacao grupoUnidadeConservacao) {
		super();
		this.nome = nome;
		this.descricao = descricao;
		this.dominioUnidadeConservacao = dominioUnidadeConservacao;
		this.grupoUnidadeConservacao = grupoUnidadeConservacao;
	}

	/**
	 * Nome da unidade de conservação.
	 */
	private String nome;
		
	/**
	 * Descrição da unidade de conservação
	 */
	private String descricao;

	/**
	 * 
	 */
	@Column(name = "dominioUnidadeConservacao_id")
	@Enumerated(EnumType.ORDINAL)
	private DominioUnidadeConservacao dominioUnidadeConservacao;
	
	/**
	 * 
	 */
	@Column(name = "grupo")
	@Enumerated(EnumType.ORDINAL)
	private GrupoUnidadeConservacao grupoUnidadeConservacao;

	@Transient
	private String bioma;
		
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
	
	/**
	 * 
	 */
	public DominioUnidadeConservacao getDominioUnidadeConservacao() {
		return this.dominioUnidadeConservacao;
	}

	/**
	 * 
	 */
	public void setDominioUnidadeConservacao(DominioUnidadeConservacao dominioUnidadeConservacao) {
		this.dominioUnidadeConservacao = dominioUnidadeConservacao;
	}

	/**
	 * @return the grupoUnidadeConservacao
	 */
	public GrupoUnidadeConservacao getGrupoUnidadeConservacao() {
		return grupoUnidadeConservacao;
	}

	/**
	 * @param grupoUnidadeConservacao the grupoUnidadeConservacao to set
	 */
	public void setGrupoUnidadeConservacao(
			GrupoUnidadeConservacao grupoUnidadeConservacao) {
		this.grupoUnidadeConservacao = grupoUnidadeConservacao;
	}

	public String getBioma() {
		return bioma;
	}

	public void setBioma(String bioma) {
		this.bioma = bioma;
	}
}
		