
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as Condições da Vegetação.
 */
@Named
public enum CondicaoVegetacao {
	PRESERVADA("Preservada"),
	DESMATADA("Desmatada");

	private CondicaoVegetacao(String valor) {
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
		