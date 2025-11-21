package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.entity.Papel;
import br.gov.ms.sgi.crud.entity.BaseEntity;

public class PessoaProcessoRequestDTO {

	/**
	 * Define o objeto de referencia.
	 */

	@ManyToOne( targetEntity = Papel.class )
	@JoinColumn( name = "fkPapel" )
	private Papel papel;

	private PessoaRequestDTO pessoa;


	public Papel getPapel() {
		return papel;
	}

	public void setPapel(Papel papel) {
		this.papel = papel;
	}

	public PessoaRequestDTO getPessoa() {
		return pessoa;
	}

	public void setPessoa(PessoaRequestDTO pessoa) {
		this.pessoa = pessoa;
	}
}