package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * Entidade que representa o Manejo de Animais do tipo Marcação.
 */
@Entity
@Table(name = "f_MarcacaoAnimal")
@DiscriminatorValue(value = "marca")
public class MarcacaoAnimal extends ManejoAnimal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Número da Marcação de identificação do Animal.
	 */
	private String numeroMarcacao;
		
	/**
	 * Identifica o Tipo de Marcação utilizado para identificação do Animal.
	 */
	@JoinColumn(name = "tipoMarcacao_id")
	@ManyToOne(targetEntity = TipoMarcacaoAnimal.class)
	private TipoMarcacaoAnimal tipoMarcacao;
				
	/**
	 * 
	 */
	public String getNumeroMarcacao() {
		return this.numeroMarcacao;
	}

	/**
	 * 
	 */
	public void setNumeroMarcacao(String numeroMarcacao) {
		this.numeroMarcacao = numeroMarcacao;
	}
		
	/**
	 * 
	 */
	public TipoMarcacaoAnimal getTipoMarcacao() {
		return this.tipoMarcacao;
	}

	/**
	 * 
	 */
	public void setTipoMarcacao(TipoMarcacaoAnimal tipoMarcacao) {
		this.tipoMarcacao = tipoMarcacao;
	}
					
}
		