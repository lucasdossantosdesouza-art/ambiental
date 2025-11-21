
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que representa os possíveis Estados Civís de uma Pessoa Física.
 */
@Named
public enum EstadoCivil {
	SOLTEIRO(0, "Solteiro"),
	CASADO(1, "Casado"),
	SEPARADO(2 ,"Separado"),
	DIVORCIADO(3, "Divorciado"),
	VIUVO(4, "Viúvo"),
	UNIAO_ESTAVEL(5, "União Estável");

	private EstadoCivil(Integer id, String valor) {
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