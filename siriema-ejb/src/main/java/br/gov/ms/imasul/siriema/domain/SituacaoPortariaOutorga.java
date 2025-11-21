
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa as situações de uma Portaria de Outorga.
 */
public enum SituacaoPortariaOutorga {
/*0*/	RASCUNHO("Rascunho"),
/*1*/	EMITIDA("Emitida"),
/*2*/	VENCIDA("Vencida"),
/*3*/	CANCELADA("Cancelada"),
/*4*/	REVOGADA("Revogada");

	private SituacaoPortariaOutorga(String valor) {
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
		