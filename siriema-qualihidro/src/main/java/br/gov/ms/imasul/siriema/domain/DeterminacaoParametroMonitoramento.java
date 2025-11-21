package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica como o valor do Parâmetro de Monitoramento é determinado.
 */
@Named
public enum DeterminacaoParametroMonitoramento {
	CAMPO(0, "Campo"),
	LABORATORIO(1, "Laboratório");

	private DeterminacaoParametroMonitoramento(Integer id, String valor) {
		this.id = id;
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
	
	private final Integer id;
	
	/**
	 * 
	 */
	public Integer getId() {
		return id;
	}

}