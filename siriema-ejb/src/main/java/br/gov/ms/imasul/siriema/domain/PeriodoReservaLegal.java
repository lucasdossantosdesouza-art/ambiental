package br.gov.ms.imasul.siriema.domain;

import java.util.EnumSet;

/**
 * Enum que representa em qual período a Reserva Legal do Imóvel foi submetida à legislação
 */
public enum PeriodoReservaLegal {
	A_PARTIR_DE_22_07_2008(0, "A partir de 22/07/2008", "Lei nº 12.651 de 25 de maio de 2012", "PERIODO_A_PARTIR_22_07_2008"),
	DE_21_01_2001_A_21_07_2008(1, "21/01/2001 a 21/07/2008", "MP nº 2.166-67 de 21 de janeiro de 2001", "PERIODO_21_01_2001_A_21_07_2008"),
	DE_27_12_2000_A_20_01_2001(2, "27/12/2000 a 20/01/2001", "MP nº 2.080 de 21 de janeiro de 2001", "PERIODO_27_12_2000_A_20_01_2001"),
	DE_14_12_1998_A_26_12_2000(3, "14/12/1998 a 26/12/2000", "MP nº 1.736-19/31 de 14 dezembro de 1998, MP nº 1.885-38/44 de 29 de junho de 1999 a MP nº 1.956 de 09 de dezembro de 1999", "PERIODO_14_12_1998_A_26_12_2000"),
	DE_11_12_1997_A_13_12_1998(4, "11/12/1997 a 13/12/1998", "MP nº 1.605-18 de 11 de dezembro de 1997", "PERIODO_11_12_1997_A_13_12_1998"),
	DE_25_07_1996_A_10_12_1997(5, "25/07/1996 a 10/12/1997", "MP nº 1.511-1 de 25 de junho de 1996", "PERIODO_25_07_1996_A_10_12_1997"),
	DE_19_10_1994_A_24_07_1996(6, "19/10/1994 a 24/07/1996", "Decreto nº 1.282 de 19 de outubro de 1994", "PERIODO_19_10_1994_A_24_07_1996"),
	DE_18_07_1989_A_18_10_1994(7, "18/07/1989 a 18/10/1994", "Lei nº 7.803 de 18 de julho de 1989", "PERIODO_18_07_1989_A_18_10_1994"),
	DE_15_09_1965_A_17_07_1989(8, "15/09/1965 a 17/07/1989", "Lei nº 4.771 de 15 de setembro de 1965", "PERIODO_15_09_1965_A_17_07_1989"),
	DE_23_01_1934_A_14_09_1965(9, "23/01/1934 a 14/09/1965", "Decreto Lei nº 23.793 de 23 de janeiro de 1934", "PERIODO_23_01_1934_A_14_09_1965"),
	ANTERIOR_A_23_01_1934(10, "Anterior a 23/01/1934", "", "PERIODO_ANTERIOR_23_01_1934");

	private PeriodoReservaLegal(Integer id, String valor, String descricao, String codigoSICAR) {
		this.descricao = descricao;		
		this.valor = valor;
		this.id = id;
		this.codigoSICAR = codigoSICAR;
	}

	private final Integer id;
	
	private final String valor;
	
	private final String descricao;
	
	private final String codigoSICAR;
	
	public String getDescricao() {
		return descricao;
	}

	public String getValor() {
		return valor;
	}
	
	public Integer getId() {
		return id;
	}
	
	public String getCodigoSICAR() {
		return codigoSICAR;
	}
	
	public boolean isAnterior1989(){
		return EnumSet.of(DE_15_09_1965_A_17_07_1989, DE_23_01_1934_A_14_09_1965, ANTERIOR_A_23_01_1934).contains(this);
	}
}
		