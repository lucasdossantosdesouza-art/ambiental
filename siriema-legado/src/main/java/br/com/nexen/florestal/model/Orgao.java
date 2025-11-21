package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Orgao.
 * </p>
 * <p>
 * Project: CFLORESTAL - Sistema de Controle Florestal. SEMARH - Sistema de
 * Controle Florestal.
 * </p>
 * <p>
 * Description: .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Danilo Mota, Ronaldo Florence, Weber Souza
 * @version 1.0
 * @see DocumentoProducao
 * @see DocumentoReposicao
 */
@Entity
@Table(name = "f_Orgao")
public class Orgao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6827088241952197140L;

	/**
	 * .
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkOrgao;

	/**
	 * .
	 */
	@Column(length=250)
	private String nome;

	/**
	 * Retorna o valor do pkOrgao.
	 * 
	 * @return Integer
	 */
	public Integer getPkOrgao() {
		return this.pkOrgao;
	}

	/**
	 * Define o valor do atributo pkOrgao.
	 * 
	 * @param pkOrgao
	 *            Integer
	 */
	public void setPkOrgao(Integer pkOrgao) {
		this.pkOrgao = pkOrgao;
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
	 * Retorna o resultado da coleção de DocumentoProducao.
	 * 
	 * @return Integer
	 */
	public Iterator<DocumentoProducao> getDocumentoProducoes() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("orgao.pkOrgao", this.pkOrgao);
		return QueryUtil.findAll(DocumentoProducao.class, criteria).listIterator();
	}

	/**
	 * Retorna o resultado da coleção de DocumentoReposicao.
	 * 
	 * @return Integer
	 */
	public Iterator<DocumentoReposicao> getDocumentoReposicoes() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("orgao.pkOrgao", this.pkOrgao);
		return QueryUtil.findAll(DocumentoReposicao.class, criteria).listIterator();
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkOrgao = [" + this.pkOrgao + "], nome = [" + this.nome + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Orgao> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Orgao.class, order).listIterator();
	}

	public static PageIterator<Orgao> findAll(Filter filter) {
		return new PageIterator<Orgao>(Orgao.class, filter);
	}

	
	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Orgao
	 */
	public static Orgao findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Orgao.class, pk);
	}

}
