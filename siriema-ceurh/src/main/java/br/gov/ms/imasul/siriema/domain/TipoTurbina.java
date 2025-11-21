
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o Tipo de Turbina utilizado pela Hidrelétrica.
 */
@Named
public enum TipoTurbina {
	KAPLAN(0, "Kaplan"),
	FRANCIS(1, "Francis"),
	BULBO(2, "Bulbo"),
	OUTROS(3, "Outros");

	private TipoTurbina(Integer id, String valor) {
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
	