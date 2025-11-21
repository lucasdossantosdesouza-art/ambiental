package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.SituacaoNota;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Notas que compõe uma Notificação.
 */
@Entity
@Table(name = "f_Nota")
@NamedQueries({
	@NamedQuery(name = "Nota.findAllByNotificacaoFiscal", query = "Select a1 From Nota a1 Where a1.notificacaoFiscal = :notificacaoFiscal ORDER BY a1.numero ASC")
})
public class Nota extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	

	/**
	 * Número de identificação do Item.Esse número é gerado e atribuído automaticamente pelo sistema no momento da criação do Item.
	 */
	private Integer numero;
		
	/**
	/**
	 * Descritivo da Nota.
	 */
	private String descritivo;
		
	/**
	 * Prazo para correção das irregularidades do Item.
	 */
	private Integer prazo;
	
	/**
	 * Notas da Notificação.
	 */
	@JoinColumn(name = "notificacaoFiscal_id")
	@ManyToOne(targetEntity = NotificacaoFiscal.class)
	private NotificacaoFiscal notificacaoFiscal;
	
	/**
	 * Situação do Item.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoNota situacao;
				
	
	/**
	/**
	 * Cumprimento da Nota.
	 */
	private String cumprimento;
	/**
	 * 
	 */
	public String getDescritivo() {
		return this.descritivo;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public SituacaoNota getSituacao() {
		return situacao;
	}

	public void setSituacao(SituacaoNota situacao) {
		this.situacao = situacao;
	}

	/**
	 * 
	 */
	public void setDescritivo(String descritivo) {
		this.descritivo = descritivo;
	}

	/**
	 * @return the prazo
	 */
	public Integer getPrazo() {
		return prazo;
	}

	/**
	 * @param prazo the prazo to set
	 */
	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}

	/**
	 * 
	 */
	public NotificacaoFiscal getNotificacaoFiscal() {
		return this.notificacaoFiscal;
	}

	/**
	 * 
	 */
	public void setNotificacaoFiscal(NotificacaoFiscal notificacaoFiscal) {
		this.notificacaoFiscal = notificacaoFiscal;
	}

	public String getCumprimento() {
		return cumprimento;
	}

	public void setCumprimento(String cumprimento) {
		this.cumprimento = cumprimento;
	}
}