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
 * 
 */
@Entity
@Table(name = "f_manejoFlorestalVolumeExploravel")
@AttributeOverride(name = "id", column = @Column(name = "pkManejoFlorestalVolumeExploravel"))
@NamedQueries({
	@NamedQuery(name = "ManejoFlorestalVolumeExploravel.findAllByManejoFlorestal", query = "Select a1 From ManejoFlorestalVolumeExploravel a1 Where a1.manejoFlorestal = :manejoFlorestal")
})
public class ManejoFlorestalVolumeExploravel extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double volumeExploravel;
		
	/**
	 * 
	 */
	@JoinColumn(name = "fkEssencia")
	@ManyToOne(targetEntity = Essencia.class)
	private Essencia essencia;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkManejoFlorestal")
	@ManyToOne(targetEntity = ManejoFlorestal.class)
	private ManejoFlorestal manejoFlorestal;
				
	/**
	 * 
	 */
	public ManejoFlorestalVolumeExploravel() {
	}
	
	/**
	 * 
	 */
	public ManejoFlorestalVolumeExploravel(ManejoFlorestal manejoFlorestal, Essencia essencia) {
		this.manejoFlorestal = manejoFlorestal;
		this.essencia = essencia;
	}
	
	/**
	 * 
	 */
	public Double getVolumeExploravel() {
		return this.volumeExploravel;
	}

	/**
	 * 
	 */
	public void setVolumeExploravel(Double volumeExploravel) {
		this.volumeExploravel = volumeExploravel;
	}
		
	/**
	 * 
	 */
	public Essencia getEssencia() {
		return this.essencia;
	}

	/**
	 * 
	 */
	public void setEssencia(Essencia essencia) {
		this.essencia = essencia;
	}
					
	/**
	 * 
	 */
	public ManejoFlorestal getManejoFlorestal() {
		return this.manejoFlorestal;
	}

	/**
	 * 
	 */
	public void setManejoFlorestal(ManejoFlorestal manejoFlorestal) {
		this.manejoFlorestal = manejoFlorestal;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private ManejoFlorestal owner;
		private List<Essencia> members;
		
		public CollectionBuilder owner(ManejoFlorestal owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Essencia> members) {
			this.members = members;
			return this;
		}
		
		public List<ManejoFlorestalVolumeExploravel> build() {
			List<ManejoFlorestalVolumeExploravel> list = new ArrayList<ManejoFlorestalVolumeExploravel>();
			for (Essencia member : this.members) {
				list.add(new ManejoFlorestalVolumeExploravel(owner, member));
			}
			return list;
		}

	}
	
}
		