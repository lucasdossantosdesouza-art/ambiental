
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica quais as Áreas de Abrangências da Ação de Educação Ambiental podem existir.
 */
@Named
public enum AreaAbrangenciaAcao {
	INTERNACIONAL("Internacional"),
	NACIONAL("Nacional"),
	REGIONAL("Regional"),
	ESTADUAL("Estadual"),
	MUNICIPAL("Municipal"),
	INSTITUCIONAL("Institucional"),
	UPG("UPG");

	private AreaAbrangenciaAcao(String valor) {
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
		