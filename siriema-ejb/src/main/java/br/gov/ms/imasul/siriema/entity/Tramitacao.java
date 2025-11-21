package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.fasterxml.jackson.annotation.*;

import br.gov.ms.imasul.siriema.domain.SituacaoTramitacao;
import br.gov.ms.imasul.siriema.domain.TipoTramitacao;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a Tramitação do Processo Administrativo.
 */
@Entity
@Table(name = "f_Tramitacao")

@NamedQueries({
	@NamedQuery(name = "Tramitacao.findAllByProcessoAdministrativo", query = "Select a1 From Tramitacao a1 Where a1.processoAdministrativo = :processoAdministrativo Order By a1.dataCriacao DESC"),
	@NamedQuery(name = "Tramitacao.findAllProcessosAceitoNaTramitacao", query = "Select t From Tramitacao t "+
																	" Where t.processoAdministrativo = :processoAdministrativo "+
																	" And t.situacao = br.gov.ms.imasul.siriema.domain.SituacaoTramitacao.ACEITO "+
																	" And t.tipo = br.gov.ms.imasul.siriema.domain.TipoTramitacao.NORMAL"),
	@NamedQuery(name = "Tramitacao.findAllProcessosPendenteNaTramitacao", query = "Select t From Tramitacao t Where t.processoAdministrativo = :processoAdministrativo And t.situacao = br.gov.ms.imasul.siriema.domain.SituacaoTramitacao.PENDENTE"),
	@NamedQuery(name = "Tramitacao.findAllProcessosRecusadoNaTramitacao", query = "Select t From Tramitacao t Where t.processoAdministrativo = :processoAdministrativo And t.situacao = br.gov.ms.imasul.siriema.domain.SituacaoTramitacao.RECUSADO"),
	@NamedQuery(name = "Tramitacao.findAllProcessosRetidoNaTramitacao", query = "Select t From Tramitacao t Where t.processoAdministrativo = :processoAdministrativo And t.tipo = br.gov.ms.imasul.siriema.domain.TipoTramitacao.RETENCAO"),
	@NamedQuery(name = "Tramitacao.findByProcessoAndParecerRecusaNotNull", query = "Select t From Tramitacao t Where t.processoAdministrativo = :processoAdministrativo And t.parecerRecusa is Not Null")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Tramitacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
		
	/**
	 * Comentário da tramitação
	 */
	private String comentario;
		
	/**
	 * Data de Criação dessa tramitação
	 */
	@SQLDate(message = "Data de Criação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;
		
	/**
	 * Data de Saída dessa tramitação
	 */
	@SQLDate(message = "Data de Saída - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataSaida;
		
	/**
	 * Data de Retenção dessa tramitação
	 */
	@SQLDate(message = "Data de Retenção - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRetencao;
		
	/**
	 * Identifica se a tramitação é pública ou não
	 */
	private Boolean publico;
		
	/**
	 * Parecer para justificar a Recusa
	 */
	private String parecerRecusa;
		
	/**
	 * Data de Aceitação dessa tramitação
	 */
	@SQLDate(message = "Data de Aceitação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAceite;
		
	/**
	 * Cada Tramitação de um ProcessoAdministrativo
	 */
	@JsonIgnore
	@JoinColumn(name = "antecessora_id")
	@OneToOne(targetEntity = Tramitacao.class)
	private Tramitacao antecessora;
				
	/**
	 * Em que centro de Informação se encontra a Tramitação Atual
	 */
	@JsonIgnore
	@JoinColumn(name = "centroInformacao_id")
	@ManyToOne(targetEntity = CentroInformacao.class)
	private CentroInformacao centroInformacao;
				
	/**
	 * Tecnico que está responsável pela Tramitação Atual do Processo Administrativo
	 */
	@JoinColumn(name = "tecnico_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnico;
				
	/**
	 * Tipo da Tramitação do Processo Administrativo
	 */
	@Column(name = "tipo_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoTramitacao tipo;
				
	/**
	 * 
	 */
	@JoinColumn(name = "etapa_id")
	@ManyToOne(targetEntity = Etapa.class)
	private Etapa etapa;
	
	/**
	 * Tramitações de um processo Administrativo
	 */
	@JoinColumn(name = "processoAdministrativo_id")
	@ManyToOne(targetEntity = ProcessoAdministrativo.class)
	@JsonIgnore
	private ProcessoAdministrativo processoAdministrativo;
	
	/**
	 * Status da Tramitação do Processo Administrativo
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoTramitacao situacao;
	
	public Tramitacao() {
		this.setDataCriacao(new Date());
	}
	
	/**
	 * 
	 */
	public String getComentario() {
		return this.comentario;
	}

	/**
	 * 
	 */
	public void setComentario(String comentario) {
		this.comentario = comentario;
	}
		
	/**
	 * 
	 */
	public Date getDataCriacao() {
		return this.dataCriacao;
	}

	/**
	 * 
	 */
	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
		
	/**
	 * 
	 */
	public Date getDataSaida() {
		return this.dataSaida;
	}

	/**
	 * 
	 */
	public void setDataSaida(Date dataSaida) {
		this.dataSaida = dataSaida;
	}
		
	/**
	 * 
	 */
	public Date getDataRetencao() {
		return this.dataRetencao;
	}

	/**
	 * 
	 */
	public void setDataRetencao(Date dataRetencao) {
		this.dataRetencao = dataRetencao;
	}
		
	/**
	 * 
	 */
	public Boolean getPublico() {
		return this.publico;
	}

	/**
	 * 
	 */
	public void setPublico(Boolean publico) {
		this.publico = publico;
	}
		
	/**
	 * 
	 */
	public String getParecerRecusa() {
		return this.parecerRecusa;
	}

	/**
	 * 
	 */
	public void setParecerRecusa(String parecerRecusa) {
		this.parecerRecusa = parecerRecusa;
	}
		
	/**
	 * 
	 */
	public Date getDataAceite() {
		return this.dataAceite;
	}

	/**
	 * 
	 */
	public void setDataAceite(Date dataAceite) {
		this.dataAceite = dataAceite;
	}
		
	/**
	 * 
	 */
	public Tramitacao getAntecessora() {
		return this.antecessora;
	}

	/**
	 * 
	 */
	public void setAntecessora(Tramitacao antecessora) {
		this.antecessora = antecessora;
	}
					
	/**
	 * 
	 */
	public CentroInformacao getCentroInformacao() {
		return this.centroInformacao;
	}

	/**
	 * 
	 */
	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}
					
	/**
	 * 
	 */
	public Etapa getEtapa() {
		return this.etapa;
	}

	/**
	 * 
	 */
	public void setEtapa(Etapa etapa) {
		this.etapa = etapa;
	}
					
	/**
	 * 
	 */
	public ProcessoAdministrativo getProcessoAdministrativo() {
		return this.processoAdministrativo;
	}

	/**
	 * 
	 */
	public void setProcessoAdministrativo(ProcessoAdministrativo processoAdministrativo) {
		this.processoAdministrativo = processoAdministrativo;
	}
					
	/**
	 * 
	 */
	public SituacaoTramitacao getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoTramitacao situacao) {
		this.situacao = situacao;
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
	 * 
	 */
	public TipoTramitacao getTipo() {
		return this.tipo;
	}

	/**
	 * 
	 */
	public void setTipo(TipoTramitacao tipo) {
		this.tipo = tipo;
	}
	
	public String getResponsavel(){
	 	return this.tecnico != null ? this.tecnico.getNomePessoa() : this.centroInformacao.getNomeAndSigla();
	}
}
		