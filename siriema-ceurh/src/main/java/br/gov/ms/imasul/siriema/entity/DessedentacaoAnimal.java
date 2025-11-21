package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 * Entidade que representa a Finalidade de Uso do tipo Dessedentação Animal.
 */
@Entity
@Table(name = "f_DessedentacaoAnimal")
@DiscriminatorValue(value = "desse")
public class DessedentacaoAnimal extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Tipo de Tratamento utilizado no Efluente lançado no Ponto de Interferência.
	 */
	@JoinColumn(name = "tipoTratamento_id")
	@ManyToOne(targetEntity = TipoTratamentoEfluente.class)
	private TipoTratamentoEfluente tipoTratamento;

	/**
	 * Entidade que representa a Finalidade de Uso do tipo Dessedentação Animal.
	 */
	@OneToMany(mappedBy = "dessedentacaoAnimal", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<DessedentacaoAnimalTipoEspecie> tipoEspecies = new ArrayList<DessedentacaoAnimalTipoEspecie>();

	/**
	 * 
	 */
	public TipoTratamentoEfluente getTipoTratamento() {
		return this.tipoTratamento;
	}

	/**
	 * 
	 */
	public void setTipoTratamento(TipoTratamentoEfluente tipoTratamento) {
		this.tipoTratamento = tipoTratamento;
	}
	
	/**
	 * 
	 */
	public List<DessedentacaoAnimalTipoEspecie> getTipoEspecies() {
		return tipoEspecies;
	}

	public void setTipoEspecies(List<DessedentacaoAnimalTipoEspecie> tipoEspecies) {
		this.tipoEspecies = tipoEspecies;
	}
	

}