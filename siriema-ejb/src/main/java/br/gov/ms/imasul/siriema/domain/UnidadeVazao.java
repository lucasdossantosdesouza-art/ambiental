
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que representa as Unidades de Medida padrões utilizadas para medição de vazão.
 */
@Named
public enum UnidadeVazao {
	METROS_CUBICOS_POR_HORA(0, "Metros Cúbicos por Hora (m³/h)", "m³/h", 3.6), 
	LITROS_POR_SEGUNDO(1, "Litros por Segundo (L/s)", "L/s", 0.278);

	private UnidadeVazao(Integer id, String valor, String simbolo, Double fator) {
		this.id = id;
		this.valor = valor;
		this.simbolo = simbolo;
		this.fator = fator;
	}

	/**
	 * 
	 */
	private final Integer id;
	
	private final String valor;
	
	private final String simbolo;
	
	private final Double fator;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public Integer getId() {
		return id;
	}
	
	public String getSimbolo() {
		return simbolo;
	}

	public Double getFator() {
		return fator;
	}

}
		