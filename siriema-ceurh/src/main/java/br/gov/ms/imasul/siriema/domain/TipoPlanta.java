
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o Tipo de Planta utilizado pela Termelétrica.
 */
@Named
public enum TipoPlanta {
	CELULACOMBUSTIVEL(0, "Célula-combustivel"),
	CICLOBRAYTON(1, "Ciclo Brayton"),
	CICLOCOMBINADOCC(2, "Ciclo Combinado (CC)"),
	CICLORANKINE(3, "Ciclo Rankine"),
	COGERACAOBOTTOM(4, "Co-geração Bottom"),
	COGERACAOTOP(5, "Co-geração Top");

	private TipoPlanta(Integer id, String valor) {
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
	public Integer getId() {
		return id;
	}

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

}
	