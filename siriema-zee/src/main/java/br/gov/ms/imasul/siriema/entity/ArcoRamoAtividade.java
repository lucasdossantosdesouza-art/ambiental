package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Atividades Produtivas Indutoras do Arco de Expansão.
 */
@Entity
@Table(name = "f_ArcoRamoAtividade")
@NamedQueries({
	@NamedQuery(name = "ArcoRamoAtividade.findAllByArcoExpansao", query = "Select a1 From ArcoRamoAtividade a1 Where a1.arcoExpansao = :arcoExpansao")
})
public class ArcoRamoAtividade extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa os Arcos de Expansão, definidos como os arranjos territoriais voltados à expansão da capacidade produtiva e que possuem determinada definição produtiva indutora e ações governamentais propostas (socioeconômicas e ecológicas).
	 */
	@JoinColumn(name = "arcoExpansao_id")
	@ManyToOne(targetEntity = ArcoExpansao.class)
	private ArcoExpansao arcoExpansao;
				
	/**
	 * Entidade que representa os Ramos de Atividade Econômica do CNAE.
	 */
	@JoinColumn(name = "ramoAtividade_id")
	@ManyToOne(targetEntity = RamoAtividade.class)
	private RamoAtividade ramoAtividade;
				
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
	public RamoAtividade getRamoAtividade() {
		return this.ramoAtividade;
	}

	/**
	 * 
	 */
	public void setRamoAtividade(RamoAtividade ramoAtividade) {
		this.ramoAtividade = ramoAtividade;
	}
					
}