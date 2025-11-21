package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que reprenta a associação dos Municípios em que o Corpo D'água se encontra.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "CorpoDaguaMunicipio.findAllByCorpoDagua", query = "Select a From CorpoDaguaMunicipio a Where a.corpoDagua = :corpoDagua order by a.municipio.nome ")
})	
@Table(name = "f_CorpoDaguaMunicipio")
public class CorpoDaguaMunicipio extends BaseEntity {

	private static final long serialVersionUID = 1L;

	/**
	 * Entidade que representa o Corpo D'água. 
	 */
	@JoinColumn(name = "corpoDagua_id")
	@ManyToOne(targetEntity = CorpoDagua.class)
	private CorpoDagua corpoDagua;
		
	/**
	 * Essa entidade representa um Município de um determinado Estado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
	
	private Double reservaExplotavel;
	
	private Double area;
	
	private Double percentualMunicipioAquifero;
	
	/**
	 * Volume total explotável
	 */
	private Double volumeExplotavelAtualMunicipio;
	
	public CorpoDagua getCorpoDagua() {
		return this.corpoDagua;
	}

	public void setCorpoDagua(CorpoDagua corpoDagua) {
		this.corpoDagua = corpoDagua;
	}
		
	public Municipio getMunicipio() {
		return this.municipio;
	}

	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}

	public Double getReservaExplotavel() {
		return reservaExplotavel;
	}

	public void setReservaExplotavel(Double reservaExplotavel) {
		this.reservaExplotavel = reservaExplotavel;
	}

	public Double getVolumeExplotavelAtualMunicipio() {
		return volumeExplotavelAtualMunicipio;
	}

	public void setVolumeExplotavelAtualMunicipio(
			Double volumeExplotavelAtualMunicipio) {
		this.volumeExplotavelAtualMunicipio = volumeExplotavelAtualMunicipio;
	}

	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	public Double getPercentualMunicipioAquifero() {
		return percentualMunicipioAquifero;
	}

	public void setPercentualMunicipioAquifero(Double percentualMunicipioAquifero) {
		this.percentualMunicipioAquifero = percentualMunicipioAquifero;
	}
	
}