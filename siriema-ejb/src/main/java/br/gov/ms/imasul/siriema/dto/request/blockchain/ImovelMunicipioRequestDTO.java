package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.entity.Municipio;
import org.apache.commons.lang.builder.HashCodeBuilder;

import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;

public class ImovelMunicipioRequestDTO {

	private Integer id;

	/**
	 * Entidade que representa os Municípios de um determinado Estado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
				
	private Double area;
	
	private Double modulosFiscais;


	public Municipio getMunicipio() {
		return municipio;
	}

	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}

	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	public Double getModulosFiscais() {
		return modulosFiscais;
	}

	public void setModulosFiscais(Double modulosFiscais) {
		this.modulosFiscais = modulosFiscais;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		