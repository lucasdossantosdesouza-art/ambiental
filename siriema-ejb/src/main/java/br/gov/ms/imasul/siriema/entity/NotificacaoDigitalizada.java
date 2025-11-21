package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Notificações digitalizadas.
 */
@Entity
@Table(name = "f_NotificacaoDigitalizada")
@NamedQueries({
	@NamedQuery(name = "NotificacaoDigitalizada.findAllByNotificacaoFiscal", query = "Select a1 From NotificacaoDigitalizada a1 Where a1.notificacaoFiscal = :notificacaoFiscal")
})
public class NotificacaoDigitalizada extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Número de série da Notificação.
	 */
	private String numeroSerie;
		
	/**
	 * Arquivo correspondente à Notificação digitalizada.
	 */
	private String arquivo;
		
	/**
	 * Notificação referente ao arquivo digitalizado.
	 */
	@JoinColumn(name = "notificacaoFiscal_id")
	@ManyToOne(targetEntity = NotificacaoFiscal.class)
	private NotificacaoFiscal notificacaoFiscal;
				
	/**
	 * 
	 */
	public String getNumeroSerie() {
		return this.numeroSerie;
	}

	/**
	 * 
	 */
	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}
		
	/**
	 * 
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 * 
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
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
					
}
		