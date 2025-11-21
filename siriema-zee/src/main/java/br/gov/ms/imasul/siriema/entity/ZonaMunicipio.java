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

import br.gov.ms.imasul.siriema.domain.PopulacaoZonaMunicipio;
import br.gov.ms.imasul.siriema.domain.PorcaoComposicao;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Municípios englobados pela Zona Ecológica Econômica.
 */
@Entity
@Table(name = "f_ZonaMunicipio")
@NamedQueries({
	@NamedQuery(name = "ZonaMunicipio.findAllByZonaEcologicaEconomica", query = "Select a1 From ZonaMunicipio a1 Where a1.zonaEcologicaEconomica = :zonaEcologicaEconomica")
})
public class ZonaMunicipio extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * População do Município utilizada como referência na definição da Zona Ecológica Econômica. 
	 */
	private Double populacao;
		
	/**
	 * Descrição da base estatística populacional utilizada.
	 */
	private String descricaoBasePopulacional;
		
	/**
	 * PIB Per Capita do Município utilizado como referência na definição da Zona Ecológica Econômica. 
	 */
	private Double PIBPerCapita;
		
	/**
	 * Descrição da base de PIB Per Capita utilizada.
	 */
	private String descricaoBasePIB;
		
	/**
	 * Entidade que representa os Municípios de um determinado Estado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
				
	/**
	 * Identifica a porção do Município na composição de determinada Zona Ecológica Econômica.
	 */
	@Column(name = "porcaoComposicao_id")
	@Enumerated(EnumType.ORDINAL)
	private PorcaoComposicao porcaoComposicao;
				
	/**
	 * Identifica a representatividade populacional deste Município na Zona Ecológica Econômica.
	 */
	@Column(name = "representatividadePopulacional_id")
	@Enumerated(EnumType.ORDINAL)
	private PopulacaoZonaMunicipio representatividadePopulacional;
				
	/**
	 * Entidade que representa as Zonas Ecológicas Econômicas, entendidas como áreas territoriais definidas em função dos fatores ecológicos e da ocupação do solo.
	 */
	@JoinColumn(name = "zonaEcologicaEconomica_id")
	@ManyToOne(targetEntity = ZonaEcologicaEconomica.class)
	private ZonaEcologicaEconomica zonaEcologicaEconomica;
				
	/**
	 * 
	 */
	public Double getPopulacao() {
		return this.populacao;
	}

	/**
	 * 
	 */
	public void setPopulacao(Double populacao) {
		this.populacao = populacao;
	}
		
	/**
	 * 
	 */
	public String getDescricaoBasePopulacional() {
		return this.descricaoBasePopulacional;
	}

	/**
	 * 
	 */
	public void setDescricaoBasePopulacional(String descricaoBasePopulacional) {
		this.descricaoBasePopulacional = descricaoBasePopulacional;
	}
		
	/**
	 * 
	 */
	public Double getPIBPerCapita() {
		return this.PIBPerCapita;
	}

	/**
	 * 
	 */
	public void setPIBPerCapita(Double PIBPerCapita) {
		this.PIBPerCapita = PIBPerCapita;
	}
		
	/**
	 * 
	 */
	public String getDescricaoBasePIB() {
		return this.descricaoBasePIB;
	}

	/**
	 * 
	 */
	public void setDescricaoBasePIB(String descricaoBasePIB) {
		this.descricaoBasePIB = descricaoBasePIB;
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
					
	/**
	 * 
	 */
	public PorcaoComposicao getPorcaoComposicao() {
		return this.porcaoComposicao;
	}

	/**
	 * 
	 */
	public void setPorcaoComposicao(PorcaoComposicao porcaoComposicao) {
		this.porcaoComposicao = porcaoComposicao;
	}
					
	/**
	 * 
	 */
	public PopulacaoZonaMunicipio getRepresentatividadePopulacional() {
		return this.representatividadePopulacional;
	}

	/**
	 * 
	 */
	public void setRepresentatividadePopulacional(PopulacaoZonaMunicipio representatividadePopulacional) {
		this.representatividadePopulacional = representatividadePopulacional;
	}
					
	/**
	 * 
	 */
	public ZonaEcologicaEconomica getZonaEcologicaEconomica() {
		return this.zonaEcologicaEconomica;
	}

	/**
	 * 
	 */
	public void setZonaEcologicaEconomica(ZonaEcologicaEconomica zonaEcologicaEconomica) {
		this.zonaEcologicaEconomica = zonaEcologicaEconomica;
	}
					
}