
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Municípios que causam alguma influência no Pólo de Ligação.
 */
@Entity
@Table(name = "f_PoloMunicipioInfluencia")
@NamedQueries({
	@NamedQuery(name = "PoloMunicipioInfluencia.findAllByPoloLigacao", query = "Select a1 From PoloMunicipioInfluencia a1 Where a1.poloLigacao = :poloLigacao")
})
public class PoloMunicipioInfluencia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa os Municípios de um determinado Estado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
				
	/**
	 * Entidade que representa os Pólos de Ligação, definidos como as sedes municipais que provocam contingentes significativos de viagens, cargas ou descargas, embarques e desembarques.
	 */
	@JoinColumn(name = "poloLigacao_id")
	@ManyToOne(targetEntity = PoloLigacao.class)
	private PoloLigacao poloLigacao;
				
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
	public PoloLigacao getPoloLigacao() {
		return this.poloLigacao;
	}

	/**
	 * 
	 */
	public void setPoloLigacao(PoloLigacao poloLigacao) {
		this.poloLigacao = poloLigacao;
	}
					
}
		