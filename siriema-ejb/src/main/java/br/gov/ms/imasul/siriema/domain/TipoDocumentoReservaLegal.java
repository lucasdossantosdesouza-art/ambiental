
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa os tipos que o documento que comprovam a aprovação da reserva legal podem ter.
 * @author Rayner Correa
 * @since 15/10/2013
 * @version 1.0
 */
public enum TipoDocumentoReservaLegal {
	TAP(0, "Termo de Averbação Provisória de Reserva Legal - TAP", 36),
	TAPC(1, "Termo de Averbação Provisória de Reserva Legal em Condomínio - TAPC", 36),
	TAD(2, "Termo de Averbação Definitiva de Reserva Legal - TAD", 37),
	TADC(3, "Termo de Averbação Definitiva de Reserva Legal em Condomínio - TADC", 37),
	TCR(4, "Termo de Compromisso de Restauração de Reserva Legal - TCR", 38),
	TCRC(5, "Termo de Compromisso de Restauração de Reserva Legal em Condomínio - TCRC", 38),
	TCTC(6, "Termo de Compensação de Reserva Legal por Título de Cotas - TCTC", null),
	TCUC(7, "Termo de Compensação de Reserva Legal em Unidade de Conservação - TCUC", null),
	TCP(8,"Termo de Compromisso de Possuidor - TCP",43),
	OUTRO(9, "Outro", null);

	private TipoDocumentoReservaLegal(Integer id, String valor, Integer classe) {
		this.id = id;
		this.valor = valor;
		this.classe = classe;
	}

	private final Integer id;

	private final String valor;
	
	private final Integer classe;

	public String getValor() {
		return valor;
	}

	public Integer getId() {
		return id;
	}

	public Integer getClasse() {
		return classe;
	}

}