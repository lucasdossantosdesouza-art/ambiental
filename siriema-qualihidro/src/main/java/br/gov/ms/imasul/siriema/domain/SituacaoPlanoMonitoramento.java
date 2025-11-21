package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a situação do Plano de Monitoramento.
 */
@Named
public enum SituacaoPlanoMonitoramento {
	INCOMPLETO("Incompleto"),
	PLANEJADO("Planejado"),
	AUTORIZADO("Autorizado"),
	CANCELADO("Cancelado");

	private SituacaoPlanoMonitoramento(String valor) {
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
		