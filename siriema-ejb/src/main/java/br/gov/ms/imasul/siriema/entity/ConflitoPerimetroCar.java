package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoConflito;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa um conflito de períemtro entre dois CAR
 */
@Entity
@Table(name = "f_ConflitoPerimetroCar")
@NamedQueries({
		@NamedQuery(name = "ConflitoPerimetroCar.findAllByCAR", query = "Select a1 From ConflitoPerimetroCar a1 " +
				"join ProcessoAdministrativo a2 on a2 = a1.carConflitante Where a1.car = :cAR and a2.ativo = true"),
		@NamedQuery(name = "ConflitoPerimetroCar.findAllByCarOrCarConflitante", query = "Select a1 From ConflitoPerimetroCar a1 Where a1.car = :cAR Or a1.carConflitante = :carConflitante"),
		@NamedQuery(name = "ConflitoPerimetroCar.findAllByCarConflitante", query = "Select a1 From ConflitoPerimetroCar a1 Where a1.carConflitante = :carConflitante"),
		@NamedQuery(name = "ConflitoPerimetroCar.findAllByTipoConflito", query = "Select a1 From ConflitoPerimetroCar a1 Where a1.carConflitante = :carConflitante And a1.tipoConflito = :tipoConflito"),
		@NamedQuery(name = "ConflitoPerimetroCar.findAllByCarConflitosFindSituacao", query = "Select a1 From ConflitoPerimetroCar a1 Where a1.carConflitante = :carConflitante"
				+ " and a1.car.situacaoCar in :situacoes and a1.car.ativo = true"),
		@NamedQuery(name = "ConflitoPerimetroCar.findConflitoByCarAndCarConflito", query = "Select a1 From ConflitoPerimetroCar a1 Where a1.car = :cAR And a1.carConflitante = :carConflitante"),
		@NamedQuery(name = "ConflitoPerimetroCar.findConflitoByTipoConflitoAndCarOrCarConflito", query = "Select a1 From ConflitoPerimetroCar a1 Where a1.tipoConflito = :tipoConflito and (a1.car = :cAR or a1.carConflitante = :carConflitante)"),
		@NamedQuery(name = "ConflitoPerimetroCar.findAllByCarAndTipo", query = "Select a1 From ConflitoPerimetroCar a1 Where a1.car = :car And a1.tipoConflito = :tipoConflito")})
public class ConflitoPerimetroCar extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Conflitos entres dois CAR, em que o perímetro de um sobrepõe mais que 90%
	 * do perímetro do outro.
	 */
	@JoinColumn(name = "cAR_id")
	@OneToOne(targetEntity = CAR.class)
	private CAR car;

	/**
	 * CAR em que seu perímetro sobrepõe mais de 90% o perímetro de outro CAR.
	 */
	@JoinColumn(name = "carConflitante_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR carConflitante;
	
	private Double areaConflito;
	
	private Double areaConflitoSemBuffer;
	
	@Enumerated(EnumType.ORDINAL)
	@Column(name = "tipoConflito_id")
	private TipoConflito tipoConflito;

	public ConflitoPerimetroCar(CAR car, CAR carConflitante, Double areaConflito, Double areaConflitoSemBuffer, TipoConflito tipoConflito) {
		super();
		this.car = car;
		this.carConflitante = carConflitante;
		this.areaConflito = areaConflito;
		this.areaConflitoSemBuffer = areaConflitoSemBuffer;
		this.tipoConflito = tipoConflito;
	}
	
	public ConflitoPerimetroCar(CAR car, CAR carConflitante,
			Double areaConflito, TipoConflito tipoConflito) {
		super();
		this.car = car;
		this.carConflitante = carConflitante;
		this.areaConflito = areaConflito;
		this.tipoConflito = tipoConflito;
	}



	public ConflitoPerimetroCar(CAR car, CAR carConflitante) {
		this.car = car;
		this.carConflitante = carConflitante;
	}
	
	public ConflitoPerimetroCar() {
	}

	/**
	 * 
	 */
	public CAR getCAR() {
		return this.car;
	}

	/**
	 * 
	 */
	public void setCAR(CAR cAR) {
		this.car = cAR;
	}

	/**
	 * 
	 */
	public CAR getCarConflitante() {
		return this.carConflitante;
	}

	/**
	 * 
	 */
	public void setCarConflitante(CAR carConflitante) {
		this.carConflitante = carConflitante;
	}

	public Double getAreaConflito() {
	    return areaConflito;
	}

	public void setAreaConflito(Double areaConflito) {
	    this.areaConflito = areaConflito;
	}

	public TipoConflito getTipoConflito() {
	    return tipoConflito;
	}

	public void setTipoConflito(TipoConflito tipoConflito) {
	    this.tipoConflito = tipoConflito;
	}

	public Double getAreaConflitoSemBuffer() {
		return areaConflitoSemBuffer;
	}

	public void setAreaConflitoSemBuffer(Double areaConflitoSemBuffer) {
		this.areaConflitoSemBuffer = areaConflitoSemBuffer;
	}

}
