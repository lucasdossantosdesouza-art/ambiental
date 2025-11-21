/**
 * 
 */
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Classe Enum Captação Barramento
 * @author Helton M. Leite
 * @since 22/03/2012
 * @version 1.0
 */
@Named
public enum CaptacaoBarramento {
	SIM(0,"Sim"),
	NAO(1,"Não");
	
	private final Integer id;
	private final String valor;

	/**
	 * Constructor CaptacaoBarramento
	 * @param id
	 * @param valor
	 */
	private CaptacaoBarramento(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}
	/**
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}
	/**
	 * @return the valor
	 */
	public String getValor() {
		return valor;
	}
}
