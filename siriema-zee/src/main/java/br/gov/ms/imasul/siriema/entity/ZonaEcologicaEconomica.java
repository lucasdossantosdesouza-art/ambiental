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
 * Entidade que representa as Zonas Ecológicas Econômicas, entendidas como áreas territoriais definidas em função dos fatores ecológicos e da ocupação do solo.
 */
@Entity
@Table(name = "f_ZonaEcologicaEconomica")
@NamedQueries({
	@NamedQuery(name = "ZonaEcologicaEconomica.getOrderedList", query = "SELECT zona FROM ZonaEcologicaEconomica zona ORDER BY zona.aproximacao.numero ASC, zona.nome ASC"),
	@NamedQuery(name = "ZonaEcologicaEconomica.findAllByNomeAndAproximacao", query = "SELECT zona FROM ZonaEcologicaEconomica zona WHERE zona.aproximacao = :aproximacao AND zona.nome = :nome ORDER BY zona.aproximacao.numero ASC, zona.nome ASC"),
	@NamedQuery(name = "ZonaEcologicaEconomica.findAllByAproximacao", query = "SELECT zona FROM ZonaEcologicaEconomica zona WHERE zona.aproximacao = :aproximacao ORDER BY zona.nome ASC")
})
public class ZonaEcologicaEconomica extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Sigla da Zona Ecológica Econômica.
	 */
	private String sigla;
		
	/**
	 * Nome extenso da Zona Ecológica Econômica.
	 */
	private String nome;
		
	/**
	 * Área total aproximada da Zona Ecológica Econômica. 
	 */
	private Double areaTotalAproximada;
		
	/**
	 * Descrição da Zona Ecológica Econômica.
	 */
	private String descricao;
		
	/**
	 * Caracterização da Zona Ecológica Econômica.
	 */
	private String caracterizacao;
		
	/**
	 * Diretrizes Gerais de Uso do Solo da Zona Ecológica Econômica.
	 */
	private String diretrizesGerais;
		
	/**
	 * Arquivo shape da Zona Ecológica Econômica com extensão .shp.
	 */
	private String shapeFileSHP;
		
	/**
	 * Arquivo shape da Zona Ecológica Econômica com extensão .dbf.
	 */
	private String shapeFileDBF;
		
	/**
	 * Arquivo shape da Zona Ecológica Econômica com extensão .shx.
	 */
	private String shapeFileSHX;
		
		
	/**
	 * Campo de referência na base do SISLA.
	 */
	private Integer geometry;
	
	@Transient
	private String nomeAndNumero;
	
	private String populacaoTotal;
	
	private String pibTotalMaior;
		
	/**
	 * Identifica em qual Aproximação a Zona Ecológica Econômica foi definida.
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
	public Double getAreaTotalAproximada() {
		return this.areaTotalAproximada;
	}

	/**
	 * 
	 */
	public void setAreaTotalAproximada(Double areaTotalAproximada) {
		this.areaTotalAproximada = areaTotalAproximada;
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
	public String getCaracterizacao() {
		return this.caracterizacao;
	}

	/**
	 * 
	 */
	public void setCaracterizacao(String caracterizacao) {
		this.caracterizacao = caracterizacao;
	}
		
	/**
	 * 
	 */
	public String getDiretrizesGerais() {
		return this.diretrizesGerais;
	}

	/**
	 * 
	 */
	public void setDiretrizesGerais(String diretrizesGerais) {
		this.diretrizesGerais = diretrizesGerais;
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
	 * Entidade que representa as Diretrizes Específicas de Uso do Solo da Zona Ecológica Econômica.
	 */
	@OneToMany(mappedBy = "zonaEcologicaEconomica", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ZonaDiretrizEspecifica> zonaDiretrizEspecificas = new ArrayList<ZonaDiretrizEspecifica>();
	
	/**
	 * 
	 */
	public List<ZonaDiretrizEspecifica> getZonaDiretrizEspecificas() {
		return zonaDiretrizEspecificas;
	}
		
	/**
	 * Entidade que representa os Municípios englobados pela Zona Ecológica Econômica.
	 */
	@OneToMany(mappedBy = "zonaEcologicaEconomica", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ZonaMunicipio> zonaMunicipios = new ArrayList<ZonaMunicipio>();
	
	/**
	 * 
	 */
	public List<ZonaMunicipio> getZonaMunicipios() {
		return zonaMunicipios;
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

	public String getPopulacaoTotal() {
		return populacaoTotal;
	}

	public void setPopulacaoTotal(String populacaoTotal) {
		this.populacaoTotal = populacaoTotal;
	}

	public String getPibTotalMaior() {
		return pibTotalMaior;
	}

	public void setPibTotalMaior(String pibTotalMaior) {
		this.pibTotalMaior = pibTotalMaior;
	}
		
}