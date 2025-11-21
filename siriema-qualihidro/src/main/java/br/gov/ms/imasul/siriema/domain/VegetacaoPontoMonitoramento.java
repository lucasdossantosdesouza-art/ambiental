
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as Vegetações que podem ser encontradas no local de um Ponto de Monitoramento.
 */
@Named
public enum VegetacaoPontoMonitoramento {
	ARBOREA("Arbórea"),
	ARBUSTIVA("Arbustiva"),
	AUSENTE("Ausente"),
	RASTEIRA("Rasteira");

	private VegetacaoPontoMonitoramento(String valor) {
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
		