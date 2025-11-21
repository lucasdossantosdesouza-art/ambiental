package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Nomes Vulgares de uma determinada Espécie Animal.
 */
@Entity
@Table(name = "f_EspecieNomeVulgar")
@NamedQueries({
	@NamedQuery(name = "EspecieNomeVulgar.findAllByEspecieAnimal", query = "Select a1 From EspecieNomeVulgar a1 Where a1.especieAnimal = :especieAnimal Order By a1.nome ASC")
})
public class EspecieNomeVulgar extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome Vulgar da Espécie.
	 */
	private String nome;
		
	/**
	 * Espécie Animal da qual o Nome Vulgar faz referência.
	 */
	@JoinColumn(name = "especieAnimal_id")
	@ManyToOne(targetEntity = EspecieAnimal.class)
	private EspecieAnimal especieAnimal;
				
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
	public EspecieAnimal getEspecieAnimal() {
		return this.especieAnimal;
	}

	/**
	 * 
	 */
	public void setEspecieAnimal(EspecieAnimal especieAnimal) {
		this.especieAnimal = especieAnimal;
	}
	
	public String getNomeCompleto(){
		if(this.especieAnimal.getNomeCientifico()!=null)
		{
			return this.nome+" - "+this.especieAnimal.getNomeCientifico();
		}
		return this.nome;
	}
					
}
		