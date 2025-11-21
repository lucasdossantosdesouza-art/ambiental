package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import org.eclipse.persistence.annotations.Customizer;

import br.gov.ms.imasul.siriema.domain.CategoriaTipoProcesso;
import br.gov.ms.imasul.siriema.domain.Cobranca;
import br.gov.ms.imasul.siriema.domain.EmissaoLicenca;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.customizer.JPAInheritanceCustomizer;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os tipos de processos ambientais.
 */
@Entity
@Table(name = "f_tipoprocesso")
@AttributeOverride(name = "id", column = @Column(name = "pkTipoProcesso"))
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.STRING, length = 5)
@DiscriminatorValue(value = "proce")
@Customizer(JPAInheritanceCustomizer.class)
@Unique(attributes = "nome", message = "Este Tipo de Processo já está cadastrado no sistema.")
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
@JsonIgnoreProperties(ignoreUnknown = true)
public class TipoProcesso extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome do tipo de processo.
	 */
	private String nome;
	
	/**
	 * Descrição do tipo de processo.
	 */
	private String descricao;
	
	/**
	 * Prazo para formação do processo (em dias).
	 */
	private Integer prazoFormacao;
	
	/**
	 * Prazo entre a formação do processo e a sua finalização (em dias).
	 */
	private Integer prazoFormacaoFinalizacao;
		
	/**
	 * Prazo de validade do certificado do processo (em dias).
	 */
	private Integer prazoCertificado;
	
	/**
	 * Define se o tipo de processo tem dependência do CAF(0) ou do CTE(1).
	 */
	private Integer dependencia;
		
	/**
	 * Sigla do tipo de processo.
	 */
	private String sigla;
	
	public static final int CAF = 0;

	public static final int CTE = 1;
	
	/**
	 * Fluxo de trabalho do tipo de processo.
	 */
	@JoinColumn(name = "fkFluxo")
	@ManyToOne(targetEntity = Fluxo.class)
	private Fluxo fluxo;
	
	/**
	 * Identifica a categoria do Tipo de Processo.
	 */
	@Column(name = "categoria_id")
	@Enumerated(EnumType.ORDINAL)
	public CategoriaTipoProcesso categoria;
				
	/**
	 * Tipo de cobrança para o tipo de processo.
	 */
	@Column(name = "cobranca")
	@Enumerated(EnumType.ORDINAL)
	private Cobranca cobranca;
				
	/**
	 * Tipo de emissão de licença para o tipo de processo.
	 */
	@Column(name = "emissaoLicenca")
	@Enumerated(EnumType.ORDINAL)
	private EmissaoLicenca emissaoLicenca;
				
	public Integer getPkTipoProcesso() {
		return id;
	}

	public void setPkTipoProcesso(Integer pkTipoProcesso) {
		this.id = pkTipoProcesso;
	}

	/**
	 * 
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * 
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}
		
	/**
	 * 
	 */
	public String getSigla() {
		return this.sigla;
	}

	/**
	 * 
	 */
	public void setSigla(String sigla) {
		this.sigla = sigla;
	}
		
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
	/**
	 * 
	 */
	public Integer getDependencia() {
		return this.dependencia;
	}

	/**
	 * 
	 */
	public void setDependencia(Integer dependencia) {
		this.dependencia = dependencia;
	}
		
	/**
	 * 
	 */
	public Integer getPrazoFormacao() {
		return this.prazoFormacao;
	}

	/**
	 * 
	 */
	public void setPrazoFormacao(Integer prazoFormacao) {
		this.prazoFormacao = prazoFormacao;
	}
		
	/**
	 * 
	 */
	public Integer getPrazoFormacaoFinalizacao() {
		return this.prazoFormacaoFinalizacao;
	}

	/**
	 * 
	 */
	public void setPrazoFormacaoFinalizacao(Integer prazoFormacaoFinalizacao) {
		this.prazoFormacaoFinalizacao = prazoFormacaoFinalizacao;
	}
		
	/**
	 * 
	 */
	public Integer getPrazoCertificado() {
		return this.prazoCertificado;
	}

	/**
	 * 
	 */
	public void setPrazoCertificado(Integer prazoCertificado) {
		this.prazoCertificado = prazoCertificado;
	}
		
	/**
	 * 
	 */
	public CategoriaTipoProcesso getCategoria() {
		return this.categoria;
	}

	/**
	 * 
	 */
	public void setCategoria(CategoriaTipoProcesso categoria) {
		this.categoria = categoria;
	}
					
	/**
	 * 
	 */
	public Cobranca getCobranca() {
		return this.cobranca;
	}

	/**
	 * 
	 */
	public void setCobranca(Cobranca cobranca) {
		this.cobranca = cobranca;
	}
					
	/**
	 * 
	 */
	public EmissaoLicenca getEmissaoLicenca() {
		return this.emissaoLicenca;
	}

	/**
	 * 
	 */
	public void setEmissaoLicenca(EmissaoLicenca emissaoLicenca) {
		this.emissaoLicenca = emissaoLicenca;
	}
					
	/**
	 * 
	 */
	public Fluxo getFluxo() {
		return this.fluxo;
	}

	/**
	 * 
	 */
	public void setFluxo(Fluxo fluxo) {
		this.fluxo = fluxo;
	}
					
	/**
	 * Entidade que representa os relatórios associados a um tipo de processo.
	 */
	@OneToMany(mappedBy = "tipoProcesso", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<TipoProcessoReport> tipoProcessoReports = new ArrayList<TipoProcessoReport>();
	
	/**
	 * 
	 */
	public List<TipoProcessoReport> getTipoProcessoReports() {
		return tipoProcessoReports;
	}
		
	/**
	 * 
	 */
	@OneToMany(mappedBy = "tipoProcesso", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<TipoProcessoReferenciaLegal> tipoProcessoReferenciaLegais = new ArrayList<TipoProcessoReferenciaLegal>();
	
	/**
	 * 
	 */
	public List<TipoProcessoReferenciaLegal> getTipoProcessoReferenciaLegais() {
		return tipoProcessoReferenciaLegais;
	}
		
	/**
	 * 
	 */
	@OneToMany(mappedBy = "tipoProcesso", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<TipoProcessoTipoEmpreendimento> tipoProcessoTipoEmpreendimentos = new ArrayList<TipoProcessoTipoEmpreendimento>();
	
	/**
	 * 
	 */
	public List<TipoProcessoTipoEmpreendimento> getTipoProcessoTipoEmpreendimentos() {
		return tipoProcessoTipoEmpreendimentos;
	}
	
	/**
	 * Entidade que representa os documentos associados a um tipo de processo.
	 */
	@OneToMany(mappedBy = "tipoProcesso", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<TipoProcessoDocumento> tipoProcessoDocumentos = new ArrayList<TipoProcessoDocumento>();
	
	/**
	 * 
	 */
	public List<TipoProcessoDocumento> getTipoProcessoDocumentos() {
		return tipoProcessoDocumentos;
	}
}
		