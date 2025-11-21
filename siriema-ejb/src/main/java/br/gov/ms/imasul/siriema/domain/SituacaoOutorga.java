package br.gov.ms.imasul.siriema.domain;

public enum SituacaoOutorga {
	INCOMPLETO(0, "Incompleto"),
	CRIADO(1, "Criado"),
	DEFERIDO(2, "Deferido"),
	PENDENTE(3, "Pendente"),
	RECUSADO(4, "Recusado"),
	EXCLUIDO(5, "Excluído"),
	CANCELADO(6, "Cancelado"),
	EM_RETIFICACAO(7, "Em Retificação"),
	RETIFICADO(8, "Retificado"),
	INDEFERIDO(9, "Indeferido"),
	VENCIDA(10,"Vencida"),
	TRANSFERIDO(11,"Transferido");

	private SituacaoOutorga(Integer id, String valor) {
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
		