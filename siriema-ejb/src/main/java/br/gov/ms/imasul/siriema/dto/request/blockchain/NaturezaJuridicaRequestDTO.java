package br.gov.ms.imasul.siriema.dto.request.blockchain;

public class NaturezaJuridicaRequestDTO {

	/**
	 * Nome da natureza juridica..
	 */
	private String nome;

	/**
	 * Sigla da natureza juridica..
	 */
	private String sigla;

    private Integer id;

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

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
