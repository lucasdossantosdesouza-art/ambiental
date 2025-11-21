package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_OficioPendencia")
@NamedQueries({
	@NamedQuery(name = "OficioPendencia.findAllByProcessoAdministrativo", query = "Select a1 From OficioPendencia a1 Where a1.processoAdministrativo = :processoAdministrativo"),
	@NamedQuery(name = "OficioPendencia.findAllByProcessoAdministrativoAndManySituacao", query = "Select a1 From OficioPendencia a1 Where a1.processoAdministrativo = :processoAdministrativo "
																							 + "And a1.situacao in :situacao"),
	@NamedQuery(name = "OficioPendencia.findAllByProcessoAdministrativoDiferenteSituacao", query = "Select a1 From OficioPendencia a1 Where a1.processoAdministrativo = :processoAdministrativo "
			 																				 + "And a1.situacao not in :situacao"),
	@NamedQuery(name = "OficioPendencia.findLastByProcessoAdministrativo", query = "Select a1 From OficioPendencia a1 Where a1.processoAdministrativo = :processoAdministrativo Order By a1.id Desc"),
	@NamedQuery(name = "OficioPendencia.findLastByProcessoAdministrativoSituacao", query = "Select a1 From OficioPendencia a1 Where a1.processoAdministrativo = :processoAdministrativo And a1.situacao = :situacao Order By a1.id Desc")
})
public class OficioPendencia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Data da criação do Oficio de pendência.
	 */
	@SQLDate(message = "Data da criação do Oficio de pendência. - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;
	
	/**
	 * Data da Recebimento do Ofício.
	 */
	@SQLDate(message = "Data da Recebimento do Ofício. - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRecebimento;
		
	/**
	 * Data de Envio do Ofício.
	 */
	@SQLDate(message = "Data de Envio do Ofício. - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEnvio;

	/**
	 * Data de Envio do Ofício.
	 */
	@SQLDate(message = "Data de Resposta do Ofício. - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataResposta;

	/**
	 * Data de recebimento do AR pelo técnico
	 */
	@SQLDate(message = "Data do recebimento do AR - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRecebimentoAR;

	/**
	 * Data de vencimento do ofício de pendencia
	 */
	@SQLDate(message = "Data de vencimento - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataVencimento;

	/**
	 * Data de encerramento do ofício de pendencia
	 */
	@SQLDate(message = "Data de encerramento - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEncerramento;

	/**
	 * Número do Oficio de Pendência.
	 */
	private String numero;
	
	/**
	 * Prazo da pendência.
	 */
	private Integer prazo;
	
	/**
	 * Observação da pendência.
	 */
	private String observacao;
	
	/**
	 * Observação do encerramento pendência.
	 */
	private String observacaoEncerramento;
	
	/**
	 * Número do objeto de correio enviado.
	 */
	private String numeroCorreio;
		

	/**
	 * Arquivo digitalizado do AR
	 */
	private String arquivoARDigitalizado;
	

	/**
	 * Indica se o prazo é prorrogável ou não
	 */
	private Boolean prazoProrrogavel;
		
	/**
	 * Justificativa da dilação do prazo
	 */
	private String justificativaDilacao;
	
	/**
	 * Define o oficio de pendencia de um processo administrativo Pendência
	 */
	@JoinColumn(name = "processoAdministrativo_id")
	@ManyToOne(targetEntity = ProcessoAdministrativo.class)
	private ProcessoAdministrativo processoAdministrativo;
	
	/**
	 * Tecnico responsável pela criação do Oficio de pendencia do processo administrativo
	 */
	@JoinColumn(name = "responsavelCriacao_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelCriacao;
	
	/**
	 * Técnico responsável pelo envio do Ofício de pendência do processo administrativo
	 */
	@JoinColumn(name = "responsavelEnvio_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelEnvio;
	
	/**
	 * Técnico responsável pelo recebiemento do AR do Oficio de pendência Enviado
	 */
	@JoinColumn(name = "responsavelRecebimentoAR_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelRecebimentoAR;
				
	/**
	 * Situação do Oficio de pendencia do processo Administrativo
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoOficioPendencia situacao;
	
	public OficioPendencia() {
		this.dataCriacao = new Date();
		this.situacao = SituacaoOficioPendencia.ABERTO;
	}
	
	public OficioPendencia(ProcessoAdministrativo processo) {
		this();
		this.processoAdministrativo = processo;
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
	public SituacaoOficioPendencia getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoOficioPendencia situacao) {
		this.situacao = situacao;
	}
	
	/**
	 * 
	 */
	public Date getDataCriacao() {
		return dataCriacao;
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
	public String getNumero() {
		return numero;
	}
	
	/**
	 * 
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}
	
	/**
	 * 
	 */
	public PessoaFisica getResponsavelCriacao() {
		return responsavelCriacao;
	}
	
	/**
	 * 
	 */
	public void setResponsavelCriacao(PessoaFisica responsavelCriacao) {
		this.responsavelCriacao = responsavelCriacao;
	}

	public Integer getPrazo() {
		return prazo;
	}

	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}	
	
	/**
	 * Entidade que representa as pendências de um ofício de pendência de um processo administrativo
	 */
	@OneToMany(mappedBy = "oficio", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<ProcessoAdministrativoPendencia> processoAdministrativoPendencias = new ArrayList<>();
	
	/**
	 * 
	 */
	public List<ProcessoAdministrativoPendencia> getProcessoAdministrativoPendencias() {
		Collections.sort(processoAdministrativoPendencias, new Comparator<ProcessoAdministrativoPendencia>() {
			public int compare(ProcessoAdministrativoPendencia o1, ProcessoAdministrativoPendencia o2) {
				return o1.getOrdem().compareTo(o2.getOrdem());
			}
		});
		return processoAdministrativoPendencias;
	}

	/**
	 * 
	 */
	public Date getDataRecebimento() {
		return this.dataRecebimento;
	}

	/**
	 * 
	 */
	public void setDataRecebimento(Date dataRecebimento) {
		this.dataRecebimento = dataRecebimento;
	}
		
	/**
	 * 
	 */
	public Date getDataEnvio() {
		return this.dataEnvio;
	}

	/**
	 * 
	 */
	public void setDataEnvio(Date dataEnvio) {
		this.dataEnvio = dataEnvio;
	}

	public String getObservacaoEncerramento() {
		return observacaoEncerramento;
	}

	public void setObservacaoEncerramento(String observacaoEncerramento) {
		this.observacaoEncerramento = observacaoEncerramento;
	}

	public PessoaFisica getResponsavelEnvio() {
		return responsavelEnvio;
	}

	public void setResponsavelEnvio(PessoaFisica responsavelEnvio) {
		this.responsavelEnvio = responsavelEnvio;
	}

	public String getNumeroCorreio() {
		return numeroCorreio;
	}

	public void setNumeroCorreio(String numeroCorreio) {
		this.numeroCorreio = numeroCorreio;
	}

	public Date getDataRecebimentoAR() {
		return dataRecebimentoAR;
	}

	public void setDataRecebimentoAR(Date dataRecebimentoAR) {
		this.dataRecebimentoAR = dataRecebimentoAR;
	}

	public String getArquivoARDigitalizado() {
		return arquivoARDigitalizado;
	}

	public void setArquivoARDigitalizado(String arquivoARDigitalizado) {
		this.arquivoARDigitalizado = arquivoARDigitalizado;
	}

	public PessoaFisica getResponsavelRecebimentoAR() {
		return responsavelRecebimentoAR;
	}

	public void setResponsavelRecebimentoAR(PessoaFisica responsavelRecebimentoAR) {
		this.responsavelRecebimentoAR = responsavelRecebimentoAR;
	}
	
	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}
	
	public Date getDataVencimento() {
		return dataVencimento;
	}

	public String getJustificativaDilacao() {
		return justificativaDilacao;
	}

	public void setJustificativaDilacao(String justificativaDilacao) {
		this.justificativaDilacao = justificativaDilacao;
	}

	public Boolean getPrazoProrrogavel() {
		return prazoProrrogavel;
	}

	public void setPrazoProrrogavel(Boolean prazoProrrogavel) {
		this.prazoProrrogavel = prazoProrrogavel;
	}

	public Date getDataResposta() {
		return dataResposta;
	}

	public void setDataResposta(Date dataResposta) {
		this.dataResposta = dataResposta;
	}

	public Date getDataEncerramento() {
		return dataEncerramento;
	}

	public void setDataEncerramento(Date dataEncerramento) {
		this.dataEncerramento = dataEncerramento;
	}
}
		