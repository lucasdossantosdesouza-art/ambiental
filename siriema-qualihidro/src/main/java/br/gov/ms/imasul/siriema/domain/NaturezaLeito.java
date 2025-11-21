
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as possíveis Naturezas de Leito do Curso D'água encontradas no local de um Ponto de Monitoramento.
 */
@Named
public enum NaturezaLeito {
	ARENOSO("Arenoso"),
	ARGILOSO("Argiloso"),
	LODOSO("Lodoso"),
	OUTROS("Outros"),
	ROCHOSO("Rochoso"),
	SEIXO("Seixo");

	private NaturezaLeito(String valor) {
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
		