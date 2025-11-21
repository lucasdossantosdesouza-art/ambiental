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

@Entity
@Table(name = "f_EmpreendimentoMunicipio")
@NamedQueries({ @NamedQuery(name = "EmpreendimentoMunicipio.findByEmpreendimento", query = "select obj from EmpreendimentoMunicipio obj"
		+ " where obj.empreendimento.pkEmpreendimento = :pkEmpreendimento order by obj.municipio.nome") })
public class EmpreendimentoMunicipio implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6570894588659910374L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkEmpreendimentoMunicipio;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Municipio.class)
	@JoinColumn(name = "fkMunicipio")
	private Municipio municipio;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Empreendimento.class)
	@JoinColumn(name = "fkEmpreendimento")
	private Empreendimento empreendimento;

	/**
	 * Retorna o valor do pkEmpreendimentoMunicipio.
	 * 
	 * @return Integer
	 */
	public Integer getPkEmpreendimentoMunicipio() {
		return this.pkEmpreendimentoMunicipio;
	}

	/**
	 * Define o valor do atributo pkEmpreendimentoMunicipio.
	 * 
	 * @param pkEmpreendimentoMunicipio
	 *            Integer
	 */
	public void setPkEmpreendimentoMunicipio(Integer pkEmpreendimentoMunicipio) {
		this.pkEmpreendimentoMunicipio = pkEmpreendimentoMunicipio;
	}

	/**
	 * Define o valor do atributo/objeto municipio.
	 * 
	 * @param municipio
	 *            Municipio
	 */
	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}

	/**
	 * Retorna o valor do objeto municipio.
	 * 
	 * @return Municipio
	 */
	public Municipio getMunicipio() {
		return this.municipio;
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
		return "pkEmpreendimentoMunicipio = [" + this.pkEmpreendimentoMunicipio + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<EmpreendimentoMunicipio> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(EmpreendimentoMunicipio.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return EmpreendimentoMunicipio
	 */
	public static EmpreendimentoMunicipio findByPrimaryKey(Integer pk) {
		return QueryUtil.find(EmpreendimentoMunicipio.class, pk);
	}

	public static PageIterator<EmpreendimentoMunicipio> findAll(Filter filter) {
		return new PageIterator<EmpreendimentoMunicipio>(EmpreendimentoMunicipio.class, filter);
	}

	/**
	 * Busca todos por pkEmpreendimento
	 * 
	 * @author jkuhnen
	 * @param pkEmpreendimento
	 * @return
	 */
	public static List<EmpreendimentoMunicipio> findByEmpreendimento(Integer pkEmpreendimento) {
		Map<String, Object> p = new HashMap<String, Object>();
		p.put("pkEmpreendimento", pkEmpreendimento);
		List<EmpreendimentoMunicipio> lista = QueryUtil.getResultListFromNamedQuery(
				"EmpreendimentoMunicipio.findByEmpreendimento", p);
		return lista;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param filter
	 *            Filter Identificador do objeto.
	 * @return EmpreendimentoMunicipio
	 */
	public static List<EmpreendimentoMunicipio> findByEmpreendimento(Filter filter) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		Map<String, Object> p = new HashMap<String, Object>();
		if (parametros != null && parametros.get("pkEmpreendimento") != null) {
			p.put("pkEmpreendimento", parametros.get("pkEmpreendimento").getValue());
			return QueryUtil.getResultListFromNamedQuery(
					"EmpreendimentoMunicipio.findByEmpreendimento", p);
		} else {
			Log.error("[EMPREENDIMENTO MUNICIPIO] Chave primária do Empreendimento esperado.");
			return null;
		}
	}
}