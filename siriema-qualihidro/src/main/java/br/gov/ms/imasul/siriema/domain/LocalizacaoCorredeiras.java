
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica quais as possíveis Localizações das Corredeiras encontradas no local do Ponto de Monitoramento.&#xD;&#xA;
 */
@Named
public enum LocalizacaoCorredeiras {
	JUSANTE("Jusante"),
	MONTANTE("Montante");

	private LocalizacaoCorredeiras(String valor) {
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
		