package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum MetodoIrrigacao {
	PIVO_CENTRAL("Pivô Central"),
	ASPERSAO_CONVENCIONAL("Aspersão Convencional"),
	AUTOPROPELIDO("Autopropelido"),
	GOTEJAMENTO("Gotejamento"),
	MICROASPERSAO("Microaspersão"),
	SULCO("Sulco"),
	INUNDACAO("Inundação"),
	MOLHAMENTO("Molhamento"),
	OUTRO("Outro");

	private MetodoIrrigacao(String valor) {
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
		