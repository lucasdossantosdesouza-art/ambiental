package br.gov.ms.imasul.siriema.wrapper;

public class CarWrapper {

	private String idCar;
	private String numero;
	private String situacaoCar;
	private boolean possuiPrada;
	private boolean possuiTcrae;
	private boolean possuiAlternativaCompensacaoCotas;
	private boolean possuiAlternativaCompensacaoDoacao;
	private String categoria;
	private String numeroDocumentoPessoa;
	
	public void CarWarpper(){
		
	}
	
	
	public String getIdCar() {
		return idCar;
	}


	public void setIdCar(String idCar) {
		this.idCar = idCar;
	}


	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getSituacaoCar() {
		return situacaoCar;
	}
	public void setSituacaoCar(String situacaoCar) {
		this.situacaoCar = situacaoCar;
	}
	public boolean isPossuiPrada() {
		return possuiPrada;
	}
	public void setPossuiPrada(boolean possuiPrada) {
		this.possuiPrada = possuiPrada;
	}
	public boolean isPossuiTcrae() {
		return possuiTcrae;
	}
	public void setPossuiTcrae(boolean possuiTcrae) {
		this.possuiTcrae = possuiTcrae;
	}
	public boolean isPossuiAlternativaCompensacaoCotas() {
		return possuiAlternativaCompensacaoCotas;
	}
	public void setPossuiAlternativaCompensacaoCotas(boolean possuiAlternativaCompensacaoCotas) {
		this.possuiAlternativaCompensacaoCotas = possuiAlternativaCompensacaoCotas;
	}
	public boolean isPossuiAlternativaCompensacaoDoacao() {
		return possuiAlternativaCompensacaoDoacao;
	}
	public void setPossuiAlternativaCompensacaoDoacao(boolean possuiAlternativaCompensacaoDoacao) {
		this.possuiAlternativaCompensacaoDoacao = possuiAlternativaCompensacaoDoacao;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getNumeroDocumentoPessoa() {
		return numeroDocumentoPessoa;
	}


	public void setNumeroDocumentoPessoa(String numeroDocumentoPessoa) {
		this.numeroDocumentoPessoa = numeroDocumentoPessoa;
	}
	
	
	
}
