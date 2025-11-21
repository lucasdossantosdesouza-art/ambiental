package br.gov.ms.imasul.siriema.domain;

public enum SituacaoOficioMinisterioPublico {

	CRIADO(0, "Criado"), 
	EM_TRAMITACAO(1, "Em Tramitação"),
	RESPONDIDO(2, "Respondido"),
	EM_RETIFICACAO(3,"Em Retificação"),
	RETIDO_JURIDICO(4,"Retido Jurídico"),
	EM_DILIGENCIA(5, "Em Diligência");

	private String valor;
	private Integer codigo;

	private SituacaoOficioMinisterioPublico(Integer codigo, String valor) {
		this.codigo = codigo;
		this.valor = valor;
	}

	public String getValor() {
		return valor;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}
}