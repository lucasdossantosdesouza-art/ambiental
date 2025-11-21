package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica os possíveis Tipos de Manejo aplicados aos Animais.
 */
@Named
public enum TipoManejoAnimal {
	ANALISE_CLINICA("Análise Clínica", "analiseClinicaAnimalMB", "analiseclinicaanimal"),
	ARRANCAR_PENAS("Arrancar Penas", "arrancamentoPenasMB", "arrancamentopenas"),
	DESTINACAO("Destinação", "destinacaoAnimalMB", "destinacaoanimal"),
	MARCACAO("Marcação", "marcacaoAnimalMB", "marcacaoanimal"),
	OUTRO("Outro", "outroTipoManejoMB", "outrotipomanejo"),
	PESAGEM("Pesagem", "pesagemAnimalMB", "pesagemanimal"),
	READMISSAO("Readmissão", "readmissaoAnimalMB", "readmissaoanimal"),
	TRATAMENTO("Tratamento", "tratamentoAnimalMB", "tratamentoanimal"),
	TROCA_DE_RECINTO("Troca de Recinto", "trocaRecintoAnimalMB", "trocarecintoanimal"),
	OBITO("Óbito", "obitoMB","obito");

	private TipoManejoAnimal(String valor, String mb, String nomePasta) {
		this.valor = valor;
		this.mb = mb;
		this.nomePasta = nomePasta;
	}

	/**
	 * 
	 */
	private final String valor;
	
	private final String mb;
	
	private final String nomePasta;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}
	
	/**
	 * @return the mb
	 */
	public String getMb() {
		return mb;
	}
	
	/**
	 * @return the mb
	 */
	public String getNomePasta() {
		return nomePasta;
	}
}
		