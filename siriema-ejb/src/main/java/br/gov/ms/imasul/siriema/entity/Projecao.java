package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.SistemaCoordenada;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a projeção utilizada pelos arquivos georeferenciados no sistema.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "Projecao.findAllBySistemaCoordenada", query = "SELECT a from Projecao a Where a.sistemaCoordenada = :sistemaCoordenada ORDER BY a.nome ASC"),
	@NamedQuery(name = "Projecao.getAllNonDeprecate", query = "SELECT a from Projecao a Where a.depreciado = false ORDER BY a.nome ASC")
})
@Table(name = "f_Projecao")
@AttributeOverride(name = "id", column = @Column(name = "pkProjecao"))
public class Projecao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome da Projeção.
	 */
	private String nome;
		
	/**
	 * Código para identificação da Projeção.
	 */
	private String codigo;
		
	/**
	 * Descrição da Projeção.
	 */
	private String descricao;
		
	/**
	 * Representação da Projeção no formato WKT padrão OGC.
	 */
	private String wkt;
	
	/**
	 * 
	 */
	private Boolean depreciado;
	
	/**
	 * Sistema de coordenadas.
	 */
	@Column(name = "sistemaCoordenada_id")
	@Enumerated(EnumType.ORDINAL)
	private SistemaCoordenada sistemaCoordenada;
	
	public Projecao() {
	}
	
	public Projecao(String codigo, String wkt) {
		this.codigo = codigo;
		this.wkt = wkt;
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
	public String getCodigo() {
		return this.codigo;
	}

	/**
	 * 
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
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
	public String getWkt() {
		return this.wkt;
	}

	/**
	 * 
	 */
	public void setWkt(String wkt) {
		this.wkt = wkt;
	}
		
	public SistemaCoordenada getSistemaCoordenada() {
		return sistemaCoordenada;
	}

	public void setSistemaCoordenada(SistemaCoordenada sistemaCoordenada) {
		this.sistemaCoordenada = sistemaCoordenada;
	}

	public Boolean getDepreciado() {
		return depreciado;
	}

	public void setDepreciado(Boolean depreciado) {
		this.depreciado = depreciado;
	}		
}
		