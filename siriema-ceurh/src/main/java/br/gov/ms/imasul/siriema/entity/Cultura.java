package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoCultura;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_Cultura")
@NamedQueries({
	@NamedQuery(name = "Cultura.findAllByTipoCultura", query = "Select c From Cultura c Where c.tipoCultura = :tipoCultura")
})
@Unique(attributes = "nome", message = "Não é possivel incluir uma cultura com mesmo nome!")
public class Cultura extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome da Cultura.
	 */
	private String nome;
		
	/**
	 * 
	 */
	@Column(name = "tipoCultura_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoCultura tipoCultura;
				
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
	public TipoCultura getTipoCultura() {
		return this.tipoCultura;
	}

	/**
	 * 
	 */
	public void setTipoCultura(TipoCultura tipoCultura) {
		this.tipoCultura = tipoCultura;
	}
					
}
		