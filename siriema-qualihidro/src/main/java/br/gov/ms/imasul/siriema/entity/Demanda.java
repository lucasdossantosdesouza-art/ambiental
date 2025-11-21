
package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.Frequencia;
import br.gov.ms.imasul.siriema.domain.TipoDemanda;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Demandas definidas como as finalidade de monitoramento dos Pontos de Monitoramento, por exemplo: Rede Básica de Monitoramento do Estado.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "Demanda.findAllByNome", query = "Select a From Demanda a Where a.nome = :nome"),
	@NamedQuery(name = "Demanda.findAllByNomeAndId", query = "Select a From Demanda a Where a.nome = :nome And a.id != :id"),
	@NamedQuery(name = "Demanda.findDemandaPontoMonitoramentoById", query = "Select a From DemandaPontoMonitoramento a Where a.demanda = :demanda"),
	@NamedQuery(name = "Demanda.findAllByNomeAutoComplete", query = "Select a From Demanda a Where a.nome Like :nome"),
	@NamedQuery(name = "Demanda.findAllByPontoMonitoramento", 
				query = "Select d From Demanda d " +
						"Where Exists (Select dpm From DemandaPontoMonitoramento dpm Where dpm.demanda = d And dpm.pontoMonitoramento = :pontoMonitoramento And dpm.dataTermino is null) " +
						"Order By d.nome ASC"),
	@NamedQuery(name = "Demanda.findAllDemandaPrincipalByPontoMonitoramento", query = "Select d From Demanda d Where d.id In " +
			"(Select dpm.demanda.id From DemandaPontoMonitoramento dpm Where dpm.pontoMonitoramento = :pontoMonitoramento and dpm.demandaPrincipal = 1) " +
			" Order By d.nome"),
	@NamedQuery(name = "Demanda.findAllByColeta", query = "Select d From Demanda d Where d.id In " +
			"(Select dpm.demanda.id From ColetaDemanda dpm Where dpm.coleta = :coleta) Order By d.nome")
})
@Table(name = "f_Demanda")
@Unique(message = "Já existe uma Demanda com o mesmo nome.", attributes = "nome")
public class Demanda extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Nome da Demanda.
	 */
	private String nome;

	/**
	 * Descrição da Demanda.
	 */
	private String descricao;

	/**
	 * Frequência de coleta da Demanda.
	 */
	@Column(name = "frequencia_id")
	@Enumerated(EnumType.ORDINAL)
	private Frequencia frequencia;

	/**
	 * Tipo de Demanda a depender da origem da Demanda.
	 */
	@Column(name = "tipoDemanda_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoDemanda tipoDemanda;

	/**
	 *
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 *
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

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
	public Frequencia getFrequencia() {
		return this.frequencia;
	}

	/**
	 *
	 */
	public void setFrequencia(Frequencia frequencia) {
		this.frequencia = frequencia;
	}

	/**
	 *
	 */
	public TipoDemanda getTipoDemanda() {
		return this.tipoDemanda;
	}

	/**
	 *
	 */
	public void setTipoDemanda(TipoDemanda tipoDemanda) {
		this.tipoDemanda = tipoDemanda;
	}

	/**
	 * Entidade que representa os Grupos de Parâmetros associados à Demanda.
	 */
	@OneToMany(mappedBy = "demanda", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<DemandaGrupoParametro> demandaGrupoParametros = new ArrayList<DemandaGrupoParametro>();
	
	/**
	 * 
	 */
	public List<DemandaGrupoParametro> getDemandaGrupoParametros() {
		return demandaGrupoParametros;
	}
		
	/**
	 * Entidade que representa os Clientes que solicitaram a Demanda.
	 */
	@OneToMany(mappedBy = "demanda", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<DemandaCliente> demandaClientes = new ArrayList<DemandaCliente>();
	
	/**
	 * 
	 */
	public List<DemandaCliente> getDemandaClientes() {
		return demandaClientes;
	}

}
