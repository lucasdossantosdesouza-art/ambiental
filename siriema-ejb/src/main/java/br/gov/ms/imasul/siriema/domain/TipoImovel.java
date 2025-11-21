
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;
import java.util.EnumSet;

/**
 * 
 */
@Named
public enum TipoImovel {
	RURAL(0, "Rural"),
	URBANO(1, "Urbano"),
	OBRAS_LINEARES_AREA_DE_SERVIDAO_ADMINISTRATIVA(2, "Obras Lineares/Área de Servidão Administrativa");

	private TipoImovel(Integer id, String valor) {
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

	public static EnumSet<TipoImovel> tiposImovelVersaoAntiga(){
		EnumSet<TipoImovel> tiposImoveis = EnumSet.noneOf(TipoImovel.class);
		tiposImoveis.add(RURAL);
		tiposImoveis.add(URBANO);

		return tiposImoveis;
	}

	public static EnumSet<TipoImovel> tiposImovelVersaoAtual(){
		EnumSet<TipoImovel> tiposImoveisVersaoAtual = EnumSet.noneOf(TipoImovel.class);
		tiposImoveisVersaoAtual.add(URBANO);
		tiposImoveisVersaoAtual.add(OBRAS_LINEARES_AREA_DE_SERVIDAO_ADMINISTRATIVA);

		return tiposImoveisVersaoAtual;
	}
}	