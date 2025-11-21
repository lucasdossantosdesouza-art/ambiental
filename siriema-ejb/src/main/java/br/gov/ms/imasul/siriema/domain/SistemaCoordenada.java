
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o sistema de coordenadas de uma projeção
 */
@Named
public enum SistemaCoordenada {
	LATLONG(0, "LatLong"),
	UTM(1, "UTM"),
	POLYCONIC(2, "Polyconic");

	private SistemaCoordenada(Integer id, String valor) {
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
	