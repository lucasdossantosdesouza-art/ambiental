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
@Table(name = "f_aproveitamentoLenhosoPequenoVolumeQtdeExploravel")
@AttributeOverride(name = "id", column = @Column(name = "pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel"))
@NamedQueries({
	@NamedQuery(name = "AproveitamentoLenhosoPequenoVolumeQtdeExploravel.findAllByAproveitamentoLenhosoPequenoVolume", query = "Select a1 From AproveitamentoLenhosoPequenoVolumeQtdeExploravel a1 Where a1.aproveitamentoLenhosoPequenoVolume = :aproveitamentoLenhosoPequenoVolume")
})
public class AproveitamentoLenhosoPequenoVolumeQtdeExploravel extends BaseEntity {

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
	@JoinColumn(name = "fkAproveitamentoLenhosoPequenoVolume")
	@ManyToOne(targetEntity = AproveitamentoLenhosoPequenoVolume.class)
	private AproveitamentoLenhosoPequenoVolume aproveitamentoLenhosoPequenoVolume;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkEssencia")
	@ManyToOne(targetEntity = Essencia.class)
	private Essencia essencia;
				
	/**
	 * 
	 */
	public AproveitamentoLenhosoPequenoVolumeQtdeExploravel() {
	}
	
	/**
	 * 
	 */
	public AproveitamentoLenhosoPequenoVolumeQtdeExploravel(AproveitamentoLenhosoPequenoVolume aproveitamentoLenhosoPequenoVolume, Essencia essencia) {
		this.aproveitamentoLenhosoPequenoVolume = aproveitamentoLenhosoPequenoVolume;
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
	public AproveitamentoLenhosoPequenoVolume getAproveitamentoLenhosoPequenoVolume() {
		return this.aproveitamentoLenhosoPequenoVolume;
	}

	/**
	 * 
	 */
	public void setAproveitamentoLenhosoPequenoVolume(AproveitamentoLenhosoPequenoVolume aproveitamentoLenhosoPequenoVolume) {
		this.aproveitamentoLenhosoPequenoVolume = aproveitamentoLenhosoPequenoVolume;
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
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private AproveitamentoLenhosoPequenoVolume owner;
		private List<Essencia> members;
		
		public CollectionBuilder owner(AproveitamentoLenhosoPequenoVolume owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Essencia> members) {
			this.members = members;
			return this;
		}
		
		public List<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> build() {
			List<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> list = new ArrayList<AproveitamentoLenhosoPequenoVolumeQtdeExploravel>();
			for (Essencia member : this.members) {
				list.add(new AproveitamentoLenhosoPequenoVolumeQtdeExploravel(owner, member));
			}
			return list;
		}

	}
	
}
		