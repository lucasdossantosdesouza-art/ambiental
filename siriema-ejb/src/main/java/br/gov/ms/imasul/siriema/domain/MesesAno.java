
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Classe Enum Meses do Ano
 * @author Helton M. Leite
 * @since 29/03/2012
 * @version 1.0
 */

@Named
public enum MesesAno {
	JANEIRO(0, "Janeiro"),
	FEVEREIRO(1, "Fevereiro"),
	MARCO(2, "Março"),
	ABRIL(3, "Abril"),
	MAIO(4, "Maio"),
	JUNHO(5, "Junho"),
	JULHO(6, "Julho"),
	AGOSTO(7, "Agosto"),
	SETEMBRO(8, "Setembro"),
	OUTUBRO(9, "Outubro"),
	NOVEMBRO(10, "Novembro"),
	DEZEMBRO(11, "Dezembro");

	private MesesAno(Integer id, String valor) {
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
	
	/**
	 * Retorna o nome do mês segundo seu número
	 * 
	 * @param numeroMes Inteiro que representa o valor numérico do mês
	 * @return <b>valor</b> String correpondente ao nome do mês
	 */
	public static String getValorByNumeroMes(Integer numeroMes){
		for (MesesAno mesesAno : values()) {
			if((mesesAno.getId()+1) == numeroMes){
				return mesesAno.getValor();
			}
		}
		
		return "";
	}
}
	