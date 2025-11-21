package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;

public class CentroInformacaoRequestDTO {


	private Integer id;

	/**
	 * Nome do Centro de Informação..
	 */
	private String nome;

	/**
	 * Sigla do Centro de Informação..
	 */
	private String sigla;

	/**
	 * Técnico gerente do Centro de Informação.
	 */
	private PessoaFisica gerente;


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public PessoaFisica getGerente() {
		return gerente;
	}

	public void setGerente(PessoaFisica gerente) {
		this.gerente = gerente;
	}
}