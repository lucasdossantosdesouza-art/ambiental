
package br.gov.ms.imasul.siriema.domain;

/**
 * Tipos de uma Portaria de Outorga.
 */
public enum TipoPortariaOutorga {
/*0*/	DEFERIMENTO("Deferimento"), //DEFERIMENTO
/*1*/	INDEFERIMENTODEPEDIDO("Indeferimento de Pedido"); //INDEFERIMENTO de PEDIDO

	private TipoPortariaOutorga(String valor) {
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
		