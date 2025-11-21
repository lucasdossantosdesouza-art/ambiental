
package br.gov.ms.imasul.siriema.domain;

public enum SituacaoSolicitacaoCancelamentoTCRAE {

	ENVIADA(0, "Enviada"),
	AGUARDANDO_DOCUMENTACAO(1, "Aguardando Documentação"),
	DOCUMENTACAO_RESPONDIDA(2, "Documentação Respondida"),
	APROVADA(3, "Aprovada"),
	RECUSADA(4, "Recusada");

	SituacaoSolicitacaoCancelamentoTCRAE(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	private final Integer id;
	
	private final String valor;

	public String getValor() {
		return valor;
	}

	public Integer getId() {
		return id;
	}
	
}
		