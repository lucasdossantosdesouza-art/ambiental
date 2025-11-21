package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 *
 */
@Entity
@Table( name = "f_Caminho" )
@AttributeOverride(name = "id", column = @Column(name = "pkCaminho"))
@NamedQueries({
	@NamedQuery(name = "Caminho.findByProcessoAndTipoEtapa", query = "Select c From Caminho c Where c.processo = :processo And c.etapa.tipo In :etapas "),
	@NamedQuery(name = "Caminho.findCaminhoAtualByProcessoEStatusEncaminhamentoList",
			query = "Select c From Caminho c Where c.processo = :processo And c.statusEncaminhamento In :statusList "),
	@NamedQuery(name = "Caminho.findCaminhoByProcesso",
			query = "Select c From Caminho c Where c.processo = :processo And c.dataSaida is null"),
})
public class Caminho extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Caminho.class )
	@JoinColumn( name = "fkCaminhoAnterior" )
	private Caminho caminhoAnterior;

	/**
	 * Comentário do caminho..
	 */
	private String comentario;

	/**
	 * Host do caminho..
	 */
	private String host;

	/**
	 * Data de entrada na etapa..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataEntrada;

	/**
	 * Data de saída da etapa..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataSaida;

	/**
	 * Data de retenção..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataRetencao;

	/**
	 * Publico - Define a Visualidade do Caminho 0 - Não (Não Visualizar o
	 * Caminho) 1 - Sim (Visualizar o Caminho)
	 */
	private Integer publico;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = PessoaFisica.class )
	@JoinColumn( name = "fktecnico" )
	private PessoaFisica tecnico;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkProcesso" )
	private Processo processo;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Etapa.class )
	@JoinColumn( name = "fkEtapa" )
	private Etapa etapa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = CentroInformacao.class )
	@JoinColumn( name = "fkCentroInformacao" )
	private CentroInformacao centroInformacao;

	/**
	 * Status do Caminho (Encaminhamento de Processo)
	 */
	@Enumerated( EnumType.ORDINAL )
	private StatusEncaminhamento statusEncaminhamento = StatusEncaminhamento.PENDENTE;

	/**
	 * ENUM do Status do Caminho (Encaminhamento de Processo)
	 * Para permitir a Utilização de um 'ACEITE' para o Recebimento de um Processo Encaminhado
	 * 0 = Aceito, 1 = Pendente, 2 = Recusado e 3 = Cancelado
	 */
	public enum StatusEncaminhamento {
		ACEITO( "Aceito" ), PENDENTE( "Pendente" ), RECUSADO( "Recusado" ), CANCELADO( "Cancelado" );

		private final String nome;

		private StatusEncaminhamento( String nome ) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}
	};

	/**
	 * Parecer/Comentário de Recusa de um Encaminhamento que não foi Aceito.
	 */
	private String parecerRecusa;

	/**
	 * @return the pkCaminho
	 */
	public Integer getPkCaminho() {
		return id;
	}

	/**
	 * @param pkCaminho the pkCaminho to set
	 */
	public void setPkCaminho(Integer pkCaminho) {
		this.id = pkCaminho;
	}

	/**
	 * @return the caminhoAnterior
	 */
	public Caminho getCaminhoAnterior() {
		return caminhoAnterior;
	}

	/**
	 * @param caminhoAnterior the caminhoAnterior to set
	 */
	public void setCaminhoAnterior(Caminho caminhoAnterior) {
		this.caminhoAnterior = caminhoAnterior;
	}

	/**
	 * @return the comentario
	 */
	public String getComentario() {
		return comentario;
	}

	/**
	 * @param comentario the comentario to set
	 */
	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	/**
	 * @return the host
	 */
	public String getHost() {
		return host;
	}

	/**
	 * @param host the host to set
	 */
	public void setHost(String host) {
		this.host = host;
	}

	/**
	 * @return the dataEntrada
	 */
	public Date getDataEntrada() {
		return dataEntrada;
	}

	/**
	 * @param dataEntrada the dataEntrada to set
	 */
	public void setDataEntrada(Date dataEntrada) {
		this.dataEntrada = dataEntrada;
	}

	/**
	 * @return the dataSaida
	 */
	public Date getDataSaida() {
		return dataSaida;
	}

	/**
	 * @param dataSaida the dataSaida to set
	 */
	public void setDataSaida(Date dataSaida) {
		this.dataSaida = dataSaida;
	}

	/**
	 * @return the dataRetencao
	 */
	public Date getDataRetencao() {
		return dataRetencao;
	}

	/**
	 * @param dataRetencao the dataRetencao to set
	 */
	public void setDataRetencao(Date dataRetencao) {
		this.dataRetencao = dataRetencao;
	}

	/**
	 * @return the publico
	 */
	public Integer getPublico() {
		return publico;
	}

	/**
	 * @param publico the publico to set
	 */
	public void setPublico(Integer publico) {
		this.publico = publico;
	}

	/**
	 * @return the tecnico
	 */
	public PessoaFisica getTecnico() {
		return tecnico;
	}

	/**
	 * @param tecnico the tecnico to set
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}

	/**
	 * @return the processo
	 */
	public Processo getProcesso() {
		return processo;
	}

	/**
	 * @param processo the processo to set
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	/**
	 * @return the etapa
	 */
	public Etapa getEtapa() {
		return etapa;
	}

	/**
	 * @param etapa the etapa to set
	 */
	public void setEtapa(Etapa etapa) {
		this.etapa = etapa;
	}

	/**
	 * @return the centroInformacao
	 */
	public CentroInformacao getCentroInformacao() {
		return centroInformacao;
	}

	/**
	 * @param centroInformacao the centroInformacao to set
	 */
	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	/**
	 * @return the statusEncaminhamento
	 */
	public StatusEncaminhamento getStatusEncaminhamento() {
		return statusEncaminhamento;
	}

	/**
	 * @param statusEncaminhamento the statusEncaminhamento to set
	 */
	public void setStatusEncaminhamento(StatusEncaminhamento statusEncaminhamento) {
		this.statusEncaminhamento = statusEncaminhamento;
	}

	/**
	 * @return the parecerRecusa
	 */
	public String getParecerRecusa() {
		return parecerRecusa;
	}

	/**
	 * @param parecerRecusa the parecerRecusa to set
	 */
	public void setParecerRecusa(String parecerRecusa) {
		this.parecerRecusa = parecerRecusa;
	}

}
