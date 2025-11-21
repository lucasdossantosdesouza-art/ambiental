
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que representa a Margem do Corpo D'água que o Ponto de Interferência está realizando o Lançamento.
 */
@Named
public enum MargemLancamento {
	DIREITA(0, "Direita"),
	ESQUERDA(1, "Esquerda");

	private MargemLancamento(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;

	/**
	 * 
	 */
	private final String valor;

	/**
	 * 
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

}
	