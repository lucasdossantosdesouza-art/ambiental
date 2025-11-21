package br.gov.ms.imasul.siriema.builder;

import java.io.Serializable;

import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoConflito;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ConflitoPerimetroCar;

public class CriadorDeConflitosDePerimetro implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private CAR car;
	private CAR carConflitante;
	private TipoConflito tipoConflito;
	private Double areaConflito;
	private Double areaConflitoSemBuffer;
	
	public CriadorDeConflitosDePerimetro deCar(CAR car) {
		this.car = car;
		return this;
	}
	
	public CriadorDeConflitosDePerimetro comCar(CAR car) {
		this.carConflitante = car;
		return this;
	}
	
	public CriadorDeConflitosDePerimetro doTipo(TipoConflito tipo) {
		this.tipoConflito = tipo;
		return this;
	}
	
	public CriadorDeConflitosDePerimetro comAreaConflitoIgualA(Double area) {
		this.areaConflito = area;
		return this;
	}
	
	public CriadorDeConflitosDePerimetro comAreaConflitoSemBufferIgualA(Double area) {
		this.areaConflitoSemBuffer = area;
		return this;
	}
	
	public CriadorDeConflitosDePerimetro comCarConflitanteEmSituacao(SituacaoCar situacao){
		this.carConflitante.setSituacaoCar(situacao);
		return this;
	}
	
	public CriadorDeConflitosDePerimetro comCarEmSituacao(SituacaoCar situacao){
		this.car.setSituacaoCar(situacao);
		return this;
	}
	
	public ConflitoPerimetroCar constroi() {
		ConflitoPerimetroCar conflito 
			= new ConflitoPerimetroCar(car, 
					carConflitante, areaConflito, 
					areaConflitoSemBuffer, tipoConflito);
		
		return conflito;
	}
	
}
