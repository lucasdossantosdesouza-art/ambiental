package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.StatusNotificacao;
import br.gov.ms.imasul.siriema.domain.TipoNotificacaoProcesso;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.Date;

/**
 * Entidade que representa uma notificação de processos
 */
@Entity
@Table(name = "f_Notificacao")
@AttributeOverride(name = "id", column = @Column(name = "pkNotificacaoProcesso"))
@NamedQueries({
	@NamedQuery(name="Notificacao.findAll",query="Select n From Notificacao n"),
	@NamedQuery(name="Notificacao.findByProcesso",query="Select n From Notificacao n Where n.processo = :processo"),
	@NamedQuery(name="Notificacao.findAllByProcessoAndStatusNotificacao", query="Select n From Notificacao n Where n.processo = :processo And n.statusNotificacao In :statusNotificacao")
})
public class Notificacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Título da Notificação de Processo.
	 */
	private String titulo;
		
	/**
	 * Texto descritivo da Notificação
	 */
	@Lob
	@Basic(fetch=FetchType.EAGER)
	private String observacao;
		
	/**
	 * Arquivo anexo da Notificação.
	 */
	private String anexo;
		
	/**
	 * Host de origem da Notificação de Processo.
	 */
	private String host;
		
	/**
	 * Data da Notificação de Processo.
	 */
	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;
		
	/**
	 * Identifica se a visibilidade de uma Notificação de Processo é pública.
	 */
	private boolean publico;
		
	/**
	 * 
	 */
	@Column(name = "statusNotificacao")
	@Enumerated(EnumType.ORDINAL)
	public StatusNotificacao statusNotificacao;
				
	/**
	 * 
	 */
	@Column(name = "tipoNotificacao")
	@Enumerated(EnumType.ORDINAL)
	private TipoNotificacaoProcesso tipoNotificacao;
	
	/**
	 * Processo ao qual a Notificação pertence
	 */
	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkProcesso")
	private Processo processo;
	
	/**
	 * Técnico que cadastrou a notificação
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;
				
	/**
	 * 
	 */
	public String getTitulo() {
		return this.titulo;
	}

	/**
	 * 
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
		
	/**
	 * 
	 */
	public String getObservacao() {
		return this.observacao;
	}

	/**
	 * 
	 */
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}
		
	/**
	 * 
	 */
	public String getAnexo() {
		return this.anexo;
	}

	/**
	 * 
	 */
	public void setAnexo(String anexo) {
		this.anexo = anexo;
	}
		
	/**
	 * 
	 */
	public String getHost() {
		return this.host;
	}

	/**
	 * 
	 */
	public void setHost(String host) {
		this.host = host;
	}
		
	/**
	 * 
	 */
	public Date getData() {
		return this.data;
	}

	/**
	 * 
	 */
	public void setData(Date data) {
		this.data = data;
	}
		
	/**
	 * 
	 */
	public boolean getPublico() {
		return this.publico;
	}

	/**
	 * 
	 */
	public void setPublico(boolean publico) {
		this.publico = publico;
	}
		
	/**
	 * 
	 */
	public StatusNotificacao getStatusNotificacao() {
		return this.statusNotificacao;
	}

	/**
	 * 
	 */
	public void setStatusNotificacao(StatusNotificacao statusNotificacao) {
		this.statusNotificacao = statusNotificacao;
	}
					
	/**
	 * 
	 */
	public TipoNotificacaoProcesso getTipoNotificacao() {
		return this.tipoNotificacao;
	}

	/**
	 * 
	 */
	public void setTipoNotificacao(TipoNotificacaoProcesso tipoNotificacao) {
		this.tipoNotificacao = tipoNotificacao;
	}

	public Processo getProcesso() {
		return processo;
	}

	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}
					
}
		