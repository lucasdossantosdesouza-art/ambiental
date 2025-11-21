package br.com.nexen.florestal.model;

public enum SituacaoProcessoDocumento {

	PENDENTE(0,"Pendente"),
	APROVADO(1,"Aprovado"),
	RECUSADO(2,"Recusado");
	
	SituacaoProcessoDocumento(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	private final Integer id;

	private final String valor;

	public Integer getId() {
		return id;
	}

	public String getValor() {
		return valor;
	}
}
