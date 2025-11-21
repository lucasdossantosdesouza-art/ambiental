package br.gov.ms.imasul.siriema.domain;


public enum ResponsavelRelatorioFotografico {
	TECNICO(0,"Técnico do ÓRGÃO AMBIENTAL"),
	REQUERENTE(1,"Requerente do Processo");


	private ResponsavelRelatorioFotografico(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final Integer id;

	private final String valor;

	public Integer getId() {
		return id;
	}

	/**
	 * 
	 */


	public String getValor() {
		return valor;
	}



}
		