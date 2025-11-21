
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Este Enum que identifica a situação da Autorização Ambiental de Pesca Amadora.
 */
@Named
public enum SituacaoBoleto {
	EMITIDO(0, "Emitido"), 
	PAGO(1, "Pago"), 
	VENCIDO(2, "Vencido"), 
	CANCELADO(3, "Cancelado"), 
	RESTITUIDO(4, "Restituído"), 
	DUPLICADO(5, "Duplicado"), 
	IMPRESSO(6, "Impresso");

	private SituacaoBoleto(Integer id, String valor) {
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
	 * @return the id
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
		