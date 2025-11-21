
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a Situação da Declaração da TFRM.
 */
@Named
public enum SituacaoDeclaracaoTFRM {
	CANCELADA("Cancelada"),
	EMITIDA("Emitida"),
	SEM_MOVIMENTACAO("Sem Movimentação");

	private SituacaoDeclaracaoTFRM(String valor) {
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
		