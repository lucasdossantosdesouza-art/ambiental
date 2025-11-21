package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Zonas Ecológicas Econômicas englobadas pelo Arco de Expansão.
 */
@Entity
@Table(name = "f_ArcoZona")
@NamedQueries({
	@NamedQuery(name = "ArcoZona.findAllByArcoExpansao", query = "Select a1 From ArcoZona a1 Where a1.arcoExpansao = :arcoExpansao"),
	@NamedQuery(name = "ArcoZona.findAllByZonaEcologicaEconomica", query = "SELECT az FROM ArcoZona az WHERE az.zonaEcologicaEconomica = :zonaEcologicaEconomica")
})
public class ArcoZona extends BaseEntity {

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
	 * Entidade que representa as Zonas Ecológicas Econômicas, entendidas como áreas territoriais definidas em função dos fatores ecológicos e da ocupação do solo.
	 */
	@JoinColumn(name = "zonaEcologicaEconomica_id")
	@ManyToOne(targetEntity = ZonaEcologicaEconomica.class)
	private ZonaEcologicaEconomica zonaEcologicaEconomica;
				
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
	public ZonaEcologicaEconomica getZonaEcologicaEconomica() {
		return this.zonaEcologicaEconomica;
	}

	/**
	 * 
	 */
	public void setZonaEcologicaEconomica(ZonaEcologicaEconomica zonaEcologicaEconomica) {
		this.zonaEcologicaEconomica = zonaEcologicaEconomica;
	}
					
}