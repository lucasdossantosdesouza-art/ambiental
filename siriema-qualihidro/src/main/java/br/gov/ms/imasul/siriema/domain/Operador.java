
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os tipos de Operadores.
 */
@Named
public enum Operador {
	ENTRE("Entre"),
	MAIOR_OU_IGUAL_A("Maior ou igual a"),
	MENOR_OU_IGUAL_A("Menor ou igual a"),
	IGUAL_A("Igual a");

	private Operador(String valor) {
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
		