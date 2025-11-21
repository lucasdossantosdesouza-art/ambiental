
package br.gov.ms.imasul.siriema.domain;

public enum TipoTransferencia {
/*0*/	ORIGEM_CAR("Origem_CAR"),
/*1*/	ORIGEM_PESSOA("Origem_Pessoa");

	TipoTransferencia(String valor) {
		this.valor = valor;
	}

	private final String valor;

	public String getValor() {
		return valor;
	}
}