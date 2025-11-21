/**
 * 
 */
package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.entity.RelacaoPosse;

public class PessoaImovelRequestDTO {

	private Integer id;

	/**
	 * Define o objeto de referencia.
	 */
	private PessoaRequestDTO pessoa;

	private RelacaoPosse relacaoPosse;


	public PessoaRequestDTO getPessoa() {
		return pessoa;
	}

	public void setPessoa(PessoaRequestDTO pessoa) {
		this.pessoa = pessoa;
	}

	public RelacaoPosse getRelacaoPosse() {
		return relacaoPosse;
	}

	public void setRelacaoPosse(RelacaoPosse relacaoPosse) {
		this.relacaoPosse = relacaoPosse;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
