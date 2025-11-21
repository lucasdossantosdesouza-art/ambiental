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

import org.jfree.util.Log;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade EmpreendimentoImovel.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a relação entre um empreendimento e um
 * imóvel. .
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
 * @see Empreendimento
 * @see PapelEmpreendimentoImovel
 * @see Imovel
 */

@Entity
@Table(name = "f_EmpreendimentoImovel")
@NamedQueries({ @NamedQuery(name = "EmpreendimentoImovel.findByEmpreendimento", query = "select obj from EmpreendimentoImovel obj"
		+ " where obj.empreendimento.pkEmpreendimento = :pkEmpreendimento") })
public class EmpreendimentoImovel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7203367370476534592L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkEmpreendimentoImovel;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Empreendimento.class)
	@JoinColumn(name = "fkEmpreendimento")
	private Empreendimento empreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = PapelEmpreendimentoImovel.class)
	@JoinColumn(name = "fkPapelEmpreendimentoImovel")
	private PapelEmpreendimentoImovel papelEmpreendimentoImovel;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Imovel.class)
	@JoinColumn(name = "fkImovel")
	private Imovel imovel;

	/**
	 * Retorna o valor do pkEmpreendimentoImovel.
	 * 
	 * @return Integer
	 */
	public Integer getPkEmpreendimentoImovel() {
		return this.pkEmpreendimentoImovel;
	}

	/**
	 * Define o valor do atributo pkEmpreendimentoImovel.
	 * 
	 * @param pkEmpreendimentoImovel
	 *            Integer
	 */
	public void setPkEmpreendimentoImovel(Integer pkEmpreendimentoImovel) {
		this.pkEmpreendimentoImovel = pkEmpreendimentoImovel;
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
	 * Define o valor do atributo/objeto papelEmpreendimentoImovel.
	 * 
	 * @param papelEmpreendimentoImovel
	 *            PapelEmpreendimentoImovel
	 */
	public void setPapelEmpreendimentoImovel(PapelEmpreendimentoImovel papelEmpreendimentoImovel) {
		this.papelEmpreendimentoImovel = papelEmpreendimentoImovel;
	}

	/**
	 * Retorna o valor do objeto papelEmpreendimentoImovel.
	 * 
	 * @return PapelEmpreendimentoImovel
	 */
	public PapelEmpreendimentoImovel getPapelEmpreendimentoImovel() {
		return this.papelEmpreendimentoImovel;
	}

	/**
	 * Define o valor do atributo/objeto imovel.
	 * 
	 * @param imovel
	 *            Imovel
	 */
	public void setImovel(Imovel imovel) {
		this.imovel = imovel;
	}

	/**
	 * Retorna o valor do objeto imovel.
	 * 
	 * @return Imovel
	 */
	public Imovel getImovel() {
		return this.imovel;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkEmpreendimentoImovel = [" + this.pkEmpreendimentoImovel + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<EmpreendimentoImovel> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(EmpreendimentoImovel.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return EmpreendimentoImovel
	 */
	public static EmpreendimentoImovel findByPrimaryKey(Integer pk) {
		return QueryUtil.find(EmpreendimentoImovel.class, pk);
	}

	public static PageIterator<EmpreendimentoImovel> findAll(Filter filter) {
		return new PageIterator<EmpreendimentoImovel>(EmpreendimentoImovel.class, filter);
	}

	/**
	 * Busca todos por pkEmpreendimento
	 * 
	 * @author jkuhnen
	 * @param pkEmpreendimento
	 * @return
	 */
	public static List<EmpreendimentoImovel> findByEmpreendimento(Integer pkEmpreendimento) {
		Map<String, Object> p = new HashMap<String, Object>();
		p.put("pkEmpreendimento", pkEmpreendimento);
		List<EmpreendimentoImovel> lista = QueryUtil.getResultListFromNamedQuery(
				"EmpreendimentoImovel.findByEmpreendimento", p);
		return lista;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param filter
	 *            Filter Identificador do objeto.
	 * @return EmpreendimentoImovel
	 */
	public static List<EmpreendimentoImovel> findByEmpreendimento(Filter filter) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		Map<String, Object> p = new HashMap<String, Object>();
		if (parametros != null && parametros.get("pkEmpreendimento") != null) {
			p.put("pkEmpreendimento", parametros.get("pkEmpreendimento").getValue());
			return QueryUtil.getResultListFromNamedQuery(
					"EmpreendimentoImovel.findByEmpreendimento", p);
		} else {
			Log.error("[EMPREENDIMENTO IMOVEL] Chave primária do Empreendimento esperado.");
			return null;
		}
	}
}