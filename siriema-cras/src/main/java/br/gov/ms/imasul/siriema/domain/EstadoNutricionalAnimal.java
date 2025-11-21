package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os possíveis Estados Nutricionais de um Animal.
 */
@Named
public enum EstadoNutricionalAnimal {
	BOM("Bom"),
	REGULAR("Regular"),
	RUIM("Ruim");

	private EstadoNutricionalAnimal(String valor) {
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
		