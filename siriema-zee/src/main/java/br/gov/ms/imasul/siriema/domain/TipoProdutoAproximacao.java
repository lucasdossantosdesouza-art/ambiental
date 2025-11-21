
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os tipos de produtos gerados em uma Aproximação do Zoneamento Ecológico Econômico (ZEE).
 */
@Named
public enum TipoProdutoAproximacao {
	ZONA_ECOLOGICA_ECONOMICA("Zona Ecológica Econômica"),
	POTENCIAL_CORREDOR_DE_BIODIVERSIDADE("Potencial Corredor de Biodiversidade"),
	ARCO_DE_EXPANSAO("Arco de Expansão"),
	EIXO_DE_DESENVOLVIMENTO("Eixo de Desenvolvimento"),
	POLO_DE_LIGACAO("Pólo de Ligação"),
	INFORMACAO_COMPLEMENTAR("Informação Complementar");

	private TipoProdutoAproximacao(String valor) {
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
		