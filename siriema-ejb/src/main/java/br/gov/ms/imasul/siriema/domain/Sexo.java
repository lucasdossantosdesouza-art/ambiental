
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * 
 */
@Named
public enum Sexo {
	MASCULINO(0, "Masculino"),
	FEMININO(1, "Feminino"),
	OUTROS(2, "Outros");

	private Sexo(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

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
		