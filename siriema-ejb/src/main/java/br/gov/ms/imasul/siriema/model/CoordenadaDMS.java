package br.gov.ms.imasul.siriema.model;

import java.math.BigDecimal;


public class CoordenadaDMS extends Coordenada {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Graus da Latitude da Coordenada.
	 */
	private Integer latGrau;

	/**
	 * Minutos da Latitude da Coordenada.
	 */
	private Integer latMin;

	/**
	 * Segundos da Latitude da Coordenada.
	 */
	private BigDecimal latSeg;

	/**
	 * Graus da Longitude da Coordenada.
	 */
	private Integer longGrau;

	/**
	 * Minutos da Longitude da Coordenada.
	 */
	private Integer longMin;

	/**
	 * Segundos da Longitude da Coordenada.
	 */
	private BigDecimal longSeg;

	/**
	 * @return the latGrau
	 */
	public Integer getLatGrau() {
		return latGrau;
	}

	/**
	 * @param latGrau the latGrau to set
	 */
	public void setLatGrau(Integer latGrau) {
		this.latGrau = latGrau;
	}

	/**
	 * @return the latMin
	 */
	public Integer getLatMin() {
		return latMin;
	}

	/**
	 * @param latMin the latMin to set
	 */
	public void setLatMin(Integer latMin) {
		this.latMin = latMin;
	}

	/**
	 * @return the latSeg
	 */
	public BigDecimal getLatSeg() {
		return latSeg;
	}

	/**
	 * @param latSeg the latSeg to set
	 */
	public void setLatSeg(BigDecimal latSeg) {
		this.latSeg = latSeg;
	}

	/**
	 * @return the longGrau
	 */
	public Integer getLongGrau() {
		return longGrau;
	}

	/**
	 * @param longGrau the longGrau to set
	 */
	public void setLongGrau(Integer longGrau) {
		this.longGrau = longGrau;
	}

	/**
	 * @return the longMin
	 */
	public Integer getLongMin() {
		return longMin;
	}

	/**
	 * @param longMin the longMin to set
	 */
	public void setLongMin(Integer longMin) {
		this.longMin = longMin;
	}

	/**
	 * @return the longSeg
	 */
	public BigDecimal getLongSeg() {
		return longSeg;
	}

	/**
	 * @param longSeg the longSeg to set
	 */
	public void setLongSeg(BigDecimal longSeg) {
		this.longSeg = longSeg;
	}

	/**
	 * @see br.gov.ms.imasul.siriema.model.Coordenada#getLatitude()
	 */
	@Override
	public String getLatitude() {
		if(latGrau != null && latMin != null && latSeg != null){
			return latGrau + "° " + latMin + "' " + latSeg + "\"";
		}else{
			return null;
		}
	}

	/**
	 * @see br.gov.ms.imasul.siriema.model.Coordenada#getLongitude()
	 */
	@Override
	public String getLongitude() {
		if(longGrau != null && longMin != null && longSeg != null){
			return longGrau + "° " + longMin + "' " + longSeg + "\"";
		}else{
			return null;
		}
	}

}
