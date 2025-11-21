/**
 * 
 */
package br.gov.ms.imasul.siriema.entity;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.PossuiLicensaAutorizacao;
import br.gov.ms.imasul.siriema.model.CoordenadaDMS;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade Ponto de Interferencia
 * 
 * @author Helton M. Leite
 * @since 22/03/2012
 * @version 1.0
 * 
 */
@Entity
@NamedQueries({ @NamedQuery(name = "PontoInterferencia.findAll", query = "Select p From PontoInterferencia p") })
@Table(name = "f_PontoInterferencia")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.STRING, length = 5)
public class PontoInterferencia extends BaseEntity {

	private static final long serialVersionUID = 1L;

	/**
	 * Latitude do Ponto de Interferência.
	 */
	private String latitude;
	
	/**
	 * Longitude do Ponto de Interferência.
	 */
	private String longitude;
	
	/**
	 * Altimetria do Ponto de Interferência.
	 */
	private Double altimetria;
	
	/**
	 * Campo de referência na base do SISLA.
	 */
	private Integer geometry;

	/**
	 * Referência na qual a localização do Ponto de Interferência foi baseada.
	 */
	private String referencia;

	/**
	 * Descrição do Corpo D'água não encontrado na base de Geo.
	 */
	private String descricaoCorpoDagua;
	
	/**
	 * Identifica se o usuário ja faz uso da agua.
	 */
	private Boolean usaAgua;
	
	/**
	 * 
	 */
	@JoinColumn(name = "projecaoLocalizacaoPonto_id")
	@ManyToOne(targetEntity = Projecao.class)
	private Projecao projecaoLocalizacaoPonto;

	/**
	 * 
	 */
	@JoinColumn(name = "corpoDagua_id")
	@ManyToOne(targetEntity = CorpoDagua.class)
	private CorpoDagua corpoDagua;
	
	/**
	 * 
	 */
	@JoinColumn(name = "subBacia_id")
	@ManyToOne(targetEntity = CorpoDagua.class)
	private CorpoDagua subBacia;

	/**
	 *
	 */
	@JoinColumn(name = "bacia_id")
	@ManyToOne(targetEntity = CorpoDagua.class)
	private CorpoDagua bacia;

	/**
	 * 
	 */
	@JoinColumn(name = "municipioPonto_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipioPonto;
	
	/**
	 * Indentifica se o Usuário possui Licença/Autorização Ambiental que contempla o uso de água.
	 */
	@Column(name = "possuiLicensaAutorizacao_id")
	@Enumerated(EnumType.ORDINAL)
	private PossuiLicensaAutorizacao possuiLicensaAutorizacao;

	/**
	 * Identifica se o poço está perfurado.
	 */
	
	@Deprecated
	private String shapeFileSHP;
	
	@Deprecated
	private String shapeFileDBF;
	
	@Deprecated
	private String shapeFileSHX;
	
	@Transient
	CoordenadaDMS coordenada = new CoordenadaDMS();

	/**
	 * @return the shapeFileSHP
	 */
	public String getShapeFileSHP() {
		return shapeFileSHP;
	}

	/**
	 * @param shapeFileSHP
	 *            the shapeFileSHP to set
	 */
	public void setShapeFileSHP(String shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	/**
	 * @return the shapeFileDBF
	 */
	public String getShapeFileDBF() {
		return shapeFileDBF;
	}

	/**
	 * @param shapeFileDBF
	 *            the shapeFileDBF to set
	 */
	public void setShapeFileDBF(String shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	/**
	 * @return the shapeFileSHX
	 */
	public String getShapeFileSHX() {
		return shapeFileSHX;
	}

	/**
	 * @param shapeFileSHX
	 *            the shapeFileSHX to set
	 */
	public void setShapeFileSHX(String shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

	/**
	 * @return the latitude
	 */
	public String getLatitude() {
		return latitude;
	}

	/**
	 * @param latitude
	 *            the latitude to set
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
	 * @param longitude
	 *            the longitude to set
	 */
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	/**
	 * @return the altimetria
	 */
	public Double getAltimetria() {
		return altimetria;
	}

	/**
	 * @param altimetria
	 *            the altimetria to set
	 */
	public void setAltimetria(Double altimetria) {
		this.altimetria = altimetria;
	}

	/**
	 * @return the corpoDagua
	 */
	public CorpoDagua getCorpoDagua() {
		return corpoDagua;
	}

	/**
	 * @param corpoDagua
	 *            the corpoDagua to set
	 */
	public void setCorpoDagua(CorpoDagua corpoDagua) {
		this.corpoDagua = corpoDagua;
	}
	
	/**
	 * 
	 */
	public Boolean getUsaAgua() {
		return this.usaAgua;
	}

	/**
	 * 
	 */
	public void setUsaAgua(Boolean usaAgua) {
		this.usaAgua = usaAgua;
	}

	public CorpoDagua getSubBacia() {
		return subBacia;
	}

	public void setSubBacia(CorpoDagua subBacia) {
		this.subBacia = subBacia;
	}

	/**
	 * @return the projecaoLocalizacaoPonto
	 */
	public Projecao getProjecaoLocalizacaoPonto() {
		return projecaoLocalizacaoPonto;
	}

	/**
	 * @param projecaoLocalizacaoPonto
	 *            the projecaoLocalizacaoPonto to set
	 */
	public void setProjecaoLocalizacaoPonto(Projecao projecaoLocalizacaoPonto) {
		this.projecaoLocalizacaoPonto = projecaoLocalizacaoPonto;
	}

	/**
	 * @return the municipioPonto
	 */
	public Municipio getMunicipioPonto() {
		return municipioPonto;
	}

	/**
	 * @param municipioPonto
	 *            the municipioPonto to set
	 */
	public void setMunicipioPonto(Municipio municipioPonto) {
		this.municipioPonto = municipioPonto;
	}
	
	/**
	 * 
	 */
	public PossuiLicensaAutorizacao getPossuiLicensaAutorizacao() {
		return this.possuiLicensaAutorizacao;
	}

	/**
	 * 
	 */
	public void setPossuiLicensaAutorizacao(PossuiLicensaAutorizacao possuiLicensaAutorizacao) {
		this.possuiLicensaAutorizacao = possuiLicensaAutorizacao;
	}

	/**
	 * @return the referencia
	 */
	public String getReferencia() {
		return referencia;
	}

	/**
	 * @param referencia
	 *            the referencia to set
	 */
	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	/**
	 * @return the geometry
	 */
	public Integer getGeometry() {
		return geometry;
	}

	/**
	 * @param geometry
	 *            the geometry to set
	 */
	public void setGeometry(Integer geometry) {
		this.geometry = geometry;
	}

	/**
	 * @return the descricaoCorpoDagua
	 */
	public String getDescricaoCorpoDagua() {
		return descricaoCorpoDagua;
	}

	/**
	 * @param descricaoCorpoDagua
	 *            the descricaoCorpoDagua to set
	 */
	public void setDescricaoCorpoDagua(String descricaoCorpoDagua) {
		this.descricaoCorpoDagua = descricaoCorpoDagua;
	}

	/**
	 * @return the coordenada
	 */
	public CoordenadaDMS getCoordenada() {
		return coordenada;
	}

	/**
	 * @param coordenada
	 *            the coordenada to set
	 */
	public void setCoordenada(CoordenadaDMS coordenada) {
		this.coordenada = coordenada;
	}
	
	/**
	 * 
	 */
	public CoordenadaDMS loadCoordenada() {
		coordenada.setProjecao(this.projecaoLocalizacaoPonto);
		coordenada.setAltimetria(this.altimetria);
		
		Pattern p = Pattern.compile("-?\\d+");

		if (this.latitude != null && !this.latitude.isEmpty()) {
			Matcher mlat = p.matcher(this.latitude);
			this.coordenada.setLatGrau(new Integer(mlat.find() ? mlat.group() : null));
			this.coordenada.setLatMin(new Integer(mlat.find() ? mlat.group() : null));
			this.coordenada.setLatSeg(new BigDecimal(mlat.find() ? mlat.group() : null));
		}

		if (this.longitude != null && !this.longitude.isEmpty()) {
			Matcher mlong = p.matcher(this.longitude);
			this.coordenada.setLongGrau(new Integer(mlong.find() ? mlong.group() : null));
			this.coordenada.setLongMin(new Integer(mlong.find() ? mlong.group() : null));
			this.coordenada.setLongSeg(new BigDecimal(mlong.find() ? mlong.group() : null));			
		}

		return coordenada;
	}

	public CorpoDagua getBacia() {
		return bacia;
	}

	public void setBacia(CorpoDagua bacia) {
		this.bacia = bacia;
	}
}
