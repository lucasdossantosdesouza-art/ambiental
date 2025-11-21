package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Potenciais Corredores de Biodiversidade englobados pelo Arco de Expansão.
 */
@Entity
@Table(name = "f_ArcoPotencialCorredor")
@NamedQueries({
	@NamedQuery(name = "ArcoPotencialCorredor.findAllByArcoExpansao", query = "Select a1 From ArcoPotencialCorredor a1 Where a1.arcoExpansao = :arcoExpansao"),
	@NamedQuery(name = "ArcoPotencialCorredor.findAllByPotencialCorredorBiodiversidade", query = "Select a1 From ArcoPotencialCorredor a1 Where a1.potencialCorredorBiodiversidade = :potencialCorredorBiodiversidade")
})
public class ArcoPotencialCorredor extends BaseEntity {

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
	 * Entidade que representa os Potenciais Corredores de Biodiversidade, definidos como as áreas territoriais prioritárias para conservação da biodiversidade.
	 */
	@JoinColumn(name = "potencialCorredorBiodiversidade_id")
	@ManyToOne(targetEntity = PotencialCorredorBiodiversidade.class)
	private PotencialCorredorBiodiversidade potencialCorredorBiodiversidade;
				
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
	public PotencialCorredorBiodiversidade getPotencialCorredorBiodiversidade() {
		return this.potencialCorredorBiodiversidade;
	}

	/**
	 * 
	 */
	public void setPotencialCorredorBiodiversidade(PotencialCorredorBiodiversidade potencialCorredorBiodiversidade) {
		this.potencialCorredorBiodiversidade = potencialCorredorBiodiversidade;
	}
					
}