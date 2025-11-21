package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoOcorrenciaAquifero;

/**
 * 
 */
@Entity
@Table(name = "f_MemoriaCalculoCaptacaoSubterranea")
@DiscriminatorValue(value = "mcdhcapsubterranea")
public class MemoriaCalculoCaptacaoSubterranea extends MemoriaCalculoDisponibilidadeHidrica {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double volumeAnualRequerido;
		
	/**
	 * 
	 */
	private Double reservaExplotavelAquiferoAntesOutorga;
		
	/**
	 * 
	 */
	private Double reservaExplotavelAquiferoDepoisOutorga;
		
	/**
	 * 
	 */
	private Double reservaExplotavelAquiferoAfloranteMunicipioAntesOutorga;
		
	/**
	 * 
	 */
	private Double reservaExplotavelAquiferoAfloranteMunicipioDepoisOutorga;
		
	/**
	 * 
	 */
	@JoinColumn(name = "aquifero_id")
	@ManyToOne(targetEntity = CorpoDagua.class)
	private CorpoDagua aquifero;
				
	/**
	 * 
	 */
	@Column(name = "tipoOcorrenciaAquifero_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoOcorrenciaAquifero tipoOcorrenciaAquifero;
				
	/**
	 * 
	 */
	public Double getVolumeAnualRequerido() {
		return this.volumeAnualRequerido;
	}

	/**
	 * 
	 */
	public void setVolumeAnualRequerido(Double volumeAnualRequerido) {
		this.volumeAnualRequerido = volumeAnualRequerido;
	}
		
	/**
	 * 
	 */
	public Double getReservaExplotavelAquiferoAntesOutorga() {
		return this.reservaExplotavelAquiferoAntesOutorga;
	}

	/**
	 * 
	 */
	public void setReservaExplotavelAquiferoAntesOutorga(Double reservaExplotavelAquiferoAntesOutorga) {
		this.reservaExplotavelAquiferoAntesOutorga = reservaExplotavelAquiferoAntesOutorga;
	}
		
	/**
	 * 
	 */
	public Double getReservaExplotavelAquiferoDepoisOutorga() {
		return this.reservaExplotavelAquiferoDepoisOutorga;
	}

	/**
	 * 
	 */
	public void setReservaExplotavelAquiferoDepoisOutorga(Double reservaExplotavelAquiferoDepoisOutorga) {
		this.reservaExplotavelAquiferoDepoisOutorga = reservaExplotavelAquiferoDepoisOutorga;
	}
		
	/**
	 * 
	 */
	public Double getReservaExplotavelAquiferoAfloranteMunicipioAntesOutorga() {
		return this.reservaExplotavelAquiferoAfloranteMunicipioAntesOutorga;
	}

	/**
	 * 
	 */
	public void setReservaExplotavelAquiferoAfloranteMunicipioAntesOutorga(Double reservaExplotavelAquiferoAfloranteMunicipioAntesOutorga) {
		this.reservaExplotavelAquiferoAfloranteMunicipioAntesOutorga = reservaExplotavelAquiferoAfloranteMunicipioAntesOutorga;
	}
		
	/**
	 * 
	 */
	public Double getReservaExplotavelAquiferoAfloranteMunicipioDepoisOutorga() {
		return this.reservaExplotavelAquiferoAfloranteMunicipioDepoisOutorga;
	}

	/**
	 * 
	 */
	public void setReservaExplotavelAquiferoAfloranteMunicipioDepoisOutorga(Double reservaExplotavelAquiferoAfloranteMunicipioDepoisOutorga) {
		this.reservaExplotavelAquiferoAfloranteMunicipioDepoisOutorga = reservaExplotavelAquiferoAfloranteMunicipioDepoisOutorga;
	}
		
	/**
	 * 
	 */
	public CorpoDagua getAquifero() {
		return this.aquifero;
	}

	/**
	 * 
	 */
	public void setAquifero(CorpoDagua aquifero) {
		this.aquifero = aquifero;
	}
					
	/**
	 * 
	 */
	public TipoOcorrenciaAquifero getTipoOcorrenciaAquifero() {
		return this.tipoOcorrenciaAquifero;
	}

	/**
	 * 
	 */
	public void setTipoOcorrenciaAquifero(TipoOcorrenciaAquifero tipoOcorrenciaAquifero) {
		this.tipoOcorrenciaAquifero = tipoOcorrenciaAquifero;
	}
	
	public String getVolumeAnualRequeridoFormatado() {
		return br.gov.ms.imasul.siriema.util.Util.formatNumber(volumeAnualRequerido);
	}
					
}
		