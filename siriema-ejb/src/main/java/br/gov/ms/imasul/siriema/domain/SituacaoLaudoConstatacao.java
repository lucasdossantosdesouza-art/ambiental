
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as possíeis situações de um Laudo de Constatação.
 */
@Named
public enum SituacaoLaudoConstatacao {
	LAVRADO("Lavrado"),
	DADO_CIENCIA("Dado Ciência"),
	ENVIADO_PARA_ABERTURA_DE_PROCESSO("Enviado para Abertura de Processo");

	private SituacaoLaudoConstatacao(String valor) {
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
		