package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as propriedades de um Animal.
 */
@Entity
@Table(name = "f_PropriedadesAnimal")
//@NamedQueries({
//	@NamedQuery(name = "PropriedadesAnimal.findAllByAnimal", query = "Select a1 From PropriedadesAnimal a1 Where a1.animal = :animal")
//})
public class PropriedadesAnimal extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Número da Marcação de identificação do Animal.
	 */
	private String numeroMarcacao;
		
	/**
	 * Identifica se o Animal se encontra no CRAS.
	 */
	private Boolean presenteCRAS;
		
	/**
	 * Identifica se o Animal está em óbito.
	 */
	private Boolean obito;
		
//	/**
//	 * Animal da qual as Propriedades fazem referência.
//	 */
//	@JoinColumn(name = "animal_id")
//	@OneToOne(targetEntity = Animal.class, cascade = { CascadeType.REMOVE })
//	private Animal animal;
				
	/**
	 * Recinto em que o Animal se encontra atualmente.
	 */
	@JoinColumn(name = "recintoAtual_id")
	@ManyToOne(targetEntity = RecintoAnimal.class)
	private RecintoAnimal recintoAtual;
				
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
	public Boolean getPresenteCRAS() {
		return this.presenteCRAS;
	}

	/**
	 * 
	 */
	public void setPresenteCRAS(Boolean presenteCRAS) {
		this.presenteCRAS = presenteCRAS;
	}
		
	/**
	 * 
	 */
	public Boolean getObito() {
		return this.obito;
	}

	/**
	 * 
	 */
	public void setObito(Boolean obito) {
		this.obito = obito;
	}
		
//	/**
//	 * 
//	 */
//	public Animal getAnimal() {
//		return this.animal;
//	}
//
//	/**
//	 * 
//	 */
//	public void setAnimal(Animal animal) {
//		this.animal = animal;
//	}
					
	/**
	 * 
	 */
	public RecintoAnimal getRecintoAtual() {
		return this.recintoAtual;
	}

	/**
	 * 
	 */
	public void setRecintoAtual(RecintoAnimal recintoAtual) {
		this.recintoAtual = recintoAtual;
	}
					
}
		