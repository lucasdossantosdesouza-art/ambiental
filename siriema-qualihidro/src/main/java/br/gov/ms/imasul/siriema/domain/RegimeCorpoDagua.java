
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica quais Regimes o Corpo D'água encontrado em um Ponto de Monitoramento pode ter.
 */
@Named
public enum RegimeCorpoDagua {
	EFEMERO("Efêmero"),
	INTERMITENTE("Intermitente"),
	PERENE("Perene");

	private RegimeCorpoDagua(String valor) {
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
		