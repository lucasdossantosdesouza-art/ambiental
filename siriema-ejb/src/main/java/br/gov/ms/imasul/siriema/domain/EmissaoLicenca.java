
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os tipos de emissão de licença para um tipo de processo.
 */
@Named
public enum EmissaoLicenca {
	MANUAL("Manual"),
	AUTOMATICO("Automático"),
	ESPECIAL("Especial");

	private EmissaoLicenca(String valor) {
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
		