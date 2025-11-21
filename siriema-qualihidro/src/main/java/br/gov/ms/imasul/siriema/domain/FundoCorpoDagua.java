
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os tipos de Fundo de Corpo D'agua que podem ser encontrados no local de um Ponto de Monitoramento.
 */
@Named
public enum FundoCorpoDagua {
	ENCACHOEIRADO("Encachoeirado"),
	IRREGULAR("Irregular"),
	REGULAR("Regular");

	private FundoCorpoDagua(String valor) {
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
		