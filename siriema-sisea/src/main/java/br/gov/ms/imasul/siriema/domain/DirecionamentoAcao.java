
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica os o direcionamento de uma Ação de Educação Ambiental.
 */
public enum DirecionamentoAcao {
	CRIANCA("Criança"),
	JOVEM("Jovem"),
	ADULTO("Adulto"),
	MELHOR_IDADE("Melhor Idade");

	private DirecionamentoAcao(String valor) {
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
		