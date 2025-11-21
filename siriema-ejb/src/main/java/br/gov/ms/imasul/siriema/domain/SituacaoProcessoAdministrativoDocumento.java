
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum a Situação do Documento em um processo administrativo
 */
public enum SituacaoProcessoAdministrativoDocumento {
/*0*/	ENTREGUE("Entregue"),
/*1*/	RECUSADO("Recusado"),
/*2*/	ACEITO("Aceito");

	private SituacaoProcessoAdministrativoDocumento(String valor) {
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
		