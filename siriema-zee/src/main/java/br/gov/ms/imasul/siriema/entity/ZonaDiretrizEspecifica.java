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

import br.gov.ms.imasul.siriema.domain.RecomendacaoDiretrizEspecifica;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Diretrizes Específicas de Uso do Solo da Zona Ecológica Econômica.
 */
@Entity
@Table(name = "f_ZonaDiretrizEspecifica")
@NamedQueries({
	@NamedQuery(name = "ZonaDiretrizEspecifica.findAllByZonaEcologicaEconomica", query = "Select a1 From ZonaDiretrizEspecifica a1 Where a1.zonaEcologicaEconomica = :zonaEcologicaEconomica")
})
public class ZonaDiretrizEspecifica extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Descrição da Diretriz Específica de Uso do Solo.
	 */
	private String descricao;
		
	/**
	 * Identifica a Recomendação da Diretriz Específica de Uso do Solo.
	 */
	@Column(name = "recomendacao_id")
	@Enumerated(EnumType.ORDINAL)
	private RecomendacaoDiretrizEspecifica recomendacao;
				
	/**
	 * Identifica a qual Zona Ecológica Econômica essa Diretriz Específica de Uso do Solo faz referência.
	 */
	@JoinColumn(name = "zonaEcologicaEconomica_id")
	@ManyToOne(targetEntity = ZonaEcologicaEconomica.class)
	private ZonaEcologicaEconomica zonaEcologicaEconomica;
				
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
	/**
	 * 
	 */
	public RecomendacaoDiretrizEspecifica getRecomendacao() {
		return this.recomendacao;
	}

	/**
	 * 
	 */
	public void setRecomendacao(RecomendacaoDiretrizEspecifica recomendacao) {
		this.recomendacao = recomendacao;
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