package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import org.codehaus.jackson.annotate.JsonIgnore;
import org.codehaus.jackson.annotate.JsonManagedReference;

/**
 * 
 */
@Entity
@Table(name = "f_GrupoPontoOutorga")
@NamedQueries({
	@NamedQuery(name = "GrupoPontoOutorga.findAllByTipoProcessoOutorga", query = "Select a1 From GrupoPontoOutorga a1 Where a1.tipoProcessoOutorga = :tipoProcessoOutorga")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class GrupoPontoOutorga extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Grupos de ponto de Interferencia de um Tipo de Processo Outorga
	 */
	@JoinColumn(name = "tipoProcessoOutorga_id")
	@ManyToOne(targetEntity = TipoProcessoOutorga.class)
	private TipoProcessoOutorga tipoProcessoOutorga;
				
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
	 * Entidade que representa os Itens de Pono de interferencia de um processo Outorga
	 */
	@OneToMany(mappedBy = "grupoPontoOutorga", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ItemPontoOutorga> itemPontoOutorgas = new ArrayList<ItemPontoOutorga>();
	
	/**
	 * 
	 */
	public List<ItemPontoOutorga> getItemPontoOutorgas() {
		return itemPontoOutorgas;
	}
		
}
		