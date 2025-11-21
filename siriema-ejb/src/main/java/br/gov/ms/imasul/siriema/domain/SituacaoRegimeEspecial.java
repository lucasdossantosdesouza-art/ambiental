
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que representa as possíveis Situações que a Pessoa pode assumir no AMBIENTAL em relação ao Regime Especial para pagamento de TMF.
 */
@Named
public enum SituacaoRegimeEspecial {
	PENDENTE(0, "Pendente"),
	APROVADO(1, "Aprovado"),
	CANCELADO(2, "Cancelado"),
	NAO_SOLICITADO(3, "Não Solicitado"),
	SUSPENSO(4, "Suspenso");

	private SituacaoRegimeEspecial(Integer id, String valor) {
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
		
