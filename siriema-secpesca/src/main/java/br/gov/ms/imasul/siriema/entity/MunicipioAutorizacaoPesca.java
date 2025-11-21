
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_MunicipioAutorizacaoPesca")
@NamedQueries({
	@NamedQuery(name = "MunicipioAutorizacaoPesca.findAllByAutorizacaoAmbientalPesca", query = "Select a1 From MunicipioAutorizacaoPesca a1 Where a1.autorizacaoAmbientalPesca = :autorizacaoAmbientalPesca")
})
public class MunicipioAutorizacaoPesca extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * 
	 */
	@JoinColumn(name = "autorizacaoAmbientalPesca_id")
	@ManyToOne(targetEntity = AutorizacaoAmbientalPesca.class)
	public AutorizacaoAmbientalPesca autorizacaoAmbientalPesca;
				
	/**
	 * Entidade que representa os Municípios de um determinado Estado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	public Municipio municipio;
				
	/**
	 * 
	 */
	public AutorizacaoAmbientalPesca getAutorizacaoAmbientalPesca() {
		return this.autorizacaoAmbientalPesca;
	}

	/**
	 * 
	 */
	public void setAutorizacaoAmbientalPesca(AutorizacaoAmbientalPesca autorizacaoAmbientalPesca) {
		this.autorizacaoAmbientalPesca = autorizacaoAmbientalPesca;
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
		