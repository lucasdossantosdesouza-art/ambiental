package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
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
 * Title: Model de representaï¿½ï¿½o da entidade Atividade.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma atividade florestal. .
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
 * @see AtividadeProduto
 * @see PessoaAtividade
 */
@Entity
@Table(name = "f_Atividade")
@NamedQueries( {
		@NamedQuery(name = "findAtividadeByNomeAndCodigoAndAtividade", query = "Select a From Atividade a"
				+ " where (a.nome = :nome"
				+ " Or a.codigo = :codigo)"
				+ " And a.atividade.pkAtividade = :fkAtividade" + " Order by a.codigo"),

		@NamedQuery(name = "findAtividadeByNomeAndCodigoAndAtividadeUpdate", query = "Select a From Atividade a"
				+ " where (a.nome like concat('%',concat(:nome,'%'))"
				+ " Or a.codigo = :codigo)"
				+ " And a.atividade.pkAtividade = :fkAtividade"
				+ " And a.pkAtividade != :pkAtividade" + " Order by a.codigo"),

		@NamedQuery(name = "findAtividadeRaiz", query = "Select a From Atividade a "
				+ " Where a.pkAtividade = a.atividade.pkAtividade " + " order by a.pkAtividade"),

		@NamedQuery(name = "findAtividadesFromAtividadePai", query = "Select a From Atividade a "
				+ " Where a.atividade.pkAtividade = :fkAtividade "
				+ " and a.pkAtividade != :pkAtividade " + " order by a.codigo ") })
public class Atividade implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7833310875364629467L;

	/**
	 * Chave primária da entidade.
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkAtividade;

	/**
	 * Esse campo representa o nome da atividade florestal..
	 */
	private String nome;

	/**
	 * Esse campo representa o codigo da atividade florestal..
	 */
	private Integer codigo;

	/**
	 * Objeto da entidade Atividade
	 */
	@ManyToOne(targetEntity = Atividade.class)
	@JoinColumn(name = "fkAtividade")
	private Atividade atividade;

	/**
	 * Retorna o valor do pkAtividade.
	 * 
	 * @return Integer
	 */
	public Integer getPkAtividade() {
		return this.pkAtividade;
	}

	/**
	 * Define o valor do atributo pkAtividade.
	 * 
	 * @param pkAtividade
	 *            Integer
	 */
	public void setPkAtividade(Integer pkAtividade) {
		this.pkAtividade = pkAtividade;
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
	 * Retorna o nome completo da atividade.
	 * 
	 * @return String
	 */
	public String getNomeCompleto() {
		String nomeCompleto = "";
		if (this.codigo != null) {
			nomeCompleto = this.codigo + ". ";
		}
		nomeCompleto = nomeCompleto + this.nome;
		Atividade atividade = this;
		while (atividade.getAtividade().getPkAtividade() != atividade.getAtividade().getAtividade()
				.getPkAtividade()) {
			atividade = atividade.getAtividade();
			nomeCompleto = atividade.getCodigo() + "." + nomeCompleto;
		}
		return nomeCompleto;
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

	public Atividade getAtividade() {
		return atividade;
	}

	public void setAtividade(Atividade atividade) {
		this.atividade = atividade;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	/**
	 * Retorna as atividades filhas da atividade atual
	 * 
	 * @return
	 */
	public Iterator<Atividade> getSub() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkAtividade", this.pkAtividade);
		map.put("fkAtividade", this.pkAtividade);
		return QueryUtil.<Atividade> getResultListFromNamedQuery("findAtividadesFromAtividadePai",
				map).listIterator();
	}

	/**
	 * Retorna a atividade raiz de todas
	 * 
	 * @return
	 */
	public static Atividade getRoot() {
		return QueryUtil.<Atividade> getSingleResultFromNamedQuery("findAtividadeRaiz");
	}

	public static PageIterator<Atividade> findAll(Filter filter) {
		String qry = "Select a From Atividade a Where a.pkAtividade in ("
				+ "Select pa.atividade.pkAtividade From PessoaAtividade pa "
				+ "Where pa.pessoa.pkPessoa = :pkPessoa )";

		return new PageIterator<Atividade>(Atividade.class, filter, qry, "a");
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Atividade> findAll() {
		return QueryUtil.findAll(Atividade.class, "nome").listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Atividade
	 */
	public static Atividade findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Atividade.class, pk);
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkAtividade = [" + this.pkAtividade + "], nome = [" + this.nome + "]";
	}

	public static Iterator<Atividade> findByNomeCodigoAtividade(String nome, Integer codigo,
			Integer fkAtividade) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		map.put("codigo", codigo);
		map.put("fkAtividade", fkAtividade);

		return QueryUtil.<Atividade> getResultListFromNamedQuery(
				"findAtividadeByNomeAndCodigoAndAtividade", map).listIterator();
	}

	public static Iterator<Atividade> findByNomeCodigoAtividadeUpdate(String nome, Integer codigo,
			Integer fkAtividade, Integer pkAtividade) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		map.put("codigo", codigo);
		map.put("fkAtividade", fkAtividade);
		map.put("pkAtividade", pkAtividade);

		return QueryUtil.<Atividade> getResultListFromNamedQuery(
				"findAtividadeByNomeAndCodigoAndAtividadeUpdate", map).listIterator();
	}
}
