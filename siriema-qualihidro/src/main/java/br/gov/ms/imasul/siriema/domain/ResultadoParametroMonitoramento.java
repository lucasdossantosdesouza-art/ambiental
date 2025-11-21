
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os possíveis resultados do Parâmetro de Monitoramento.
 */
@Named
public enum ResultadoParametroMonitoramento {
	NAO_CONFORME(0, "Não Conforme"),
	SEM_REFERENCIA(1, "Sem Referência"),
	EM_CONFORMIDADE(2, "Em Conformidade");

	private ResultadoParametroMonitoramento(Integer id, String valor) {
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
		