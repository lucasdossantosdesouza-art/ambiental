package br.gov.ms.imasul.siriema.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Embeddable
public class PropriedadesTecnico implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = CentroInformacao.class)
	@JoinColumn(name = "fkCentroInformacao")
	private CentroInformacao centroInformacao;
	
	/**
	 * Matrícula do Técnico
	 */
	@Column(name="matricula")
	private String matricula;
	
	public PropriedadesTecnico(){
		
	}

	public PropriedadesTecnico(CentroInformacao centroInformacao, String matricula){
		this.centroInformacao = centroInformacao;
		this.matricula = matricula;
	}
	
	/**
	 * @return the centroInformacao
	 */
	public CentroInformacao getCentroInformacao() {
		return centroInformacao;
	}

	/**
	 * @param centroInformacao the centroInformacao to set
	 */
	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	/**
	 * @return the matricula
	 */
	public String getMatricula() {
		return matricula;
	}

	/**
	 * @param matricula the matricula to set
	 */
	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

}
