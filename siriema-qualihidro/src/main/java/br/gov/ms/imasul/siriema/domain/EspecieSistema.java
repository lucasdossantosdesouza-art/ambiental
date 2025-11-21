
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as Espécies do Sistema de Águas Superficiais: Lótico ou Lêntico.
 */
@Named
public enum EspecieSistema {
	LENTICO("Lêntico"),
	LOTICO("Lótico"),
	SEMI_LENTICO("Semi-lêntico");

	private EspecieSistema(String valor) {
		this.valor = valor;
	}

	/**
	 *
	 */
	private final String valor;

	/**
	 *
	 */
	public String getValor() {
		return valor;
	}

}
