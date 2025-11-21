
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica os Tipos de Notificações de Processo.
 */
public enum TipoNotificacaoProcesso {
	PARECER("Parecer"),
	DOCUMENTO("Documento"),
	PENDENCIA("Pendência"),
	DESPACHO("Despacho");

	private TipoNotificacaoProcesso(String valor) {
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
		