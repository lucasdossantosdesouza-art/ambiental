package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade UnidadeConservacao.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma unidade de conservacao .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia
 * @version 1.0
 * @see EmpreendimentoUnidadeConservacao
 * @see Municipio
 */

@Entity
@Table(name = "f_UnidadeConservacao")
@NamedQuery(name = "findUnidadeConservacaoByTheGeom", query = "Select u From UnidadeConservacao u " + " Where u.the_geom = :the_geom")
public class UnidadeConservacao implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7267579879814166026L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkUnidadeConservacao;

	/**
	 * Nome da unidade de conservação..
	 */
	private String nome;

	/**
	 * Descrição da unidade de conservação.
	 */
	private String descricao;

	/**
	 * Âmbito da Unidade de Conservação.
	 */
	private Integer ambito;

	/**
	 * Âmbito Municipal
	 */
	public static final int MUNICIPAL = 0;

	/**
	 * Âmbito Estadual
	 */
	public static final int ESTADUAL = 1;

	/**
	 * Âmbito Federal
	 */
	public static final int FEDERAL = 2;

	/**
	 * Indica se a Unidade de Conservação é uma Terra Indígena
	 */
	private Integer terraIndigena;

	/**
	 * .
	 */
	public static final int SIM = 1;

	/**
	 * .
	 */
	public static final int NAO = 0;

	/**
	 * Indica a situação da Terra Indígena
	 */
	private Integer situacaoTI;

	/**
	 * Tipo de situação de TI
	 */
	public static final int AIDENTIFICAR = 0;

	/**
	 * Tipo de situação de TI
	 */
	public static final int IDENTIFICADA = 1;

	/**
	 * Tipo de situação de TI
	 */
	public static final int DECLARADA = 2;

	/**
	 * Tipo de situação de TI
	 */
	public static final int DELIMITADA = 3;

	/**
	 * Tipo de situação de TI
	 */
	public static final int HOMOLOGADA = 4;

	/**
	 * Tipo de situação de TI
	 */
	public static final int REGISTRADA = 5;

	/**
	 * Tipo de situação de TI
	 */
	public static final int RESERVADOMINIAIS = 6;

	/**
	 * Define se o objeto está ativo ou inativo. A exclusão deste objeto é
	 * lógica.
	 */
	private Integer active;

	/**
	 * Grupo da Unidade de Conservação.
	 */
	private Integer grupo;

	/**
	 * Tipo de Grupo
	 */
	private static final int PROTECAO_INTEGRAL = 0;

	/**
	 * Tipo de Grupo
	 */
	private static final int USO_SUSTENTAVEL = 1;

	/**
	 * Órgão Gestor da Unidade de Conservação..
	 */
	private String orgao;

	/**
	 * ShapeFile da Unidade de Converção..
	 */
	private String shapeFileSHP;

	private String shapeFileDBF;

	private String shapeFileSHX;

	@Column(length = 8000)
	private String the_geom;

	private String area;

	@ManyToOne(targetEntity = TipoUnidadeConservacao.class)
	@JoinColumn(name = "fkTipoUnidadeConservacao")
	private TipoUnidadeConservacao tipoUnidadeConservacao;
	
	public enum DominioUnidadeConservacao {
		PUBLICO, PRIVADO;
	}
	/**
	 * 
	 */
	@Column(name = "dominioUnidadeConservacao_id")
	@Enumerated(EnumType.ORDINAL)
	private DominioUnidadeConservacao dominioUnidadeConservacao;
	/**
	 * Retorna o valor do pkUnidadeConservacao.
	 * 
	 * @return Integer
	 */
	public Integer getPkUnidadeConservacao() {
		return this.pkUnidadeConservacao;
	}

	/**
	 * Define o valor do atributo pkUnidadeConservacao.
	 * 
	 * @param pkUnidadeConservacao
	 *            Integer
	 */
	public void setPkUnidadeConservacao(Integer pkUnidadeConservacao) {
		this.pkUnidadeConservacao = pkUnidadeConservacao;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            String
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do descricao.
	 * 
	 * @return String
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * Define o valor do atributo descricao.
	 * 
	 * @param descricao
	 *            String
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	/**
	 * Retorna o valor do orgao.
	 * 
	 * @return String
	 */
	public String getOrgao() {
		return this.orgao;
	}

	/**
	 * Define o valor do atributo orgao.
	 * 
	 * @param orgao
	 *            String
	 */
	public void setOrgao(String orgao) {
		this.orgao = orgao;
	}

	/**
	 * Retorna o valor do fkShape.
	 * 
	 * @return String
	 */
	public String getShapeFileSHP() {
		return this.shapeFileSHP;
	}

	/**
	 * Define o valor do atributo fkShape.
	 * 
	 * @param fkShape
	 *            String
	 */
	public void setShapeFileSHP(String shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	public String getGrupoString() {
		String grupo = "";
		if(this.grupo != null){
			if (this.grupo.intValue() == PROTECAO_INTEGRAL)
				grupo = "Proteção Integral";
			if (this.grupo.intValue() == USO_SUSTENTAVEL)
				grupo = "Uso Sustentável";
		}
		return grupo;
	}

	public String getAmbitoString() {
		String ambito = "";
		if(this.ambito != null) {
			if (this.ambito.intValue() == MUNICIPAL)
				ambito = "Municipal";
			if (this.ambito.intValue() == ESTADUAL)
				ambito = "Estadual";
			if (this.ambito.intValue() == FEDERAL)
				ambito = "Federal";
		}
		return ambito;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkUnidadeConservacao = [" + this.pkUnidadeConservacao + "], nome = [" + this.nome + "], descricao = [" + this.descricao + "], ambito = [" + this.getAmbitoString() + "],  grupo = ["
				+ this.getGrupoString() + "], orgao = [" + this.orgao + "], area = [" + this.area + "], terraindigera = [" + this.isTerraIndigena() + "], situacaoTI = [" + this.getNomeSitaucaoTI();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<UnidadeConservacao> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<UnidadeConservacao> findAll(UnidadeConservacao.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<UnidadeConservacao> findAll(Filter filter) {
		return new PageIterator<UnidadeConservacao>(UnidadeConservacao.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return UnidadeConservacao
	 */
	public static UnidadeConservacao findByPrimaryKey(Integer pk) {
		return QueryUtil.find(UnidadeConservacao.class, pk);
	}

	public String getThe_geom() {
		return the_geom;
	}

	public void setThe_geom(String the_geom) {
		this.the_geom = the_geom;
	}

	public static UnidadeConservacao findByTheGeom(Integer the_geom) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("the_geom", the_geom);
		return QueryUtil.getSingleResultFromNamedQuery("findUnidadeConservacaoByTheGeom", criteria);
	}

	public String getShapeFileDBF() {
		return shapeFileDBF;
	}

	public void setShapeFileDBF(String shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	public void setShapeFileSHX(String shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

	public String getShapeFileSHX() {
		return shapeFileSHX;
	}

	public TipoUnidadeConservacao getTipoUnidadeConservacao() {
		return tipoUnidadeConservacao;
	}

	public void setTipoUnidadeConservacao(TipoUnidadeConservacao tipoUnidadeConservacao) {
		this.tipoUnidadeConservacao = tipoUnidadeConservacao;
	}

	public Integer getTerraIndigena() {
		return terraIndigena;
	}

	public void setTerraIndigena(Integer terraIndigena) {
		this.terraIndigena = terraIndigena;
	}

	public Integer getSituacaoTI() {
		return situacaoTI;
	}

	public void setSituacaoTI(Integer sitaucaoTI) {
		this.situacaoTI = sitaucaoTI;
	}

	public String getNomeSitaucaoTI() {
		String nome = null;
		switch (this.situacaoTI) {
		case 0: {
			nome = "A IDENTIFICAR";
			break;
		}
		case 1: {
			nome = "IDENTIFICADA";
			break;
		}
		case 2: {
			nome = "DECLARADA";
			break;
		}
		case 3: {
			nome = "DELIMITADA";
			break;
		}
		case 4: {
			nome = "HOMOLOGADA";
			break;
		}
		case 5: {
			nome = "REGISTRADA";
			break;
		}
		case 6: {
			nome = "RESERVADA/DOMINIAIS";
			break;
		}
		}
		return nome;
	}

	public Integer getActive() {
		return active;
	}

	public void setActive(Integer active) {
		this.active = active;
	}

	public Integer getAmbito() {
		return ambito;
	}

	public void setAmbito(Integer ambito) {
		this.ambito = ambito;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public Integer getGrupo() {
		return grupo;
	}

	public void setGrupo(Integer grupo) {
		this.grupo = grupo;
	}

	public String isTerraIndigena() {
		if (this.terraIndigena == SIM) {
			return "SIM";
		} else {
			return "NÃO";
		}
	}
	
	public DominioUnidadeConservacao getDominioUnidadeConservacao() {
		return this.dominioUnidadeConservacao;
	}

	public void setDominioUnidadeConservacao(DominioUnidadeConservacao dominioUnidadeConservacao) {
		this.dominioUnidadeConservacao = dominioUnidadeConservacao;
	}
}
