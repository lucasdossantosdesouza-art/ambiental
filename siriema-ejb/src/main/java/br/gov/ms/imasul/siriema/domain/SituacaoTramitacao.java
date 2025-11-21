
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa o status de Uma tramitação
 */
public enum SituacaoTramitacao {
	ACEITO("Aceito"),
	PENDENTE("Pendente"),
	RECUSADO("Recusado"), 
	CANCELADO("Cancelado");

	private SituacaoTramitacao(String valor) {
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
		