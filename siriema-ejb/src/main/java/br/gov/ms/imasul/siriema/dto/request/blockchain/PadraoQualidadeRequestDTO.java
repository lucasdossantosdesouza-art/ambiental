package br.gov.ms.imasul.siriema.dto.request.blockchain;

public class PadraoQualidadeRequestDTO {

	private Integer id;

	private String nome;

	private Double dboLim;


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

	public Double getDboLim() {
		return dboLim;
	}

	public void setDboLim(Double dboLim) {
		this.dboLim = dboLim;
	}
}
