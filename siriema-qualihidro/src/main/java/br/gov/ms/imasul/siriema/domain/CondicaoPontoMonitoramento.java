
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as Condições que podem ser encontradas no local de um Ponto de Monitoramento.&#xD;&#xA;
 */
@Named
public enum CondicaoPontoMonitoramento {
	DESAGREGACAO("Desagregação"),
	ESTAVEIS("Estáveis");

	private CondicaoPontoMonitoramento(String valor) {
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
		