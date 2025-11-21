package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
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
 * Title: Model de representação da entidade Produto.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um produto florestal, ex: carvão, tora,
 * tábua, óleo, etc. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Marcela
 * @version 1.0
 * @see ProdutoUnidade
 * @see ProdutoEssencia
 * @see AtividadeProduto
 */

@Entity
@Table(name = "f_Produto")
@NamedQueries( { @NamedQuery(name = "Produto.getUnidades", query = "Select pu.unidade From ProdutoUnidade pu "
		+ " Where pu.produto.pkProduto = :pkProduto") })
public class Produto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1971294961080101568L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkProduto;

	/**
	 * Nome do Produto.
	 */
	private String nome;

	/**
	 * Representa se o produto está habilitado ou desabilitado.
	 */
	@Enumerated(EnumType.ORDINAL)
	private Status status;

	@Enumerated(EnumType.ORDINAL)
	private Tipo tipo;

	public enum Tipo {
		Primario, Derivado, Final
	}

	public enum Status {
		Desabilitado, Habilitado
	}

	/**
	 * Retorna o valor do pkProduto.
	 * 
	 * @return Integer
	 */
	public Integer getPkProduto() {
		return this.pkProduto;
	}

	/**
	 * Define o valor do atributo pkProduto.
	 * 
	 * @param pkProduto
	 *            Integer
	 */
	public void setPkProduto(Integer pkProduto) {
		this.pkProduto = pkProduto;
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
	 * Retorna o valor do tipo.
	 * 
	 * @return Integer
	 */
	public Tipo getTipo() {
		return tipo;
	}

	/**
	 * Define o valor do atributo tipo.
	 * 
	 * @param tipo
	 *            Integer
	 */
	public void setTipo(Tipo tipo) {
		this.tipo = tipo;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkProduto = [" + this.pkProduto + "], nome = [" + this.nome + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Produto> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<Produto> findAll(Produto.class, order).listIterator();
	}

	public static PageIterator<Produto> findAll(Filter filter) {
		return new PageIterator<Produto>(Produto.class, filter);
	}

	public List<Unidade> getUnidades() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkProduto", this.pkProduto);
		return QueryUtil.<Unidade> getResultListFromNamedQuery("Produto.getUnidades", map);
	}

	public static PageIterator<Unidade> getUnidades(Filter filter) {
		String qry = "Select pu.unidade From ProdutoUnidade pu ";

		Map<String, FilterCriteria> parameters = filter.getParameters();
		FilterCriteria filterCriteriaProduto = parameters.get("fkProduto");

		if (filterCriteriaProduto != null) {
			qry = qry + " Where pu.produto.pkProduto = :fkProduto";
		}
		return new PageIterator<Unidade>(Unidade.class, filter, qry, "pu");
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Produto
	 */
	public static Produto findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Produto.class, pk);
	}

	public static PageIterator<Produto> findAllPlus(Filter filter) {
		String qry = "Select p From Produto p " + " Where p.pkProduto in ("
				+ " Select c.produtoUnidade.produto.pkProduto From ConfiguracaoTMF c "
				+ ") and p.status = :status";
		return new PageIterator<Produto>(Produto.class, filter, qry, "p");
	}

	public static PageIterator<Produto> findByTipo(Filter filter) {
		Map<String, FilterCriteria> parameters = filter.getParameters();
		FilterCriteria primario = parameters.get("primario");
		FilterCriteria derivado = parameters.get("derivado");
		FilterCriteria tipoFinal = parameters.get("final");
		FilterCriteria status = parameters.get("status");

		String qry = "Select p From Produto p ";
		boolean where = false;
		if (status != null) {
			qry = qry + " Where p.status = :status";
			where = true;
		}

		if ((primario != null && !primario.getValue().equals("1"))
				|| (derivado != null && !derivado.getValue().equals("1"))
				|| (tipoFinal != null && !tipoFinal.getValue().equals("1"))) {
			if (primario != null && primario.getValue().equals("1")) {
				if (!where) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + " p.tipo = :primario";
				primario.setValue(Tipo.Primario);
			}
			if (derivado != null && derivado.getValue().equals("1")) {
				if (!where) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + " p.tipo = :derivado";
				derivado.setValue(Tipo.Derivado);
			}
			if (tipoFinal != null && tipoFinal.getValue().equals("1")) {
				if (!where) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + " p.tipo = :final";
				tipoFinal.setValue(Tipo.Final);
			}
		}
		return new PageIterator<Produto>(Produto.class, filter, qry, "p");
	}

	public Status getStatus() {
		return status;
	}

	public Status getStatusContrario() {
		if (this.status.equals(Status.Habilitado))
			return Status.Desabilitado;
		else
			return Status.Habilitado;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

}
