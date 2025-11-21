
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica os Status de Notificações de Processo.
 */
public enum StatusNotificacao {

	EXCLUIDO(0, "Excluído"),
	CRIADO(1, "Criado"),
	CONCLUIDO(2, "Concluído");

	private final Integer id;
	private final String valor;

	StatusNotificacao(Integer id, String valor) {
		this.id = id;
		this.valor = valor;
	}

	public Integer getId() {
		return id;
	}

	public String getValor() {
		return valor;
	}

}
		