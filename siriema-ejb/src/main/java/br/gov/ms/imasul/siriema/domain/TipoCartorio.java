
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * 
 */
@Named
public enum TipoCartorio {
	CARTORIO_DE_TITULOS_NOTAS_E_DOCUMENTOS(0, "Cartório de Títulos, Notas e Documentos"),
	CARTORIO_DE_REGISTRO_DE_IMOVEIS_E_HIPOTECAS(1, "Cartório de Registro de Imóveis e Hipotecas");

	private TipoCartorio(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;
	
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

	/**
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}
}
		