package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o Sexo do Animal como Feminino, Masculino ou Indeterminado.
 */
@Named
public enum SexoAnimal {
	FEMEA("Fêmea"),
	MACHO("Macho"),
	INDETERMINADO("Indeterminado");

	private SexoAnimal(String valor) {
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
		