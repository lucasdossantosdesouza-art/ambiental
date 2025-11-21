
package br.gov.ms.imasul.siriema.domain;

import java.util.Calendar;

/**
 * Enum que identifica o tipo de uma pendência em um processo administrativo
 */
public enum TipoPendenciaProcessoAdministrativo {
	CONFLITO(0, "Conflito", null),
	FINANCEIRO(1, "Financeiro", Calendar.DAY_OF_MONTH),
	ANALISE_TECNICA(2, "Análise Técnica", null),
	DOCUMENTAL(3, "Documental", null),
	PASSIVO_DE_APP(4, "Passivo de APP", Calendar.MONTH),
	PASSIVO_DE_RESERVA_LEGAL(5, "Passivo de Reserva Legal", Calendar.MONTH),
	TCRAE(6, "TCRAE", null), 
	INTEGRACAO(7, "Integração", null),
	TRANSACAO_TCRLC(8, "Transação de Reserva Legal em Condomínio", null),
	TRANSACAO_TCRAE(9, "Transação de TCRAE", null),
	ALTERNATIVA_COMPENSACAO(10, "Apresentação de proposta de Reserva Legal em Condomínio ou Coletiva", null),
	DOCUMENTAL_TCRAE(11,"Documental TCRAE",Calendar.DAY_OF_MONTH),
	CANCELAMENTO_COMPENSACAO(12,"Documentação de Cancelamento de Compensação",Calendar.DAY_OF_MONTH),
	FINANCEIRO_TCRAE(13, "Financeiro TCRAE", Calendar.DAY_OF_MONTH);


	private TipoPendenciaProcessoAdministrativo(Integer id, String valor, Integer unidadePrazo) {
		this.id = id;
		this.valor = valor;
		this.unidadePrazo = unidadePrazo;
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
	private final Integer unidadePrazo;
	
	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	/**
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}

	public Integer getUnidadePrazo() {
		return unidadePrazo;
	}
	
	public String getNomeUnidadePrazo() {
		
		if(unidadePrazo == null){
			return "";
		}
		
		switch (unidadePrazo) {
		case Calendar.MONTH:
			return "(Meses)";
		case Calendar.DAY_OF_MONTH:
			return "(Dias)";
		default:
			return "";
		}
	}

	public boolean isPendenciaDeDocumentalTcrae() {
		return this == DOCUMENTAL_TCRAE;
	}
}
		