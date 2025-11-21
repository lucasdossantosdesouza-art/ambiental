package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Municípios que utilizam o Sistema de Abastecimento Público.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "AbastecimentoPublicoMunicipio.findAllByAbastecimentoPublico", query = "SELECT a from AbastecimentoPublicoMunicipio a Where a.abastecimentoPublico = :abastecimentoPublico ORDER BY a.municipio.id")	
})
@Table(name = "f_AbastecimentoPublicoMunicipio")
public class AbastecimentoPublicoMunicipio extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Consumo (l/hab.dia).
	 */
	private Double consumo;

	/**
	 * População Atendida.
	 */
	private Integer populacaoAtendida;

	/**
	 * Entidade que representa a Finalidade de Uso do tipo Abastecimento Público.
	 */
	@JoinColumn(name = "abastecimentoPublico_id")
	@ManyToOne(targetEntity = AbastecimentoPublico.class)
	private AbastecimentoPublico abastecimentoPublico;
		
	/**
	 * Essa entidade representa um Município de um determinado Estado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
		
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
	public Integer getPopulacaoAtendida() {
		return this.populacaoAtendida;
	}

	/**
	 * 
	 */
	public void setPopulacaoAtendida(Integer populacaoAtendida) {
		this.populacaoAtendida = populacaoAtendida;
	}

	/**
	 * 
	 */
	public AbastecimentoPublico getAbastecimentoPublico() {
		return this.abastecimentoPublico;
	}

	/**
	 * 
	 */
	public void setAbastecimentoPublico(AbastecimentoPublico abastecimentoPublico) {
		this.abastecimentoPublico = abastecimentoPublico;
	}
		
	/**
	 * 
	 */
	public Municipio getMunicipio() {
		return this.municipio;
	}

	/**
	 * 
	 */
	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}
		
}