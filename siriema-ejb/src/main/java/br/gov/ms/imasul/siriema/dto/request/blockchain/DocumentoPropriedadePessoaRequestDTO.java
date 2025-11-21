package br.gov.ms.imasul.siriema.dto.request.blockchain;

public class DocumentoPropriedadePessoaRequestDTO {

	private Integer id;

	/**
	 * Entidade que representa a Pessoa, seja ela Física ou Jurídica, que possue relação com ÓRGÃO AMBIENTAL.
	 */
	private PessoaRequestDTO pessoa;

	/**
	 *
	 */
	public PessoaRequestDTO getPessoa() {
		return this.pessoa;
	}

	/**
	 *
	 */
	public void setPessoa(PessoaRequestDTO pessoa) {
		this.pessoa = pessoa;
	}


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		