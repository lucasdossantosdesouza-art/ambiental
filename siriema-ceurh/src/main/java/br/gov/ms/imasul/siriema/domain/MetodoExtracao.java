
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enun que identifica o Método de Extração utilizado na Mineração.
 */
@Named
public enum MetodoExtracao {
	EXTRACAOEMLEITODERIOLAGOOURESERVATORIO(0, "Extração em Leito de Rio, Lago ou Reservatório"),
	EXTRACAOEMCAVA(1, "Extração em Cava"),
	DESMONTEHIDRAULICO(2, "Desmonte Hidráulico"),
	LAVRAACEUABERTO(3, "Lavra a Céu Aberto"),
	LAVRASUBTERRANEA(4, "Lavra Subterrânea"),
	LAVRADEAGUAMINERAL(5, "Lavra de água mineral, termal, gasosa, potável de mesa ou destinada a fins balneários");

	private MetodoExtracao(Integer id, String valor) {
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
	public Integer getId() {
		return id;
	}

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

}
	