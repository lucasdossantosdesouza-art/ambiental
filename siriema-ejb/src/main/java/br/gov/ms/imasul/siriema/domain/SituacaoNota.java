
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica as possíveis situações de um Item de uma Notificação.
 */
public enum SituacaoNota {
	LAVRADO("Lavrado"),
	AGUARDANDO_PROTOCOLO("Aguardando Protocolo"),
	PROTOCOLADO("Protocolado"),
	VENCIDO("Vencido"),
	CUMPRIDO("Cumprido"),
	PARCIALMENTE_CUMPRIDO("Parcialmente Cumprido"),
	NAO_CUMPRIDO("Não Cumprido");

	private SituacaoNota(String valor) {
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
		