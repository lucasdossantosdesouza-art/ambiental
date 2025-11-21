package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as possíveis Idades de um Animal.
 */
@Named
public enum IdadeAnimal {
	NEONATO("Neonato"),
	FILHOTE("Filhote"),
	JOVEM("Jovem"),
	ADULTO("Adulto"),
	INDETERMINADO("Indeterminado");

	private IdadeAnimal(String valor) {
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
		