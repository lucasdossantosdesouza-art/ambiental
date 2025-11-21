package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica a Situação de Pagamento do Processo
 */
public enum SituacaoCondicionanteGeralOutorga {
	/* 0 */ATIVA("Ativa"),
	/* 1 */INATIVA("Inativa");

	private SituacaoCondicionanteGeralOutorga(String valor) {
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
