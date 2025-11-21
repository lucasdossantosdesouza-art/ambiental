package br.gov.ms.imasul.siriema.model;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import br.gov.ms.imasul.siriema.entity.Projecao;

public abstract class Coordenada implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Latitude da Coordenada.
	 */
	private String latitude;

	/**
	 * Longitude da Coordenada.
	 */
	private String longitude;
	
	/**
	 * Projeção utilizada para a coordenada.
	 */
	@NotNull(message = "Projeção - Preenchimento obrigatório")
	private Projecao projecao;

	/**
	 * Altimetria da coordenada.
	 */
	private Double altimetria;
	
	/**
	 * Margem de erro em metros.
	 */
	private Integer margemErro;

	/**
	 * @return the latitude
	 */
	public String getLatitude() {
		return latitude;
	}

	/**
	 * @param latitude the latitude to set
	 */
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	/**
	 * @return the longitude
	 */
	public String getLongitude() {
		return longitude;
	}

	/**
	 * @param longitude the longitude to set
	 */
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	/**
	 * @return the projecao
	 */
	public Projecao getProjecao() {
		return projecao;
	}

	/**
	 * @param projecao the projecao to set
	 */
	public void setProjecao(Projecao projecao) {
		this.projecao = projecao;
	}

	/**
	 * @return the altimetria
	 */
	public Double getAltimetria() {
		return altimetria;
	}

	/**
	 * @param altimetria the altimetria to set
	 */
	public void setAltimetria(Double altimetria) {
		this.altimetria = altimetria;
	}

	/**
	 * @return the margemErro
	 */
	public Integer getMargemErro() {
		if(margemErro != null) {
			return margemErro;
		}
		else{
			return 0;
		}
	}

	/**
	 * @param margemErro the margemErro to set
	 */
	public void setMargemErro(Integer margemErro) {
		this.margemErro = margemErro;
	}
	
	public boolean isEmpty() {
		if (getLatitude() == null && getLongitude() == null && getProjecao() == null) {
			return true;
		}
		return false;
	}
	
	public boolean isValid() {
		if (getLatitude() != null && getLongitude() != null && getProjecao() != null) {
			return true;
		}
		return false;
	}

}
