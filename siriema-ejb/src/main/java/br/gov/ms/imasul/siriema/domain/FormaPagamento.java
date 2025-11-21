package br.gov.ms.imasul.siriema.domain;

public enum FormaPagamento {
	
	Dinheiro(0,"DINHEIRO"),
	Cheque(1,"CHEQUE"), 
	NaoInformado(2,"Não INFORMADO");

	private String valor;

	private FormaPagamento(Integer id, String valor) {
		this.valor = valor;
	}

	public String getValor() {
		return this.valor;
	}

}
