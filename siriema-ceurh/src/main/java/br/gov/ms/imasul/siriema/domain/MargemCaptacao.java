/**
 * 
 */
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Classe Enum Margem de Captação
 * @author Helton M. Leite
 * @since 22/03/2012
 * @version 1.0
 */
@Named
public enum MargemCaptacao {
	DIREITA(0,"Direita"),
	ESQUERDA(0,"Esquerda");	
	
	private final Integer id;
	private final String valor;
	
	/**
	 * Constructor MargemCaptacao
	 * @param id
	 * @param valor
	 */
	private MargemCaptacao(Integer id, String valor) {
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
