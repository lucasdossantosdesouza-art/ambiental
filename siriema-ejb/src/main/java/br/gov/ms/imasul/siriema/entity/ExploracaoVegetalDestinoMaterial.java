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
@Table(name = "f_exploracaoVegetalDestinoMaterial")
@AttributeOverride(name = "id", column = @Column(name = "pkExploracaoVegetalDestinoMaterial"))
@NamedQueries({
	@NamedQuery(name = "ExploracaoVegetalDestinoMaterial.findAllByExploracaoVegetal", query = "Select a1 From ExploracaoVegetalDestinoMaterial a1 Where a1.exploracaoVegetal = :exploracaoVegetal")
})
public class ExploracaoVegetalDestinoMaterial extends BaseEntity {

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
	@JoinColumn(name = "fkExploracaoVegetal")
	@ManyToOne(targetEntity = ExploracaoVegetal.class)
	private ExploracaoVegetal exploracaoVegetal;
				
	/**
	 * 
	 */
	public ExploracaoVegetalDestinoMaterial() {
	}
	
	/**
	 * 
	 */
	public ExploracaoVegetalDestinoMaterial(ExploracaoVegetal exploracaoVegetal, Essencia essencia) {
		this.exploracaoVegetal = exploracaoVegetal;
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
	public ExploracaoVegetal getExploracaoVegetal() {
		return this.exploracaoVegetal;
	}

	/**
	 * 
	 */
	public void setExploracaoVegetal(ExploracaoVegetal exploracaoVegetal) {
		this.exploracaoVegetal = exploracaoVegetal;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private ExploracaoVegetal owner;
		private List<Essencia> members;
		
		public CollectionBuilder owner(ExploracaoVegetal owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Essencia> members) {
			this.members = members;
			return this;
		}
		
		public List<ExploracaoVegetalDestinoMaterial> build() {
			List<ExploracaoVegetalDestinoMaterial> list = new ArrayList<ExploracaoVegetalDestinoMaterial>();
			for (Essencia member : this.members) {
				list.add(new ExploracaoVegetalDestinoMaterial(owner, member));
			}
			return list;
		}

	}
	
}
		