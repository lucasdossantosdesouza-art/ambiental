
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a Situação da Análise.
 */
@Named
public enum SituacaoAnalise {
	PREVISTA("Prevista"),
	REALIZADA("Realizada"),
	JUSTIFICADA("Justificada"),
	REPETIDA("Repetida"),
	DESPREZADA("Desprezada"),
	CANCELADA("Cancelada");

	private SituacaoAnalise(String valor) {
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
		