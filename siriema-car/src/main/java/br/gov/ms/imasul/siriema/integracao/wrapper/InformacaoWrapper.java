package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import br.gov.ms.imasul.siriema.integracao.wrapper.enums.CodRespEnum;

public class InformacaoWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public InformacaoWrapper(CodRespEnum codigo, List<String> respostas) {
		super();
		this.codigo = codigo;
		this.respostas = respostas;
	}

	public InformacaoWrapper() {
	}

	public InformacaoWrapper(CodRespEnum codigo) {
		this.codigo = codigo;
	}

	private CodRespEnum codigo;
	
	private List<String> respostas = new ArrayList<String>();

	public CodRespEnum getCodigo() {
		return codigo;
	}

	public void setCodigo(CodRespEnum codigo) {
		this.codigo = codigo;
	}

	public List<String> getRespostas() {
		return respostas;
	}

	public void setRespostas(List<String> respostas) {
		this.respostas = respostas;
	}
}
