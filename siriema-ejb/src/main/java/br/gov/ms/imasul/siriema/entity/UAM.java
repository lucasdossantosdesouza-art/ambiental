package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Essa entidade representa o indexador para atualização monetária UAM
 */
@Entity
@Table(name = "f_UAM")
@AttributeOverride(name = "id", column = @Column(name = "pkUAM"))
public class UAM extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Data do UAM
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private java.util.Date data;
		
	/**
	 * Valor do UAM
	 */
	private Double valor;
		
	/**
	 * 
	 */
	public java.util.Date getData() {
		return this.data;
	}

	/**
	 * 
	 */
	public void setData(java.util.Date data) {
		this.data = data;
	}
		
	/**
	 * 
	 */
	public Double getValor() {
		return this.valor;
	}

	/**
	 * 
	 */
	public void setValor(Double valor) {
		this.valor = valor;
	}
		
}
		