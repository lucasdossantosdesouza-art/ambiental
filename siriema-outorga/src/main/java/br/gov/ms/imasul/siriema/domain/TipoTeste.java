
package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum TipoTeste {
/*0*/	CONTINUO("Contínuo"),
/*1*/	ESCALONADO("Escalonado"),
/*2*/	REBAIXAMENTO("Rebaixamento"),
/*3*/	RECARGA("Recarga"),
/*4*/	RECUPERACAO("Recuperação"),
/*5*/	RECUPERACAO_RESIDUAL("Recuperação Residual");

	private TipoTeste(String valor) {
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
		