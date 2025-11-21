
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica quais Medidores podem ser utilizados em um Ponto de Monitoramento para medir a Vazão do Corpo D'água.
 */
@Named
public enum MedidorVazao {
	MANUAL("Manual"),
	MEDIDOR_AUTOMATICO("Medidor Automático"),
	NAO_POSSUI("Não Possui"),
	REGUA("Régua");

	private MedidorVazao(String valor) {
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
		