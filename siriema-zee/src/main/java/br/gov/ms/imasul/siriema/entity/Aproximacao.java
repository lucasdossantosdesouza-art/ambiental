
package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as etapas definidas para organização do Zoneamento Ecológico Econômico (ZEE).
 */
@Entity
@Table(name = "f_Aproximacao")
@Unique(message = "Já existe uma Aproximação com o mesmo número.", attributes = "numero")
public class Aproximacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Número de identificação da Aproximação.Esse número é gerado e atribuído automaticamente pelo sistema no momento da criação da Aproximação.
	 */
	private Integer numero;
		
	/**
	 * Data de início da Aproximação.
	 */
	private String mesAnoInicio;
		
	/**
	 * Data de término da Aproximação.
	 */
	private String mesAnoTermino;
		
	/**
	 * Data da Publicação da Aproximação.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPublicacao;
		
	/**
	 * Número do Diário Oficial em que foi feita a publicação.
	 */
	private String numeroDiarioOficial;
		
	/**
	 * Descrição da legislação publicada.
	 */
	private String descricaoLegislacao;
		
	/**
	 * 
	 */
	public Integer getNumero() {
		return this.numero;
	}

	/**
	 * 
	 */
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
		
	/**
	 * 
	 */
	public String getMesAnoInicio() {
		return this.mesAnoInicio;
	}

	/**
	 * 
	 */
	public void setMesAnoInicio(String mesAnoInicio) {
		this.mesAnoInicio = mesAnoInicio;
	}
		
	/**
	 * 
	 */
	public String getMesAnoTermino() {
		return this.mesAnoTermino;
	}

	/**
	 * 
	 */
	public void setMesAnoTermino(String mesAnoTermino) {
		this.mesAnoTermino = mesAnoTermino;
	}
		
	/**
	 * 
	 */
	public Date getDataPublicacao() {
		return this.dataPublicacao;
	}

	/**
	 * 
	 */
	public void setDataPublicacao(Date dataPublicacao) {
		this.dataPublicacao = dataPublicacao;
	}
		
	/**
	 * 
	 */
	public String getNumeroDiarioOficial() {
		return this.numeroDiarioOficial;
	}

	/**
	 * 
	 */
	public void setNumeroDiarioOficial(String numeroDiarioOficial) {
		this.numeroDiarioOficial = numeroDiarioOficial;
	}
		
	/**
	 * 
	 */
	public String getDescricaoLegislacao() {
		return this.descricaoLegislacao;
	}

	/**
	 * 
	 */
	public void setDescricaoLegislacao(String descricaoLegislacao) {
		this.descricaoLegislacao = descricaoLegislacao;
	}
		
	/**
	 * Entidade que representa os diversos materiais utilizados para embasamento da Aproximação,
	 */
	@OneToMany(mappedBy = "aproximacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AproximacaoMaterial> aproximacaoMateriais = new ArrayList<AproximacaoMaterial>();
	
	/**
	 * 
	 */
	public List<AproximacaoMaterial> getAproximacaoMateriais() {
		return aproximacaoMateriais;
	}
		
	/**
	 * Entidade que representa os produtos gerados na Aproximação.
	 */
	@OneToMany(mappedBy = "aproximacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AproximacaoProduto> aproximacaoProdutos = new ArrayList<AproximacaoProduto>();
	
	/**
	 * 
	 */
	public List<AproximacaoProduto> getAproximacaoProdutos() {
		return aproximacaoProdutos;
	}
		
}
		