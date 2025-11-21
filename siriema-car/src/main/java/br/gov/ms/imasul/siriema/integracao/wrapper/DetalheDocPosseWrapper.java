package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;

public class DetalheDocPosseWrapper implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public DetalheDocPosseWrapper(String emissorDocumento,
			String dataDocumento, String nomeVendedor, String cpfVendedor,
			String nomeDeclarante, String cpfCnpjDeclarante,
			EnderecoDeclaranteWrapper enderecoDeclarante, String autodeclaracao) {
		super();
		this.emissorDocumento = emissorDocumento;
		this.dataDocumento = dataDocumento;
		this.nomeVendedor = nomeVendedor;
		this.cpfVendedor = cpfVendedor;
		this.nomeDeclarante = nomeDeclarante;
		this.cpfCnpjDeclarante = cpfCnpjDeclarante;
		this.enderecoDeclarante = enderecoDeclarante;
		this.autodeclaracao = autodeclaracao;
	}

	public DetalheDocPosseWrapper() {
	}

	private String emissorDocumento;
	
	private String dataDocumento;
	
	private String nomeVendedor;
	
	private String cpfVendedor;
	
	private String nomeDeclarante;
	
	private String cpfCnpjDeclarante;
	
	private EnderecoDeclaranteWrapper enderecoDeclarante;
	
	private String autodeclaracao;

	public String getEmissorDocumento() {
		return emissorDocumento;
	}

	public void setEmissorDocumento(String emissorDocumento) {
		this.emissorDocumento = emissorDocumento;
	}

	public String getDataDocumento() {
		return dataDocumento;
	}

	public void setDataDocumento(String dataDocumento) {
		this.dataDocumento = dataDocumento;
	}

	public String getNomeVendedor() {
		return nomeVendedor;
	}

	public void setNomeVendedor(String nomeVendedor) {
		this.nomeVendedor = nomeVendedor;
	}

	public String getCpfVendedor() {
		return cpfVendedor;
	}

	public void setCpfVendedor(String cpfVendedor) {
		this.cpfVendedor = cpfVendedor;
	}

	public String getNomeDeclarante() {
		return nomeDeclarante;
	}

	public void setNomeDeclarante(String nomeDeclarante) {
		this.nomeDeclarante = nomeDeclarante;
	}

	public String getCpfCnpjDeclarante() {
		return cpfCnpjDeclarante;
	}

	public void setCpfCnpjDeclarante(String cpfCnpjDeclarante) {
		this.cpfCnpjDeclarante = cpfCnpjDeclarante;
	}

	public EnderecoDeclaranteWrapper getEnderecoDeclarante() {
		return enderecoDeclarante;
	}

	public void setEnderecoDeclarante(EnderecoDeclaranteWrapper enderecoDeclarante) {
		this.enderecoDeclarante = enderecoDeclarante;
	}

	public String getAutodeclaracao() {
		return autodeclaracao;
	}

	public void setAutodeclaracao(String autodeclaracao) {
		this.autodeclaracao = autodeclaracao;
	}
}
