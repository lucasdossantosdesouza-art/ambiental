package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Municípios englobados pelo Potencial Corredor de Biodiversidade.
 */
@Entity
@Table(name = "f_PotencialCorredorMunicipio")
@NamedQueries({
	@NamedQuery(name = "PotencialCorredorMunicipio.findAllByPotencialCorredorBiodiversidade", query = "Select a1 From PotencialCorredorMunicipio a1 Where a1.potencialCorredorBiodiversidade = :potencialCorredorBiodiversidade")
})
public class PotencialCorredorMunicipio extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa os Municípios de um determinado Estado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
				
	/**
	 * Entidade que representa os Potenciais Corredores de Biodiversidade, definidos como as áreas territoriais prioritárias para conservação da biodiversidade.
	 */
	@JoinColumn(name = "potencialCorredorBiodiversidade_id")
	@ManyToOne(targetEntity = PotencialCorredorBiodiversidade.class)
	private PotencialCorredorBiodiversidade potencialCorredorBiodiversidade;
				
	/**
	 * 
	 */
	public Municipio getMunicipio() {
		return this.municipio;
	}

	/**
	 * 
	 */
	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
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