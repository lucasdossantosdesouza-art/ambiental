
package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum CategoriaTipoProcessoAdministrativo {
/*0*/	CAR("CAR"),
/*1*/	OUTORGA("Outorga"),
/*2*/	LICENCIAMENTO_AMBIENTAL("Licenciamento Ambiental");

	private CategoriaTipoProcessoAdministrativo(String valor) {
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
		