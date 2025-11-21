
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que representa os possíveis Tipos de Identificação da Pessoa.
 */
@Named
public enum TipoIdentificacaoPessoa {
	CPF(0, "CPF"),
	PASSAPORTE(1, "Passaporte"),
	CNPJ(2, "CNPJ"),
	IDENTIFICACAO_ESTRANGEIRA(3, "Identificação Estrangeira");

	private TipoIdentificacaoPessoa(Integer id, String valor) {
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
		