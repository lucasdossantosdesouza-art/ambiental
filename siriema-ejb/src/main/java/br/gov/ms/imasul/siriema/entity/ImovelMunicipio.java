package br.gov.ms.imasul.siriema.entity;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.apache.commons.lang.builder.HashCodeBuilder;

import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Associação entre Municípios de um imovel.
 */
@Entity
@Table(name = "f_ImovelMunicipio")
@NamedQueries({
	@NamedQuery(name = "ImovelMunicipio.findAllByImovel", query = "Select a1 From ImovelMunicipio a1 Where a1.imovel = :imovel")
})
public class ImovelMunicipio extends BaseEntity implements DiffAsValueObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa um Imóvel rural ou urbano.
	 */
	@JoinColumn(name = "imovel_id")
	@ManyToOne(targetEntity = Imovel.class)
	private Imovel imovel;
				
	/**
	 * Entidade que representa os Municípios de um determinado Estado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
				
	private Double area;
	
	private Double modulosFiscais;
	
	/**
	 * 
	 */
	public ImovelMunicipio() {
	}
	
	/**
	 * 
	 */
	public ImovelMunicipio(Imovel imovel, Municipio municipio) {
		this();
		this.imovel = imovel;
		this.municipio = municipio;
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
	public Municipio getMunicipio() {
		return this.municipio;
	}

	/**
	 * 
	 */
	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}
					
	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	/**
	 * @return the modulosFiscais
	 */
	public Double getModulosFiscais() {
		return modulosFiscais;
	}

	/**
	 * @param modulosFiscais the modulosFiscais to set
	 */
	public void setModulosFiscais(Double modulosFiscais) {
		this.modulosFiscais = modulosFiscais;
	}
	
	public String getNomeEModulosFiscais() {
		if(this.getModulosFiscais() != null){
			NumberFormat nf = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
			nf.setMaximumFractionDigits(2);
			nf.setMinimumFractionDigits(2);
			return String.format("%s (%s)", municipio.getNome(), nf.format(this.getModulosFiscais()));
		} else {
			return String.format("%s", municipio.getNome());
		}
	}
	
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private Imovel owner;
		private List<Municipio> members;
		
		public CollectionBuilder owner(Imovel owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Municipio> members) {
			this.members = members;
			return this;
		}
		
		public List<ImovelMunicipio> build() {
			List<ImovelMunicipio> list = new ArrayList<ImovelMunicipio>();
			for (Municipio member : this.members) {
				list.add(new ImovelMunicipio(owner, member));
			}
			return list;
		}

	}
	
	/**
	 * @see br.gov.ms.sgi.crud.diff.DiffAsValueObject#diffsum()
	 */
	@Override
	public int diffsum() {
		return new HashCodeBuilder()
			.append(municipio)
				.toHashCode();
	}

}
		