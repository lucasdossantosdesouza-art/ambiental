
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o Tipo de Aproveitamento utilizado pela Hidrelétrica.
 */
@Named
public enum TipoAproveitamento {
	FIODAGUA(0, "Fio D\'água"),
	REGULARIZACAODIARIA(1, "Regularização Diária"),
	REGULARIZACAOMENSAL(2, "Regularização Mensal");

	private TipoAproveitamento(Integer id, String valor) {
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
	