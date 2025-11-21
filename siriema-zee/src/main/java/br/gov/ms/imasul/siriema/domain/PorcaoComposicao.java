package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a porção do Município na composição de determinada divisão territorial geográfica.
 */
@Named
public enum PorcaoComposicao {
	SEDE("Sede"),
	PARTE("Parte");

	private PorcaoComposicao(String valor) {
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