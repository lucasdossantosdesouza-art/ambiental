
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica o tipo de Finalidade de Uso da Declaração de Uso.
 */
@Named
public enum TipoFinalidadeUso {
	ABASTECIMENTOPUBLICO(0, "Abastecimento Público", "Abastecimento Público"),
	AQUICULTURA(1, "Aquicultura", "Aquicultura"),
	ATIVIDADESTURISTICAS(2, "Atividades Turísticas", "Atividades Turísticas"),
	CONSUMOHUMANO(3, "Consumo Humano", "Consumo Humano"),
	DESSENDENTACAOANIMAL(4, "Dessendentação Animal", "Confinamento Animal"),
	ESTACAODETRATAMENTODEESGOTO(5, "Estação de Tratamento de Esgoto", "Estação de Tratamento de Esgoto"),
	GERACAODEENERGIAHIDRELETRICA(6, "Geração de Energia Hidrelétrica", "Geração de Energia Hidrelétrica"),
	GERACAODEENERGIATERMELETRICA(7, "Geração de Energia Termelétrica", "Geração de Energia Termelétrica"),
	INDUSTRIA(8, "Indústria", "Indústria"),
	INFRAESTRUTURA(9, "Infra-estrutura", "Infra-estrutura"),
	IRRIGACAO(10, "Irrigação", "Irrigação"),
	MINERACAO(11, "Mineração", "Mineração"),
	OUTRASFINALIDADESDEUSO(12, "Outras Finalidades de Uso", "Outras Finalidades de Uso"),
	ESGOTAMENTOSANITARIO(13, "Esgotamento Sanitário", "Esgotamento Sanitário");

	private TipoFinalidadeUso(Integer id, String valor, String valorAlternativo) {
		this.id = id;
		this.valor = valor;
		this.valorAlternativo = valorAlternativo;
	}

	/**
	 * 
	 */
	private final Integer id;

	/**
	 * 
	 */
	private final String valor;
	
	/**
	 * 
	 */
	private final String valorAlternativo;

	/**
	 * 
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public String getValorAlternativo() {
		return valorAlternativo;
	}
	
	public String getValorByPontoInterferencia(String ponto){
		if(ponto != null && (TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES.toString().equals(ponto) ||
							 TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES.getValor().equals(ponto))) {
			return getValorAlternativo();
		} else {
			return getValor();
		}
	}

}
	