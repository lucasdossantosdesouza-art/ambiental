
package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum GrupoUnidadeConservacao {
	PROTECAO_INTEGRAL(0, "Proteção Integral"),
	USO_SUSTENTAVEL(1, "Uso Sustentável");

	private GrupoUnidadeConservacao(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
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
		