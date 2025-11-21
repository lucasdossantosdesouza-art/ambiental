package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa a Situação de um Processo Administrativo
 */
public enum SituacaoProcesso {
	CANCELADO("Cancelado"),
	PRE_PROCESSO("Pré-Processo"),
	ATIVO("Ativo"),
	INATIVO("Inativo");

	private SituacaoProcesso(String valor) {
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
		