
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa a razão de um cancelamento de Compensação.
 */
public enum RazaoCancelamentoCompensacao {
/*0*/	DECISAO_JUDICIAL("Decisão judicial"),
/*1*/	COMUM_ACORDO_ENTRE_PROPRIETARIO_E_BENEFICIARIO("Comum acordo entre proprietário e beneficiário"),
/*2*/	PRESTACAO_INFORMACOES_FALSAS("Prestação de informações total ou parcialmente falsas, enganosas ou omissas"),
/*3*/	DOCUMENTAL_TCRAE("TCRAE Cancelado automaticamente pelo sistema devido a não apresentação da documentação " +
						 "de TCRAE dentro do prazo estabelecido ou devido a apresentação de documentação incorreta"),
/*4*/   CANCELAMENTO_AUTOMATICO("Transação Cancelada automaticamento pelo sistema devido a recusa da proposta de TCRAE"),
/*5*/   CANCELAMENTO_CAR("Transação Cancelada em detrimento do Cancelamento do CAR Detentor do TCRAE");

	private RazaoCancelamentoCompensacao(String valor) {
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final String valor;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

}
		