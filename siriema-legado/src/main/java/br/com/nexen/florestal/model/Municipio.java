package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;
import br.com.nordestefomento.jrimum.domkee.comum.pessoa.endereco.Endereco;

/**
 * <p>
 * Title: Model de representação da entidade Municipio.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um Município de um determinado Estado. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Marcela Lima
 * @version 1.0
 * @see Endereco
 * @see Estado
 */

@Entity
@Table(name = "f_Municipio")
@javax.persistence.NamedQueries( {
	@NamedQuery(name="findMunicipioByNome", query="Select m From Municipio m Where m.nome like concat('%',concat(:nome,'%'))"),
	@NamedQuery(name="findMunicipioByEstado", query="select obj From Municipio obj Where obj.estado.pkEstado = :pkEstado"),
	@NamedQuery(name="findMunicipioByEstadoAjax", query="select obj From Municipio obj Where obj.estado.pkEstado = :pkEstado") })

public class Municipio implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4818132816685511469L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkMunicipio;

	/**
	 * Nome do município..
	 */
	private String nome;
	
	/**
	 * Tamanho do Módulo Fiscal (ha)
	 */
	private Double tamanhoModuloFiscal;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Estado.class)
	@JoinColumn(name = "fkEstado")
	private Estado estado;

	private Boolean ativo = true;
	
	public Municipio(){
		
	}
	
	public Municipio(Integer pkMunicipio, String nome){
		this.setPkMunicipio(pkMunicipio);
		this.setNome(nome);
	}

	/**
	 * Retorna o valor do pkMunicipio.
	 * 
	 * @return Integer
	 */
	public Integer getPkMunicipio() {
		return this.pkMunicipio;
	}

	/**
	 * Define o valor do atributo pkMunicipio.
	 * 
	 * @param pkMunicipio
	 *            Integer
	 */
	public void setPkMunicipio(Integer pkMunicipio) {
		this.pkMunicipio = pkMunicipio;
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
	 * Define o valor do atributo/objeto estado.
	 * 
	 * @param estado
	 *            Estado
	 */
	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	/**
	 * Retorna o valor do objeto estado.
	 * 
	 * @return Estado
	 */
	public Estado getEstado() {
		return this.estado;
	}
	
	/**
	 * Retorna o nome do município concatenado com o uf do estado 
	 * @return String
	 */
	public String getNomeCompleto() {
		return this.getNome() + " - " + this.estado.getUf();
	}

	/**
	 * Retorna o nome do estado
	 * @return String
	 */
	public String getNomeEstado() {
		return this.estado.getNome();
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkMunicipio = [" + this.pkMunicipio + "], nome = [" + this.nome
				+ "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Municipio> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Municipio.class, order).listIterator();
	}

	public static PageIterator<Municipio> findAll(Filter filter) {
		return new PageIterator<Municipio>(Municipio.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Municipio
	 */
	public static Municipio findByPrimaryKey(Integer pk) {
		return (Municipio) QueryUtil.find(Municipio.class, pk);
	}
	
	public static Municipio findByPrimaryKey(Integer pk, EntityManager em) {
		return (Municipio) QueryUtil.find(Municipio.class, pk, em);
	}
	public static Municipio findByNome(String nome){
		Map<String, Object> map = new HashMap<String,Object>();
		map.put("nome", nome);
		return QueryUtil.getSingleResult("findMunicipioByNome", map);
		
	}
	
	public static List<Municipio> findByEstado(Integer pkEstado){
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pkEstado", pkEstado);
		return QueryUtil.getResultListFromNamedQuery("findMunicipioByEstado", criteria);
		
	}
	
	/**
	 * Método otimizado para consultas ajax
	 * @param pkEstado
	 * @return
	 */
	public static List<Municipio> findByEstadoAjax(Integer pkEstado){
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pkEstado", pkEstado);
		return QueryUtil.getResultListFromNamedQuery("findMunicipioByEstadoAjax", criteria);
		
	}

	public Double getTamanhoModuloFiscal() {
		return tamanhoModuloFiscal;
	}

	public void setTamanhoModuloFiscal(Double tamanhoModuloFiscal) {
		this.tamanhoModuloFiscal = tamanhoModuloFiscal;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}
}
