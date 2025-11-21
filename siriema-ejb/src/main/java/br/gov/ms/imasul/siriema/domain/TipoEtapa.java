
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa os tipos de Etapa de um processo durante sua Tramitação
 */
public enum TipoEtapa {
	PRE_PROCESSO("Pré-Processo"),
	UNIDADE_CONSERVACAO("Unidade Conservação"),
	VISTORIA("Vistoria"),
	ARQUIVO_DEFERIDO("Arquivo Deferido"),
	TRANSICAO("Transição"),
	ARQUIVO_INDEFERIDO("Arquivo Indeferido"),
	CONCLUIDO("Concluído"),
	UNICA("Única"),
	FINAL("Final");

	private TipoEtapa(String valor) {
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
		