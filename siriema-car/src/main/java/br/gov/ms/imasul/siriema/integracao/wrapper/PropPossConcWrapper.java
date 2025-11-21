package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;

import br.gov.ms.imasul.siriema.integracao.wrapper.enums.TipoPessoaEnum;

/**
 * 
 * @author dbsilva
 * <br/>
 *Proprietario Posseiro Cossecionario de um CAR
 */
public class PropPossConcWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public PropPossConcWrapper(TipoPessoaEnum tipo, String cpfCnpj,
			String nome, String nomeFantasia, String dataNascimento,
			String nomeMae, String cpfConjuge, String nomeConjuge) {
		super();
		this.tipo = tipo;
		this.cpfCnpj = cpfCnpj;
		this.nome = nome;
		this.nomeFantasia = nomeFantasia;
		this.dataNascimento = dataNascimento;
		this.nomeMae = nomeMae;
		this.cpfConjuge = cpfConjuge;
		this.nomeConjuge = nomeConjuge;
	}

	public PropPossConcWrapper() {
	}

	private TipoPessoaEnum tipo;
	
	private String cpfCnpj;
	
	private String nome;
	
	private String nomeFantasia;
	
	private String dataNascimento;
	
	private String nomeMae;
	
	private String cpfConjuge;
	
	private String nomeConjuge;

	public TipoPessoaEnum getTipo() {
		return tipo;
	}

	public void setTipo(TipoPessoaEnum tipo) {
		this.tipo = tipo;
	}

	public String getCpfCnpj() {
		return cpfCnpj;
	}

	public void setCpfCnpj(String cpfCnpj) {
		this.cpfCnpj = cpfCnpj;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNomeFantasia() {
		return nomeFantasia;
	}

	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getNomeMae() {
		return nomeMae;
	}

	public void setNomeMae(String nomeMae) {
		this.nomeMae = nomeMae;
	}

	public String getCpfConjuge() {
		return cpfConjuge;
	}

	public void setCpfConjuge(String cpfConjuge) {
		this.cpfConjuge = cpfConjuge;
	}

	public String getNomeConjuge() {
		return nomeConjuge;
	}

	public void setNomeConjuge(String nomeConjuge) {
		this.nomeConjuge = nomeConjuge;
	}
}
