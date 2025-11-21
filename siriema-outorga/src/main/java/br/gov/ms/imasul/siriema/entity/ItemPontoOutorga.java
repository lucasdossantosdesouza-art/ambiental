package br.gov.ms.imasul.siriema.entity;

import java.util.*;
import javax.persistence.*;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import org.codehaus.jackson.annotate.JsonBackReference;
import org.codehaus.jackson.annotate.JsonIgnore;

/**
 * Entidade que representa os Itens de Pono de interferencia de um processo Outorga
 */
@Entity
@Table(name = "f_ItemPontoOutorga")
@NamedQueries({
	@NamedQuery(name = "ItemPontoOutorga.findAllByGrupoPontoOutorga", query = "Select a1 From ItemPontoOutorga a1 Where a1.grupoPontoOutorga = :grupoPontoOutorga")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class ItemPontoOutorga extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@JoinColumn(name = "grupoPontoOutorga_id")
	@ManyToOne(targetEntity = GrupoPontoOutorga.class)
	private GrupoPontoOutorga grupoPontoOutorga;
				
	/**
	 * 
	 */
	@Column(name = "tipoPontoInterferencia_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoPontoInterferencia tipoPontoInterferencia;
				
	/**
	 * 
	 */
	public ItemPontoOutorga() {
	}
	
	/**
	 * 
	 */
	public ItemPontoOutorga(GrupoPontoOutorga grupoPontoOutorga, TipoPontoInterferencia tipoPontoInterferencia) {
		this.grupoPontoOutorga = grupoPontoOutorga;
		this.tipoPontoInterferencia = tipoPontoInterferencia;
	}
	
	/**
	 * 
	 */
	public GrupoPontoOutorga getGrupoPontoOutorga() {
		return this.grupoPontoOutorga;
	}

	/**
	 * 
	 */
	public void setGrupoPontoOutorga(GrupoPontoOutorga grupoPontoOutorga) {
		this.grupoPontoOutorga = grupoPontoOutorga;
	}
					
	/**
	 * 
	 */
	public TipoPontoInterferencia getTipoPontoInterferencia() {
		return this.tipoPontoInterferencia;
	}

	/**
	 * 
	 */
	public void setTipoPontoInterferencia(TipoPontoInterferencia tipoPontoInterferencia) {
		this.tipoPontoInterferencia = tipoPontoInterferencia;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private GrupoPontoOutorga owner;
		private List<TipoPontoInterferencia> members;
		
		public CollectionBuilder owner(GrupoPontoOutorga owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<TipoPontoInterferencia> members) {
			this.members = members;
			return this;
		}
		
		public List<ItemPontoOutorga> build() {
			List<ItemPontoOutorga> list = new ArrayList<ItemPontoOutorga>();
			for (TipoPontoInterferencia member : this.members) {
				list.add(new ItemPontoOutorga(owner, member));
			}
			return list;
		}

	}
	
}
		