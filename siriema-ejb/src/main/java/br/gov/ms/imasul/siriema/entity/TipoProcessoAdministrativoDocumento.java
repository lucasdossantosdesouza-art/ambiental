package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa Documentos exigidos por um Tipo de Processo Administrativo
 */
@Entity
@Table(name = "f_TipoProcessoAdministrativoDocumento")
@NamedQueries({
	@NamedQuery(name = "TipoProcessoAdministrativoDocumento.findAllByTipoProcessoAdministrativo", query = "Select a1 From TipoProcessoAdministrativoDocumento a1 Where a1.tipoProcessoAdministrativo = :tipoProcessoAdministrativo")
})
public class TipoProcessoAdministrativoDocumento extends BaseEntity {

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
	 * Entidade que representa os tipos de processos.
	 */
	@JoinColumn(name = "tipoProcessoAdministrativo_id")
	@ManyToOne(targetEntity = TipoProcessoAdministrativo.class)
	private TipoProcessoAdministrativo tipoProcessoAdministrativo;
				
	/**
	 * 
	 */
	public TipoProcessoAdministrativoDocumento() {
	}
	
	/**
	 * 
	 */
	public TipoProcessoAdministrativoDocumento(TipoProcessoAdministrativo tipoProcessoAdministrativo, Documento documento) {
		this.tipoProcessoAdministrativo = tipoProcessoAdministrativo;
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
	public TipoProcessoAdministrativo getTipoProcessoAdministrativo() {
		return this.tipoProcessoAdministrativo;
	}

	/**
	 * 
	 */
	public void setTipoProcessoAdministrativo(TipoProcessoAdministrativo tipoProcessoAdministrativo) {
		this.tipoProcessoAdministrativo = tipoProcessoAdministrativo;
	}
}
		