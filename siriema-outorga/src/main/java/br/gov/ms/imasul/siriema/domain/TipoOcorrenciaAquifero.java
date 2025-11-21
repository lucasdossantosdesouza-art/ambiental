package br.gov.ms.imasul.siriema.domain;

public enum TipoOcorrenciaAquifero {
	AFLORANTE("Aflorante"),
	CONFINADO("Confinado");

	private TipoOcorrenciaAquifero(String valor) {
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
		