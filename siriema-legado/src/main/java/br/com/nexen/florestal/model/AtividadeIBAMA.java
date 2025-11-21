package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade AtividadeIBAMA.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma atividade potencialmente poluidora
 * cadastrada no CTF do IBAMA. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Gabriela
 * @version 1.0
 * @see AtividadeAtividadeIBAMA
 */
@Entity
@Table(name = "f_AtividadeIBAMA")
@NamedQuery(name = "getAtividadePotencialmentePoluidoraFromAtividadeIBAMA", query = "Select aai "
		+ "From AtividadeAtividadeIBAMA aai "
		+ " Where aai.atividadeIBAMA.pkAtividadeIBAMA = :pkAtividadeIBAMA")
public class AtividadeIBAMA implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3621511595149990503L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkAtividadeIBAMA;

	/**
	 * Codigo da categoria.
	 */
	@Column(name="cod_app_categoria")
	private Integer codigoCategoria;

	/**
	 * Codigo do detalhe.
	 */
	@Column(name="cod_app_detalhe")
	private Integer codigoDetalhe;

	/**
	 * Descricao do detalhe..
	 */
	@Lob
	@Basic(fetch=FetchType.EAGER)
	@Column(name="des_app_detalhe")
	private String descricaoDetalhe;

	/**
	 * Codigo do grau de poluição.
	 */
	@Column(name="cod_app_grau_poluicao", length = 1)
	private String codigoGrauPoluicao;

	/**
	 * Descricao do detalhe..
	 */
	@Lob
	@Basic(fetch=FetchType.EAGER)
	@Column(name="des_app_grau_poluicao")
	private String descricaoGrauPoluicao;

	/**
	 * .
	 */
	@Column(name="paga_tcfa", length = 1)
	private String pagaTCFA;

	/**
	 * Retorna o valor do pkAtividadeIBAMA.
	 * 
	 * @return Integer
	 */
	public Integer getpkAtividadeIBAMA() {
		return this.pkAtividadeIBAMA;
	}

	/**
	 * Define o valor do atributo pkAtividadeIBAMA.
	 * 
	 * @param pkAtividadeIbama
	 *            Integer
	 */
	public void setPkAtividadeIbama(Integer pkAtividadeIBAMA) {
		this.pkAtividadeIBAMA = pkAtividadeIBAMA;
	}

	/**
	 * Retorna o valor do codigoCategoria.
	 * 
	 * @return Integer
	 */
	public Integer getCodigoCategoria() {
		return this.codigoCategoria;
	}

	/**
	 * Define o valor do atributo codigoCategoria.
	 * 
	 * @param codigoCategoria
	 *            Integer
	 */
	public void setCodigoCategoria(Integer codigoCategoria) {
		this.codigoCategoria = codigoCategoria;
	}

	/**
	 * Retorna o valor do codigoDetalhe.
	 * 
	 * @return Integer
	 */
	public Integer getCodigoDetalhe() {
		return this.codigoDetalhe;
	}

	/**
	 * Define o valor do atributo codigoDetalhe.
	 * 
	 * @param codigoDetalhe
	 *            Integer
	 */
	public void setCodigoDetalhe(Integer codigoDetalhe) {
		this.codigoDetalhe = codigoDetalhe;
	}

	/**
	 * Retorna o valor do descricaoDetalhe.
	 * 
	 * @return String
	 */
	public String getDescricaoDetalhe() {
		return this.descricaoDetalhe;
	}

	/**
	 * Define o valor do atributo descricaoDetalhe.
	 * 
	 * @param descricaoDetalhe
	 *            String
	 */
	public void setDescricaoDetalhe(String descricaoDetalhe) {
		this.descricaoDetalhe = descricaoDetalhe;
	}

	/**
	 * Retorna o valor do codigoGrauPoluicao.
	 * 
	 * @return String
	 */
	public String getCodigoGrauPoluicao() {
		return this.codigoGrauPoluicao;
	}

	/**
	 * Define o valor do atributo codigoGrauPoluicao.
	 * 
	 * @param codigoGrauPoluicao
	 *            String
	 */
	public void setCodigoGrauPoluicao(String codigoGrauPoluicao) {
		this.codigoGrauPoluicao = codigoGrauPoluicao;
	}

	/**
	 * Retorna o valor do descricaoGrauPoluicao.
	 * 
	 * @return String
	 */
	public String getDescricaoGrauPoluicao() {
		return this.descricaoGrauPoluicao;
	}

	/**
	 * Define o valor do atributo descricaoGrauPoluicao.
	 * 
	 * @param descricaoGrauPoluicao
	 *            String
	 */
	public void setDescricaoGrauPoluicao(String descricaoGrauPoluicao) {
		this.descricaoGrauPoluicao = descricaoGrauPoluicao;
	}

	/**
	 * Retorna o valor do pagaTCFA.
	 * 
	 * @return String
	 */
	public String getPagaTCFA() {
		return this.pagaTCFA;
	}

	/**
	 * Define o valor do atributo pagaTCFA.
	 * 
	 * @param pagaTCFA
	 *            String
	 */
	public void setPagaTCFA(String pagaTCFA) {
		this.pagaTCFA = pagaTCFA;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkAtividadeIBAMA = [" + this.pkAtividadeIBAMA
				+ "], codigoCategoria = [" + this.codigoCategoria
				+ "], codigoDetalhe = [" + this.codigoDetalhe
				+ "], descricaoDetalhe = [" + this.descricaoDetalhe
				+ "], codigoGrauPoluicao = [" + this.codigoGrauPoluicao
				+ "], descricaoGrauPoluicao = [" + this.descricaoGrauPoluicao
				+ "], pagaTCFA = [" + this.pagaTCFA + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AtividadeIBAMA> findAll() {
		return QueryUtil.findAll(AtividadeIBAMA.class, "pkAtividadeIBAMA")
				.listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AtividadeIBAMA
	 */
	public static AtividadeIBAMA findByPrimaryKey(Integer pk) {
		return QueryUtil.find(AtividadeIBAMA.class, pk);
	}

	/**
	 * Recupera o objeto AtividadeIBAMA correspondente a partir do código da
	 * categoria e código do detalhe.
	 * 
	 * @param codigoCategoria
	 *            Integer
	 * @param codigoDetalhe
	 *            Integer
	 * @return AtividadeIBAMA
	 */
	public static AtividadeIBAMA findByCodigoCategoriaCodigoDetalhe(
			Integer codigoCategoria, Integer codigoDetalhe) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("codigoCategoria", codigoCategoria);
		map.put("codigoDetalhe", codigoDetalhe);
		return QueryUtil.<AtividadeIBAMA> getSingleResultFromNamedQuery(
				"findAtividadeIBAMAByCodigoCategoriaAndCodigoDetalhe", map);
	}

	/**
	 * Recupera o objeto AtividadePotencialmentePoluidora do ÓRGÃO AMBIENTAL
	 * correspondente à atividade potencialmente poluidora do IBAMA
	 * 
	 * @return AtividadePotencialmentePoluidora
	 */
	public AtividadePotencialmentePoluidora getAtividadePotencialmentePoluidora() {

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkAtividadeIBAMA", this.pkAtividadeIBAMA);
		AtividadeAtividadeIBAMA atividadeAtividadeIBAMA = QueryUtil
				.<AtividadeAtividadeIBAMA> getSingleResultFromNamedQuery(
						"findAtividadeIBAMAByCodigoCategoriaAndCodigoDetalhe",
						map);
		if (atividadeAtividadeIBAMA == null) {
			return null;
		}

		return atividadeAtividadeIBAMA.getAtividadePotencialmentePoluidora();
	}

	/**
	 * Recupera o objeto AtividadePotencialmentePoluidora do ÓRGÃO AMBIENTAL
	 * correspondente à atividade potencialmente poluidora do IBAMA
	 * 
	 * @return AtividadePotencialmentePoluidora
	 */
	public AtividadePotencialmentePoluidora getAtividadePotencialmentePoluidora(
			EntityManager em) {

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkAtividadeIBAMA", this.pkAtividadeIBAMA);
		AtividadeAtividadeIBAMA atividadeAtividadeIBAMA = QueryUtil
				.<AtividadeAtividadeIBAMA> getSingleResultFromNamedQuery(
						"findAtividadeIBAMAByCodigoCategoriaAndCodigoDetalhe",
						map, em);
		if (atividadeAtividadeIBAMA == null) {
			return null;
		}

		return atividadeAtividadeIBAMA.getAtividadePotencialmentePoluidora();
	}

	public static PageIterator<AtividadeIBAMA> findAll(Filter filter) {
		return new PageIterator<AtividadeIBAMA>(AtividadeIBAMA.class, filter);
	}
}
