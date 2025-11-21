package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa outras informações, geradas em uma Aproximação, que são relevantes ao ZEE.
 */
@Entity
@Table(name = "f_InformacaoComplementar")
@NamedQueries({
	@NamedQuery(name = "InformacaoComplementar.getOrderedList", query = "SELECT informacao FROM InformacaoComplementar informacao ORDER BY informacao.aproximacao.numero ASC, informacao.nome ASC"),
	@NamedQuery(name = "InformacaoComplementar.findAllByAproximacao", query = "SELECT a FROM InformacaoComplementar a WHERE a.aproximacao = :aproximacao ORDER BY a.nome ASC"),
	@NamedQuery(name = "InformacaoComplementar.findAllByNomeAndAproximacao", query = "SELECT a FROM InformacaoComplementar a WHERE a.aproximacao = :aproximacao AND a.nome = :nome ORDER BY a.aproximacao.numero ASC, a.nome ASC")

})
public class InformacaoComplementar extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Sigla da Informação Complementar.
	 */
	private String sigla;
		
	/**
	 * Nome da Informação Complementar.
	 */
	private String nome;
		
	/**
	 * Descrição da Informação Complementar.
	 */
	private String descricao;
		
	/**
	 * Arquivo shape da Informação Complementar com extensão .dbf.
	 */
	private String shapeFileDBF;
		
	/**
	 * Arquivo shape da Informação Complementar com extensão .shp.
	 */
	private String shapeFileSHP;
		
	/**
	 * Arquivo shape da Informação Complementar com extensão .shx.
	 */
	private String shapeFileSHX;
		
		
	/**
	 * Identifica em qual Aproximação a Informação Complementar foi definida.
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