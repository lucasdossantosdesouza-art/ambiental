package br.gov.ms.imasul.siriema.domain;

public enum RegimeDeUso {

	//RPPN(0,"Reserva Particular do Patrimônio Natural (RPPN)"),
	SERVIDAO_AMBIENTAL(1,"Servidão Ambiental"),
	REMANESCENTE_EXCEDENTE_RESERVA_LEGAL(2,"Remanescente Excedente a Reserva Legal"),
	RESERVA_LEGAL_SOBRE_PERCENTUAL_EXCEDENTE_DE_RESERVA_LEGAL_SUPERIOR_A_20(2,"Reserva Legal sobre percentual excedente de Reserva Legal Superior a 20%");
	
	private final Integer id;
	
	private final String valor;
	
	private RegimeDeUso(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	public Integer getId() {
		return id;
	}

	public String getValor() {
		return valor;
	}
	
	

}
