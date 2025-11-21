package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a Situação da Amostra.
 */
@Named
public enum SituacaoAmostra {
	PENDENTE("Pendente"),
	CANCELADA("Cancelada"),
	RECEBIDA("Recebida"),
	JUSTIFICADA("Justificada");

	private SituacaoAmostra(String valor) {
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
		