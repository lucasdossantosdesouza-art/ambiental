
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa os tipos possíveis para encaminhamento na Etapa de um processo
 */
public enum TipoEncaminhamentoEtapa {
	ENCAMINHAMENTO_CENTRO_INFORMACAO("Encaminhamento Centro Informação"),
	ENCAMINHAMENTO_OBRIGATORIO("Encaminhamento Obrigatório"),
	ENCAMINHAMENTO_OPCIONAL("Encaminhamento Opcional");

	private TipoEncaminhamentoEtapa(String valor) {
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
		