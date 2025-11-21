
package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum CategoriaProcessoAdministrativo {
/*0*/	CAR("CAR"),
/*1*/	OUTORGA("Outorga"),
/*2*/	LICENCIAMENTO_AMBIENTAL("Licenciamento Ambiental"),
/*3*/	OFICIO_MP("Oficio Ministério Público"),
/*4*/   SOLICITACAO_SERVICO("Solicitação de Serviço");

	private CategoriaProcessoAdministrativo(String valor) {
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
		
