
package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum SituacaoOficioPendencia {
/*0*/	ABERTO("Aberto"),
/*1*/	ENVIADO("Enviado"),
/*2*/	RESPONDIDO("Respondido"),
/*3*/	ENCERRADO("Encerrado"),
/*4*/	CANCELADO("Cancelado"),
/*5*/	RESOLVIDO("Resolvido"),
/*6*/	NAO_ATENDIDO("Não Atendido");

	private SituacaoOficioPendencia(String valor) {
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
		