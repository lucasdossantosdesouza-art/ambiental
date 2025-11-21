package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.*;

import java.util.Date;

public class DocumentoDeclaracaoUsoRequestDTO {

	private Integer id;

	private String arquivo;

	private String descricao;
		
	private PessoaRequestDTO pessoaResponsavel;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataDeAnexo;


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public PessoaRequestDTO getPessoaResponsavel() {
		return pessoaResponsavel;
	}

	public void setPessoaResponsavel(PessoaRequestDTO pessoaResponsavel) {
		this.pessoaResponsavel = pessoaResponsavel;
	}

	public Date getDataDeAnexo() {
		return dataDeAnexo;
	}

	public void setDataDeAnexo(Date dataDeAnexo) {
		this.dataDeAnexo = dataDeAnexo;
	}
}
		