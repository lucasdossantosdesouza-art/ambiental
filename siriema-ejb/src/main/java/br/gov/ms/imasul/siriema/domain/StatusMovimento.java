package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

@Named
public enum StatusMovimento {
	DEBITO(0, "Débito"), 
	CREDITO(1, "Crédito");

	private StatusMovimento(Integer id, String valor) {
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
		