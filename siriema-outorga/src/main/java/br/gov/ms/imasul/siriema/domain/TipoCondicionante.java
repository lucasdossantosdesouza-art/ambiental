package br.gov.ms.imasul.siriema.domain;

public enum TipoCondicionante {
	
	GERAL(0, "Geral"),
	ESPECIFICA(1, "Específica");
	
	private TipoCondicionante(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	private final Integer id;
	
	private final String valor;

	public String getValor() {
		return valor;
	}

	public Integer getId() {
		return id;
	}
}
