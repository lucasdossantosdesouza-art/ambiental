package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.ClasseEspecieAnimal;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Espécies de Animais.
 */
@Entity
@Table(name = "f_EspecieAnimal")
@Unique(attributes = "nomeCientifico", message = "Já existe uma Espécie com este nome.")
public class EspecieAnimal extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome Científico da Espécie.
	 */
	private String nomeCientifico;
		
	/**
	 * Identifica a Classe a Espécie Animal pertence.
	 */
	@Column(name = "classe_id")
	@Enumerated(EnumType.ORDINAL)
	private ClasseEspecieAnimal classe;
				
	/**
	 * 
	 */
	public String getNomeCientifico() {
		return this.nomeCientifico;
	}

	/**
	 * 
	 */
	public void setNomeCientifico(String nomeCientifico) {
		this.nomeCientifico = nomeCientifico;
	}
		
	/**
	 * 
	 */
	public ClasseEspecieAnimal getClasse() {
		return this.classe;
	}

	/**
	 * 
	 */
	public void setClasse(ClasseEspecieAnimal classe) {
		this.classe = classe;
	}
					
	/**
	 * Entidade que representa os Nomes Vulgares de uma determinada Espécie Animal.
	 */
	@OneToMany(mappedBy = "especieAnimal", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<EspecieNomeVulgar> especieNomeVulgares = new ArrayList<EspecieNomeVulgar>();
	
	/**
	 * 
	 */
	public List<EspecieNomeVulgar> getEspecieNomeVulgares() {
		return especieNomeVulgares;
	}
		
}
		