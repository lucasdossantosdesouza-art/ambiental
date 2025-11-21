
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * 
 */
@Named
public enum TipoCadastro {
	NACIONAL(0, "Nacional"),
	ESTRANGEIRA(1, "Estrangeira");

	private TipoCadastro(Integer id, String valor) {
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
	public String getValor() {
		return valor;
	}

	/**
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}
}		