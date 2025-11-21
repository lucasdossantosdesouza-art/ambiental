package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;

public class EnderecoSuperClassWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public EnderecoSuperClassWrapper(String logradouro,
			String complemento, String cep,
			Integer codigoMunicipio) {
		this();
		this.logradouro = logradouro;
		this.complemento = complemento;
		this.cep = cep;
		this.codigoMunicipio = codigoMunicipio;
	}
	
	public EnderecoSuperClassWrapper() {
		this.numero = "Número";
		this.bairro = "bairro";
	}

	private String logradouro;
	
	private String numero;
	
	private String complemento;
	
	private String bairro;
	
	private String cep;
	
	private Integer codigoMunicipio;

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public Integer getCodigoMunicipio() {
		return codigoMunicipio;
	}

	public void setCodigoMunicipio(Integer codigoMunicipio) {
		this.codigoMunicipio = codigoMunicipio;
	}
}
