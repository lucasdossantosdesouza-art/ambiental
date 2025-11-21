
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica a Situação da Metodologia de Cálculo
 */
public enum SituacaoMetodologiaCalculo {
/*0*/	ATIVA("Ativa"),
/*1*/	INATIVA("Inativa");

	private SituacaoMetodologiaCalculo(String valor) {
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
		