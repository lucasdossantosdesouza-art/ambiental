
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o Tempo de Uso do Consumo Humano.
 */
@Named
public enum TempoUso {
	PERMANENTE(0, "Permanente"),
	TEMPORARIO(1, "Temporário");

	private TempoUso(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;

	/**
	 * 
	 */
	private final String valor;

	/**
	 * 
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

}
	