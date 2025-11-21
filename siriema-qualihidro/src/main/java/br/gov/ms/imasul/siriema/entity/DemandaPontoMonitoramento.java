
package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Demandas atendidas pelo Ponto de Monitoramento.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "DemandaPontoMonitoramento.findAllByDemanda", query = "SELECT a from DemandaPontoMonitoramento a Where a.demanda = :demanda"),
	@NamedQuery(name = "DemandaPontoMonitoramento.findAllByPontoMonitoramento",
				query = "SELECT a FROM DemandaPontoMonitoramento a " +
						"WHERE a.pontoMonitoramento = :pontoMonitoramento"),
	@NamedQuery(name = "DemandaPontoMonitoramento.findAllByPontoMonitoramentoAndAtivaAndDemandaPrincipal",
				query = "SELECT a FROM DemandaPontoMonitoramento a " +
						"WHERE a.pontoMonitoramento = :pontoMonitoramento AND a.ativa = :ativa AND a.demandaPrincipal = :demandaPrincipal " +
						"ORDER BY a.demanda.nome"),
	@NamedQuery(name = "DemandaPontoMonitoramento.findAllByPontoMonitoramentoAndDemandaPrincipal", query = "SELECT a FROM DemandaPontoMonitoramento a WHERE a.pontoMonitoramento = :pontoMonitoramento AND a.demandaPrincipal = :demandaPrincipal")
})
@Table(name = "f_DemandaPontoMonitoramento")
public class DemandaPontoMonitoramento extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Identifica se a Demanda é Principal. Identificada automaticamente pelo sistema na associação da Demanda ao Ponto de Monitoramento.
	 */
	private Boolean demandaPrincipal;

	/**
	 * Data de Início do monitoramento solicitado pela Demanda. Armazenada automaticamente pelo sistema na associação da Demanda ao Ponto de Monitoramento.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicio;

	/**
	 * Data de Término do monitoramento solicitado pela Demanda. Armazenada automaticamente pelo sistema na desassociação da Demanda ao Ponto de Monitoramento.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataTermino;

	/**
	 * Identifica se a Demanda está ativa para o Ponto de Monitoramento. Atualizado automaticamente pelo sistema na associação da Demanda ao Ponto de Monitoramento.
	 */
	private Boolean ativa;

	/**
	 * Entidade que representa as Demandas definidas como as finalidade de monitoramento dos Pontos de Monitoramento, por exemplo: Rede Básica de Monitoramento do Estado.
	 */
	@JoinColumn(name = "demanda_id")
	@ManyToOne(targetEntity = Demanda.class)
	private Demanda demanda;

	/**
	 * Entidade que representa os Pontos de Monitoramento, definidos como um local ou uma estação de monitoramento.
	 */
	@JoinColumn(name = "pontoMonitoramento_id")
	@ManyToOne(targetEntity = PontoMonitoramento.class)
	private PontoMonitoramento pontoMonitoramento;

	/**
	 * 
	 */
	public DemandaPontoMonitoramento() {
	}
	
	/**
	 * 
	 */
	public DemandaPontoMonitoramento(PontoMonitoramento pontoMonitoramento, Demanda demanda, boolean principal) {
		this.pontoMonitoramento = pontoMonitoramento;
		this.demanda = demanda;
		this.demandaPrincipal = principal;
		this.dataInicio = new Date();
		this.ativa = true;
	}
	
	/**
	 *
	 */
	public Boolean getDemandaPrincipal() {
		return this.demandaPrincipal;
	}

	/**
	 *
	 */
	public void setDemandaPrincipal(Boolean demandaPrincipal) {
		this.demandaPrincipal = demandaPrincipal;
	}

	/**
	 *
	 */
	public Date getDataInicio() {
		return this.dataInicio;
	}

	/**
	 *
	 */
	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	/**
	 *
	 */
	public Date getDataTermino() {
		return this.dataTermino;
	}

	/**
	 *
	 */
	public void setDataTermino(Date dataTermino) {
		this.dataTermino = dataTermino;
	}

	/**
	 *
	 */
	public Boolean getAtiva() {
		return this.ativa;
	}

	/**
	 *
	 */
	public void setAtiva(Boolean ativa) {
		this.ativa = ativa;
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

	/**
	 *
	 */
	public PontoMonitoramento getPontoMonitoramento() {
		return this.pontoMonitoramento;
	}

	/**
	 *
	 */
	public void setPontoMonitoramento(PontoMonitoramento pontoMonitoramento) {
		this.pontoMonitoramento = pontoMonitoramento;
	}
	
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private PontoMonitoramento owner;
		private List<Demanda> members;
		private boolean principal;
		
		public CollectionBuilder owner(PontoMonitoramento owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Demanda> members) {
			this.members = members;
			return this;
		}
		
		public CollectionBuilder principal(boolean principal) {
			this.principal = principal;
			return this;
		}
		
		public List<DemandaPontoMonitoramento> build() {
			List<DemandaPontoMonitoramento> list = new ArrayList<DemandaPontoMonitoramento>();
			for (Demanda member : this.members) {
				list.add(new DemandaPontoMonitoramento(owner, member, principal));
			}
			return list;
		}

	}

}
