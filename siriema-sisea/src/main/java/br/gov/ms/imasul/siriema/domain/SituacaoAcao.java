
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a Situação de uma Ação de Educação Ambiental.
 */
@Named
public enum SituacaoAcao {
	ELABORADO("Elaborado"),
	EM_ANDAMENTO("Em andamento"),
	FINALIZADO("Finalizado"),
	PARADO("Parado"),
	CANCELADO("Cancelado");

	private SituacaoAcao(String valor) {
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
		