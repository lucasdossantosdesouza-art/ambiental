
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa os tipos de Area Comprovadas.
 */
public enum TipoAreaDocumentoComprobatorio {
	SERVIDAO_ADMINISTRATIVA("Servidão Administrativa"),
	SERVIDAO_AMBIENTAL("Servidão Ambiental");

	private TipoAreaDocumentoComprobatorio(String valor) {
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
		