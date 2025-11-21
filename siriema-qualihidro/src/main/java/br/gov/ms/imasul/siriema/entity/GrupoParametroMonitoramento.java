package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Parâmetros de Monitoramento que compõe o Grupo de
 * Parâmetros.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "GrupoParametroMonitoramento.findAllByGrupoParametro", query = "SELECT a from GrupoParametroMonitoramento a where a.grupoParametro = :grupoParametro ORDER BY a.parametroMonitoramento.nome ASC"),
	@NamedQuery(name = "GrupoParametroMonitoramento.findByParametroMonitoramento", query = "SELECT a from GrupoParametroMonitoramento a where a.parametroMonitoramento = :parametroMonitoramento "),
	@NamedQuery(name = "GrupoParametroMonitoramento.findAllByColeta", query =
					" SELECT Distinct gpm" +
					" FROM Coleta c, " +
					" ColetaDemanda cd, " +
					" DemandaGrupoParametro dg, " +
					" GrupoParametroMonitoramento gpm, " +
					" GrupoParametro gp " +
					" Where c = :coleta " +
					" AND c = cd.coleta " +
					" AND cd.demanda = dg.demanda " +
					" AND dg.grupoParametro = gpm.grupoParametro " +
					" AND gpm.grupoParametro = gp " + 
					" Order by gp.matriz.nome, gpm.parametroMonitoramento.nome")
					
})
@Table(name = "f_GrupoParametroMonitoramento")
public class GrupoParametroMonitoramento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public GrupoParametroMonitoramento() {
		this.grupoParametro = new GrupoParametro();
		this.parametroMonitoramento = new ParametroMonitoramento();
	}

	/**
	 * Entidade que representa os Grupo de Parâmetros definidos como os
	 * agrupamentos de um ou mais Parâmetros de Monitoramento para fins
	 * específicos, como a composição de um índice ou procedimentos de coleta
	 * similares.
	 */
	@JoinColumn(name = "grupoParametro_id")
	@ManyToOne(targetEntity = GrupoParametro.class)
	private GrupoParametro grupoParametro;

	/**
	 * Entidade que representa os Parâmetros de Monitoramento, definidos como os
	 * diversos aspectos ou características que podem ser analisados para os
	 * Pontos de Monitoramento.
	 */
	@JoinColumn(name = "parametroMonitoramento_id")
	@ManyToOne(targetEntity = ParametroMonitoramento.class)
	private ParametroMonitoramento parametroMonitoramento;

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

	/**
	 * 
	 */
	public ParametroMonitoramento getParametroMonitoramento() {
		return this.parametroMonitoramento;
	}

	/**
	 * 
	 */
	public void setParametroMonitoramento(
			ParametroMonitoramento parametroMonitoramento) {
		this.parametroMonitoramento = parametroMonitoramento;
	}

}
