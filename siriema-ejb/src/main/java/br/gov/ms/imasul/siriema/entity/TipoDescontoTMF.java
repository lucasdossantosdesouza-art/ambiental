package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_TipoDescontoTMF")
@AttributeOverride(name = "id", column = @Column(name = "pkTipoDescontoTMF"))
public class TipoDescontoTMF extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome do tipo de desconto da TMF
	 */
	private String nome;
		
	/**
	 * Percentual máximo permitido por esse tipo de desconto.
	 */
	private Double percentual;
		
	/**
	 * Flag que diz se o desconto está habilitado
	 */
	private Boolean habilitado;
		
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
	public Double getPercentual() {
		return this.percentual;
	}

	/**
	 * 
	 */
	public void setPercentual(Double percentual) {
		this.percentual = percentual;
	}
		
	/**
	 * 
	 */
	public Boolean getHabilitado() {
		return this.habilitado;
	}

	/**
	 * 
	 */
	public void setHabilitado(Boolean habilitado) {
		this.habilitado = habilitado;
	}
		
}
		