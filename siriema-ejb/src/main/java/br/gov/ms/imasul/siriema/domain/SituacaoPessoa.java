
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que representa as possíveis Situações que a Pessoa pode assumir no AMBIENTAL.
 */
@Named
public enum SituacaoPessoa {
	INADIMPLENTE(0, "Inadimplente"),
	ATIVA(1, "Ativa"),
	PENDENTE(2, "Pendente"),
	NOTIFICADA(3, "Notificada"),
	SUSPENSA(4, "Suspensa");

	private SituacaoPessoa(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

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
}
		