/**
 * 
 */
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Classe Enum Forma de Captação
 * @author Helton M. Leite
 * @since 22/03/2012
 * @version 1.0
 */
@Named
public enum FormaCaptacao {
	BOMBEAMENTO(0, "Bombeamento"),
	GRAVIDADE(1, "Gravidade"),
	RODADAGUA(2, "Roda D'água"),
	ARIETE(3, "Aríete"),
	CAMINHAO_PIPA(4, "Caminhão Pipa");
	
	
	private final Integer id;
	private final String valor;
	
	/**
	 * Constructor FormaCaptacao 
	 * @param id
	 * @param valor
	 */
	private FormaCaptacao(Integer id, String valor) {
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
