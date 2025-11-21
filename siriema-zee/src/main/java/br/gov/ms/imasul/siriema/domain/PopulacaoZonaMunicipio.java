package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a representatividade populacional do Município na Zona Ecológica Econômica.
 */
@Named
public enum PopulacaoZonaMunicipio {
	MAIS_POPULOSO("Mais Populoso"),
	MENOS_POPULOSO("Menos Populoso"),
	INTERMEDIARIO("Intermediário");

	private PopulacaoZonaMunicipio(String valor) {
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