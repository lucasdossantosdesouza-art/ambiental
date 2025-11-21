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
 * Entidade que representa  o Relacionamento Etapa Centro Informação .
 */
@Entity
@Table(name = "f_EtapaCentroInformacao")
@AttributeOverride(name = "id", column = @Column(name = "pkEtapaCentroInformacao"))
@NamedQueries({
	@NamedQuery(name = "EtapaCentroInformacao.findAllByEtapa", query = "Select eci From EtapaCentroInformacao eci Where eci.etapa = :etapa order by eci.centroInformacao.nome"),
	@NamedQuery(name = "EtapaCentroInformacao.findByEtapaAndFluxo", query = "Select eci From EtapaCentroInformacao eci join eci.etapa e Where eci.etapa = :etapa and e.fluxo = :fluxo")
})
public class EtapaCentroInformacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa os Centros de Informação definidos como estruturas hierárquicas de uma organização. Por exemplo: SEMAC - ÓRGÃO AMBIENTAL - Diretoria da Presidência.
	 */
	@JoinColumn(name = "fkCentroInformacao")
	@ManyToOne(targetEntity = CentroInformacao.class)
	private CentroInformacao centroInformacao;
				
	/**
	 * Entidade que representa as Etapas do Processo Administrativo durante sua Tramitação.
	 */
	@JoinColumn(name = "fkEtapa")
	@ManyToOne(targetEntity = Etapa.class)
	private Etapa etapa;
				
	/**
	 * 
	 */
	public EtapaCentroInformacao() {
	}
	
	/**
	 * 
	 */
	public EtapaCentroInformacao(Etapa etapa, CentroInformacao centroInformacao) {
		this.etapa = etapa;
		this.centroInformacao = centroInformacao;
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
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private Etapa owner;
		private List<CentroInformacao> members;
		
		public CollectionBuilder owner(Etapa owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<CentroInformacao> members) {
			this.members = members;
			return this;
		}
		
		public List<EtapaCentroInformacao> build() {
			List<EtapaCentroInformacao> list = new ArrayList<EtapaCentroInformacao>();
			for (CentroInformacao member : this.members) {
				list.add(new EtapaCentroInformacao(owner, member));
			}
			return list;
		}

	}
	
}
		