package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Eventos realizados em uma Etapa
 */
@Entity
@Table(name = "f_EtapaEvento")
@AttributeOverride(name = "id", column = @Column(name = "pkEtapaEvento"))
@NamedQueries({
	@NamedQuery(name = "EtapaEvento.findAllByEtapa", query = "Select a1 From EtapaEvento a1 Where a1.etapa = :etapa")
})
public class EtapaEvento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa as Etapas do Processo Administrativo durante sua Tramitação.
	 */
	@JoinColumn(name = "fkEtapa")
	@ManyToOne(targetEntity = Etapa.class)
	private Etapa etapa;
				
	/**
	 * Entidade que representa os Eventos que podem ser Realizados durante as Etapas de Tramitação do Processo Administrativo
	 */
	@JoinColumn(name = "fkEvento")
	@ManyToOne(targetEntity = Evento.class)
	private Evento evento;
				
	/**
	 * 
	 */
	public EtapaEvento() {
	}
	
	/**
	 * 
	 */
	public EtapaEvento(Etapa etapa, Evento evento) {
		this.etapa = etapa;
		this.evento = evento;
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
	public Evento getEvento() {
		return this.evento;
	}

	/**
	 * 
	 */
	public void setEvento(Evento evento) {
		this.evento = evento;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private Etapa owner;
		private List<Evento> members;
		
		public CollectionBuilder owner(Etapa owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Evento> members) {
			this.members = members;
			return this;
		}
		
		public List<EtapaEvento> build() {
			List<EtapaEvento> list = new ArrayList<EtapaEvento>();
			for (Evento member : this.members) {
				list.add(new EtapaEvento(owner, member));
			}
			return list;
		}

	}
	
}
		