package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name = "f_Profissao")
@NamedQuery(name = "findProfissaoByNome", query = "Select obj From Profissao obj "
		+ " Where obj.nome = :nome ")
public class Profissao implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 8397498182664211082L;

	/**
	 * Chave primária da entidade
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkProfissao;

	/**
	 * Nome da profissao..
	 */
	private String nome;

	/**
	 * Retorna o valor do pkProfissao.
	 * 
	 * @return Integer
	 */
	public Integer getPkProfissao() {
		return this.pkProfissao;
	}

	/**
	 * Define o valor do atributo pkProfissao.
	 * 
	 * @param pkPais
	 *            Integer
	 */
	public void setPkProfissao(Integer pkProfissao) {
		this.pkProfissao = pkProfissao;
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
	public String toString() {
		return "pkProfissao = [" + this.pkProfissao + "], nome = [" + this.nome
				+ "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Profissao> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Profissao.class, order).listIterator();
	}

	public static PageIterator<Profissao> findAll(Filter filter) {
		return new PageIterator<Profissao>(Profissao.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Profissao
	 */
	public static Profissao findByPrimaryKey(Integer pk) {
		return (Profissao) QueryUtil.find(Profissao.class, pk);
	}
	
	public static Profissao findByName(String nome) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("nome", nome);
		return (Profissao) QueryUtil.<Profissao> getSingleResultFromNamedQuery(
				"findProfissaoByNome", criteria);
	}
	
}
