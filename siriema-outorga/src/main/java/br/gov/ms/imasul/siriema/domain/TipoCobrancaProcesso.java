
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa o Tipo de cobrança do Tipo de processo de Outorga.
 */
public enum TipoCobrancaProcesso {
	EMISSAO_DE_BOLETO("Emissão de boleto"),
	ISENTO("Isento");

	private TipoCobrancaProcesso(String valor) {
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
		