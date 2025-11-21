package br.gov.ms.imasul.siriema.dto.request.blockchain;


public class DocumentoRequestDTO {


	private Long id;


	private String nome;


	private String descricao;

	private NaturezaJuridicaRequestDTO naturezaJuridica;


	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public NaturezaJuridicaRequestDTO getNaturezaJuridica() {
		return naturezaJuridica;
	}

	public void setNaturezaJuridica(NaturezaJuridicaRequestDTO naturezaJuridica) {
		this.naturezaJuridica = naturezaJuridica;
	}
}
