package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Parametros de Eventos do Processo Administrativo
 */
@Entity
@Table(name = "f_Parametro")
@AttributeOverride(name = "id", column = @Column(name = "pkParametro"))
public class Parametro extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private String nome;
		
	/**
	 * ValorParametro do Parametro
	 */
	@JoinColumn(name = "valorParametro_id")
	@OneToOne(targetEntity = ValorParametro.class)
	private ValorParametro valorParametro;
				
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
	public ValorParametro getValorParametro() {
		return this.valorParametro;
	}

	/**
	 * 
	 */
	public void setValorParametro(ValorParametro valorParametro) {
		this.valorParametro = valorParametro;
	}
					
}
		