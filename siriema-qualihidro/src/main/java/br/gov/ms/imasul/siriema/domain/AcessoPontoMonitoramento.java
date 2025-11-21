
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as possíeis Formas de Acesso a um Ponto de Monitoramento.
 */
@Named
public enum AcessoPontoMonitoramento {
	BARCO("Barco"),
	MARGEM("Margem"),
	PONTE("Ponte"),
	OUTRO("Outro");

	private AcessoPontoMonitoramento(String valor) {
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
		