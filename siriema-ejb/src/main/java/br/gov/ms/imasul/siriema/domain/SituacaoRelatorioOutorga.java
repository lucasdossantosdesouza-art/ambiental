package br.gov.ms.imasul.siriema.domain;

public enum SituacaoRelatorioOutorga {
	PENDENTE (0,"Pendente de Entrega"),
	PRAZO_VENCIDO(1, "Prazo de Entrega Vencido"),
	ENTREGUE_NO_PRAZO(2, "Entregue no Prazo"),
	ENTREGUE_FORA_DO_PRAZO(3, "Entregue fora do Prazo");

	private SituacaoRelatorioOutorga(Integer id, String valor) {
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
		