
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 *
 */
@Named
public enum TipoImposto {
	ITR(0, "ITR"),
	IPTU(1, "IPTU");

	private TipoImposto(Integer id, String valor) {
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

	public String getTipoImovel(){
		if(this.id == 0){
			return "Rural";
		}else{
			return "Urbano";
		}
	}
}
