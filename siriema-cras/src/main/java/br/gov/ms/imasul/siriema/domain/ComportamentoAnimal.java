package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os possíveis Comportamentos de um Animal.
 */
@Named
public enum ComportamentoAnimal {
	AGRESSIVO("Agressivo"),
	ARREDIO("Arredio"),
	MANSO("Manso");

	private ComportamentoAnimal(String valor) {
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
		