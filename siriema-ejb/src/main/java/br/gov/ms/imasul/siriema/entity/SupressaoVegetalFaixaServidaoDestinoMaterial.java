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
@Table(name = "f_SupressaoVegetalFaixaServidaoDestinoMaterial")
@NamedQueries({
	@NamedQuery(name = "SupressaoVegetalFaixaServidaoDestinoMaterial.findAllBySupressaoVegetalFaixaServidao", query = "Select a1 From SupressaoVegetalFaixaServidaoDestinoMaterial a1 Where a1.supressaoVegetalFaixaServidao = :supressaoVegetalFaixaServidao")
})
@AttributeOverride(name = "id", column = @Column(name = "pkSupressaoVegetalFaixaServidaoDestinoMaterial"))
public class SupressaoVegetalFaixaServidaoDestinoMaterial extends BaseEntity {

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
	@JoinColumn(name = "essencia_id")
	@ManyToOne(targetEntity = Essencia.class)
	private Essencia essencia;
				
	/**
	 * 
	 */
	@JoinColumn(name = "supressaoVegetalFaixaServidao_id")
	@ManyToOne(targetEntity = SupressaoVegetalFaixaServidao.class)
	private SupressaoVegetalFaixaServidao supressaoVegetalFaixaServidao;
				
	/**
	 * 
	 */
	public SupressaoVegetalFaixaServidaoDestinoMaterial() {
	}
	
	/**
	 * 
	 */
	public SupressaoVegetalFaixaServidaoDestinoMaterial(SupressaoVegetalFaixaServidao supressaoVegetalFaixaServidao, Essencia essencia) {
		this.supressaoVegetalFaixaServidao = supressaoVegetalFaixaServidao;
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
	public SupressaoVegetalFaixaServidao getSupressaoVegetalFaixaServidao() {
		return this.supressaoVegetalFaixaServidao;
	}

	/**
	 * 
	 */
	public void setSupressaoVegetalFaixaServidao(SupressaoVegetalFaixaServidao supressaoVegetalFaixaServidao) {
		this.supressaoVegetalFaixaServidao = supressaoVegetalFaixaServidao;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private SupressaoVegetalFaixaServidao owner;
		private List<Essencia> members;
		
		public CollectionBuilder owner(SupressaoVegetalFaixaServidao owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Essencia> members) {
			this.members = members;
			return this;
		}
		
		public List<SupressaoVegetalFaixaServidaoDestinoMaterial> build() {
			List<SupressaoVegetalFaixaServidaoDestinoMaterial> list = new ArrayList<SupressaoVegetalFaixaServidaoDestinoMaterial>();
			for (Essencia member : this.members) {
				list.add(new SupressaoVegetalFaixaServidaoDestinoMaterial(owner, member));
			}
			return list;
		}

	}
	
}
		