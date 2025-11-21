package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os possíveis Tipos de Destinação dos Animais.
 */
@Named
public enum TipoDestinacaoAnimal {
	CRIADOURO_COMERCIAL("Criadouro Comercial"),
	CRIADOURO_CONSERVACIONISTA("Criadouro Conservacionista"),
	FIEL_DEPOSITARIO("Fiel Depositário"),
	FUGA("Fuga"),
	INSTITUICAO_CIENTIFICA("Instituição Científica"),
	OUTRO("Outro"),
	SOLTURA("Soltura"),
	ZOOLOGICO("Zoológico");

	private TipoDestinacaoAnimal(String valor) {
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
		