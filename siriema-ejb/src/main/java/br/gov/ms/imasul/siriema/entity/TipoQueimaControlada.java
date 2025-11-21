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
@Table(name = "f_tipoqueimacontrolada")
@AttributeOverride(name = "id", column = @Column(name = "pkTipoQueimaControlada"))
public class TipoQueimaControlada extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private String descricao;
		
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
}
		