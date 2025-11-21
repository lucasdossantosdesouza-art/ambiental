package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

@Named
public enum TipoCultura {
	AGRICULTURA(0, "Agricultura"),
	AQUICULTURA(1, "Aqüicultura");

	
	private final Integer id;
	private final String nome;
	

	private TipoCultura(Integer id, String nome) {
		this.id = id;
		this.nome = nome;
	}

	public String getnome() {
		return this.nome;
	}
	
	public String getvalor() {
		return this.nome;
	}

	/**
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}
}
