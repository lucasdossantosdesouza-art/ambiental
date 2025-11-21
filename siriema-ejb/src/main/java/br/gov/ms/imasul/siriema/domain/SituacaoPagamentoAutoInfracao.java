
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica a Situação de Pagamento do Auto de Infração
 */
public enum SituacaoPagamentoAutoInfracao {
	COBRADO(0, "Cobrado"),
	PAGO(1, "Pago"),
	PARCIALMENTE_PAGO(2, "Parcialmente Pago"),
	INADIMPLENTE(3, "Inadimplente"),
	A_COBRAR(4, "A Cobrar"),
	NAO_SE_APLICA(5, "Não Se Aplica");

	private SituacaoPagamentoAutoInfracao(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;
	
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
	
	/**
	 * 
	 */
	public Integer getId() {
		return id;
	}

}
		