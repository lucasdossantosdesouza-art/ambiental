package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os Tipos de Destinação de Bens Apreendidos.
 */
@Named
public enum TipoDestinacaoBem {
	DOACAO("Doação"),
	PERDIMENTO("Perdimento"),
	PERDIMENTO_POR_INFIDELIDADE("Perdimento por Infidelidade"),
	RESTITUICAO("Restituição");

	private TipoDestinacaoBem(String valor) {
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
		