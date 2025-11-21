package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a situação da Contestação da Coleta.
 */
@Named
public enum SituacaoContestacaoColeta {
	PENDENTE(0, "Pendente"),
	EXCLUIDA(1, "Excluída"),
	CORRIGIDA(2, "Corrigida");

	private SituacaoContestacaoColeta(Integer id, String valor) {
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