
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a situação da Pendência.
 */
@Named
public enum SituacaoPendencia {
	ABERTA(0, "Aberta"),
	RESOLVIDA(1, "Resolvida"),
	CANCELADA(2, "Cancelada"),
	INFORMADA(3, "Informada");

	private SituacaoPendencia(Integer id, String valor) {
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
	