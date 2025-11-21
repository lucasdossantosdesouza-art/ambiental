
package br.gov.ms.imasul.siriema.domain;

/**
 * 
 */
public enum PossuiLicensaAutorizacao {
	SIM("Sim"),
	NAO("Não"),
	ISENTO("Isento"),
	EM_PROCESSO_DE_LICENCIAMENTO("Em Processo de Licenciamento / LIO");

	private PossuiLicensaAutorizacao(String valor) {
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
		