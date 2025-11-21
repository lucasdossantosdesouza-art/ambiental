package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import br.gov.ms.imasul.siriema.domain.PossuiLicensaAutorizacao;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.Projecao;

public class PontoInterferenciaRequestDTO {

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
	@ManyToOne(targetEntity = CorpoDaguaRequestDTO.class)
	private CorpoDaguaRequestDTO corpoDagua;
	
	/**
	 * 
	 */
	@JoinColumn(name = "subBacia_id")
	@ManyToOne(targetEntity = CorpoDaguaRequestDTO.class)
	private CorpoDaguaRequestDTO subBacia;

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


	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public Double getAltimetria() {
		return altimetria;
	}

	public void setAltimetria(Double altimetria) {
		this.altimetria = altimetria;
	}

	public Integer getGeometry() {
		return geometry;
	}

	public void setGeometry(Integer geometry) {
		this.geometry = geometry;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getDescricaoCorpoDagua() {
		return descricaoCorpoDagua;
	}

	public void setDescricaoCorpoDagua(String descricaoCorpoDagua) {
		this.descricaoCorpoDagua = descricaoCorpoDagua;
	}

	public Boolean getUsaAgua() {
		return usaAgua;
	}

	public void setUsaAgua(Boolean usaAgua) {
		this.usaAgua = usaAgua;
	}

	public Projecao getProjecaoLocalizacaoPonto() {
		return projecaoLocalizacaoPonto;
	}

	public void setProjecaoLocalizacaoPonto(Projecao projecaoLocalizacaoPonto) {
		this.projecaoLocalizacaoPonto = projecaoLocalizacaoPonto;
	}

	public CorpoDaguaRequestDTO getCorpoDagua() {
		return corpoDagua;
	}

	public void setCorpoDagua(CorpoDaguaRequestDTO corpoDagua) {
		this.corpoDagua = corpoDagua;
	}

	public CorpoDaguaRequestDTO getSubBacia() {
		return subBacia;
	}

	public void setSubBacia(CorpoDaguaRequestDTO subBacia) {
		this.subBacia = subBacia;
	}

	public Municipio getMunicipioPonto() {
		return municipioPonto;
	}

	public void setMunicipioPonto(Municipio municipioPonto) {
		this.municipioPonto = municipioPonto;
	}

	public PossuiLicensaAutorizacao getPossuiLicensaAutorizacao() {
		return possuiLicensaAutorizacao;
	}

	public void setPossuiLicensaAutorizacao(PossuiLicensaAutorizacao possuiLicensaAutorizacao) {
		this.possuiLicensaAutorizacao = possuiLicensaAutorizacao;
	}

	public String getShapeFileSHP() {
		return shapeFileSHP;
	}

	public void setShapeFileSHP(String shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	public String getShapeFileDBF() {
		return shapeFileDBF;
	}

	public void setShapeFileDBF(String shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	public String getShapeFileSHX() {
		return shapeFileSHX;
	}

	public void setShapeFileSHX(String shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}
}
