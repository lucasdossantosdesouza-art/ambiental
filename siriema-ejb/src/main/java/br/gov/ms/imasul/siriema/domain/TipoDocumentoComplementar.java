
package br.gov.ms.imasul.siriema.domain;

/**
 * Tipo de um Documento Complementar de Processo Administrativo
 */
public enum TipoDocumentoComplementar{
/*0*/	RETIFICACAO("Complementar de Retificação"),
/*1*/	ANALISE("Complementar de Análise"),
/*2*/	RELATORIO("Relatório de Cumprimento de Outorga");

	private TipoDocumentoComplementar(String valor) {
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
		