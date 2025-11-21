package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os tipos de processos.
 */
@Entity
@Table(name = "f_TipoProcessoAdministrativo")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.CHAR, length = 5)
@DiscriminatorValue("proce")
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
@JsonIgnoreProperties(ignoreUnknown = true)
@NamedQueries({
		@NamedQuery(name = "TipoProcessoAdministrativo.findBySigla", query = "Select t From TipoProcessoAdministrativo t Where t.sigla = :sigla")
})
public class TipoProcessoAdministrativo extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public TipoProcessoAdministrativo() {}
	
	public TipoProcessoAdministrativo(Integer id) {
		this.id = id;
	}
	/**
	 * Nome do tipo de processo.
	 */
	private String nome;
	
	/**
	 * Descrição do tipo de processo Administrativo.
	 */
	private String descricao;
		
	/**
	 * Sigla do tipo de processo.
	 */
	private String sigla;
	
	/**
	 * Prazo de Recebimento do Email de Confirmação.
	 */
	private Integer prazoConfirmacaoEmail;
	
	/**
	 * Prazo para o cumprimento da pendência.
	 */
	private Integer prazo;
	
	/**
	 * Limite para criação de Ofícios de Pendência
	 */
	private Integer limiteOficio;
	
	/**
	 * Categoria do Tipo de Processo
	 */
	@Column(name = "categoria_id")
	@Enumerated(EnumType.ORDINAL)
	private CategoriaProcessoAdministrativo categoria;
				
	/**
	 * Centro Informação do Tipo de Processo
	 */
	@JoinColumn(name = "centroInformacaoInicial_id")
	@ManyToOne(targetEntity = CentroInformacao.class)
	private CentroInformacao centroInformacaoInicial;
				
	/**
	 * Fluxo que irá tramitar o processo Administrativo
	 */
	@JoinColumn(name = "fluxo_id")
	@ManyToOne(targetEntity = Fluxo.class)
	private Fluxo fluxo;
	
	/**
	 * Entidade que representa Documentos exigidos por um Tipo de Processo Administrativo
	 */
	@OneToMany(mappedBy = "tipoProcessoAdministrativo", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<TipoProcessoAdministrativoDocumento> tipoProcessoAdministrativoDocumentos = new ArrayList<TipoProcessoAdministrativoDocumento>();

	/**
	 *
	 */
	private boolean ativo;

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
	public CategoriaProcessoAdministrativo getCategoria() {
		return this.categoria;
	}

	/**
	 * 
	 */
	public void setCategoria(CategoriaProcessoAdministrativo categoria) {
		this.categoria = categoria;
	}
					
	/**
	 * 
	 */
	public CentroInformacao getCentroInformacaoInicial() {
		return this.centroInformacaoInicial;
	}

	/**
	 * 
	 */
	public void setCentroInformacaoInicial(CentroInformacao centroInformacaoInicial) {
		this.centroInformacaoInicial = centroInformacaoInicial;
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
	
	public Integer getPrazoConfirmacaoEmail() {
		return this.prazoConfirmacaoEmail;
	}

	/**
	 * 
	 */
	public void setPrazoConfirmacaoEmail(Integer prazoConfirmacaoEmail) {
		this.prazoConfirmacaoEmail = prazoConfirmacaoEmail;
	}

	public Integer getPrazo() {
		return prazo;
	}

	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}
	
	/**
	 * 
	 */
	public List<TipoProcessoAdministrativoDocumento> getTipoProcessoAdministrativoDocumentos() {
		return tipoProcessoAdministrativoDocumentos;
	}

	public Integer getLimiteOficio() {
		return limiteOficio;
	}

	public void setLimiteOficio(Integer limiteOficio) {
		this.limiteOficio = limiteOficio;
	}

	public boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}
}
		