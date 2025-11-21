package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;

public class DetalheDocPropWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public DetalheDocPropWrapper(String numeroMatricula, String dataRegistro,
			String livro, String folha, Integer municipioCartorio) {
		super();
		this.numeroMatricula = numeroMatricula;
		this.dataRegistro = dataRegistro;
		this.livro = livro;
		this.folha = folha;
		this.municipioCartorio = municipioCartorio;
	}

	public DetalheDocPropWrapper() {
	}

	private String numeroMatricula;
	
	private String dataRegistro;
	
	private String livro;
	
	private String folha;

	private Integer municipioCartorio;

	public String getNumeroMatricula() {
		return numeroMatricula;
	}

	public void setNumeroMatricula(String numeroMatricula) {
		this.numeroMatricula = numeroMatricula;
	}

	public String getDataRegistro() {
		return dataRegistro;
	}

	public void setDataRegistro(String dataRegistro) {
		this.dataRegistro = dataRegistro;
	}

	public String getLivro() {
		return livro;
	}

	public void setLivro(String livro) {
		this.livro = livro;
	}

	public String getFolha() {
		return folha;
	}

	public void setFolha(String folha) {
		this.folha = folha;
	}

	public Integer getMunicipioCartorio() {
		return municipioCartorio;
	}

	public void setMunicipioCartorio(Integer municipioCartorio) {
		this.municipioCartorio = municipioCartorio;
	}

}
