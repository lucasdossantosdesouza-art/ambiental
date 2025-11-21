
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os possíveis Tipos de Efluentes que um Ponto de Monitoramento, com Tipo de Sistema Efluente, pode monitorar.
 */
@Named
public enum TipoEfluente {
	DOMESTICO("Doméstico"),
	INDUSTRIAL("Industrial"),
	VEICULAR("Veicular");

	private TipoEfluente(String valor) {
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
		