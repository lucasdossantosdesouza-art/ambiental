package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica as Categorias de Tipo de Processo.
 */
@Named
public enum CategoriaTipoProcesso {
	LICENCIAMENTO_AMBIENTAL("Licenciamento Ambiental"),
	OUTORGA("Outorga");

	private CategoriaTipoProcesso(String valor) {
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
		