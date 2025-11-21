package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

@Named
public enum SituacaoMovimento {
	PAGO(0, "Pago"), 
	RESTITUIDO(1, "Restituído"),
	CANCELADO(2,"Cancelado"),
	BAIXADO(3,"Baixado");

	private SituacaoMovimento(Integer id, String valor) {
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
		