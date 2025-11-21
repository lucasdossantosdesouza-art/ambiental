package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

@Named
public enum TipoSistemaCultivo {
	EXTENSIVO(0, "Extensivo"),
	INTENSIVO(1, "Intensivo"),
	SEMIINTENSIVO(2, "Semi-intensivo");

	private TipoSistemaCultivo(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;

	/**
	 * 
	 */
	private final String valor;

	/**
	 * 
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

}
	