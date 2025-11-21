package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que representa a Forma de Lançamento do Efluente no Ponto de
 * Interferência.
 */
@Named
public enum FormaLancamento {
	CONTINUA(0, "Contínua"), BATELADA(1, "Batelada");

	private FormaLancamento(Integer id, String valor) {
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
