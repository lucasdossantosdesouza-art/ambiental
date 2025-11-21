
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

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Eixos de Desenvolvimento, definidos como os arranjos territoriais responsáveis pela organização espacial dos vetores de investimentos em determinada cadeia produtiva.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "EixoDesenvolvimento.findAll", query = "SELECT a FROM EixoDesenvolvimento a ORDER BY a.aproximacao.numero ASC, a.nome ASC"),
	@NamedQuery(name = "EixoDesenvolvimento.findAllByAproximacao", query = "SELECT a FROM EixoDesenvolvimento a WHERE a.aproximacao = :aproximacao ORDER BY a.nome ASC"),
	@NamedQuery(name = "EixoDesenvolvimento.findAllByNomeAndAproximacao", query = "SELECT a FROM EixoDesenvolvimento a WHERE a.aproximacao = :aproximacao AND a.nome = :nome ORDER BY a.aproximacao.numero ASC, a.nome ASC")
})
@Table(name = "f_EixoDesenvolvimento")
public class EixoDesenvolvimento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Sigla do Eixo de Desenvolvimento.
	 */
	private String sigla;
		
	/**
	 * Nome extenso do Eixo de Desenvolvimento.
	 */
	private String nome;
		
	/**
	 * Descrição do Eixo de Desenvolvimento.
	 */
	private String descricao;
		
	/**
	 * Arquivo shape do Eixo de Desenvolvimento com extensão .shp.
	 */
	private String shapeFileSHP;
		
	/**
	 * Arquivo shape do Eixo de Desenvolvimento com extensão .dbf.
	 */
	private String shapeFileDBF;
		
	/**
	 * Arquivo shape do Eixo de Desenvolvimento com extensão .shx.
	 */
	private String shapeFileSHX;
		
		
	/**
	 * Campo de referência na base do SISLA.
	 */
	private Integer geometry;
		
	/**
	 * Identifica em qual Aproximação o Eixo de Desenvolvimento foi definido.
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
	 * Entidade que representa as Zonas Ecológicas Econômicas englobadas pelo Eixo de Desenvolvimento.
	 */
	@OneToMany(mappedBy = "eixoDesenvolvimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<EixoZona> eixoZonas = new ArrayList<EixoZona>();
	
	/**
	 * 
	 */
	public List<EixoZona> getEixoZonas() {
		return eixoZonas;
	}
		
	/**
	 * Entidade que representa os Municípios englobados pelo Eixo de Desenvolvimento.
	 */
	@OneToMany(mappedBy = "eixoDesenvolvimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<EixoMunicipio> eixoMunicipios = new ArrayList<EixoMunicipio>();
	
	/**
	 * 
	 */
	public List<EixoMunicipio> getEixoMunicipios() {
		return eixoMunicipios;
	}
		
	/**
	 * Entidade que representa os Potenciais Corredores de Biodiversidade englobados pelo Eixo de Desenvolvimento.
	 */
	@OneToMany(mappedBy = "eixoDesenvolvimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<EixoPotencialCorredor> eixoPotencialCorredors = new ArrayList<EixoPotencialCorredor>();
	
	/**
	 * 
	 */
	public List<EixoPotencialCorredor> getEixoPotencialCorredors() {
		return eixoPotencialCorredors;
	}
		
	/**
	 * Entidade que representa os Arcos de Expansão englobados pelo Eixo de Desenvolvimento.
	 */
	@OneToMany(mappedBy = "eixoDesenvolvimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<EixoArco> eixoArcos = new ArrayList<EixoArco>();
	
	/**
	 * 
	 */
	public List<EixoArco> getEixoArcos() {
		return eixoArcos;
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
		