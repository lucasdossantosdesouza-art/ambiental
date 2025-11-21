
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica o tipo de Relação de Propriedade/Posse.
 */
public enum TipoRelacaoPosse {
	PROPRIEDADE("Propriedade"),
	POSSE("Posse"),
	CONCESSAO("Concessão");

	private TipoRelacaoPosse(String valor) {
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
		