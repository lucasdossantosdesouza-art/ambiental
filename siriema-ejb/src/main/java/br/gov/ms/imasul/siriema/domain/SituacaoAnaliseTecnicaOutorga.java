
package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum SituacaoAnaliseTecnicaOutorga {
/*0*/	DEFERIDA("Deferida"),
/*1*/	INDEFERIDA("Indeferida"),
/*2*/	NAO_CONCLUIDA("Não concluída");

	private SituacaoAnaliseTecnicaOutorga(String valor) {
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
		