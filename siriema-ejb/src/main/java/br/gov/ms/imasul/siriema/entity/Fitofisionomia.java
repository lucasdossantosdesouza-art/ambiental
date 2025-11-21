package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa o(s) Documento(s) de dispensa de reserva legal
 */
@Entity
@Table(name = "f_Fitofisionomia")
public class Fitofisionomia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Título da pendência.
	 */
	private String valor;
		
	/**
	 * 
	 */
	@JoinColumn(name = "bioma_id")
	@OneToOne(targetEntity = Bioma.class)
	private Bioma bioma;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	/**
	 * 
	 */
	public void setValor(String valor) {
		this.valor = valor;
	}

	/**
	 * 
	 */
	public Bioma getBioma() {
		return bioma;
	}

	/**
	 * 
	 */
	public void setBioma(Bioma bioma) {
		this.bioma = bioma;
	}
}
		