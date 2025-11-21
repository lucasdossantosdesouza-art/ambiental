
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o Trocador de Calor Principal utilizado pela Termelétrica.
 */
@Named
public enum TrocadorCalorPrincipal {
	CICLOABERTO(0, "Ciclo Aberto"),
	TORRESECACOMCONVECCAONATURAL(1, "Torre Seca com Convecção Natural"),
	TORRESECACOMVENTILACAOFORCADA(2, "Torre Seca com Ventilação Forçada"),
	TORREUMIDACOMCONVECCAONATURAL(3, "Torre Úmida com Convecção Natural"),
	TORREUMIDACOMVENTILACAOFORCADA(4, "Torre Úmida com Ventilação Forçada"),
	VENTILACAODIRETA(5, "Ventilação Direta");

	private TrocadorCalorPrincipal(Integer id, String valor) {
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
	