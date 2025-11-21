
package br.gov.ms.imasul.siriema.domain;

/**
 * Essa entidade representa uma unidade métrica.
 */
public enum UnidadeMedidaAmostra {
	LITRO("Litro (L)"),
	MILILITRO("Mililitro (mL)"),
	GRAMA("Grama (g)"),
	QUILOGRAMA("Quilograma (kg)");

	private UnidadeMedidaAmostra(String valor) {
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
		