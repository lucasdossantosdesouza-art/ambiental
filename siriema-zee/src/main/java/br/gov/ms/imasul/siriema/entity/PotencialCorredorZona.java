package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Zonas Ecológicas Econômicas englobadas pelo Potencial Corredor de Biodiversidade .
 */
@Entity
@Table(name = "f_PotencialCorredorZona")
@NamedQueries({
	@NamedQuery(name = "PotencialCorredorZona.findAllByPotencialCorredorBiodiversidade", query = "Select a1 From PotencialCorredorZona a1 Where a1.potencialCorredorBiodiversidade = :potencialCorredorBiodiversidade"),
	@NamedQuery(name = "PotencialCorredorZona.findAllByZonaEcologicaEconomica", query = "SELECT pcz FROM PotencialCorredorZona pcz WHERE pcz.zonaEcologicaEconomica = :zonaEcologicaEconomica")
})
public class PotencialCorredorZona extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa os Potenciais Corredores de Biodiversidade, definidos como as áreas territoriais prioritárias para conservação da biodiversidade.
	 */
	@JoinColumn(name = "potencialCorredorBiodiversidade_id")
	@ManyToOne(targetEntity = PotencialCorredorBiodiversidade.class)
	private PotencialCorredorBiodiversidade potencialCorredorBiodiversidade;
				
	/**
	 * Entidade que representa as Zonas Ecológicas Econômicas, entendidas como áreas territoriais definidas em função dos fatores ecológicos e da ocupação do solo.
	 */
	@JoinColumn(name = "zonaEcologicaEconomica_id")
	@ManyToOne(targetEntity = ZonaEcologicaEconomica.class)
	private ZonaEcologicaEconomica zonaEcologicaEconomica;
				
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