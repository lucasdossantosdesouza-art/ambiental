package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Técnicos do ÓRGÃO AMBIENTAL que emitiram a Notificação.
 */
@Entity
@Table(name = "f_NotificacaoTecnico")
@NamedQueries({
	@NamedQuery(name = "NotificacaoTecnico.findAllByNotificacaoFiscal", query = "Select a1 From NotificacaoTecnico a1 Where a1.notificacaoFiscal = :notificacaoFiscal")
})
public class NotificacaoTecnico extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa as Notificações emitidas.
	 */
	@JoinColumn(name = "notificacaoFiscal_id")
	@ManyToOne(targetEntity = NotificacaoFiscal.class)
	private NotificacaoFiscal notificacaoFiscal;
				
	/**
	 * Entidade que representa as Pessoas Físicas que são Técnicos do ÓRGÃO AMBIENTAL.
	 */
	@JoinColumn(name = "tecnico_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnico;
				
	/**
	 * 
	 */
	public NotificacaoTecnico() {
	}
	
	/**
	 * 
	 */
	public NotificacaoTecnico(NotificacaoFiscal notificacaoFiscal, PessoaFisica tecnico) {
		this.notificacaoFiscal = notificacaoFiscal;
		this.tecnico = tecnico;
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
					
	/**
	 * 
	 */
	public PessoaFisica getTecnico() {
		return this.tecnico;
	}

	/**
	 * 
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private NotificacaoFiscal owner;
		private List<PessoaFisica> members;
		
		public CollectionBuilder owner(NotificacaoFiscal owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<PessoaFisica> members) {
			this.members = members;
			return this;
		}
		
		public List<NotificacaoTecnico> build() {
			List<NotificacaoTecnico> list = new ArrayList<NotificacaoTecnico>();
			for (PessoaFisica member : this.members) {
				list.add(new NotificacaoTecnico(owner, member));
			}
			return list;
		}

	}
	
}
		