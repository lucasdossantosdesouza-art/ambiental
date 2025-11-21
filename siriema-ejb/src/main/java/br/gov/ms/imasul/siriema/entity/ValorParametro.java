package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa o Valor de CadaParametro
 */
@Entity
@Table(name = "f_ValorParametro")
@AttributeOverride(name = "id", column = @Column(name = "pkValorParametro"))
public class ValorParametro extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
		
	/**
	 * Valor do parâmetro.
	 */
	private String valor;
		
	/**
	 * 
	 */
	public String getValor() {
		return this.valor;
	}

	/**
	 * 
	 */
	public void setValor(String valor) {
		this.valor = valor;
	}
		
}
		