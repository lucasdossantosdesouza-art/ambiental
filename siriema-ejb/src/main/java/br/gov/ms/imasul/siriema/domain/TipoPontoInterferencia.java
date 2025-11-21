
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o tipo de Ponto de Interferência da Declaração de Uso.
 */
@Named
public enum TipoPontoInterferencia {
	BARRAMENTO(0, "Barramento"),
	CAPTACAOSUBTERRANEA(1, "Captação Subterrânea"),
	CAPTACAOSUPERFICIAL(2, "Captação Superficial"),
	LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES(3, "Lançamento, Transporte e Disposição Final de Efluentes"),
	OUTROSUSOS(4, "Outros Usos");

	private TipoPontoInterferencia(Integer id, String valor) {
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
	