package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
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
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Amostras da Coleta.
 */
@Entity
@Table(name = "f_Amostra")
@NamedQueries({
	@NamedQuery(name = "Amostra.findAllByColeta", query = "Select a1 From Amostra a1 Where a1.coleta = :coleta order by a1.coleta.ordem, a1.ordem"),
	@NamedQuery(name = "Amostra.findAllByPlanoMonitoramento", query = "Select a1 From Amostra a1 Where a1.coleta.planoMonitoramento = :planoMonitoramento")
})
public class Amostra extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String numero;
	
	private Integer quantidadeReplicas;
	
	private Integer quantidadeReplicasRecebidas;
	
	
	/**
	 * Capacidade Total da Amostra.
	 */
	private Double capacidadeTotal;
		
	/**
	 * Justificativa para caso a Amostra não tenha sido coletada.
	 */
	private String justificativa;
		
	/**
	 * Identifica a ordem de criação das Amostras que serão coletadas em um Coleta.
	 */
	private Integer ordem;
		
	/**
	 * Coleta da qual a Amostra faz parte.
	 */
	@JoinColumn(name = "coleta_id")
	@ManyToOne(targetEntity = Coleta.class)
	private Coleta coleta;
				
	/**
	 * Identifica o laboratório de destino da Amostra.
	 */
	@JoinColumn(name = "laboratorioDestino_id")
	@ManyToOne(targetEntity = CentroInformacao.class)
	private CentroInformacao laboratorioDestino;
				
	/**
	 * Identifica em qual Matriz a Amostra se encontra.
	 */
	@JoinColumn(name = "matriz_id")
	@ManyToOne(targetEntity = Matriz.class)
	private Matriz matriz;
				
	/**
	 * Identifica o Recipiente que a Amostra deve ser armazenada.
	 */
	@JoinColumn(name = "recipiente_id")
	@ManyToOne(targetEntity = RecipienteAmostra.class)
	private RecipienteAmostra recipiente;
				
	/**
	 * Identifica a situação em que a Amostra se encontra.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoAmostra situacao;
				
	/**
	 * Identifica o Tipo da Amostra.
	 */
	@Column(name = "tipoAmostra_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAmostra tipoAmostra;
				
	/**
	 * Identifica o Tipo de Preservação que a Amostra deve permanecer.
	 */
	@JoinColumn(name = "tipoPreservacao_id")
	@ManyToOne(targetEntity = TipoPreservacaoAmostra.class)
	private TipoPreservacaoAmostra tipoPreservacao;
				
	/**
	 * Identifica a unidade de medida vinculada à capacidade total da Amostra.
	 */
	@Column(name = "unidadeCapacidadeTotal_id")
	@Enumerated(EnumType.ORDINAL)
	private UnidadeMedidaAmostra unidade;
				
	/**
	 * Atributo para o controle da coleta ao receber ou editar não permitir editar uma amostra com alguma analise diferente de Prevista.
	 */
	@Transient
	private Boolean disable = false;
	
	public Amostra() {
	}

	public Amostra(Coleta coleta) {
		super();
		this.coleta = coleta;
	}

	/**
	 * 
	 */
	public Double getCapacidadeTotal() {
		return this.capacidadeTotal;
	}

	/**
	 * 
	 */
	public void setCapacidadeTotal(Double capacidadeTotal) {
		this.capacidadeTotal = capacidadeTotal;
	}
		
	/**
	 * 
	 */
	public String getJustificativa() {
		return this.justificativa;
	}

	/**
	 * 
	 */
	public void setJustificativa(String justificativa) {
		this.justificativa = justificativa;
	}
		
	/**
	 * 
	 */
	public Integer getOrdem() {
		return this.ordem;
	}

	/**
	 * 
	 */
	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}
		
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
	public CentroInformacao getLaboratorioDestino() {
		return this.laboratorioDestino;
	}

	/**
	 * 
	 */
	public void setLaboratorioDestino(CentroInformacao laboratorioDestino) {
		this.laboratorioDestino = laboratorioDestino;
	}
					
	/**
	 * 
	 */
	public Matriz getMatriz() {
		return this.matriz;
	}

	/**
	 * 
	 */
	public void setMatriz(Matriz matriz) {
		this.matriz = matriz;
	}
					
	/**
	 * 
	 */
	public RecipienteAmostra getRecipiente() {
		return this.recipiente;
	}

	/**
	 * 
	 */
	public void setRecipiente(RecipienteAmostra recipiente) {
		this.recipiente = recipiente;
	}
					
	/**
	 * 
	 */
	public SituacaoAmostra getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoAmostra situacao) {
		this.situacao = situacao;
	}
					
	/**
	 * 
	 */
	public TipoAmostra getTipoAmostra() {
		return this.tipoAmostra;
	}

	/**
	 * 
	 */
	public void setTipoAmostra(TipoAmostra tipoAmostra) {
		this.tipoAmostra = tipoAmostra;
	}
					
	/**
	 * 
	 */
	public TipoPreservacaoAmostra getTipoPreservacao() {
		return this.tipoPreservacao;
	}

	/**
	 * 
	 */
	public void setTipoPreservacao(TipoPreservacaoAmostra tipoPreservacao) {
		this.tipoPreservacao = tipoPreservacao;
	}
					
	/**
	 * Coleta Parametro Monitoramento pertencente a amostra.
	 */
	@OneToMany(mappedBy = "amostra", cascade = { CascadeType.PERSIST, CascadeType.REMOVE , CascadeType.MERGE})
	private List<ColetaParametroMonitoramento> coletaParametroMonitoramento = new ArrayList<ColetaParametroMonitoramento>();

	/**
	 * @return the coletaParametroMonitoramento
	 */
	public List<ColetaParametroMonitoramento> getColetaParametroMonitoramento() {
		return coletaParametroMonitoramento;
	}

	/**
	 * @param coletaParametroMonitoramento the coletaParametroMonitoramento to set
	 */
	public void setColetaParametroMonitoramento(
			List<ColetaParametroMonitoramento> coletaParametroMonitoramento) {
		this.coletaParametroMonitoramento = coletaParametroMonitoramento;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public Integer getQuantidadeReplicas() {
		return quantidadeReplicas;
	}

	public void setQuantidadeReplicas(Integer quantidadeReplicas) {
		this.quantidadeReplicas = quantidadeReplicas;
	}

	public Integer getQuantidadeReplicasRecebidas() {
		return quantidadeReplicasRecebidas;
	}

	public void setQuantidadeReplicasRecebidas(Integer quantidadeReplicasRecebidas) {
		this.quantidadeReplicasRecebidas = quantidadeReplicasRecebidas;
	}


	/**
	 * @return the disable
	 */
	public Boolean getDisable() {
		return disable;
	}

	/**
	 * @param disable the disable to set
	 */
	public void setDisable(Boolean disable) {
		this.disable = disable;
	}

	public UnidadeMedidaAmostra getUnidade() {
		return unidade;
	}

	public void setUnidade(UnidadeMedidaAmostra unidade) {
		this.unidade = unidade;
	}
	
}
		