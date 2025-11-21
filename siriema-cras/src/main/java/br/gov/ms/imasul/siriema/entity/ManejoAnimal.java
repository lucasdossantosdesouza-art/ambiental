package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Manejos de Animais, definidos como os procedimentos de trato e tratamentos aplicados a cada Animal.
 */
@Entity
@Table(name = "f_ManejoAnimal")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.STRING, length = 5)
@NamedQueries({
	@NamedQuery(name = "ManejoAnimal.findAll", query = "SELECT a FROM ManejoAnimal a ORDER BY a.id DESC"),
	@NamedQuery(name = "ManejoAnimal.findAllByAnimal", query = "Select a1 From ManejoAnimal a1 Where a1.animal = :animal Order By a1.id DESC")
})
public class ManejoAnimal extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Data de realização do Manejo.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataManejo;
		
	/**
	 * Observações do Manejo.
	 */
	private String observacoes;
		
	/**
	 * Animal em que foi realizado o Manejo.
	 */
	@JoinColumn(name = "animal_id")
	@ManyToOne(targetEntity = Animal.class)
	private Animal animal;
				
	/**
	 * Identifica o Recinto que o Animal se encontrava ao ser realizado o Manejo.
	 */
	@JoinColumn(name = "recintoOrigem_id")
	@ManyToOne(targetEntity = RecintoAnimal.class)
	private RecintoAnimal recintoOrigem;
				
	/**
	 * Técnico do ÓRGÃO AMBIENTAL que realizou o Manejo.
	 */
	@JoinColumn(name = "tecnicoResponsavel_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnicoResponsavel;
				
	/**
	 * Identifica o Tipo do Manejo de Animais.
	 */
	@Column(name = "tipoManejo_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoManejoAnimal tipoManejo;
				
	/**
	 * 
	 */
	public Date getDataManejo() {
		return this.dataManejo;
	}

	/**
	 * 
	 */
	public void setDataManejo(Date dataManejo) {
		this.dataManejo = dataManejo;
	}
		
	/**
	 * 
	 */
	public String getObservacoes() {
		return this.observacoes;
	}

	/**
	 * 
	 */
	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}
		
	/**
	 * 
	 */
	public Animal getAnimal() {
		return this.animal;
	}

	/**
	 * 
	 */
	public void setAnimal(Animal animal) {
		this.animal = animal;
	}
					
	/**
	 * 
	 */
	public RecintoAnimal getRecintoOrigem() {
		return this.recintoOrigem;
	}

	/**
	 * 
	 */
	public void setRecintoOrigem(RecintoAnimal recintoOrigem) {
		this.recintoOrigem = recintoOrigem;
	}
					
	/**
	 * @return the tecnicoResponsavel
	 */
	public PessoaFisica getTecnicoResponsavel() {
		return tecnicoResponsavel;
	}

	/**
	 * @param tecnicoResponsavel the tecnicoResponsavel to set
	 */
	public void setTecnicoResponsavel(PessoaFisica tecnicoResponsavel) {
		this.tecnicoResponsavel = tecnicoResponsavel;
	}

	/**
	 * 
	 */
	public TipoManejoAnimal getTipoManejo() {
		return this.tipoManejo;
	}

	/**
	 * 
	 */
	public void setTipoManejo(TipoManejoAnimal tipoManejo) {
		this.tipoManejo = tipoManejo;
	}
					
}
		