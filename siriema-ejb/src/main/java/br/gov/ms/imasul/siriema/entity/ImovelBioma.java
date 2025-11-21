package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import org.apache.commons.lang.builder.HashCodeBuilder;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Relação que representa os Biomas de um imóvel
 */
@Entity
@Table(name = "f_ImovelBioma")
@NamedQueries({
	@NamedQuery(name = "ImovelBioma.findAllByImovel", query = "Select ib From ImovelBioma ib Where ib.imovel = :imovel"),
		@NamedQuery(name = "ImovelBioma.findByImovelBioma", query = "Select ib From ImovelBioma ib Where ib.imovel = :imovel and ib.bioma = :bioma")
})
public class ImovelBioma extends BaseEntity implements DiffAsValueObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Enum que identifica a qual Bioma uma Ação de Educação Ambiental pode pertencer.
	 */
	@JoinColumn(name = "bioma_id")
	@ManyToOne(targetEntity = Bioma.class)
	private Bioma bioma;
				
	/**
	 * Entidade que representa um Imóvel rural ou urbano.
	 */
	@JoinColumn(name = "imovel_id")
	@ManyToOne(targetEntity = Imovel.class)
	private Imovel imovel;
				
	/**
	 * 
	 */
	public ImovelBioma() {
	}
	
	/**
	 * 
	 */
	public ImovelBioma(Imovel imovel, Bioma bioma) {
		this.imovel = imovel;
		this.bioma = bioma;
	}
	
	/**
	 * 
	 */
	public Bioma getBioma() {
		return this.bioma;
	}

	/**
	 * 
	 */
	public void setBioma(Bioma bioma) {
		this.bioma = bioma;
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
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private Imovel owner;
		private List<Bioma> members;
		
		public CollectionBuilder owner(Imovel owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Bioma> members) {
			this.members = members;
			return this;
		}
		
		public List<ImovelBioma> build() {
			List<ImovelBioma> list = new ArrayList<ImovelBioma>();
			for (Bioma member : this.members) {
				list.add(new ImovelBioma(owner, member));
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
			.append(bioma)
				.toHashCode();
	}
	
}
		