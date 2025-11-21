package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as Classes de seres vivos.
 */
@Named
public enum ClasseEspecieAnimal {
	AVE("Ave"),
	MAMMALIA("Mammalia"),
	REPTILIA("Reptilia"),
	OUTRAS("Outras"),
	AVE_PASSERIFORMES("Ave - Passeriformes");

	private ClasseEspecieAnimal(String valor) {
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
		