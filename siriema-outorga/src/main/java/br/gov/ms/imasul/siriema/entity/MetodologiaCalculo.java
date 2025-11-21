package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.SituacaoMetodologiaCalculo;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Metodologias de Cálculos que serão utilizadas pelos técnicos do Imasul na Análise Técnica do Processo de Outorga.
 */
@Entity
@Table(name = "f_MetodologiaCalculo")
public class MetodologiaCalculo extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	
	public MetodologiaCalculo() {
		super();
		this.situacao = SituacaoMetodologiaCalculo.ATIVA;
	}

	/**
	 * Descrição da Metodologia de Cálculo.
	 */
	private String descricao;
		
	/**
	 * Situação da Metodologia de Cálculo
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoMetodologiaCalculo situacao;
				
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
	public SituacaoMetodologiaCalculo getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoMetodologiaCalculo situacao) {
		this.situacao = situacao;
	}
					
}
		