
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa qual a situação do movimento
 */
public enum SituacaoMovimentoCompensacao {
/*0*/	PENDENTE("Pendente"),
/*1*/	AGUARDANDOAPROVACAO("Aguardando Aprovação"),
/*2*/	CANCELADO("Cancelado"),
/*3*/	VENCIDO("Vencido"),
/*4*/	APROVADO("Aprovado");

	private SituacaoMovimentoCompensacao(String valor) {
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
		