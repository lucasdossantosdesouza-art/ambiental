package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os possíveis Estados de Saúde de um Animal.
 */
@Named
public enum EstadoSaudeAnimal {

	ATROPELADO("Atropelado"),
	BOM("Bom"),
	EM_ÓBITO("Em Óbito"),
	INDETERMINADO("Indeterminado"),
	MACHUCADO("Machucado");

	private EstadoSaudeAnimal(String valor) {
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
		