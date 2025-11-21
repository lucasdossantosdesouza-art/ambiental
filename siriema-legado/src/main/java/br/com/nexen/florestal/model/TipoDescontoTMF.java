package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Tipo de Desconto do TMF.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa os Tipos de Desconto.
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
 * 
 */

@Entity
@Table(name = "f_TipoDescontoTMF")
@NamedQueries( {

		@NamedQuery(name = "findAllTipoDescontoByHabilitado", query = "Select td From TipoDescontoTMF td Where td.habilitado = :habilitado"
				+ " Order By td.nome"),

		@NamedQuery(name = "findTipoDescontoTMFByNome", query = "select obj from TipoDescontoTMF obj where obj.nome = :nome"
				+ " Order By obj.nome")

})
public class TipoDescontoTMF implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4961002582129721267L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkTipoDescontoTMF;

	/**
	 * Nome do tipo de desconto
	 */
	private String nome;

	/**
	 * Percentual do desconto
	 */
	private Double percentual;

	/**
	 * Representa se o registro já foi inserido ou não. É utilizado nos casos em
	 * que o cadastro é feito em duas etapas.
	 */
	private Integer habilitado;

	/**
	 * Representa o active em que o registro foi cadastrado mas ainda não foi
	 * inserida a segunda etapa obrigatória.
	 */
	public static final int HABILITADO = 1;

	/**
	 * Representa o active em que o registro já foi cadastrado por completo.
	 */
	public static final int DESABILITADO = 0;

	/**
	 * Retorna a pk do objeto
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoDescontoTMF() {
		return pkTipoDescontoTMF;
	}

	/**
	 * Define o valor da pk
	 * 
	 * @param pkTipoDesconto
	 */
	public void setPkTipoDescontoTMF(Integer pkTipoDescontoTMF) {
		this.pkTipoDescontoTMF = pkTipoDescontoTMF;
	}

	/**
	 * Retorna o percentual do desconto
	 * 
	 * @return Double
	 */
	public Double getPercentual() {
		return percentual;
	}

	/**
	 * Define o valor percentual do desconto
	 * 
	 * @param percentual
	 */
	public void setPercentual(Double percentual) {
		this.percentual = percentual;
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
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkTipoDescontoTMF = [" + this.pkTipoDescontoTMF + "], nome = [" + this.nome
				+ "], percentual = [" + this.percentual + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoDescontoTMF> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(TipoDescontoTMF.class, order).listIterator();
	}

	public static PageIterator<TipoDescontoTMF> findAll(Filter filter) {
		return new PageIterator<TipoDescontoTMF>(TipoDescontoTMF.class, filter);
	}

	/**
	 * Retorna todos os objetos habilitados desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoDescontoTMF> findAllHabilitados() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("habilitado", 1);

		return QueryUtil.<TipoDescontoTMF> getResultListFromNamedQuery(
				"findAllTipoDescontoTMFByHabilitado", criteria).listIterator();
	}

	public static PageIterator<TipoDescontoTMF> findAllHabilitados(Filter filter) {
		Map<String, FilterCriteria> parameters = filter.getParameters();

		String qry = "Select td From TipoDescontoTMF td Where td.habilitado = 1";

		FilterCriteria filterFkCaf = parameters.get("fkCaf");
		FilterCriteria filterAno = parameters.get("anoReferencia");
		Integer fkCaf;
		Integer anoReferencia;
		if (filterFkCaf != null && filterAno != null) {
			fkCaf = (Integer) filterFkCaf.getValue();
			anoReferencia = (Integer) filterAno.getValue();
			if (fkCaf != null && anoReferencia != null) {

				qry = qry
						+ " And td.pkTipoDescontoTMF not in ("
						+ " Select d.tipoDescontoTMF.pkTipoDescontoTMF From DescontoSolicitadoTMF d "
						+ " Where d.caf.pkCaf = :fkCaf" + " And d.anoReferencia = :anoReferencia"
						+ ")";
			}
		}
		return new PageIterator<TipoDescontoTMF>(TipoDescontoTMF.class, filter, qry, "td");
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoDesconto
	 */
	public static TipoDescontoTMF findByPrimaryKey(Integer pk) {
		return QueryUtil.find(TipoDescontoTMF.class, pk);
	}

	/**
	 * Retorna o objeto desta classe pelo nome.
	 * 
	 * @param String
	 *            nome
	 * 
	 * @return TipoDescontoTMF
	 */
	public static TipoDescontoTMF findTipoDescontoTMFByNome(String nome) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		return QueryUtil.getSingleResultFromNamedQuery("findTipoDescontoTMFByNome", map);
	}

	/**
	 * Retorna o valor do objeto habilitado.
	 * 
	 * @return Integer
	 */
	public Integer getHabilitado() {
		return habilitado;
	}

	/**
	 * Define o valor do atributo habilitado.
	 * 
	 * @param Integer
	 *            habilitado
	 */
	public void setHabilitado(Integer habilitado) {
		this.habilitado = habilitado;
	}

	public String getStringHabilitado() {
		if (this.habilitado == HABILITADO) {
			return "HABILITADO";
		} else {
			return "DESABILITADO";
		}
	}

	public Integer getStatusContrario() {
		if (this.habilitado.intValue() == HABILITADO)
			return new Integer(DESABILITADO);
		else
			return new Integer(HABILITADO);
	}
}
