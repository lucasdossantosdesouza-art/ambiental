package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoAcaoGovernamental;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Ações Governamentais propostas para o Arco de Expansão.
 */
@Entity
@Table(name = "f_ArcoAcaoGovernamental")
@NamedQueries({
	@NamedQuery(name = "ArcoAcaoGovernamental.findAllByArcoExpansao", query = "Select a1 From ArcoAcaoGovernamental a1 Where a1.arcoExpansao = :arcoExpansao")
})
public class ArcoAcaoGovernamental extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Descrição da Ação Governamental proposta.
	 */
	private String descricao;
		
	/**
	 * Arco de Expansão em que a Ação Governamental está sendo proposta.
	 */
	@JoinColumn(name = "arcoExpansao_id")
	@ManyToOne(targetEntity = ArcoExpansao.class)
	private ArcoExpansao arcoExpansao;
				
	/**
	 * Identifica o Tipo da Ação Governamental proposta.
	 */
	@Column(name = "tipoAcaoGovernamental_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAcaoGovernamental tipoAcaoGovernamental;
				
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
	public ArcoExpansao getArcoExpansao() {
		return this.arcoExpansao;
	}

	/**
	 * 
	 */
	public void setArcoExpansao(ArcoExpansao arcoExpansao) {
		this.arcoExpansao = arcoExpansao;
	}
					
	/**
	 * 
	 */
	public TipoAcaoGovernamental getTipoAcaoGovernamental() {
		return this.tipoAcaoGovernamental;
	}

	/**
	 * 
	 */
	public void setTipoAcaoGovernamental(TipoAcaoGovernamental tipoAcaoGovernamental) {
		this.tipoAcaoGovernamental = tipoAcaoGovernamental;
	}
					
}