package br.gov.ms.imasul.siriema.entity;

import java.io.Serializable;

public class DocumentoOficioMinisterioPublico implements Serializable {

	private static final long serialVersionUID = 1L;

	private String arquivo;
	private String descricao;

	public DocumentoOficioMinisterioPublico() {
		super();
	}

	public DocumentoOficioMinisterioPublico(String arquivo, String descricao) {
		this.arquivo = arquivo;
		this.descricao = descricao;
	}

	public String getArquivo() {
		return this.arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public String getDescricao() {
		return this.descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((arquivo == null) ? 0 : arquivo.hashCode());
		result = prime * result + ((descricao == null) ? 0 : descricao.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DocumentoOficioMinisterioPublico other = (DocumentoOficioMinisterioPublico) obj;
		if (arquivo == null) {
			if (other.arquivo != null)
				return false;
		} else if (!arquivo.equals(other.arquivo))
			return false;
		if (descricao == null) {
			if (other.descricao != null)
				return false;
		} else if (!descricao.equals(other.descricao))
			return false;
		return true;
	}

}
