
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o sistema de coordenadas de uma projeção
 */
@Named
public enum DominioCorpoDagua {
	ESTADUAL(0, "Estadual"),
	FEDERAL(1, "Federal");

	private DominioCorpoDagua(Integer id, String valor) {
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
	