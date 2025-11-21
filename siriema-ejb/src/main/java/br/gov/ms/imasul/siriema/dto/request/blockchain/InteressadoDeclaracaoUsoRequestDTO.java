package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.*;
import java.util.Date;

public class InteressadoDeclaracaoUsoRequestDTO {

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInclusao;

	private PessoaRequestDTO interessado;

	private PessoaRequestDTO pessoaResponsavel;


	public Date getDataInclusao() {
		return dataInclusao;
	}

	public void setDataInclusao(Date dataInclusao) {
		this.dataInclusao = dataInclusao;
	}

	public PessoaRequestDTO getInteressado() {
		return interessado;
	}

	public void setInteressado(PessoaRequestDTO interessado) {
		this.interessado = interessado;
	}

	public PessoaRequestDTO getPessoaResponsavel() {
		return pessoaResponsavel;
	}

	public void setPessoaResponsavel(PessoaRequestDTO pessoaResponsavel) {
		this.pessoaResponsavel = pessoaResponsavel;
	}
}
