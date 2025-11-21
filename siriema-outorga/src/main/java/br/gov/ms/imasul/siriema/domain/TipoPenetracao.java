
package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum TipoPenetracao {
/*0*/	PARCIAL("Parcial"),
/*1*/	TOTAL("Total");

	private TipoPenetracao(String valor) {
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
		