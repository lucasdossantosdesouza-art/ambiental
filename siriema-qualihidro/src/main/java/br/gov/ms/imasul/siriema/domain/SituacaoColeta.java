package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a situação da Coleta.
 */
@Named
public enum SituacaoColeta {
	PENDENTE(0, "Pendente"),
	CANCELADA(1, "Cancelada"),
	REALIZADA(2, "Realizada"),
	JUSTIFICADA(3, "Justificada"),
	VALIDADA(4, "Validada"),
	APROVADA(5, "Aprovada");

	private SituacaoColeta(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	private final Integer id;
	
	private final String valor;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	/**
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}
}