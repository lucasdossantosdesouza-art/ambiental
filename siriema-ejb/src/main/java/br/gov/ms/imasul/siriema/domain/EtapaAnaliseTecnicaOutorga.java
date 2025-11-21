
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica as etapas de Analise Técnica do CAR
 */
public enum EtapaAnaliseTecnicaOutorga {
/*0*/	DOCUMENTACAO("Documentação"),
/*1*/	DISPONIBILIDADE_HIDRICA("Disponibilidade Hídrica"),
/*2*/	ANALISE_DO_EMPREENDIMENTO("Análise do Empreendimento"),
/*3*/	CONCLUSAO("Conclusão");

	private EtapaAnaliseTecnicaOutorga(String valor) {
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
	
	public static String[] getNomesDasConstantesFormatados(){
		String[] constantes = new String[values().length];
		
		for(int i=0; i<values().length;i++){
			constantes[i] = values()[i].toString().replaceAll("[\\W_]", "").toLowerCase();
		}
		return constantes;
	}

	public static String[] getNomesDasConstantesFluxoTransferenciaFormatados(){
		String[] constantes = new String[2];

		constantes[0] = values()[0].toString().replaceAll("[\\W_]", "").toLowerCase();
		constantes[1] = values()[3].toString().replaceAll("[\\W_]", "").toLowerCase();

		return constantes;
	}
	
	public static String[] getValores(){
		String[] valores = new String[values().length];
		
		for(int i=0; i<values().length;i++){
			valores[i] = values()[i].getValor();
		}
		return valores;
	}

	public static String[] getValoresFluxoTransferencia(){
		String[] valores = new String[2];

		valores[0] = values()[0].getValor();
		valores[1] = values()[3].getValor();

		return valores;
	}

	public static EtapaAnaliseTecnicaOutorga[] getValuesFluxoTransferencia() {
		EtapaAnaliseTecnicaOutorga[] values = new EtapaAnaliseTecnicaOutorga[2];

		values[0] = values()[0];
		values[1] = values()[3];

		return values;
	}
}
		