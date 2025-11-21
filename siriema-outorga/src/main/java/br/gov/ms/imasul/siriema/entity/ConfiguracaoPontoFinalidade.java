package br.gov.ms.imasul.siriema.entity;

import java.util.*;
import javax.persistence.*;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

/**
 * Entidade que representa os Tipos de Finalidade de Uso configuradas para o Ponto de Interferência no Tipo de Processo de Outorga.
 */
@Entity
@Table(name = "f_ConfiguracaoPontoFinalidade")
@NamedQueries({
	@NamedQuery(name = "ConfiguracaoPontoFinalidade.findAllByConfiguracaoOutorgaPonto", query = "Select a1 From ConfiguracaoPontoFinalidade a1 Where a1.configuracaoOutorgaPonto = :configuracaoOutorgaPonto"),
	@NamedQuery(name = "ConfiguracaoPontoFinalidade.findConfiguracaoPontoFinalidadeByAtributos", 
	query = "Select a1 From ConfiguracaoPontoFinalidade a1 Where a1.configuracaoOutorgaPonto = :configuracaoOutorgaPonto And a1.tipoFinalidadeUso = :tipoFinalidadeUso")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class ConfiguracaoPontoFinalidade extends BaseEntity {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa os Tipos de Pontos de Interferência configurados para o Tipo de Processo de Outorga.
	 */
	@JoinColumn(name = "configuracaoOutorgaPonto_id")
	@ManyToOne(targetEntity = ConfiguracaoOutorgaPonto.class)
	private ConfiguracaoOutorgaPonto configuracaoOutorgaPonto;
				
	/**
	 * 
	 */
	@Column(name = "tipoFinalidadeUso_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoFinalidadeUso tipoFinalidadeUso;
				
	/**
	 * 
	 */
	public ConfiguracaoPontoFinalidade() {
	}
	
	/**
	 * 
	 */
	public ConfiguracaoPontoFinalidade(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto, TipoFinalidadeUso tipoFinalidadeUso) {
		this.configuracaoOutorgaPonto = configuracaoOutorgaPonto;
		this.tipoFinalidadeUso = tipoFinalidadeUso;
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
	public TipoFinalidadeUso getTipoFinalidadeUso() {
		return this.tipoFinalidadeUso;
	}

	/**
	 * 
	 */
	public void setTipoFinalidadeUso(TipoFinalidadeUso tipoFinalidadeUso) {
		this.tipoFinalidadeUso = tipoFinalidadeUso;
	}
					
	/**
	 * Entidade que representa Documentos exigidos por um Tipo de Finalidade de Uso de um Tipo de Ponto de Interferência em um Tipo de Processo para determinada Finalidade de Uso.
	 */
	@OneToMany(mappedBy = "configuracaoPontoFinalidade", cascade = { CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PontoFinalidadeDocumento> pontoFinalidadeDocumentos = new ArrayList<PontoFinalidadeDocumento>();
	
	/**
	 * 
	 */
	public List<PontoFinalidadeDocumento> getPontoFinalidadeDocumentos() {
		return pontoFinalidadeDocumentos;
	}
		
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private ConfiguracaoOutorgaPonto owner;
		private List<TipoFinalidadeUso> members;
		
		public CollectionBuilder owner(ConfiguracaoOutorgaPonto owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<TipoFinalidadeUso> members) {
			this.members = members;
			return this;
		}
		
		public List<ConfiguracaoPontoFinalidade> build() {
			List<ConfiguracaoPontoFinalidade> list = new ArrayList<ConfiguracaoPontoFinalidade>();
			for (TipoFinalidadeUso member : this.members) {
				list.add(new ConfiguracaoPontoFinalidade(owner, member));
			}
			return list;
		}

	}
	
}
		