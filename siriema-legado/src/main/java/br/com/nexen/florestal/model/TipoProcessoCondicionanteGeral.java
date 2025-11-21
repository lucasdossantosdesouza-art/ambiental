package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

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

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TipoProcessoCondicionanteGeral.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a relação entre uma condicionante geral
 * e um tipo de processo. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Ronaldo Florence
 * @version 1.0
 * @see CondicionanteGeral
 * @see TipoProcesso
 */

@Entity
@Table(name = "f_tipoprocessocondicionantegeral")
@NamedQueries({
		@NamedQuery(name = "findTipoProcessoCondicionanteGeralByTipoProcesso", query = "Select tpcg From TipoProcessoCondicionanteGeral tpcg "
				+ " Where tpcg.tipoProcesso.pkTipoProcesso = :pkTipoProcesso"), })

public class TipoProcessoCondicionanteGeral {

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkTipoProcessoCondicionanteGeral;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = CondicionanteGeral.class)
	@JoinColumn(name = "fkcondicionanteGeral")
	private CondicionanteGeral condicionanteGeral;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoProcesso.class)
	@JoinColumn(name = "fktipoProcesso")
	private TipoProcesso tipoProcesso;

	/**
	 * Retorna o valor do pkTipoProcessoCondicionanteGeral.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoProcessoCondicionanteGeral() {
		return this.pkTipoProcessoCondicionanteGeral;
	}

	/**
	 * Define o valor do atributo pkTipoProcessoCondicionanteGeral.
	 * 
	 * @param pkTipoProcessoCondicionanteGeral
	 *            Integer
	 */
	public void setPkTipoProcessoCondicionanteGeral(
			Integer pkTipoProcessoCondicionanteGeral) {
		this.pkTipoProcessoCondicionanteGeral = pkTipoProcessoCondicionanteGeral;
	}

	/**
	 * Define o valor do atributo/objeto codicionanteGeral.
	 * 
	 * @param codicionanteGeral
	 *            CondicionanteGeral
	 */
	public void setCondicionanteGeral(CondicionanteGeral condicionanteGeral) {
		this.condicionanteGeral = condicionanteGeral;
	}

	/**
	 * Retorna o valor do objeto codicionanteGeral.
	 * 
	 * @return CondicionanteGeral
	 */
	public CondicionanteGeral getCondicionanteGeral() {
		return this.condicionanteGeral;
	}

	/**
	 * Define o valor do atributo/objeto tipoProcesso.
	 * 
	 * @param tipoProcesso
	 *            TipoProcesso
	 */
	public void setTipoProcesso(TipoProcesso tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}

	/**
	 * Retorna o valor do objeto tipoProcesso.
	 * 
	 * @return TipoProcesso
	 */
	public TipoProcesso getTipoProcesso() {
		return this.tipoProcesso;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTipoProcessoCondicionanteGeral = ["
				+ this.pkTipoProcessoCondicionanteGeral + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoProcessoCondicionanteGeral> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(TipoProcessoCondicionanteGeral.class, order)
				.listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<TipoProcessoCondicionanteGeral> findAll(Filter filter) {
		return new PageIterator<TipoProcessoCondicionanteGeral>(
				TipoProcessoCondicionanteGeral.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoProcessoCondicionanteGeral
	 */
	public static TipoProcessoCondicionanteGeral findByPrimaryKey(Integer pk) {
		return QueryUtil.find(TipoProcessoCondicionanteGeral.class, pk);
	}

	/**
	 * Método para recuperar as condicionantes gerais pelo TipoProcesso
	 * 
	 * @param pkTipoProcesso
	 * @return List<TipoProcessoCondicionanteGeral>
	 */
	public static List<TipoProcessoCondicionanteGeral> findByTipoProcesso(Integer pkTipoProcesso) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("pkTipoProcesso", pkTipoProcesso);
		return QueryUtil.getResultListFromNamedQuery("findTipoProcessoCondicionanteGeralByTipoProcesso",
				parametros);

	}

	
}
