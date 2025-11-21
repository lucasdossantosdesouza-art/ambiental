package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.sgi.crud.entity.BaseEntity;

public class EmpreendimentoMunicipioRequestDTO {

	/**
	 * Entidade que representa os Municípios de um determinado Estado.
	 */
	@JoinColumn(name = "fkMunicipio")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio = new Municipio();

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
					
}
		