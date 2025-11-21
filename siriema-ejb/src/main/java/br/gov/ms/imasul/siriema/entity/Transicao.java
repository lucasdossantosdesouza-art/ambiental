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

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a Trasição de uma etapa para outra.
 */
@Entity
@Table(name = "f_Transicao")
@AttributeOverride(name = "id", column = @Column(name = "pkTransicao"))
@NamedQueries({
	@NamedQuery(name = "Transicao.findAllByEtapa", query = "Select a1 From Transicao a1 Where a1.etapaAnterior = :etapa"),
	@NamedQuery(name = "Transicao.findAllEtapasByEtapaAndFluxo", query = "Select a1 From Transicao a1 Where a1.etapaAnterior = :etapa And a1.etapaAnterior.fluxo = :fluxo")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class Transicao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa as Etapas do Processo Administrativo durante sua Tramitação.
	 */
//	@JsonBackReference(value="etaoaAnteriorBackRefence")
	@JoinColumn(name = "fkEtapaAnterior")
	@ManyToOne(targetEntity = Etapa.class)
	private Etapa etapaAnterior;
				
	/**
	 * Entidade que representa as Etapas do Processo Administrativo durante sua Tramitação.
	 */
//	@JsonBackReference
	@JoinColumn(name = "fkProximaEtapa")
	@ManyToOne(targetEntity = Etapa.class)
	private Etapa proximaEtapa;
				
	/**
	 * 
	 */
	public Transicao() {
	}
	
	/**
	 * 
	 */
	public Transicao(Integer id){
		this.id = id;
	}
	/**
	 * 
	 */
	public Transicao(Etapa etapaAnterior, Etapa proximaEtapa) {
		this.etapaAnterior = etapaAnterior;
		this.proximaEtapa = proximaEtapa;
	}
	
	/**
	 * 
	 */
	public Etapa getEtapaAnterior() {
		return this.etapaAnterior;
	}

	/**
	 * 
	 */
	public void setEtapaAnterior(Etapa etapa) {
		this.etapaAnterior = etapa;
	}
					
	/**
	 * 
	 */
	public Etapa getProximaEtapa() {
		return this.proximaEtapa;
	}

	/**
	 * 
	 */
	public void setProximaEtapa(Etapa etapa) {
		this.proximaEtapa = etapa;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private Etapa owner;
		private List<Etapa> members;
		
		public CollectionBuilder owner(Etapa owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Etapa> members) {
			this.members = members;
			return this;
		}
		
		public List<Transicao> build() {
			List<Transicao> list = new ArrayList<Transicao>();
			for (Etapa member : this.members) {
				list.add(new Transicao(owner, member));
			}
			return list;
		}

	}
	
}
		