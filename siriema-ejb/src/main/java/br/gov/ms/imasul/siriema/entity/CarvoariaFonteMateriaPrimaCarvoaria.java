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
@Table(name = "f_carvoariafontemateriaprimacarvoaria")
@AttributeOverride(name = "id", column = @Column(name = "pkCarvoariaFonteMateriaPrimaCarvoaria"))
@NamedQueries({
	@NamedQuery(name = "CarvoariaFonteMateriaPrimaCarvoaria.findAllByBateriaForno", query = "Select a1 From CarvoariaFonteMateriaPrimaCarvoaria a1 Where a1.bateriaForno = :bateriaForno")
})
public class CarvoariaFonteMateriaPrimaCarvoaria extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@JoinColumn(name = "bateriaForno_id")
	@ManyToOne(targetEntity = BateriaForno.class)
	private BateriaForno bateriaForno;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkfonteMateriaPrimaCarvoaria")
	@ManyToOne(targetEntity = FonteMateriaPrimaCarvoaria.class)
	private FonteMateriaPrimaCarvoaria fonteMateriaPrimaCarvoaria;
				
	/**
	 * 
	 */
	public CarvoariaFonteMateriaPrimaCarvoaria() {
	}
	
	/**
	 * 
	 */
	public CarvoariaFonteMateriaPrimaCarvoaria(BateriaForno bateriaForno, FonteMateriaPrimaCarvoaria fonteMateriaPrimaCarvoaria) {
		this.bateriaForno = bateriaForno;
		this.fonteMateriaPrimaCarvoaria = fonteMateriaPrimaCarvoaria;
	}
	
	/**
	 * 
	 */
	public BateriaForno getBateriaForno() {
		return this.bateriaForno;
	}

	/**
	 * 
	 */
	public void setBateriaForno(BateriaForno bateriaForno) {
		this.bateriaForno = bateriaForno;
	}
					
	/**
	 * 
	 */
	public FonteMateriaPrimaCarvoaria getFonteMateriaPrimaCarvoaria() {
		return this.fonteMateriaPrimaCarvoaria;
	}

	/**
	 * 
	 */
	public void setFonteMateriaPrimaCarvoaria(FonteMateriaPrimaCarvoaria fonteMateriaPrimaCarvoaria) {
		this.fonteMateriaPrimaCarvoaria = fonteMateriaPrimaCarvoaria;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private BateriaForno owner;
		private List<FonteMateriaPrimaCarvoaria> members;
		
		public CollectionBuilder owner(BateriaForno owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<FonteMateriaPrimaCarvoaria> members) {
			this.members = members;
			return this;
		}
		
		public List<CarvoariaFonteMateriaPrimaCarvoaria> build() {
			List<CarvoariaFonteMateriaPrimaCarvoaria> list = new ArrayList<CarvoariaFonteMateriaPrimaCarvoaria>();
			for (FonteMateriaPrimaCarvoaria member : this.members) {
				list.add(new CarvoariaFonteMateriaPrimaCarvoaria(owner, member));
			}
			return list;
		}

	}
	
}
		