/**
 * 
 */
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Classe Enum Fonte de Captação Subterranea
 * @author Helton M. Leite
 * @since 23/03/2012
 * @version 1.0
 */
@Named
public enum FonteCaptacaoSubterranea {
	POCOTUBULAR(0,"Poço Tubular"),
	POCOCACIMBA(1,"Poço Manual"),
	NASCENTE(2,"Nascente");
	
	private final Integer id;
	private final String valor;

	/**
	 * Constructor FonteCaptacaoSuperficial
	 * @param id
	 * @param valor
	 */
	private FonteCaptacaoSubterranea(Integer id, String valor) {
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
