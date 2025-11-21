package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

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
@Table(name = "f_DependenciaTipoProcessoOutorga")
@NamedQueries({
	@NamedQuery(name = "DependenciaTipoProcessoOutorga.findAllByTipoProcessoOutorga", query = "Select a1 From DependenciaTipoProcessoOutorga a1 Where a1.tipoProcessoOutorga = :tipoProcessoOutorga"),
	@NamedQuery(name = "DependenciaTipoProcessoOutorga.findAllByTipoProcessoOutorgaDependente", 
		query = "Select a1 From DependenciaTipoProcessoOutorga a1 Where a1.tipoProcessoOutorgaDependente = :tipoProcessoOutorgaDependente")
})
public class DependenciaTipoProcessoOutorga extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa um Tipo de Processo de Outorga de Uso de Água.
	 */
	@JoinColumn(name = "tipoProcessoOutorga_id")
	@ManyToOne(targetEntity = TipoProcessoOutorga.class)
	private TipoProcessoOutorga tipoProcessoOutorga;
				
	/**
	 * Entidade que representa um Tipo de Processo de Outorga de Uso de Água.
	 */
	@JoinColumn(name = "tipoProcessoOutorgaDependente_id")
	@ManyToOne(targetEntity = TipoProcessoOutorga.class)
	private TipoProcessoOutorga tipoProcessoOutorgaDependente;

	/**
	 * 
	 */
	public DependenciaTipoProcessoOutorga() {
	}
	
	/**
	 * 
	 */
	public DependenciaTipoProcessoOutorga(TipoProcessoOutorga tipoProcessoOutorga, TipoProcessoOutorga tipoProcessoOutorgaDependente) {
		this.tipoProcessoOutorga = tipoProcessoOutorga;
		this.tipoProcessoOutorgaDependente = tipoProcessoOutorgaDependente;
	}
	
	/**
	 * 
	 */
	public TipoProcessoOutorga getTipoProcessoOutorga() {
		return this.tipoProcessoOutorga;
	}

	/**
	 * 
	 */
	public void setTipoProcessoOutorga(TipoProcessoOutorga tipoProcessoOutorga) {
		this.tipoProcessoOutorga = tipoProcessoOutorga;
	}
	
	/**
	 * 
	 */
	public TipoProcessoOutorga getTipoProcessoOutorgaDependente() {
		return tipoProcessoOutorgaDependente;
	}

	/**
	 * 
	 */
	public void setTipoProcessoOutorgaDependente(TipoProcessoOutorga tipoProcessoOutorgaDependente) {
		this.tipoProcessoOutorgaDependente = tipoProcessoOutorgaDependente;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private TipoProcessoOutorga owner;
		private List<TipoProcessoOutorga> members;
		
		public CollectionBuilder owner(TipoProcessoOutorga owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<TipoProcessoOutorga> members) {
			this.members = members;
			return this;
		}
		
		public List<DependenciaTipoProcessoOutorga> build() {
			List<DependenciaTipoProcessoOutorga> list = new ArrayList<DependenciaTipoProcessoOutorga>();
			for (TipoProcessoOutorga member : this.members) {
				list.add(new DependenciaTipoProcessoOutorga(owner, member));
			}
			return list;
		}

	}
}
		