
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que representa os possíveis Tipos de Relação entre duas Pessoas.
 */
@Named
public enum TipoRelacaoPessoa {
	PROCURADOR(0, "Procurador/Designado"),
	REPRESENTANTE_LEGAL(1, "Representante Legal");

	private TipoRelacaoPessoa(Integer id, String valor) {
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
		