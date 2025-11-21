
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa os tipos de Tramitações
 */
public enum TipoTramitacao {
	NORMAL("Normal"),
	RETENCAO("Retenção"),
	ASSUMIDO("Assumido");

	private TipoTramitacao(String valor) {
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
		