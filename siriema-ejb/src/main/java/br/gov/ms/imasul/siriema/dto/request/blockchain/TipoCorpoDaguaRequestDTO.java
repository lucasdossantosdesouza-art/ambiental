package br.gov.ms.imasul.siriema.dto.request.blockchain;

public class TipoCorpoDaguaRequestDTO {

	private long id;

	private String nome;
		
	private Boolean mapeado;
	
	private String slug;


	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Boolean getMapeado() {
		return mapeado;
	}

	public void setMapeado(Boolean mapeado) {
		this.mapeado = mapeado;
	}

	public String getSlug() {
		return slug;
	}

	public void setSlug(String slug) {
		this.slug = slug;
	}
}
		