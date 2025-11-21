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
 * Entidade que representa Documentos exigidos por um Tipo de Processo
 */
@Entity
@Table(name = "f_TipoProcessoOutorgaDocumento")
@NamedQueries({
	@NamedQuery(name = "TipoProcessoOutorgaDocumento.findAllByTipoProcessoOutorga", query = "Select a1 From TipoProcessoOutorgaDocumento a1 Where a1.tipoProcessoOutorga = :tipoProcessoOutorga")
})
public class TipoProcessoOutorgaDocumento extends OutorgaDocumento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Identifica se o Documento é obrigatório
	 */
	private Boolean obrigatorio;
		
	/**
	 * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
	 */
	@JoinColumn(name = "documento_id")
	@ManyToOne(targetEntity = Documento.class)
	private Documento documento;

	/**
	 * Entidade que representa um Tipo de Processo de Outorga de Uso de Água.
	 */
	@JoinColumn(name = "tipoProcessoOutorga_id")
	@ManyToOne(targetEntity = TipoProcessoOutorga.class)
	private TipoProcessoOutorga tipoProcessoOutorga;

	/**
	 * 
	 */
	public TipoProcessoOutorgaDocumento() {
	}
	
	/**
	 * 
	 */
	public TipoProcessoOutorgaDocumento(TipoProcessoOutorga tipoProcessoOutorga, Documento documento) {
		this.tipoProcessoOutorga = tipoProcessoOutorga;
		this.documento = documento;
	}
	
	/**
	 * 
	 */
	public Boolean getObrigatorio() {
		return this.obrigatorio;
	}

	/**
	 * 
	 */
	public void setObrigatorio(Boolean obrigatorio) {
		this.obrigatorio = obrigatorio;
	}
		
	/**
	 * 
	 */
	public Documento getDocumento() {
		return this.documento;
	}

	/**
	 * 
	 */
	public void setDocumento(Documento documento) {
		this.documento = documento;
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
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private TipoProcessoOutorga owner;
		private List<Documento> members;
		
		public CollectionBuilder owner(TipoProcessoOutorga owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Documento> members) {
			this.members = members;
			return this;
		}
		
		public List<TipoProcessoOutorgaDocumento> build() {
			List<TipoProcessoOutorgaDocumento> list = new ArrayList<TipoProcessoOutorgaDocumento>();
			for (Documento member : this.members) {
				list.add(new TipoProcessoOutorgaDocumento(owner, member));
			}
			return list;
		}

	}
	
}
		