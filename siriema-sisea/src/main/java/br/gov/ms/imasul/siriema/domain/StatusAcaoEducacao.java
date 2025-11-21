
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica quais as situações de uma Ação de Educação Ambiental.
 */
public enum StatusAcaoEducacao {
/*0*/	INCOMPLETA("Incompleta"),
/*1*/	PRECADASTRO("Pré-Cadastro"),
/*2*/	ENVIADO("Enviado"),
/*3*/	PENDENTE("Pendente"),
/*4*/	APROVADA("Aprovada"),
/*5*/	REPROVADA("Reprovada"),
/*6*/	EMANALISE("Em Analise"),
/*7*/	CANCELADA("Cancelada");

	private StatusAcaoEducacao(String valor) {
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
		