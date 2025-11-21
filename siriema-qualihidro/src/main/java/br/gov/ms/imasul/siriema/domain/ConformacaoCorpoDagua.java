
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as Conformações do Corpo D'água que podem ser encontradas no local de um Ponto de Monitoramento.
 */
@Named
public enum ConformacaoCorpoDagua {
	ANASTOMOSADO("Anastomosado"),
	CURVO("Curvo"),
	MEANDRANTE("Meandrante"),
	RETILINEO("Retilíneo");

	private ConformacaoCorpoDagua(String valor) {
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
		