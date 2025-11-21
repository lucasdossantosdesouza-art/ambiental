package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Tipos de Espécies que fazem uso da água para Dessedentação Animal e suas respectivas quantidade e consumo.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "DessedentacaoAnimalTipoEspecie.findAllByDessedentacaoAnimal", query = "SELECT a from DessedentacaoAnimalTipoEspecie a Where a.dessedentacaoAnimal = :dessedentacaoAnimal ORDER BY a.tipoEspecie.id ASC"),	
	@NamedQuery(name = "DessedentacaoAnimalTipoEspecie.findAllTipoEspecieByDessedentacaoAnimal", query = "SELECT te FROM DessedentacaoAnimalTipoEspecie dt, TipoEspecie te "
																									   + "WHERE dt.tipoEspecie = te "
																									   + "AND dt.dessedentacaoAnimal = :dessedentacaoAnimal")	
})
@Table(name = "f_DessedentacaoAnimalTipoEspecie")
public class DessedentacaoAnimalTipoEspecie extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Consumo de litros de água por Animal.
	 */
	private Double consumo;

	/**
	 * Quantidade de Animais deste Tipo de Espécie.
	 */
	private Integer quantidade;

	/**
	 * Entidade que representa a Finalidade de Uso do tipo Dessedentação Animal.
	 */
	@JoinColumn(name = "dessedentacaoAnimal_id")
	@ManyToOne(targetEntity = DessedentacaoAnimal.class)
	private DessedentacaoAnimal dessedentacaoAnimal;
		
	/**
	 * Entidade que representa os Tipos de Espécies.
	 */
	@JoinColumn(name = "tipoEspecie_id")
	@ManyToOne(targetEntity = TipoEspecie.class)
	private TipoEspecie tipoEspecie;
		
	@Transient
	private Double total;

	/**
	 * 
	 */
	public Double getConsumo() {
		return this.consumo;
	}

	/**
	 * 
	 */
	public void setConsumo(Double consumo) {
		this.consumo = consumo;
	}

	/**
	 * 
	 */
	public Integer getQuantidade() {
		return this.quantidade;
	}

	/**
	 * 
	 */
	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	/**
	 * 
	 */
	public DessedentacaoAnimal getDessedentacaoAnimal() {
		return this.dessedentacaoAnimal;
	}

	/**
	 * 
	 */
	public void setDessedentacaoAnimal(DessedentacaoAnimal dessedentacaoAnimal) {
		this.dessedentacaoAnimal = dessedentacaoAnimal;
	}
		
	/**
	 * 
	 */
	public TipoEspecie getTipoEspecie() {
		return this.tipoEspecie;
	}

	/**
	 * 
	 */
	public void setTipoEspecie(TipoEspecie tipoEspecie) {
		this.tipoEspecie = tipoEspecie;
	}

	public Double getTotal() {
		int quant = quantidade != null ? quantidade : 0;
		double cons = consumo != null ? consumo : 0.0d;

		return quant * cons;
	}
	
	public void setTotal(Double total) {
		this.total = total;
	}
		
}