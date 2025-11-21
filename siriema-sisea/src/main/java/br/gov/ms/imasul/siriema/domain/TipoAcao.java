package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica quais os Tipos de Ação de Educação Ambiental podem existir.
 */
@Named
public enum TipoAcao {
	ACAO_PONTUAL("Ação Pontual"),
	PROJETO("Projeto"),
	PROGRAMA("Programa"),
	CAMPANHA("Campanha"),
	PESQUISA("Pesquisa");

	private TipoAcao(String valor) {
		this.valor = valor;
	}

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

}