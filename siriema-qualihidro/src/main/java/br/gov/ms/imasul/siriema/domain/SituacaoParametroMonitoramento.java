
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica se o valor encontrado para o Parâmetro de Monitoramento está validado ou aprovado.
 */
@Named
public enum SituacaoParametroMonitoramento {
	VALIDADO(0, "Validado"),
	APROVADO(1, "Aprovado");

	private SituacaoParametroMonitoramento(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	private final Integer id;
	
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

	/**
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}
}
		