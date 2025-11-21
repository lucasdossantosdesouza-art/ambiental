package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os tipos de ações governamentais.
 */
@Named
public enum TipoAcaoGovernamental {
	SOCIAL("Social"),
	ECONOMICA("Econômica"),
	SOCIOECONOMICA("Socioeconômica"),
	ECOLOGICA("Ecológica");

	private TipoAcaoGovernamental(String valor) {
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