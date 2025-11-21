package br.gov.ms.imasul.siriema.dto.request.blockchain;


public class ProcessoOutorgaDeclaracaoUsoRequestDTO  {


	public DeclaracaoUsoRequestDTO declaracaoUso;
	
	private MemoriaCalculoDisponibilidadeHidricaRequestDTO memoriaCalculoDisponibilidadeHidrica;

	public DeclaracaoUsoRequestDTO getDeclaracaoUso() {
		return declaracaoUso;
	}

	public void setDeclaracaoUso(DeclaracaoUsoRequestDTO declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}

	public MemoriaCalculoDisponibilidadeHidricaRequestDTO getMemoriaCalculoDisponibilidadeHidrica() {
		return memoriaCalculoDisponibilidadeHidrica;
	}

	public void setMemoriaCalculoDisponibilidadeHidrica(MemoriaCalculoDisponibilidadeHidricaRequestDTO memoriaCalculoDisponibilidadeHidrica) {
		this.memoriaCalculoDisponibilidadeHidrica = memoriaCalculoDisponibilidadeHidrica;
	}
}
		