package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_Armario")
@AttributeOverride(name = "id", column = @Column(name = "pkArmario"))
public class Armario extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome do Armario
	 */
	private String nome;
		
	/**
	 * Códio do Armario
	 */
	private String codigo;
		
	/**
	 * Centro de informação do armário
	 */
	@JoinColumn(name = "fkcentroinformacao")
	@ManyToOne(targetEntity = CentroInformacao.class)
	public CentroInformacao centroInformacao;
				
	/**
	 * 
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * 
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}
		
	/**
	 * 
	 */
	public String getCodigo() {
		return this.codigo;
	}

	/**
	 * 
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
		
	/**
	 * 
	 */
	public CentroInformacao getCentroInformacao() {
		return this.centroInformacao;
	}

	/**
	 * 
	 */
	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}
					
}
		