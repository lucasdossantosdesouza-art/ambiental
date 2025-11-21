
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o status da declaracao de atividade isenta
 */
@Named
public enum StatusDeclaracaoAtividadeIsenta {
	EMITIDO(0,"Emitido"),
	CANCELADO(1,"Cancelado");

	private StatusDeclaracaoAtividadeIsenta(Integer id , String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final String valor;
	private final Integer id;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public Integer getId() {
		return id;
	}
}
		