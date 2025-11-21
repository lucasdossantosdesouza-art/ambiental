package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a situação da Licença.
 */
@Named
public enum SituacaoLicenca {
	EMITIDA(0, "Emitida"),
	SUSPENSA(1, "Suspensa"),
	CANCELADA(2, "Cancelada"),
	GERADA(3, "Gerada"),
	RASCUNHO(4, "Rascunho");

	private SituacaoLicenca(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;

	/**
	 * 
	 */
	private final String valor;

	/**
	 * 
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

}
