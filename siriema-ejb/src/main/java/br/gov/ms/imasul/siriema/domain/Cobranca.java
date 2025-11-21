
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os tipos de cobrança para um tipo de processo.
 */
@Named
public enum Cobranca {
	EMISSAO_DE_BOLETO("Emissão de Boleto"),
	ISENTO("Isento");

	private Cobranca(String valor) {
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
		