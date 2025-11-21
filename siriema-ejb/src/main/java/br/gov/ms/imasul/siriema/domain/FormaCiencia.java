
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica as formas que uma Pessoa pode tomar ciência de um resultado de uma Fiscalização.
 */
public enum FormaCiencia {
	AR("AR"),
	PESSOALMENTE("Pessoalmente"),
	EDITAL("Edital");

	private FormaCiencia(String valor) {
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
		