package br.gov.ms.imasul.siriema.domain;

public enum SituacaoPagamentoTcrae {
	ISENTO(0, "Isento"),
	PENDENTE(1, "Pendente"),
	PAGO(2, "Pago");

	SituacaoPagamentoTcrae(Integer id, String valor) {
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
		