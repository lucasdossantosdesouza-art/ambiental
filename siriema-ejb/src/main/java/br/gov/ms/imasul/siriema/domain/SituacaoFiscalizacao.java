package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as possíeis situações de uma Fiscalização.
 */
@Named
public enum SituacaoFiscalizacao {
	PENDENTE("Pendente"),
	REALIZADA("Realizada");

	private SituacaoFiscalizacao(String valor) {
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