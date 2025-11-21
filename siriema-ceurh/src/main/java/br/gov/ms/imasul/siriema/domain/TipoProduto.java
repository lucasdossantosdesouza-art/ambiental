
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o Tipo de Produto produzido pela Indústria.
 */
@Named
public enum TipoProduto {
	PRODUTO(0, "Produto"),
	INSUMO(1, "Insumo"),
	INTERMEDIARIO(2, "Intermediário"),
	NA(3, "N/A");

	private TipoProduto(Integer id, String valor) {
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
	