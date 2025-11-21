package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;

public class CadastranteWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public CadastranteWrapper(String cpf, String dataNascimento, String nome,
			String nomeMae) {
		super();
		this.cpf = cpf;
		this.dataNascimento = dataNascimento;
		this.nome = nome;
		this.nomeMae = nomeMae;
	}
	
	public CadastranteWrapper() {
	}

	private String cpf;
	
	private String dataNascimento;
	
	private String nome;
	
	private String nomeMae;

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNomeMae() {
		return nomeMae;
	}

	public void setNomeMae(String nomeMae) {
		this.nomeMae = nomeMae;
	}
}
