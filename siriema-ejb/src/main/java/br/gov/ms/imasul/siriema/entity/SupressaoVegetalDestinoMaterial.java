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
@Table(name = "f_supressaoVegetalDestinoMaterial")
@AttributeOverride(name = "id", column = @Column(name = "pkSupressaoVegetalDestinoMaterial"))
@NamedQueries({
	@NamedQuery(name = "SupressaoVegetalDestinoMaterial.findAllBySupressaoVegetal", query = "Select a1 From SupressaoVegetalDestinoMaterial a1 Where a1.supressaoVegetal = :supressaoVegetal")
})
public class SupressaoVegetalDestinoMaterial extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double serraria;
		
	/**
	 * 
	 */
	private Double palanquesMouroes;
		
	/**
	 * 
	 */
	private Double postesLascas;
		
	/**
	 * 
	 */
	private Double esticadoresFirmes;
		
	/**
	 * 
	 */
	private Double lenha;
		
	/**
	 * 
	 */
	@JoinColumn(name = "fkEssencia")
	@ManyToOne(targetEntity = Essencia.class)
	private Essencia essencia;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkSupressaoVegetal")
	@ManyToOne(targetEntity = SupressaoVegetal.class)
	private SupressaoVegetal supressaoVegetal;
				
	/**
	 * 
	 */
	public SupressaoVegetalDestinoMaterial() {
	}
	
	/**
	 * 
	 */
	public SupressaoVegetalDestinoMaterial(SupressaoVegetal supressaoVegetal, Essencia essencia) {
		this.supressaoVegetal = supressaoVegetal;
		this.essencia = essencia;
	}
	
	/**
	 * 
	 */
	public Double getSerraria() {
		return this.serraria;
	}

	/**
	 * 
	 */
	public void setSerraria(Double serraria) {
		this.serraria = serraria;
	}
		
	/**
	 * 
	 */
	public Double getPalanquesMouroes() {
		return this.palanquesMouroes;
	}

	/**
	 * 
	 */
	public void setPalanquesMouroes(Double palanquesMouroes) {
		this.palanquesMouroes = palanquesMouroes;
	}
		
	/**
	 * 
	 */
	public Double getPostesLascas() {
		return this.postesLascas;
	}

	/**
	 * 
	 */
	public void setPostesLascas(Double postesLascas) {
		this.postesLascas = postesLascas;
	}
		
	/**
	 * 
	 */
	public Double getEsticadoresFirmes() {
		return this.esticadoresFirmes;
	}

	/**
	 * 
	 */
	public void setEsticadoresFirmes(Double esticadoresFirmes) {
		this.esticadoresFirmes = esticadoresFirmes;
	}
		
	/**
	 * 
	 */
	public Double getLenha() {
		return this.lenha;
	}

	/**
	 * 
	 */
	public void setLenha(Double lenha) {
		this.lenha = lenha;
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
	public SupressaoVegetal getSupressaoVegetal() {
		return this.supressaoVegetal;
	}

	/**
	 * 
	 */
	public void setSupressaoVegetal(SupressaoVegetal supressaoVegetal) {
		this.supressaoVegetal = supressaoVegetal;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private SupressaoVegetal owner;
		private List<Essencia> members;
		
		public CollectionBuilder owner(SupressaoVegetal owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Essencia> members) {
			this.members = members;
			return this;
		}
		
		public List<SupressaoVegetalDestinoMaterial> build() {
			List<SupressaoVegetalDestinoMaterial> list = new ArrayList<SupressaoVegetalDestinoMaterial>();
			for (Essencia member : this.members) {
				list.add(new SupressaoVegetalDestinoMaterial(owner, member));
			}
			return list;
		}

	}
	
}
		