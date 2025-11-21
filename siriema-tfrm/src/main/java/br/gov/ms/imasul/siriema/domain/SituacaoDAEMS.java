
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a Situação de pagamento de um DAEMS
 */
@Named
public enum SituacaoDAEMS {
	NAO_PAGO("Não pago"),
	PAGO_PARCIALMENTE("Pago parcialmente"),
	PAGO("Pago");

	private SituacaoDAEMS(String valor) {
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
		