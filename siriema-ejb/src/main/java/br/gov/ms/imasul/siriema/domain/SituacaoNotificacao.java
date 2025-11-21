
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica as possíveis situações de uma Notificação.
 */
public enum SituacaoNotificacao {
	LAVRADA("Lavrada"),
	DADO_CIENCIA("Dado Ciência"),
	RESPOSTA_PROTOCOLADA("Resposta Protocolada"),
	VENCIDA("Vencida"),
	PARA_ANALISE("Para Análise"),
	CUMPRIDA("Cumprida"),
	PARCIALMENTE_CUMPRIDA("Parcialmente Cumprida"),
	NAO_CUMPRIDA("Não Cumprida");

	private SituacaoNotificacao(String valor) {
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
		