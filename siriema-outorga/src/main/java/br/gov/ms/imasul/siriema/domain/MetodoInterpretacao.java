
package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum MetodoInterpretacao {
/*0*/	ARONSCOTT("Aron-scott"),
/*1*/	BOULTON("Boulton"),
/*2*/	BRUGGEMAN("Bruggeman"),
/*3*/	CHOW("Chow"),
/*4*/	COOPERJACOB("Cooper-jacob"),
/*5*/	DE_GLEE("De glee"),
/*6*/	DIETZ("Dietz"),
/*7*/	ERNSTTHIEM_WALTON("Ernst-thiem walton"),
/*8*/	GOSSELIN("Gosselin"),
/*9*/	HANTUSH("Hantush"),
/*10*/	HANTUSHJACOB("Hantush-jacob"),
/*11*/	HANTUSHTHEIS("Hantush-theis"),
/*12*/	HANTUSHTHOMAS("Hantush-thomas"),
/*13*/	HUISMAN("Huisman"),
/*14*/	HUISMANKEMPERMAN("Huisman-kemperman"),
/*15*/	HURR("Hurr"),
/*16*/	JACOB("Jacob"),
/*17*/	JACOBLOHMAN("Jacob-lohman"),
/*18*/	LOGAN("Logan"),
/*19*/	PAPADOPULOSCOOPER("Papadopulos-cooper"),
/*20*/	PONTO_DE_CULMINACAO("Ponto de culminacao"),
/*21*/	RECUPERACAO_DE_THEIS("Recuperacao de theis"),
/*22*/	STALLMAN("Stallman"),
/*23*/	STENBERG("Stenberg"),
/*24*/	THEIS("Theis"),
/*25*/	THIEMDUPUIT("Thiem-dupuit"),
/*26*/	THIEN("Thien"),
/*27*/	ZANGAR("Zangar");

	private MetodoInterpretacao(String valor) {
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
		