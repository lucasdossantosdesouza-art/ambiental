package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
 * Title: Model de representação da entidade Armario.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa o armário para arquivamento de
 * processos. .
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
 * @see Gaveta
 * @see CentroInformacao
 */
@Entity
@Table(name = "f_Armario")
@NamedQueries( {
		@NamedQuery(name = "findArmarioByNome", query = "Select a From Armario a Where a.nome = :nome "),
		@NamedQuery(name = "findArmarioByNomeCodigoCentroInformacao", query = "Select a From Armario a Where "
				+ " a.nome = :nome and a.codigo = :codigo and a.centroInformacao.pkCentroInformacao = :fkCentroInformacao "),
		@NamedQuery(name = "findArmarioByNomeCodigoCentroInformacaoUpdate", query = "Select a From Armario a Where "
				+ " ( a.nome = :nome and a.codigo = :codigo and a.centroInformacao.pkCentroInformacao = :fkCentroInformacao ) and a.pkArmario <> :pkArmario ") })
public class Armario implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7994353307924595357L;
	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkArmario;
	/**
	 * Nome do Armario.
	 */
	private String nome;
	/**
	 * Códio do Armario.
	 */
	private String codigo;

	@ManyToOne(targetEntity = CentroInformacao.class)
	@JoinColumn(name = "fkCentroInformacao")
	private CentroInformacao centroInformacao;

	/**
	 * Retorna o valor do pkArmario.
	 * 
	 * @return Integer
	 */
	public Integer getPkArmario() {
		return this.pkArmario;
	}

	/**
	 * Define o valor do atributo pkArmario.
	 * 
	 * @param pkArmario
	 *            Integer
	 */
	public void setPkArmario(Integer pkArmario) {
		this.pkArmario = pkArmario;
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
	 * Retorna o valor do codigo.
	 * 
	 * @return String
	 */
	public String getCodigo() {
		return this.codigo;
	}

	/**
	 * Define o valor do atributo codigo.
	 * 
	 * @param codigo
	 *            String
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	public CentroInformacao getCentroInformacao() {
		return centroInformacao;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkArmario = [" + this.pkArmario + "], nome = [" + this.nome + "], codigo = ["
				+ this.codigo + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Armario> findAll() {
		String order[] = { "centroInformacao.nome", "nome", "codigo" };
		return QueryUtil.findAll(Armario.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Armario> findAll(Filter filter) {
		return new PageIterator<Armario>(Armario.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Armario
	 */
	public static Armario findByPrimaryKey(Integer pk) {
		return QueryUtil.<Armario> find(Armario.class, pk);
	}

	/**
	 * Retorna o objeto desta classe pelo Nome.
	 * 
	 * @param nome
	 *            String .
	 * @return Armario
	 */
	public static Armario findByName(String nome) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("nome", nome);
		return QueryUtil.<Armario> getSingleResultFromNamedQuery("findArmarioByNome", criteria);
	}

	/**
	 * Retorna uma lista de objetos pelo nome, código e centro de informação
	 * 
	 * @param nome
	 * @param codigo
	 * @param fkCentroInformacao
	 * @return List<Armario>
	 */
	public static List<Armario> findByNomeCodigoCentroInformacao(String nome, String codigo,
			Integer fkCentroInformacao) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		map.put("codigo", codigo);
		map.put("fkCentroInformacao", fkCentroInformacao);
		return QueryUtil
				.getResultListFromNamedQuery("findArmarioByNomeCodigoCentroInformacao", map);
	}

	/**
	 * Retorna uma lista de objetos pelo nome, código e centro de informação
	 * para alteração
	 * 
	 * @param pkArmario
	 * @param nome
	 * @param codigo
	 * @param fkCentroInformacao
	 * @return List<Armario>
	 */
	public static List<Armario> findByNomeCodigoCentroInformacaoUpdate(Integer pkArmario,
			String nome, String codigo, Integer fkCentroInformacao) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkArmario", pkArmario);
		map.put("nome", nome);
		map.put("codigo", codigo);
		map.put("fkCentroInformacao", fkCentroInformacao);
		return QueryUtil.getResultListFromNamedQuery(
				"findArmarioByNomeCodigoCentroInformacaoUpdate", map);
	}
}