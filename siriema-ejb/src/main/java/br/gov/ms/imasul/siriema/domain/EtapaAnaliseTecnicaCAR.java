
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica as etapas de Analise Técnica do CAR
 */
public enum EtapaAnaliseTecnicaCAR {
/*0*/	DADOS_GERAIS(0, "Dados gerais"),
/*1*/	DOCUMENTACAO(1, "Documentação"),
/*2*/	AREAS_DO_IMOVEL(2, "Áreas do Imóvel"),
/*3*/	APP(3, "A.P.P."),
/*4*/	RESERVA_LEGAL(4, "Reserva Legal"),
/*5*/	A_U_R(5, "A.U.R."),	
/*6*/	MULTAS_E_TACS(6, "Multas e TACs"),
/*7*/	CONCLUSAO(8, "Conclusão"),
/*8*/	LISTA_VERIFICACOES(7, "Lista de Verificações");

	private EtapaAnaliseTecnicaCAR(Integer id, String valor) {
		this.valor = valor;
		this.id = id;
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
	
	
	
	public static String[] getNomesDasConstantesFormatados(){
		String[] constantes = new String[values().length];
		
		for(int i=0; i < values().length;i++){
			constantes[i] = findById(i).toString().replaceAll("[\\W_]", "").toLowerCase();
		}
		return constantes;
	}
	
	public static String[] getValores(){
		String[] valores = new String[values().length];
		
		for(int i=0; i < values().length;i++){
			valores[i] = findById(i).getValor();
		}
		return valores;
	}
	
	public static EtapaAnaliseTecnicaCAR findById(Integer id){
		for (EtapaAnaliseTecnicaCAR etapa: EtapaAnaliseTecnicaCAR.values()) {
			if(etapa.getId().equals(id)){
				return etapa;
			}
		}
		return null;
	}

	public Integer getId() {
		return id;
	}
}
		