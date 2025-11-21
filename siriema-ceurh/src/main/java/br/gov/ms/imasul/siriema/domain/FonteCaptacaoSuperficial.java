/**
 * 
 */
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Classe Enum Fonte de Captação Superficial
 * @author Helton M. Leite
 * @since 22/03/2012
 * @version 1.0
 */
@Named
public enum FonteCaptacaoSuperficial {
	CORPODAGUA(0,"Corpo D'água"),
	ACUDE(1,"Açude");
	
	private final Integer id;
	private final String valor;

	/**
	 * Constructor FonteCaptacaoSuperficial
	 * @param id
	 * @param valor
	 */
	private FonteCaptacaoSuperficial(Integer id, String valor) {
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
