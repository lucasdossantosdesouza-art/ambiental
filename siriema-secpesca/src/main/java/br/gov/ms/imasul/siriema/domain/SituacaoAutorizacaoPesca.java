
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Este Enum que identifica a situação da Autorização Ambiental de Pesca Amadora.
 */
@Named
public enum SituacaoAutorizacaoPesca {
	ATIVA(0, "Ativa"),
	CANCELADA(1, "Cancelada"),
	PENDENTE(2, "Pendente"),
	VENCIDA(3, "Vencida");

	private SituacaoAutorizacaoPesca(Integer id, String valor) {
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
		