package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Municípios englobados pelo Arco de Expansão.
 */
@Entity
@Table(name = "f_ArcoMunicipio")
@NamedQueries({
	@NamedQuery(name = "ArcoMunicipio.findAllByArcoExpansao", query = "Select a1 From ArcoMunicipio a1 Where a1.arcoExpansao = :arcoExpansao")
})
public class ArcoMunicipio extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa os Arcos de Expansão, definidos como os arranjos territoriais voltados à expansão da capacidade produtiva e que possuem determinada definição produtiva indutora e ações governamentais propostas (socioeconômicas e ecológicas).
	 */
	@JoinColumn(name = "arcoExpansao_id")
	@ManyToOne(targetEntity = ArcoExpansao.class)
	private ArcoExpansao arcoExpansao;
				
	/**
	 * Entidade que representa os Municípios de um determinado Estado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
				
	/**
	 * 
	 */
	public ArcoExpansao getArcoExpansao() {
		return this.arcoExpansao;
	}

	/**
	 * 
	 */
	public void setArcoExpansao(ArcoExpansao arcoExpansao) {
		this.arcoExpansao = arcoExpansao;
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