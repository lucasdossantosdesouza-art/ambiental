
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica as possíveis situações de pagamento de um CAR.
 * @author Rayner Correa
 * @since 02/07/2014
 * @version 1.0
 */
public enum SituacaoPagamentoCar {
	ISENTO(0, "Isento"),
	PENDENTE(1, "Pendente"),
	PAGO(2, "Pago");

	private SituacaoPagamentoCar(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;
	
	private final String valor;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public Integer getId() {
		return id;
	}

}
		