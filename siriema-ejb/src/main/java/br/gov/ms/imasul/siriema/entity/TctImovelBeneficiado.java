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
@Table(name = "f_tctImovelBeneficiado")
@AttributeOverride(name = "id", column = @Column(name = "pkTctImovelBeneficiado"))
@NamedQueries({
	@NamedQuery(name = "TctImovelBeneficiado.findAllByTct", query = "Select a1 From TctImovelBeneficiado a1 Where a1.tct = :tct")
})
public class TctImovelBeneficiado extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double cotas;
		
	/**
	 * 
	 */
	private String microbaciaImovel;
		
	/**
	 * 
	 */
	@JoinColumn(name = "fkBacia")
	@ManyToOne(targetEntity = Bacia.class)
	public Bacia bacia;
				
	/**
	 * Entidade que representa um Imóvel rural ou urbano.
	 */
	@JoinColumn(name = "fkImovel")
	@ManyToOne(targetEntity = Imovel.class)
	private Imovel imovel;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkTct")
	@ManyToOne(targetEntity = Tct.class)
	private Tct tct;
				
	/**
	 * 
	 */
	public TctImovelBeneficiado() {
	}
	
	/**
	 * 
	 */
	public TctImovelBeneficiado(Tct tct, Imovel imovel) {
		this.tct = tct;
		this.imovel = imovel;
	}
	
	/**
	 * 
	 */
	public Double getCotas() {
		return this.cotas;
	}

	/**
	 * 
	 */
	public void setCotas(Double cotas) {
		this.cotas = cotas;
	}
		
	/**
	 * 
	 */
	public String getMicrobaciaImovel() {
		return this.microbaciaImovel;
	}

	/**
	 * 
	 */
	public void setMicrobaciaImovel(String microbaciaImovel) {
		this.microbaciaImovel = microbaciaImovel;
	}
		
	/**
	 * 
	 */
	public Bacia getBacia() {
		return this.bacia;
	}

	/**
	 * 
	 */
	public void setBacia(Bacia bacia) {
		this.bacia = bacia;
	}
					
	/**
	 * 
	 */
	public Imovel getImovel() {
		return this.imovel;
	}

	/**
	 * 
	 */
	public void setImovel(Imovel imovel) {
		this.imovel = imovel;
	}
					
	/**
	 * 
	 */
	public Tct getTct() {
		return this.tct;
	}

	/**
	 * 
	 */
	public void setTct(Tct tct) {
		this.tct = tct;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private Tct owner;
		private List<Imovel> members;
		
		public CollectionBuilder owner(Tct owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Imovel> members) {
			this.members = members;
			return this;
		}
		
		public List<TctImovelBeneficiado> build() {
			List<TctImovelBeneficiado> list = new ArrayList<TctImovelBeneficiado>();
			for (Imovel member : this.members) {
				list.add(new TctImovelBeneficiado(owner, member));
			}
			return list;
		}

	}
	
}
		