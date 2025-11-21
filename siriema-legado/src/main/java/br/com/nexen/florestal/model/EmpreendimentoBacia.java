package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.apache.log4j.Logger;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade EmpreendimentoBacia.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre empreendimento e bacia
 * .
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
 * @see Bacia
 * @see Empreendimento
 */

@Entity
@Table(name = "f_EmpreendimentoBacia")
@NamedQueries({ @NamedQuery(name = "EmpreendimentoBacia.findByEmpreendimento", query = "select obj from EmpreendimentoBacia obj"
		+ " where obj.empreendimento.pkEmpreendimento = :pkEmpreendimento order by obj.bacia.nome") })
public class EmpreendimentoBacia implements Serializable {

	private static final Logger logger = Logger.getLogger(EmpreendimentoBacia.class);
	/**
	 * 
	 */
	private static final long serialVersionUID = -2557925432633430594L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkEmpreendimentoBacia;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Bacia.class)
	@JoinColumn(name = "fkBacia")
	private Bacia bacia;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Empreendimento.class)
	@JoinColumn(name = "fkEmpreendimento")
	private Empreendimento empreendimento;

	/**
	 * Retorna o valor do pkEmpreendimentoBacia.
	 * 
	 * @return Integer
	 */
	public Integer getPkEmpreendimentoBacia() {
		return this.pkEmpreendimentoBacia;
	}

	/**
	 * Define o valor do atributo pkEmpreendimentoBacia.
	 * 
	 * @param pkEmpreendimentoBacia
	 *            Integer
	 */
	public void setPkEmpreendimentoBacia(Integer pkEmpreendimentoBacia) {
		this.pkEmpreendimentoBacia = pkEmpreendimentoBacia;
	}

	/**
	 * Define o valor do atributo/objeto bacia.
	 * 
	 * @param bacia
	 *            Bacia
	 */
	public void setBacia(Bacia bacia) {
		this.bacia = bacia;
	}

	/**
	 * Retorna o valor do objeto bacia.
	 * 
	 * @return Bacia
	 */
	public Bacia getBacia() {
		return this.bacia;
	}

	/**
	 * Define o valor do atributo/objeto empreendimento.
	 * 
	 * @param empreendimento
	 *            Empreendimento
	 */
	public void setEmpreendimento(Empreendimento empreendimento) {
		this.empreendimento = empreendimento;
	}

	/**
	 * Retorna o valor do objeto empreendimento.
	 * 
	 * @return Empreendimento
	 */
	public Empreendimento getEmpreendimento() {
		return this.empreendimento;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkEmpreendimentoBacia = [" + this.pkEmpreendimentoBacia + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<EmpreendimentoBacia> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(EmpreendimentoBacia.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return EmpreendimentoBacia
	 */
	public static EmpreendimentoBacia findByPrimaryKey(Integer pk) {
		return QueryUtil.find(EmpreendimentoBacia.class, pk);
	}

	public static PageIterator<EmpreendimentoBacia> findAll(Filter filter) {
		return new PageIterator<EmpreendimentoBacia>(EmpreendimentoBacia.class, filter);
	}

	/**
	 * Busca todos por pkEmpreendimento
	 * 
	 * @author jkuhnen
	 * @param pkEmpreendimento
	 * @return
	 */
	public static List<EmpreendimentoBacia> findByEmpreendimento(Integer pkEmpreendimento) {
		Map<String, Object> p = new HashMap<String, Object>();
		p.put("pkEmpreendimento", pkEmpreendimento);
		List<EmpreendimentoBacia> lista = QueryUtil.getResultListFromNamedQuery(
				"EmpreendimentoBacia.findByEmpreendimento", p);
		return lista;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param filter
	 *            Filter Identificador do objeto.
	 * @return EmpreendimentoBacia
	 */
	public static List<EmpreendimentoBacia> findByEmpreendimento(Filter filter) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		Map<String, Object> p = new HashMap<String, Object>();
		if (parametros != null && parametros.get("pkEmpreendimento") != null) {
			p.put("pkEmpreendimento", parametros.get("pkEmpreendimento").getValue());
			return QueryUtil.getResultListFromNamedQuery(
					"EmpreendimentoBacia.findByEmpreendimento", p);
		} else {
			logger.error("[EMPREENDIMENTO BACIA] Chave primária do Empreendimento esperado.");
			return null;
		}
	}
}
