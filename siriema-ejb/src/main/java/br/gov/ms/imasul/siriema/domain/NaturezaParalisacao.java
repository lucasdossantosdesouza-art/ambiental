package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as possíveis naturezas de uma paralisação.
 */
@Named
public enum NaturezaParalisacao {
	FLORESTAL("Florestal"),
	INDUSTRIAL("Industrial"),
	COMERCIAL("Comercial"),
	OUTROS("Outros");

	private NaturezaParalisacao(String valor) {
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
		