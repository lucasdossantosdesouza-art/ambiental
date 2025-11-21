
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o Volume de Água do Corpo D'água.
 */
@Named
public enum VolumeAgua {
	VAZANTE("Vazante"),
	BAIXO("Baixo"),
	NORMAL("Normal"),
	ENCHENDO("Enchendo"),
	CHEIO("Cheio");

	private VolumeAgua(String valor) {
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
		