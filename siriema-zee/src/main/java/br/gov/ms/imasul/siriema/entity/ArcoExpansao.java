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
import javax.persistence.Transient;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Arcos de Expansão, definidos como os arranjos territoriais voltados à expansão da capacidade produtiva e que possuem determinada definição produtiva indutora e ações governamentais propostas (socioeconômicas e ecológicas).
 */
@Entity
@Table(name = "f_ArcoExpansao")
@NamedQueries({
	@NamedQuery(name = "ArcoExpansao.getOrderedList", query = "SELECT arco FROM ArcoExpansao arco ORDER BY arco.aproximacao.numero ASC, arco.nome ASC"),
	@NamedQuery(name = "ArcoExpansao.findAllByNomeAndAproximacao", query = "SELECT arco FROM ArcoExpansao arco WHERE arco.aproximacao = :aproximacao AND arco.nome = :nome ORDER BY arco.aproximacao.numero ASC, arco.nome ASC"),
	@NamedQuery(name = "ArcoExpansao.findAllByAproximacao", query = "SELECT a FROM ArcoExpansao a WHERE a.aproximacao = :aproximacao ORDER BY a.nome ASC")
})
public class ArcoExpansao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Sigla do Arco de Expansão.
	 */
	private String sigla;
		
	/**
	 * Nome extenso do Arco de Expansão.
	 */
	private String nome;
		
	/**
	 * Descrição do Arco de Expansão.
	 */
	private String descricao;
		
	/**
	 * Arquivo shape do Arco de Expansão com extensão .shp.
	 */
	private String shapeFileSHP;
		
	/**
	 * Arquivo shape do Arco de Expansão com extensão .dbf.
	 */
	private String shapeFileDBF;
		
	/**
	 * Arquivo shape do Arco de Expansão com extensão .shx.
	 */
	private String shapeFileSHX;
		
		
	/**
	 * Campo de referência na base do SISLA.
	 */
	private Integer geometry;
		
	/**
	 * Identifica em qual Aproximação o Arco de Expansão foi definido.
	 */
	@JoinColumn(name = "aproximacao_id")
	@ManyToOne(targetEntity = Aproximacao.class)
	private Aproximacao aproximacao;
	
	/**
	 * Projeção na qual o arquivo shape (shp, dbf e shx) se encontra.
	 */
	@JoinColumn(name = "projecao_id")
	@ManyToOne(targetEntity = Projecao.class)
	private Projecao projecao;
	
	@Transient
	private String nomeAndNumero;
				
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
	public String getShapeFileSHP() {
		return this.shapeFileSHP;
	}

	/**
	 * 
	 */
	public void setShapeFileSHP(String shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}
		
	/**
	 * 
	 */
	public String getShapeFileDBF() {
		return this.shapeFileDBF;
	}

	/**
	 * 
	 */
	public void setShapeFileDBF(String shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}
		
	/**
	 * 
	 */
	public String getShapeFileSHX() {
		return this.shapeFileSHX;
	}

	/**
	 * 
	 */
	public void setShapeFileSHX(String shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}
		
		
	/**
	 * 
	 */
	public Integer getGeometry() {
		return this.geometry;
	}

	/**
	 * 
	 */
	public void setGeometry(Integer geometry) {
		this.geometry = geometry;
	}
		
	/**
	 * 
	 */
	public Aproximacao getAproximacao() {
		return this.aproximacao;
	}

	/**
	 * 
	 */
	public void setAproximacao(Aproximacao aproximacao) {
		this.aproximacao = aproximacao;
	}
					
	/**
	 * Entidade que representa as Ações Governamentais propostas para o Arco de Expansão.
	 */
	@OneToMany(mappedBy = "arcoExpansao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ArcoAcaoGovernamental> arcoAcaoGovernamentais = new ArrayList<ArcoAcaoGovernamental>();
	
	/**
	 * 
	 */
	public List<ArcoAcaoGovernamental> getArcoAcaoGovernamentais() {
		return arcoAcaoGovernamentais;
	}
		
	/**
	 * Entidade que representa os Potenciais Corredores de Biodiversidade englobados pelo Arco de Expansão.
	 */
	@OneToMany(mappedBy = "arcoExpansao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ArcoPotencialCorredor> arcoPotencialCorredors = new ArrayList<ArcoPotencialCorredor>();
	
	/**
	 * 
	 */
	public List<ArcoPotencialCorredor> getArcoPotencialCorredors() {
		return arcoPotencialCorredors;
	}
		
	/**
	 * Entidade que representa os Municípios englobados pelo Arco de Expansão.
	 */
	@OneToMany(mappedBy = "arcoExpansao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ArcoMunicipio> arcoMunicipios = new ArrayList<ArcoMunicipio>();
	
	/**
	 *
	 */
	public List<ArcoMunicipio> getArcoMunicipios() {
		return arcoMunicipios;
	}
		
	/**
	 * Entidade que representa as Zonas Ecológicas Econômicas englobadas pelo Arco de Expansão.
	 */
	@OneToMany(mappedBy = "arcoExpansao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ArcoZona> arcoZonas = new ArrayList<ArcoZona>();
	
	/**
	 * 
	 */
	public List<ArcoZona> getArcoZonas() {
		return arcoZonas;
	}
		
	/**
	 * Entidade que representa as Atividades Produtivas Indutoras do Arco de Expansão.
	 */
	@OneToMany(mappedBy = "arcoExpansao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ArcoRamoAtividade> arcoRamoAtividades = new ArrayList<ArcoRamoAtividade>();
	
	/**
	 * 
	 */
	public List<ArcoRamoAtividade> getArcoRamoAtividades() {
		return arcoRamoAtividades;
	}
	
	/**
	 * @return the nomeAndNumero
	 */
	public String getNomeAndNumero() {
		if (getAproximacao() != null)
			return getNome() + " ("+ getAproximacao().getNumero() + ")";
		else
			return getNome();
	}

	/**
	 * @param nomeAndNumero the nomeAndNumero to set
	 */
	public void setNomeAndNumero(String nomeAndNumero) {
		this.nomeAndNumero = nomeAndNumero;
	}

	/**
	 * @return the projecao
	 */
	public Projecao getProjecao() {
		return projecao;
	}

	/**
	 * @param projecao the projecao to set
	 */
	public void setProjecao(Projecao projecao) {
		this.projecao = projecao;
	}
		
}