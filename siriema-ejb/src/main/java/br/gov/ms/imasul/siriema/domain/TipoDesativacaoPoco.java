package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum TipoDesativacaoPoco {
/*0*/	TEMPORARIA("Temporária"),
/*1*/	PERMANENTE("Permanente");

	private TipoDesativacaoPoco(String valor) {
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
		