
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica a Unidade Monetária de Pagamento do Auto de Infração
 */
public enum UnidadeMonetaria {
	REAL("Real", "R$"),
	UFERMS("UFERMS", "UFERMS");

	private UnidadeMonetaria(String valor, String cifrao) {
		this.valor = valor;
		this.cifrao = cifrao;
	}

	/**
	 * 
	 */
	private final String valor;
	
	private final String cifrao;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public String getCifrao() {
		return cifrao;
	}

}
		