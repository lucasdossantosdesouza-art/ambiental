
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica os tipos de Operadores.
 */
public enum TipoParecer {
	TECNICO("Tecnico"),
	JURIDICO("Juridico"),
	VISTORIA("Vistoria");

	private TipoParecer(String valor) {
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
		