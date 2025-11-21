package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os Tipos de Bem Apreendido.
 */
@Named
public enum TipoBemApreendido {

	ANIMAIS_SILVESTRES_FAUNA("Animais Silvestres/Fauna"),
	PRODUTOS_SUBPRODUTOS_FAUNA_SILVESTRE("Produtos e Subprodutos da Fauna Silvestre (Nativa)"),
	PRODUTOS_SUBPRODUTOS_FLORA("Produtos e Subprodutos/Flora"),
	SUBSTANCIAS_TOXICAS_PERIGOSAS("Substâncias Tóxicas e Perigosas"),
	ARMAS("Armas"),
	MOTOSSERRAS("Motosserras"),
	VEICULOS("Veículos"),
	BARCOS("Barcos"),
	EQUIPAMENTOS("Equipamentos"),
	PETRECHOS_DE_CACA_E_PESCA("Petrechos de Caça e Pesca"),
	PRODUTOS_QUIMICOS("Produtos Químicos"),
	OUTROS("Outros");

	private TipoBemApreendido(String valor) {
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
		