
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os Tipos de Pessoa do sistema: Física, Jurídica ou Técnico.
 */
@Named
public enum TipoPessoa {
	FISICA(0, "Física"),
	JURIDICA(1, "Jurídica"),
	TECNICO(2, "Técnico");

	private TipoPessoa(Integer id, String valor) {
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
		