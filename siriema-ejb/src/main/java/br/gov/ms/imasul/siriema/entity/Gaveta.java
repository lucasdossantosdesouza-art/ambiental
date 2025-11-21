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
@Table(name = "f_Gaveta")
@AttributeOverride(name = "id", column = @Column(name = "pkGaveta"))
public class Gaveta extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome da Gaveta
	 */
	private String nome;
	
		
	/**
	 * Código da Gaveta
	 */
	private String codigo;
		
	/**
	 * Armario da Gaveta
	 */
	@JoinColumn(name = "fkarmario")
	@ManyToOne(targetEntity = Armario.class)
	public Armario armario;
				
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
		System.out.println("Gaveta.setNome()");
			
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
	public Armario getArmario() {
		return this.armario;
	}

	/**
	 * 
	 */
	public void setArmario(Armario armario) {
		this.armario = armario;
	}
					
}
		