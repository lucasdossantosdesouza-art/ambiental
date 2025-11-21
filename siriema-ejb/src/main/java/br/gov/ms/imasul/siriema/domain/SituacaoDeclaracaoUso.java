
package br.gov.ms.imasul.siriema.domain;

import javax.inject.Named;

/**
 * Enum que identifica a situação da Declaração de Uso de Recursos Hídricos.
 */
@Named
public enum SituacaoDeclaracaoUso {
	INCOMPLETA(0, "Incompleta"),
	ENVIADA(1, "Enviada"),
	PENDENTE(2, "Pendente"),
	VALIDADA(3, "Validada"),
	CANCELADA(4, "Cancelada"),
	RETIFICADA(5, "Retificada"),
	SUJEITA_A_OUTORGA(6, "Sujeita a outorga"),
	EM_RETIFICACAO(7, "Em Retificação"),
	OUTORGADO(8, "Outorgado"),
	TRANSFERIDA(9, "Transferida"),
	EM_SOLICITACAO(10, "Em Solicitação"),
	VENCIDA(11, "Vencida");

	private SituacaoDeclaracaoUso(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	private final Integer id;
	private final String valor;

	public Integer getId() {
		return id;
	}

	public String getValor() {
		return valor;
	}

}
	