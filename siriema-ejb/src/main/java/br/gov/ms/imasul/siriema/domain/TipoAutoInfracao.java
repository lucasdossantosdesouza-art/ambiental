
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica se o Auto de Infração é do tipo Advertência ou Multa.
 */
public enum TipoAutoInfracao {
	ADVERTENCIA("Advertência"),
	MULTA("Multa");

	private TipoAutoInfracao(String valor) {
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
		