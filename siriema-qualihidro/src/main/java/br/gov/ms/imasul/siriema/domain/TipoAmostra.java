package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o Tipo de Amostra.
 */
@Named
public enum TipoAmostra {
	SIMPLES("Simples"),
	COMPOSTA("Composta"),
	INTEGRAL("Integral");

	private TipoAmostra(String valor) {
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
		