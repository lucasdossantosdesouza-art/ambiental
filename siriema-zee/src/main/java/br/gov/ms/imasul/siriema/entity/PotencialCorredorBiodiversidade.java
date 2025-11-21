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
 * Entidade que representa os Potenciais Corredores de Biodiversidade, definidos como as áreas territoriais prioritárias para conservação da biodiversidade.
 */
@Entity
@Table(name = "f_PotencialCorredorBiodiversidade")
@NamedQueries({
	@NamedQuery(name = "PotencialCorredorBiodiversidade.findAll", query = "SELECT a FROM PotencialCorredorBiodiversidade a ORDER BY a.aproximacao.numero ASC, a.nome ASC"),
	@NamedQuery(name = "PotencialCorredorBiodiversidade.findAllByAproximacao", query = "SELECT potencial FROM PotencialCorredorBiodiversidade potencial WHERE potencial.aproximacao = :aproximacao ORDER BY potencial.nome ASC"),
	@NamedQuery(name = "PotencialCorredorBiodiversidade.findAllByNomeAndAproximacao", query = "SELECT a FROM PotencialCorredorBiodiversidade a WHERE a.aproximacao = :aproximacao AND a.nome = :nome ORDER BY a.aproximacao.numero ASC, a.nome ASC")
})
public class PotencialCorredorBiodiversidade extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome do Potencial Corredor de Biodiversidade.
	 */
	private String nome;
		
	/**
	 * Descrição do Potencial Corredor de Biodiversidade.
	 */
	private String descricao;
		
	/**
	 * Arquivo shape do Potencial Corredor de Biodiversidade com extensão .shp.
	 */
	private String shapeFileSHP;
		
	/**
	 * Arquivo shape do Potencial Corredor de Biodiversidade com extensão .dbf.
	 */
	private String shapeFileDBF;
		
	/**
	 * Arquivo shape do Potencial Corredor de Biodiversidade com extensão .shx.
	 */
	private String shapeFileSHX;
		
		
	/**
	 * Campo de referência na base do SISLA.
	 */
	private Integer geometry;
		
	/**
	 * Identifica em qual Aproximação o Potencial Corredor de Biodiversidade foi definido.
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
	 * Entidade que representa as Zonas Ecológicas Econômicas englobadas pelo Potencial Corredor de Biodiversidade .
	 */
	@OneToMany(mappedBy = "potencialCorredorBiodiversidade", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PotencialCorredorZona> potencialCorredorZonas = new ArrayList<PotencialCorredorZona>();
	
	/**
	 * 
	 */
	public List<PotencialCorredorZona> getPotencialCorredorZonas() {
		return potencialCorredorZonas;
	}
		
	/**
	 * Entidade que representa os Municípios englobados pelo Potencial Corredor de Biodiversidade.
	 */
	@OneToMany(mappedBy = "potencialCorredorBiodiversidade", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PotencialCorredorMunicipio> potencialCorredorMunicipios = new ArrayList<PotencialCorredorMunicipio>();
	
	/**
	 * 
	 */
	public List<PotencialCorredorMunicipio> getPotencialCorredorMunicipios() {
		return potencialCorredorMunicipios;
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