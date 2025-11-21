
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os Tipos de Sistema que um Ponto de Monitoramento pode estar inserido.
 */
@Named
public enum TipoSistema {
	ÁGUAS_SUPERFICIAIS("Águas Superficiais"),
	ÁGUAS_SUBTERRANEAS("Águas Subterrâneas"),
	ÁGUAS_TRATADAS("Águas Tratadas"),
	ÁGUAS_PLUVIAIS("Águas Pluviais"),
	ÁGUAS_SERVIDAS("Águas Servidas"),
	ÁGUAS_RESIDUARIAS("Águas Residuárias"),
	AR("Ar"),
	EFLUENTES("Efluentes"),
	SOLO("Solo");

	private TipoSistema(String valor) {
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
		