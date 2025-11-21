package br.com.nexen.florestal.model;


import javax.inject.Named;

/**
 * 
 */
@Named
public enum TipoImovel {
	RURAL("Rural"),
	URBANO("Urbano"),
	OBRAS_LINEARES_AREA_DE_SERVIDAO_ADMINISTRATIVA("Obras Lineares/Área de Servidão Administrativa");

	private TipoImovel(String valor) {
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
		