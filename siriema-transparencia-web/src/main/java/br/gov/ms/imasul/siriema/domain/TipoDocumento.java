package br.gov.ms.imasul.siriema.domain;

public enum TipoDocumento {
	CPF(1, "CPF", "999.999.999-99"),
	CNPJ(2, "CNPJ", "99.999.999/9999-99");
	
	private Integer id;
	private String valor;
	private String mask;

	private TipoDocumento(Integer id, String valor) {
		this.setId(id);
		this.setValor(valor);
	}
	
	private TipoDocumento(Integer id, String valor, String mask) {
		this.setId(id);
		this.setValor(valor);
		this.setMask(mask);
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public String getMask() {
		return mask;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}
}
