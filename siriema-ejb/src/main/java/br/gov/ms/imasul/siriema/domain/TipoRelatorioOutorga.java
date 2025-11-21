
package br.gov.ms.imasul.siriema.domain;

/**
 * Tipos de uma Portaria de Outorga.
 */
public enum TipoRelatorioOutorga {
/*0*/	PORTARIADEOUTORGA("Portaria de Outorga"), 
/*1*/	AUTORIZACAOPARADESATIVACAODEPOCOTUBULAR("Autorização para Desativação de Poço Tubular");

	private TipoRelatorioOutorga(String valor) {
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
		