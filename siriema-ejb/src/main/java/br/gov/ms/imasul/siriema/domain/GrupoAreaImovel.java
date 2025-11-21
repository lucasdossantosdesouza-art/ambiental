
package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum GrupoAreaImovel {
	/*0*/    AREAS_DO_IMOVEL(0, "Áreas do Imóvel"),
	/*1*/    APP(1, "Áreas de Preservação Permanente"),
	/*2*/    AREAS_DE_USO_RESTRITO(2, "Áreas de Uso Restrito"),
	/*3*/    RESERVA_LEGAL(3, "Reserva legal"),
	/*4*/    AREAS_PROTEGIDAS_POR_APP(4, "Áreas Protegidas por APP"),
	/*5*/    AREAS_DE_USO_RESTRITO_COM_INCLINACAO(5, "Áreas de Uso Restrito com Inclinação"),
	/*6*/    COBERTURA_DO_SOLO(6, "Cobertura do solo"),
	/*7*/    SERVIDAO_ADMINISTRATIVA(7, "Servidão administrativa"),
	/*8*/    APP_USO_RESTRITO(8, "App/uso restrito"),
	/*9*/    USO_DO_SOLO_AREA_EMBARGADA(9, "Uso do Solo/ Área Embargada");

	private GrupoAreaImovel(Integer codigo, String valor) {
		this.codigo = codigo;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer codigo;
	
	private final String valor;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public Integer getCodigo() {
		return codigo;
	}

}
		