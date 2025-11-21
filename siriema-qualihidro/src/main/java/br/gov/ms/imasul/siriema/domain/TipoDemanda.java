
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os Tipos de Demandas que determinam a origem da Demanda.
 */
@Named
public enum TipoDemanda {
	ACIDENTE("Acidente"),
	AUTOMONITORAMENTO("Automonitoramento"),
	DENUNCIA("Denúncia"),
	FISCALIZACAO("Fiscalização"),
	MONITORAMENTO("Monitoramento"),
	PROJETO("Projeto"),
	PRESTACAO_DE_SERVICO("Prestação de Serviço");

	private TipoDemanda(String valor) {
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
		