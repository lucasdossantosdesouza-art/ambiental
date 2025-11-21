
package br.gov.ms.imasul.siriema.entity;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.model.CoordenadaDMS;

/**
 *
 */
@Entity
@Table(name = "f_OutrosUsos")
@DiscriminatorValue(value = "outro")
public class OutrosUsos extends PontoInterferencia {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Transient
	CoordenadaDMS coordenadaSaida = new CoordenadaDMS();

//	@Transient
//	private Integer latGrauSaida;
//	@Transient
//	private Integer latMinSaida;
//	@Transient
//	private Double latSegSaida;
//	@Transient
//	private Integer longGrauSaida;
//	@Transient
//	private Integer longMinSaida;
//	@Transient
//	private Double longSegSaida;
	
	/**
	 * 
	 */
	private Double altimetriaSaida;

	/**
	 * 
	 */
	private String latitudeSaida;

	/**
	 * 
	 */
	private String longitudeSaida;

	/**
	 * 
	 */
	public Double getAltimetriaSaida() {
		return this.altimetriaSaida;
	}

	/**
	 * 
	 */
	public void setAltimetriaSaida(Double altimetriaSaida) {
		this.altimetriaSaida = altimetriaSaida;
	}

	/**
	 * 
	 */
	public String getLatitudeSaida() {
		return this.latitudeSaida;
	}

	/**
	 * 
	 */
	public void setLatitudeSaida(String latitudeSaida) {
		this.latitudeSaida = latitudeSaida;
	}

	/**
	 * 
	 */
	public String getLongitudeSaida() {
		return this.longitudeSaida;
	}

	/**
	 * 
	 */
	public void setLongitudeSaida(String longitudeSaida) {
		this.longitudeSaida = longitudeSaida;
	}

	/**
	 * @return the coordenadaSaida
	 */
	public CoordenadaDMS getCoordenadaSaida() {
		return coordenadaSaida;
	}

	/**
	 * @param coordenadaSaida the coordenadaSaida to set
	 */
	public void setCoordenadaSaida(CoordenadaDMS coordenadaSaida) {
		this.coordenadaSaida = coordenadaSaida;
	}

	@Override
	public CoordenadaDMS loadCoordenada() {
		coordenada.setProjecao(this.getProjecaoLocalizacaoPonto());
		coordenada.setAltimetria(this.getAltimetria());
		coordenadaSaida.setAltimetria(this.getAltimetriaSaida());
		
		Pattern p = Pattern.compile("-?\\d+");

		if (this.getLatitude() != null && !this.getLatitude().isEmpty()) {
			Matcher mlat = p.matcher(this.getLatitude());
			this.coordenada.setLatGrau(new Integer(mlat.find() ? mlat.group() : null));
			this.coordenada.setLatMin(new Integer(mlat.find() ? mlat.group() : null));
			this.coordenada.setLatSeg(new BigDecimal(mlat.find() ? mlat.group() : null));
		}

		if (this.getLongitude() != null && !this.getLongitude().isEmpty()) {
			Matcher mlong = p.matcher(this.getLongitude());
			this.coordenada.setLongGrau(new Integer(mlong.find() ? mlong.group() : null));
			this.coordenada.setLongMin(new Integer(mlong.find() ? mlong.group() : null));
			this.coordenada.setLongSeg(new BigDecimal(mlong.find() ? mlong.group() : null));			
		}


		if (this.getLatitudeSaida() != null && !this.getLatitudeSaida().isEmpty()) {
			Matcher mlat = p.matcher(this.getLatitudeSaida());
			this.coordenadaSaida.setLatGrau(new Integer(mlat.find() ? mlat.group() : null));
			this.coordenadaSaida.setLatMin(new Integer(mlat.find() ? mlat.group() : null));
			this.coordenadaSaida.setLatSeg(new BigDecimal(mlat.find() ? mlat.group() : null));
		}

		if (this.getLongitudeSaida() != null && !this.getLongitudeSaida().isEmpty()) {
			Matcher mlong = p.matcher(this.getLongitudeSaida());
			this.coordenadaSaida.setLongGrau(new Integer(mlong.find() ? mlong.group() : null));
			this.coordenadaSaida.setLongMin(new Integer(mlong.find() ? mlong.group() : null));
			this.coordenadaSaida.setLongSeg(new BigDecimal(mlong.find() ? mlong.group() : null));			
		}
		
		
		return coordenada;
	}	

}