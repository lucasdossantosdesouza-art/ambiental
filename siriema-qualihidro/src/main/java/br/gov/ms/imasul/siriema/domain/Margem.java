
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica se a Margem é Direita ou Esquerda.
 */
@Named
public enum Margem {
	DIREITA("Direita"),
	ESQUERDA("Esquerda");

	private Margem(String valor) {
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
		