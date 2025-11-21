package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Demandas atendidas pela Coleta.
 */
@Entity
@Table(name = "f_ColetaDemanda")
@NamedQueries({
	@NamedQuery(name = "ColetaDemanda.findAllByColeta", query = "Select a1 From ColetaDemanda a1 Where a1.coleta = :coleta order by a1.demanda.nome ASC")
})
public class ColetaDemanda extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa a Coleta, definida como o Monitoramento de um Ponto de Monitoramento.
	 */
	@JoinColumn(name = "coleta_id")
	@ManyToOne(targetEntity = Coleta.class)
	private Coleta coleta;
				
	/**
	 * Entidade que representa as Demandas definidas como as finalidade de monitoramento dos Pontos de Monitoramento, por exemplo: Rede Básica de Monitoramento do Estado. 
	 */
	@JoinColumn(name = "demanda_id")
	@ManyToOne(targetEntity = Demanda.class)
	private Demanda demanda;
				
	/**
	 * 
	 */
	public Coleta getColeta() {
		return this.coleta;
	}

	/**
	 * 
	 */
	public void setColeta(Coleta coleta) {
		this.coleta = coleta;
	}
					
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
					
}
		