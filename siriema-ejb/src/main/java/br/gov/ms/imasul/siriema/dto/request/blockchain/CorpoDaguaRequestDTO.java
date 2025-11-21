package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.DominioCorpoDagua;
import br.gov.ms.imasul.siriema.entity.TipoCorpoDagua;
import br.gov.ms.imasul.siriema.entity.Unidade;

public class CorpoDaguaRequestDTO {

	/**
	 * Altimetria do Corpo D'água.
	 */
	private Double altimetria;

	/**
	 * Código Otto do Corpo D'água.
	 */
	private String codigoOtto;

	/**
	 * Extensão do Corpo D'água.
	 */
	private Double extensao;

	/**
	 * Campo de referência na base do SISLA.
	 */
	private Integer geometry;

	/**
	 * Nome do Corpo D'água.
	 */
	private String nome;

	/**
	 * Arquivo shape DBF do Corpo D'água.
	 */
	private String shapeFileDBF;

	/**
	 * Arquivo shape SHP do Corpo D'água.
	 */
	private String shapeFileSHP;

	/**
	 * Arquivo shape SHX do Corpo D'água.
	 */
	private String shapeFileSHX;

	/**
	 * Vazão do Corpo D'água.
	 */
	private Double vazao;

	/**
	 * Reserva total explotável
	 */
	private Double reservaTotalExplotavel;

	/**
	 * Volume total explotável
	 */
	private Double volumeExplotavelAtual;

	/**
	 * Tipo do Corpo D'água.
	 */
	private TipoCorpoDagua tipoCorpoDagua;

	/**
	 * Unidade de Medida referente a vazão do Corpo D'água.
	 */
	private Unidade unidadeVazao;

	@Column(name = "dominioCorpoDagua_id")
	@Enumerated(EnumType.ORDINAL)
	private DominioCorpoDagua dominioCorpoDagua;

	public PadraoQualidadeRequestDTO padraoQualidade;


	public Double getAltimetria() {
		return altimetria;
	}

	public void setAltimetria(Double altimetria) {
		this.altimetria = altimetria;
	}

	public String getCodigoOtto() {
		return codigoOtto;
	}

	public void setCodigoOtto(String codigoOtto) {
		this.codigoOtto = codigoOtto;
	}

	public Double getExtensao() {
		return extensao;
	}

	public void setExtensao(Double extensao) {
		this.extensao = extensao;
	}

	public Integer getGeometry() {
		return geometry;
	}

	public void setGeometry(Integer geometry) {
		this.geometry = geometry;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getShapeFileDBF() {
		return shapeFileDBF;
	}

	public void setShapeFileDBF(String shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	public String getShapeFileSHP() {
		return shapeFileSHP;
	}

	public void setShapeFileSHP(String shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	public String getShapeFileSHX() {
		return shapeFileSHX;
	}

	public void setShapeFileSHX(String shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

	public Double getVazao() {
		return vazao;
	}

	public void setVazao(Double vazao) {
		this.vazao = vazao;
	}

	public Double getReservaTotalExplotavel() {
		return reservaTotalExplotavel;
	}

	public void setReservaTotalExplotavel(Double reservaTotalExplotavel) {
		this.reservaTotalExplotavel = reservaTotalExplotavel;
	}

	public Double getVolumeExplotavelAtual() {
		return volumeExplotavelAtual;
	}

	public void setVolumeExplotavelAtual(Double volumeExplotavelAtual) {
		this.volumeExplotavelAtual = volumeExplotavelAtual;
	}

	public TipoCorpoDagua getTipoCorpoDagua() {
		return tipoCorpoDagua;
	}

	public void setTipoCorpoDagua(TipoCorpoDagua tipoCorpoDagua) {
		this.tipoCorpoDagua = tipoCorpoDagua;
	}

	public Unidade getUnidadeVazao() {
		return unidadeVazao;
	}

	public void setUnidadeVazao(Unidade unidadeVazao) {
		this.unidadeVazao = unidadeVazao;
	}

	public DominioCorpoDagua getDominioCorpoDagua() {
		return dominioCorpoDagua;
	}

	public void setDominioCorpoDagua(DominioCorpoDagua dominioCorpoDagua) {
		this.dominioCorpoDagua = dominioCorpoDagua;
	}

	public PadraoQualidadeRequestDTO getPadraoQualidade() {
		return padraoQualidade;
	}

	public void setPadraoQualidade(PadraoQualidadeRequestDTO padraoQualidade) {
		this.padraoQualidade = padraoQualidade;
	}
}