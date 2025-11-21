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
@Table(name = "f_aproveitamentoLenhosoDestinoMaterial")
@AttributeOverride(name = "id", column = @Column(name = "pkAproveitamentoLenhosoDestinoMaterial"))
@NamedQueries({
	@NamedQuery(name = "AproveitamentoLenhosoDestinoMaterial.findAllByAproveitamentoLenhoso", query = "Select a1 From AproveitamentoLenhosoDestinoMaterial a1 Where a1.aproveitamentoLenhoso = :aproveitamentoLenhoso")
})
public class AproveitamentoLenhosoDestinoMaterial extends BaseEntity {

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
	@JoinColumn(name = "fkAproveitamentoLenhoso")
	@ManyToOne(targetEntity = AproveitamentoLenhoso.class)
	private AproveitamentoLenhoso aproveitamentoLenhoso;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkEssencia")
	@ManyToOne(targetEntity = Essencia.class)
	private Essencia essencia;
				
	/**
	 * 
	 */
	public AproveitamentoLenhosoDestinoMaterial() {
	}
	
	/**
	 * 
	 */
	public AproveitamentoLenhosoDestinoMaterial(AproveitamentoLenhoso aproveitamentoLenhoso, Essencia essencia) {
		this.aproveitamentoLenhoso = aproveitamentoLenhoso;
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
	public AproveitamentoLenhoso getAproveitamentoLenhoso() {
		return this.aproveitamentoLenhoso;
	}

	/**
	 * 
	 */
	public void setAproveitamentoLenhoso(AproveitamentoLenhoso aproveitamentoLenhoso) {
		this.aproveitamentoLenhoso = aproveitamentoLenhoso;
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
		
		private AproveitamentoLenhoso owner;
		private List<Essencia> members;
		
		public CollectionBuilder owner(AproveitamentoLenhoso owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Essencia> members) {
			this.members = members;
			return this;
		}
		
		public List<AproveitamentoLenhosoDestinoMaterial> build() {
			List<AproveitamentoLenhosoDestinoMaterial> list = new ArrayList<AproveitamentoLenhosoDestinoMaterial>();
			for (Essencia member : this.members) {
				list.add(new AproveitamentoLenhosoDestinoMaterial(owner, member));
			}
			return list;
		}

	}
	
}
		