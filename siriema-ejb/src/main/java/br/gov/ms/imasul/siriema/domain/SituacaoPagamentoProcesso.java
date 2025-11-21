
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica a Situação de Pagamento do Processo
 */
public enum SituacaoPagamentoProcesso {
	COBRADO("Cobrado"),
	PAGO("Pago"),
	PARCIALMENTE_PAGO("Parcialmente Pago"),
	INADIMPLENTE("Inadimplente"),
	ISENTO("Isento"),
	PENDENTE("Pendente");

	private SituacaoPagamentoProcesso(String valor) {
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
		