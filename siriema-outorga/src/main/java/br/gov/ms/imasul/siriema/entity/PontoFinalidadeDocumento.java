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
 * Entidade que representa Documentos exigidos por um Tipo de Finalidade de Uso de um Tipo de Ponto de Interferência em um Tipo de Processo para determinada Finalidade de Uso.
 */
@Entity
@Table(name = "f_PontoFinalidadeDocumento")
@NamedQueries({
	@NamedQuery(name = "PontoFinalidadeDocumento.findAllByDocumento", query = "Select a1 From PontoFinalidadeDocumento a1 Where a1.documento = :documento")
})
public class PontoFinalidadeDocumento extends OutorgaDocumento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Identifica se o Documento é obrigatório
	 */
	private Boolean obrigatorio;
		
	/**
	 * Entidade que representa os Tipos de Finalidade de Uso configuradas para o Ponto de Interferência no Tipo de Processo de Outorga.
	 */
	@JoinColumn(name = "configuracaoPontoFinalidade_id")
	@ManyToOne(targetEntity = ConfiguracaoPontoFinalidade.class)
	private ConfiguracaoPontoFinalidade configuracaoPontoFinalidade;
				
	/**
	 * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
	 */
	@JoinColumn(name = "documento_id")
	@ManyToOne(targetEntity = Documento.class)
	private Documento documento;
				
	/**
	 * 
	 */
	public PontoFinalidadeDocumento() {
	}
	
	/**
	 * 
	 */
	public PontoFinalidadeDocumento(Documento documento, ConfiguracaoPontoFinalidade configuracaoPontoFinalidade) {
		this.documento = documento;
		this.configuracaoPontoFinalidade = configuracaoPontoFinalidade;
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
	public ConfiguracaoPontoFinalidade getConfiguracaoPontoFinalidade() {
		return this.configuracaoPontoFinalidade;
	}

	/**
	 * 
	 */
	public void setConfiguracaoPontoFinalidade(ConfiguracaoPontoFinalidade configuracaoPontoFinalidade) {
		this.configuracaoPontoFinalidade = configuracaoPontoFinalidade;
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
		
		private Documento owner;
		private List<ConfiguracaoPontoFinalidade> members;
		
		public CollectionBuilder owner(Documento owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<ConfiguracaoPontoFinalidade> members) {
			this.members = members;
			return this;
		}
		
		public List<PontoFinalidadeDocumento> build() {
			List<PontoFinalidadeDocumento> list = new ArrayList<PontoFinalidadeDocumento>();
			for (ConfiguracaoPontoFinalidade member : this.members) {
				list.add(new PontoFinalidadeDocumento(owner, member));
			}
			return list;
		}

	}
	
}
		