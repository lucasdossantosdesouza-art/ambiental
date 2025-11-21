
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa qual o Domínio de Unidade de Conservação. 
 */
public enum DominioUnidadeConservacao {
	PUBLICO("Público"),
	PRIVADO("Privado");

	private DominioUnidadeConservacao(String valor) {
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
		