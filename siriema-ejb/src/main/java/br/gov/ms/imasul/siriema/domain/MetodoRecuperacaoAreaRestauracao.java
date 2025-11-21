
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa o Método de Recuperação pretendido para a Área de Restauração proposta para Reserva Legal identificada no Imóvel.
 */
public enum MetodoRecuperacaoAreaRestauracao {
	SOMENTE_REGENERACAO_NATURAL(0, "Somente Regeneração Natural"),
	SOMENTE_RECOMPOSICAO(1, "Somente Recomposição"),
	REGENERACAO_NATURAL_E_RECOMPOSICAO(2, "Regeneração Natural e Recomposição");

	private MetodoRecuperacaoAreaRestauracao(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;
	
	private final String valor;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public Integer getId() {
		return id;
	}

}
		