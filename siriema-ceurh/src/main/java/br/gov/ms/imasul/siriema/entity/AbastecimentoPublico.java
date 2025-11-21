package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.UnidadeVazao;

/**
 * Entidade que representa a Finalidade de Uso do tipo Abastecimento Público.
 */
@Entity
@Table(name = "f_AbastecimentoPublico")
@DiscriminatorValue(value = "abast")
public class AbastecimentoPublico extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Sistema de Abastecimento.
	 */
	private String nomeSistemaAbastecimento;
	
	/**
	 * 
	 */
	private Double indicePerdas;
		
	/**
	 * 
	 */
	private Double taxaCrescimentoGeometrico;
		
	/**
	 * 
	 */
	@Column(name = "vazaoIndustrial_id")
	@Enumerated(EnumType.ORDINAL)
	private UnidadeVazao vazaoIndustrialUnidade;

	@Column(name = "vazaoIndustrial")
	private Double vazaoIndustrial;
	
	
	/**
	 * Entidade que representa a Finalidade de Uso do tipo Abastecimento Público.
	 */
	@OneToMany(mappedBy = "abastecimentoPublico", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AbastecimentoPublicoMunicipio> municipios = new ArrayList<AbastecimentoPublicoMunicipio>();
	
	/**
	 * 
	 */
	public String getNomeSistemaAbastecimento() {
		return this.nomeSistemaAbastecimento;
	}

	/**
	 * 
	 */
	public void setNomeSistemaAbastecimento(String nomeSistemaAbastecimento) {
		this.nomeSistemaAbastecimento = nomeSistemaAbastecimento;
	}
	
	/**
	 * 
	 */
	public List<AbastecimentoPublicoMunicipio> getMunicipios() {
		return municipios;
	}
	
	/**
	 * 
	 */
	public Double getIndicePerdas() {
		return this.indicePerdas;
	}

	/**
	 * 
	 */
	public void setIndicePerdas(Double indicePerdas) {
		this.indicePerdas = indicePerdas;
	}
		
	/**
	 * 
	 */
	public Double getTaxaCrescimentoGeometrico() {
		return this.taxaCrescimentoGeometrico;
	}

	/**
	 * 
	 */
	public void setTaxaCrescimentoGeometrico(Double taxaCrescimentoGeometrico) {
		this.taxaCrescimentoGeometrico = taxaCrescimentoGeometrico;
	}
		
	/**
	 * 
	 */
	public UnidadeVazao getVazaoIndustrialUnidade() {
		return this.vazaoIndustrialUnidade;
	}

	/**
	 * 
	 */
	public void setVazaoIndustrialUnidade(UnidadeVazao vazaoIndustrialUnidade) {
		this.vazaoIndustrialUnidade = vazaoIndustrialUnidade;
	}

	public Double getVazaoIndustrial() {
		return vazaoIndustrial;
	}

	public void setVazaoIndustrial(Double vazaoIndustrial) {
		this.vazaoIndustrial = vazaoIndustrial;
	}
	
	
}