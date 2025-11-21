
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que identifica os códigos inseridos na tabela f_documento, campo codigoDocumento
 */
public enum CodigoDocumentoProcessoOutorga {

	LICENCA_AUTORIZACAO_AMBIENTAL("COD001", "CÓPIA DA LICENÇA OU AUTORIZAÇÃO AMBIENTAL");

	private String codigo;
	private String descricao;

	CodigoDocumentoProcessoOutorga(String codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
}
		