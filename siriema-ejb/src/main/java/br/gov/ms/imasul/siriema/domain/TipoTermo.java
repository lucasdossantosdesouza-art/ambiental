package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os Tipos de Termo.
 */
@Named
public enum TipoTermo {

	APREENSAO("Apreensão"),
	PARALISACAO("Paralisação"),
	DOACAO("Doação"),
	FIEL_DEPOSITARIO("Fiel Depositário"),
	SOLTURA("Soltura");


	private TipoTermo(String valor) {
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
		