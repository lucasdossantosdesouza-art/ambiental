package br.gov.ms.imasul.siriema.domain;

public enum TipoTemporariedadeTCRAE {
	TEMPORARIA(0,"Temporária"),
	PERPETUA(1,"Perpétua");
	
	private final Integer id;

	private final String valor;
	
	private TipoTemporariedadeTCRAE(Integer id, String valor) {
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
