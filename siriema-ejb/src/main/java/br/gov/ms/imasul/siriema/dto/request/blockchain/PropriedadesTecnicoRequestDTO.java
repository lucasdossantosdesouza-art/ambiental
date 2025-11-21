package br.gov.ms.imasul.siriema.dto.request.blockchain;

public class PropriedadesTecnicoRequestDTO {

	private CentroInformacaoRequestDTO centroInformacao;

	private String matricula;


	public CentroInformacaoRequestDTO getCentroInformacao() {
		return centroInformacao;
	}

	public void setCentroInformacao(CentroInformacaoRequestDTO centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}
}
