package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

public class DemonstrativoCadastroCAR {
	
	private String nomePessoa;
	private Integer qtdCarMenor;
	private Integer qtdCarMaior;
	private String numeroIdentificacao;
	private List<String> carsCadastrados = new ArrayList<String>();
	
	public DemonstrativoCadastroCAR() {
		
	}
	
	
	public DemonstrativoCadastroCAR(String nomePessoa,
			Integer qtdCarMenor, Integer qtdCarMaior, String identificacao) {
		super();
		this.nomePessoa = nomePessoa;
		this.qtdCarMenor = qtdCarMenor;
		this.qtdCarMaior = qtdCarMaior;
		this.numeroIdentificacao = identificacao;
	}
	
	public Integer getQtdCarMenor() {
		return qtdCarMenor;
	}
	public void setQtdCarMenor(Integer qtdCarMenor) {
		this.qtdCarMenor = qtdCarMenor;
	}
	public Integer getQtdCarMaior() {
		return qtdCarMaior;
	}
	public void setQtdCarMaior(Integer qtdCarMaior) {
		this.qtdCarMaior = qtdCarMaior;
	}
	
	public List<String> getCarsCadastrados() {
		return carsCadastrados;
	}
	
	public void setCarsCadastrados(List<String> carsCadastrados) {
		this.carsCadastrados = carsCadastrados;
	}
	
	public String getNumeroIdentificacao() {
		return numeroIdentificacao;
	}
	
	public String getNomePessoa() {
		return nomePessoa;
	}
	
	public void setNomePessoa(String nomePessoa) {
		this.nomePessoa = nomePessoa;
	}
}
