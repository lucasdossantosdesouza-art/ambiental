
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Grupos de Parâmetros associados à Demanda.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "DemandaGrupoParametro.findAllByDemanda", query = "SELECT a from DemandaGrupoParametro a Where a.demanda = :demanda"),
	@NamedQuery(name = "DemandaGrupoParametro.findByGrupoParametro", query = "SELECT a from DemandaGrupoParametro a where a.grupoParametro = :grupoParametro")
})
@Table(name = "f_DemandaGrupoParametro")
public class DemandaGrupoParametro extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa as Demandas definidas como as finalidade de monitoramento dos Pontos de Monitoramento, por exemplo: Rede Básica de Monitoramento do Estado. 
	 */
	@JoinColumn(name = "demanda_id")
	@ManyToOne(targetEntity = Demanda.class)
	private Demanda demanda;
				
	/**
	 * Entidade que representa os Grupo de Parâmetros definidos como os agrupamentos de um ou  mais Parâmetros de Monitoramento para fins específicos, como a composição de um índice ou procedimentos de coleta similares.
	 */
	@JoinColumn(name = "grupoParametro_id")
	@ManyToOne(targetEntity = GrupoParametro.class)
	private GrupoParametro grupoParametro;
				
	/**
	 * 
	 */
	public Demanda getDemanda() {
		return this.demanda;
	}

	/**
	 * 
	 */
	public void setDemanda(Demanda demanda) {
		this.demanda = demanda;
	}
					
	/**
	 * 
	 */
	public GrupoParametro getGrupoParametro() {
		return this.grupoParametro;
	}

	/**
	 * 
	 */
	public void setGrupoParametro(GrupoParametro grupoParametro) {
		this.grupoParametro = grupoParametro;
	}
					
}
		