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
@Table(name = "f_aproveitamentoLenhosoAAVencidaDestinoMaterial")
@AttributeOverride(name = "id", column = @Column(name = "pkAproveitamentoLenhosoAAVencidaDestinoMaterial"))
@NamedQueries({
	@NamedQuery(name = "AproveitamentoLenhosoAAVencidaDestinoMaterial.findAllByAproveitamentoLenhosoAAVencida", query = "Select a1 From AproveitamentoLenhosoAAVencidaDestinoMaterial a1 Where a1.aproveitamentoLenhosoAAVencida = :aproveitamentoLenhosoAAVencida")
})
public class AproveitamentoLenhosoAAVencidaDestinoMaterial extends BaseEntity {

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
	@JoinColumn(name = "fkAproveitamentoLenhosoAAVencida")
	@ManyToOne(targetEntity = AproveitamentoLenhosoAAVencida.class)
	private AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkEssencia")
	@ManyToOne(targetEntity = Essencia.class)
	private Essencia essencia;
				
	/**
	 * 
	 */
	public AproveitamentoLenhosoAAVencidaDestinoMaterial() {
	}
	
	/**
	 * 
	 */
	public AproveitamentoLenhosoAAVencidaDestinoMaterial(AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida, Essencia essencia) {
		this.aproveitamentoLenhosoAAVencida = aproveitamentoLenhosoAAVencida;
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
		
	public Double getPalanquesMouroes() {
		return palanquesMouroes;
	}

	public void setPalanquesMouroes( Double palanquesMouroes ) {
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
	public AproveitamentoLenhosoAAVencida getAproveitamentoLenhosoAAVencida() {
		return this.aproveitamentoLenhosoAAVencida;
	}

	/**
	 * 
	 */
	public void setAproveitamentoLenhosoAAVencida(AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida) {
		this.aproveitamentoLenhosoAAVencida = aproveitamentoLenhosoAAVencida;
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
		
		private AproveitamentoLenhosoAAVencida owner;
		private List<Essencia> members;
		
		public CollectionBuilder owner(AproveitamentoLenhosoAAVencida owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Essencia> members) {
			this.members = members;
			return this;
		}
		
		public List<AproveitamentoLenhosoAAVencidaDestinoMaterial> build() {
			List<AproveitamentoLenhosoAAVencidaDestinoMaterial> list = new ArrayList<AproveitamentoLenhosoAAVencidaDestinoMaterial>();
			for (Essencia member : this.members) {
				list.add(new AproveitamentoLenhosoAAVencidaDestinoMaterial(owner, member));
			}
			return list;
		}

	}
	
}
		