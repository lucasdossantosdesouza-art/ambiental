package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoAtividade;
import br.gov.ms.imasul.siriema.domain.TipoSistemaCultivo;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a associação das Culturas que realizadas na Aquicultura.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "AquiculturaCultura.findAllByAquicultura", query = "SELECT a from AquiculturaCultura a Where a.aquicultura = :aquicultura ORDER BY a.cultura.id ASC")	
})
@Table(name = "f_AquiculturaCultura")
public class AquiculturaCultura extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Área Total de Cultivo.
	 */
	private Double areaTotalCultivo;

	/**
	 * Produção desta Cultura.
	 */
	private Double producao;

	/**
	 * Profundidade.
	 */
	private Double profundidade;

	/**
	 * Entidade que representa a Finalidade de Uso do tipo Aqüicultura.
	 */
	@JoinColumn(name = "aquicultura_id")
	@ManyToOne(targetEntity = Aquicultura.class)
	private Aquicultura aquicultura;
		
	/**
	 * Entidade que representa as Culturas irrigadas. 
	 */
	@JoinColumn(name = "cultura_id")
	@ManyToOne(targetEntity = Cultura.class)
	private Cultura cultura;
		
	/**
	 * Especie cultivada nesta Cultura.
	 */
	@JoinColumn(name = "especie_id")
	@ManyToOne(targetEntity = Especie.class)
	private Especie especie;
		
	/**
	 * Estrutura de Cultivo utilizada para esta Cultura.
	 */
	@JoinColumn(name = "estruturaCultivo_id")
	@ManyToOne(targetEntity = EstruturaCultivo.class)
	private EstruturaCultivo estruturaCultivo;
		
	/**
	 * Tipo de Atividade realizada nesta Cultura.
	 */
	@Column(name = "tipoAtividade_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAtividade tipoAtividade;
		
	/**
	 * Tipo de Sistema de Cultivo utilizado nesta Cultura.
	 */
	@Column(name = "tipoSistemaCultivo_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoSistemaCultivo tipoSistemaCultivo;
		
	/**
	 * Unidade de Medida referente à Produção da Cultura.
	 */
	@JoinColumn(name = "unidadeProducao_id")
	@ManyToOne(targetEntity = Unidade.class)
	private Unidade unidadeProducao;
		
	/**
	 * 
	 */
	public Double getAreaTotalCultivo() {
		return this.areaTotalCultivo;
	}

	/**
	 * 
	 */
	public void setAreaTotalCultivo(Double areaTotalCultivo) {
		this.areaTotalCultivo = areaTotalCultivo;
	}

	/**
	 * 
	 */
	public Double getProducao() {
		return this.producao;
	}

	/**
	 * 
	 */
	public void setProducao(Double producao) {
		this.producao = producao;
	}

	/**
	 * 
	 */
	public Double getProfundidade() {
		return this.profundidade;
	}

	/**
	 * 
	 */
	public void setProfundidade(Double profundidade) {
		this.profundidade = profundidade;
	}

	/**
	 * 
	 */
	public Aquicultura getAquicultura() {
		return this.aquicultura;
	}

	/**
	 * 
	 */
	public void setAquicultura(Aquicultura aquicultura) {
		this.aquicultura = aquicultura;
	}
		
	/**
	 * 
	 */
	public Cultura getCultura() {
		return this.cultura;
	}

	/**
	 * 
	 */
	public void setCultura(Cultura cultura) {
		this.cultura = cultura;
	}
		
	/**
	 * 
	 */
	public Especie getEspecie() {
		return this.especie;
	}

	/**
	 * 
	 */
	public void setEspecie(Especie especie) {
		this.especie = especie;
	}
		
	/**
	 * 
	 */
	public EstruturaCultivo getEstruturaCultivo() {
		return this.estruturaCultivo;
	}

	/**
	 * 
	 */
	public void setEstruturaCultivo(EstruturaCultivo estruturaCultivo) {
		this.estruturaCultivo = estruturaCultivo;
	}
		
	/**
	 * 
	 */
	public TipoAtividade getTipoAtividade() {
		return this.tipoAtividade;
	}

	/**
	 * 
	 */
	public void setTipoAtividade(TipoAtividade tipoAtividade) {
		this.tipoAtividade = tipoAtividade;
	}
		
	/**
	 * 
	 */
	public TipoSistemaCultivo getTipoSistemaCultivo() {
		return this.tipoSistemaCultivo;
	}

	/**
	 * 
	 */
	public void setTipoSistemaCultivo(TipoSistemaCultivo tipoSistemaCultivo) {
		this.tipoSistemaCultivo = tipoSistemaCultivo;
	}
		
	/**
	 * 
	 */
	public Unidade getUnidadeProducao() {
		return this.unidadeProducao;
	}

	/**
	 * 
	 */
	public void setUnidadeProducao(Unidade unidadeProducao) {
		this.unidadeProducao = unidadeProducao;
	}
		
}