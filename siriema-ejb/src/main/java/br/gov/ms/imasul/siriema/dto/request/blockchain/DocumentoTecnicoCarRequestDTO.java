package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

public class DocumentoTecnicoCarRequestDTO {

	private String descricao;

	private String arquivo;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	private PessoaRequestDTO tecnicoCadastrante;


	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public PessoaRequestDTO getTecnicoCadastrante() {
		return tecnicoCadastrante;
	}

	public void setTecnicoCadastrante(PessoaRequestDTO tecnicoCadastrante) {
		this.tecnicoCadastrante = tecnicoCadastrante;
	}
}
