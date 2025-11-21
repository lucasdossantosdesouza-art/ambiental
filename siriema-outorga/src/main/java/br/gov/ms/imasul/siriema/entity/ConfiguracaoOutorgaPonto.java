package br.gov.ms.imasul.siriema.entity;

import java.util.*;
import javax.persistence.*;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

/**
 * Entidade que representa os Tipos de Pontos de Interferência configurados para o Tipo de Processo de Outorga.
 */
@Entity
@Table(name = "f_ConfiguracaoOutorgaPonto")
@NamedQueries({
	@NamedQuery(name = "ConfiguracaoOutorgaPonto.findAllByTipoProcessoOutorga", query = "Select a1 From ConfiguracaoOutorgaPonto a1 Where a1.tipoProcessoOutorga = :tipoProcessoOutorga"),
	@NamedQuery(name = "ConfiguracaoOutorgaPonto.findConfiguracaoOutorgaPontoByAtributos", 
		query = "Select a1 From ConfiguracaoOutorgaPonto a1 Where a1.tipoProcessoOutorga = :tipoProcessoOutorga And a1.tipoPontoInterferencia = :tipoPontoInterferencia")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class ConfiguracaoOutorgaPonto extends BaseEntity {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@Column(name = "tipoPontoInterferencia_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoPontoInterferencia tipoPontoInterferencia;
				
	/**
	 * Entidade que representa um Tipo de Processo de Outorga de Uso de Água.
	 */
	@JoinColumn(name = "tipoProcessoOutorga_id")
	@ManyToOne(targetEntity = TipoProcessoOutorga.class)
	private TipoProcessoOutorga tipoProcessoOutorga;
				
	/**
	 * 
	 */
	public ConfiguracaoOutorgaPonto() {
	}
	
	/**
	 * 
	 */
	public ConfiguracaoOutorgaPonto(TipoProcessoOutorga tipoProcessoOutorga, TipoPontoInterferencia tipoPontoInterferencia, List<ConfiguracaoPontoFinalidade> configuracaoPontoFinalidades) {
		this.tipoProcessoOutorga = tipoProcessoOutorga;
		this.tipoPontoInterferencia = tipoPontoInterferencia;
		this.configuracaoPontoFinalidades = configuracaoPontoFinalidades;
	}
	
	public ConfiguracaoOutorgaPonto(TipoProcessoOutorga tipoProcessoOutorga, TipoPontoInterferencia tipoPontoInterferencia) {
		this.tipoProcessoOutorga = tipoProcessoOutorga;
		this.tipoPontoInterferencia = tipoPontoInterferencia;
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
	 * Entidade que representa Documentos exigidos por um Tipo de Ponto de Interferência em um Tipo de Processo para determinada Finalidade de Uso.
	 */
	@OneToMany(mappedBy = "configuracaoOutorgaPonto", cascade = { CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REMOVE })
	private List<OutorgaPontoDocumento> outorgaPontoDocumentos = new ArrayList<OutorgaPontoDocumento>();
	
	/**
	 * 
	 */
	public List<OutorgaPontoDocumento> getOutorgaPontoDocumentos() {
		return outorgaPontoDocumentos;
	}
		
	/**
	 * Entidade que representa os Tipos de Finalidade de Uso configuradas para o Ponto de Interferência no Tipo de Processo de Outorga.
	 */
	@OneToMany(mappedBy = "configuracaoOutorgaPonto", cascade = { CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ConfiguracaoPontoFinalidade> configuracaoPontoFinalidades = new ArrayList<ConfiguracaoPontoFinalidade>();
	
	/**
	 * 
	 */
	public List<ConfiguracaoPontoFinalidade> getConfiguracaoPontoFinalidades() {
		return configuracaoPontoFinalidades;
	}
		
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private TipoProcessoOutorga owner;
		private List<TipoPontoInterferencia> members;
		
		public CollectionBuilder owner(TipoProcessoOutorga owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<TipoPontoInterferencia> members) {
			this.members = members;
			return this;
		}
		
		public List<ConfiguracaoOutorgaPonto> build() {
			List<ConfiguracaoOutorgaPonto> list = new ArrayList<ConfiguracaoOutorgaPonto>();
			for (TipoPontoInterferencia member : this.members) {
				list.add(new ConfiguracaoOutorgaPonto(owner, member));
			}
			return list;
		}

	}
	
}
		