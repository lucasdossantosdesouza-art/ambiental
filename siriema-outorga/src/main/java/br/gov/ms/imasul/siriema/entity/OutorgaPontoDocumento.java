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
 * Entidade que representa Documentos exigidos por um Tipo de Ponto de Interferência em um Tipo de Processo para determinada Finalidade de Uso.
 */
@Entity
@Table(name = "f_OutorgaPontoDocumento")
@NamedQueries({
	@NamedQuery(name = "OutorgaPontoDocumento.findAllByConfiguracaoOutorgaPonto", query = "Select a1 From OutorgaPontoDocumento a1 Where a1.configuracaoOutorgaPonto = :configuracaoOutorgaPonto")
})
public class OutorgaPontoDocumento extends OutorgaDocumento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Identifica se o Documento é obrigatório
	 */
	private Boolean obrigatorio;
		
	/**
	 * Entidade que representa os Tipos de Pontos de Interferência configurados para o Tipo de Processo de Outorga.
	 */
	@JoinColumn(name = "configuracaoOutorgaPonto_id")
	@ManyToOne(targetEntity = ConfiguracaoOutorgaPonto.class)
	private ConfiguracaoOutorgaPonto configuracaoOutorgaPonto;
				
	/**
	 * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
	 */
	@JoinColumn(name = "documento_id")
	@ManyToOne(targetEntity = Documento.class)
	private Documento documento;
				
	/**
	 * 
	 */
	public OutorgaPontoDocumento() {
	}
	
	/**
	 * 
	 */
	public OutorgaPontoDocumento(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto, Documento documento) {
		this.configuracaoOutorgaPonto = configuracaoOutorgaPonto;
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
	public ConfiguracaoOutorgaPonto getConfiguracaoOutorgaPonto() {
		return this.configuracaoOutorgaPonto;
	}

	/**
	 * 
	 */
	public void setConfiguracaoOutorgaPonto(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto) {
		this.configuracaoOutorgaPonto = configuracaoOutorgaPonto;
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
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private ConfiguracaoOutorgaPonto owner;
		private List<Documento> members;
		
		public CollectionBuilder owner(ConfiguracaoOutorgaPonto owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Documento> members) {
			this.members = members;
			return this;
		}
		
		public List<OutorgaPontoDocumento> build() {
			List<OutorgaPontoDocumento> list = new ArrayList<OutorgaPontoDocumento>();
			for (Documento member : this.members) {
				list.add(new OutorgaPontoDocumento(owner, member));
			}
			return list;
		}

	}
	
}
		