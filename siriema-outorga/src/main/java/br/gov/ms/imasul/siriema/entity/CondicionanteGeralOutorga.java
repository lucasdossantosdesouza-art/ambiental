package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.SituacaoCondicionanteGeralOutorga;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_CondicionanteGeralOutorga")
public class CondicionanteGeralOutorga extends BaseEntity {

	
	
	
	public CondicionanteGeralOutorga() {
		super();
		this.situacao = SituacaoCondicionanteGeralOutorga.ATIVA;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Descrição da Condicionante Geral de Outorga
	 */
	private String descricao;
		
	/**
	 * Situação da Condicionante Geral de Outorga
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoCondicionanteGeralOutorga situacao;
				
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
	public SituacaoCondicionanteGeralOutorga getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoCondicionanteGeralOutorga situacao) {
		this.situacao = situacao;
	}
					
}
		