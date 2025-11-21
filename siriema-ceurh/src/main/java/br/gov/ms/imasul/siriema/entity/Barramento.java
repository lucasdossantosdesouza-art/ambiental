
package br.gov.ms.imasul.siriema.entity;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.imasul.siriema.model.CoordenadaDMS;

/**
 * Entidade que representa um Ponto de Interferência do tipo Barramento.
 */
@Entity
@Table(name = "f_Barramento")
@DiscriminatorValue(value = "barra")
public class Barramento extends PontoInterferencia {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Transient
	CoordenadaDMS coordenadaEixo = new CoordenadaDMS();	
	
	public CoordenadaDMS getCoordenadaEixo() {
		return coordenadaEixo;
	}

	public void setCoordenadaEixo(CoordenadaDMS coordenadaEixo) {
		this.coordenadaEixo = coordenadaEixo;
	}

	/**
	 * Altimetria do Eixo do Barramento.
	 */
	private Double altimetriaEixo;

	/**
	 * Área do Reservatório do Barramento (m²).
	 */
	private Double areaReservatorio;

	/**
	 * Capacidade de Acumulação (m³).
	 */
	private Double capacidadeAcumulacao;

	/**
	 * Latitude do Eixo do Barramento.
	 */
	private String latitudeEixo;

	/**
	 * Longitude do Eixo do Barramento.
	 */
	private String longitudeEixo;

	/**
	 * Profundidade no Eixo do Barramento.
	 */
	private Double profundidadeEixo;

	/**
	 * Somente armazenamento de água?
	 */
	private Boolean armazenamentoAgua;
	
	/**
	 * Vazão de Defluente
	 */
	private Double vazaoDefluente;
	
	/**
	 * 
	 */
	@Column(name = "unidadeVazao_id")
	@Enumerated(EnumType.ORDINAL)
	private UnidadeVazao unidadeVazao;
	
	/**
	 * Identifica se o Barramento ja esta construido.
	 */
	private Boolean barramentoConstruido;
	
	/**
	 * 
	 */
	private Double bordaLivre;

	/**
	 *
	 */
	public Double getAltimetriaEixo() {
		return this.altimetriaEixo;
	}

	/**
	 * 
	 */
	public void setAltimetriaEixo(Double altimetriaEixo) {
		this.altimetriaEixo = altimetriaEixo;
	}

	/**
	 * 
	 */
	public Double getAreaReservatorio() {
		return this.areaReservatorio;
	}

	/**
	 * 
	 */
	public void setAreaReservatorio(Double areaReservatorio) {
		this.areaReservatorio = areaReservatorio;
	}

	/**
	 * 
	 */
	public Double getCapacidadeAcumulacao() {
		return this.capacidadeAcumulacao;
	}

	/**
	 * 
	 */
	public void setCapacidadeAcumulacao(Double capacidadeAcumulacao) {
		this.capacidadeAcumulacao = capacidadeAcumulacao;
	}

	/**
	 * 
	 */
	public String getLatitudeEixo() {
		return this.latitudeEixo;
	}

	/**
	 * 
	 */
	public void setLatitudeEixo(String latitudeEixo) {
		this.latitudeEixo = latitudeEixo;
	}

	/**
	 * 
	 */
	public String getLongitudeEixo() {
		return this.longitudeEixo;
	}

	/**
	 * 
	 */
	public void setLongitudeEixo(String longitudeEixo) {
		this.longitudeEixo = longitudeEixo;
	}

	/**
	 * 
	 */
	public Double getProfundidadeEixo() {
		return this.profundidadeEixo;
	}

	/**
	 * 
	 */
	public void setProfundidadeEixo(Double profundidadeEixo) {
		this.profundidadeEixo = profundidadeEixo;
	}
	
	
	
	public Boolean getArmazenamentoAgua() {
		return armazenamentoAgua;
	}

	public void setArmazenamentoAgua(Boolean armazenamentoAgua) {
		this.armazenamentoAgua = armazenamentoAgua;
	}

	@Override
	public CoordenadaDMS loadCoordenada() {
		coordenada.setProjecao(this.getProjecaoLocalizacaoPonto());
		coordenada.setAltimetria(this.getAltimetria());
		coordenadaEixo.setAltimetria(this.getAltimetriaEixo());
		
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


		if (this.getLatitudeEixo() != null && !this.getLatitudeEixo().isEmpty()) {
			Matcher mlat = p.matcher(this.getLatitudeEixo());
			this.coordenadaEixo.setLatGrau(new Integer(mlat.find() ? mlat.group() : null));
			this.coordenadaEixo.setLatMin(new Integer(mlat.find() ? mlat.group() : null));
			this.coordenadaEixo.setLatSeg(new BigDecimal(mlat.find() ? mlat.group() : null));
		}

		if (this.getLongitudeEixo() != null && !this.getLongitudeEixo().isEmpty()) {
			Matcher mlong = p.matcher(this.getLongitudeEixo());
			this.coordenadaEixo.setLongGrau(new Integer(mlong.find() ? mlong.group() : null));
			this.coordenadaEixo.setLongMin(new Integer(mlong.find() ? mlong.group() : null));
			this.coordenadaEixo.setLongSeg(new BigDecimal(mlong.find() ? mlong.group() : null));			
		}
		
		
		return coordenada;
	}

	public Double getVazaoDefluente() {
		return vazaoDefluente;
	}

	public void setVazaoDefluente(Double vazaoDefluente) {
		this.vazaoDefluente = vazaoDefluente;
	}

	public UnidadeVazao getUnidadeVazao() {
		return unidadeVazao;
	}

	public void setUnidadeVazao(UnidadeVazao unidadeVazao) {
		this.unidadeVazao = unidadeVazao;
	}

	public Boolean getBarramentoConstruido() {
		return barramentoConstruido;
	}

	public void setBarramentoConstruido(Boolean barramentoConstruido) {
		this.barramentoConstruido = barramentoConstruido;
	}

	public Double getBordaLivre() {
		return bordaLivre;
	}

	public void setBordaLivre(Double bordaLivre) {
		this.bordaLivre = bordaLivre;
	}
}