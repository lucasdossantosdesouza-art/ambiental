package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.SituacaoPlanoMonitoramento;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Planos de Monitoramento, definidos como as programações para coleta de material e medições de Parâmetros de Monitoramento de um ou mais Pontos de Monitoramento, cada um destes no cumprimento de uma ou mais Demandas. 
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "PlanoMonitoramento.findAll", query = "SELECT a from PlanoMonitoramento a ORDER BY a.nome ASC, a.dataInicio DESC, a.dataTermino DESC"),
	@NamedQuery(name = "PlanoMonitoramento.findAllByNome", query = "SELECT a from PlanoMonitoramento a WHERE a.nome = :nome"),
	@NamedQuery(name = "PlanoMonitoramento.findAllByAnalisePrevistaAndParametroMonitoramento", query = " select p from PlanoMonitoramento p where exists "
																									 + "(select a from Analise a , ColetaParametroMonitoramento cpm, Coleta c "
																									 + "where a.coletaParametroMonitoramento = cpm "
																									 + "and cpm.coleta = c "
																									 + "and c.planoMonitoramento = p "
																									 + "and a.situacao = br.gov.ms.imasul.siriema.domain.SituacaoAnalise.PREVISTA "
																									 + "and cpm.parametroMonitoramento = :parametroMonitoramento)")
})
@Table(name = "f_PlanoMonitoramento")
public class PlanoMonitoramento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome do Plano de Monitoramento.
	 */
	private String nome;
		
	/**
	 * Data de Início do Plano de Monitoramento.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicio;
		
	/**
	 * Data de Término do Plano de Monitoramento.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataTermino;
		
	/**
	 * Custo para execução do Plano de Monitoramento.
	 */
	private Double custo;
		
	/**
	 * Quilometragem da viagem para execução do Plano de Monitoramento.
	 */
	private Double quilometragem;
		
	/**
	 * Descrição do Plano de Monitoramento.
	 */
	private String descricao;
		
	/**
	 * Identifica em qual passo do cadastro o Plano de Monitoramento está atualmente.
	 */
	private Integer passoAtual;
		
	/**
	 * Situação do Plano de Monitoramento.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoPlanoMonitoramento situacao;
				
	/**
	 * Técnico do ÓRGÃO AMBIENTAL responsável pela autorização do Plano de Monitoramento.
	 */
	@JoinColumn(name = "tecnicoAutorizacao_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnicoAutorizacao;

	/**
	 * Entidade que representa a Coleta, definida como o Monitoramento de um Ponto de Monitoramento.
	 */
	@OneToMany(mappedBy = "planoMonitoramento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	@OrderBy("ordem")
	private List<Coleta> coletas = new ArrayList<Coleta>();
	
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
	public Double getCusto() {
		return this.custo;
	}

	/**
	 * 
	 */
	public void setCusto(Double custo) {
		this.custo = custo;
	}
		
	/**
	 * 
	 */
	public Double getQuilometragem() {
		return this.quilometragem;
	}

	/**
	 * 
	 */
	public void setQuilometragem(Double quilometragem) {
		this.quilometragem = quilometragem;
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
	public Integer getPassoAtual() {
		return this.passoAtual;
	}

	/**
	 * 
	 */
	public void setPassoAtual(Integer passoAtual) {
		this.passoAtual = passoAtual;
	}
		
	/**
	 * 
	 */
	public SituacaoPlanoMonitoramento getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoPlanoMonitoramento situacao) {
		this.situacao = situacao;
	}
					
	/**
	 * 
	 */
	public PessoaFisica getTecnicoAutorizacao() {
		return this.tecnicoAutorizacao;
	}

	/**
	 * 
	 */
	public void setTecnicoAutorizacao(PessoaFisica tecnicoAutorizacao) {
		this.tecnicoAutorizacao = tecnicoAutorizacao;
	}
	
	/**
	 * 
	 */
	public List<Coleta> getColetas() {
		return coletas;
	}
	
	/**
	 * @param coletas the coletas to set
	 */
	public void setColetas(List<Coleta> coletas) {
		this.coletas = coletas;
	}
		
}
		