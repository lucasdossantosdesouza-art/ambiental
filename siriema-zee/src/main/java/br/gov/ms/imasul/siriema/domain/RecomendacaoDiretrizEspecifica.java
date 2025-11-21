package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as possíveis Recomendações de uma Diretriz Específica de Uso do Solo.
 */
@Named
public enum RecomendacaoDiretrizEspecifica {
	RECOMENDADA("Recomendada"),
	RECOMENDADA_SOB_MANEJO_ESPECIAL("Recomendada sob Manejo Especial"),
	NAO_RECOMENDADA("Não Recomendada");

	private RecomendacaoDiretrizEspecifica(String valor) {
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