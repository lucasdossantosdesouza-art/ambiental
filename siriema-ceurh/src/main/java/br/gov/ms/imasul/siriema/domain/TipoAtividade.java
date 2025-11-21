package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

@Named
public enum TipoAtividade {
	ALEVINAGEM(0, "Alevinagem"),
	CRIAERECRIA(1, "Cria e Recria"),
	ENGORDA(2, "Engorda");

	private TipoAtividade(Integer id, String valor) {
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
	