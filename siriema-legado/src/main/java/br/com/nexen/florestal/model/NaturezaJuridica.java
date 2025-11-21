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
@Table(name = "f_NaturezaJuridica")
@NamedQuery(name = "findNaturezaJuridicaByNome", query = "Select obj From NaturezaJuridica obj "
		+ " Where obj.nome = :nome ")
public class NaturezaJuridica implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3125390058611457137L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkNaturezaJuridica;

	/**
	 * Nome da natureza juridica..
	 */
	private String nome;

	/**
	 * Sigla da natureza juridica..
	 */
	private String sigla;

	/**
	 * Retorna o valor do pkEstado.
	 * 
	 * @return int
	 */
	public int getPkNaturezaJuridica() {
		return this.pkNaturezaJuridica;
	}

	/**
	 * Define o valor do atributo pkEstado.
	 * 
	 * @param pkEstado
	 *            int
	 */
	public void setPkNaturezaJuridica(int pkNaturezaJuridica) {
		this.pkNaturezaJuridica = pkNaturezaJuridica;
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<NaturezaJuridica> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(NaturezaJuridica.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */

	public static PageIterator<NaturezaJuridica> findAll(Filter filter) {
		return new PageIterator<NaturezaJuridica>(NaturezaJuridica.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Estado
	 */
	public static NaturezaJuridica findByPrimaryKey(Integer pk) {
		return QueryUtil.find(NaturezaJuridica.class, pk);
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return nome;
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
	 * Retorna o valor do sigla.
	 * 
	 * @return String
	 */
	public String getSigla() {
		return sigla;
	}

	/**
	 * Define o valor do atributo sigla.
	 * 
	 * @param sigla
	 *            String
	 */

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}
	
	public static NaturezaJuridica findByName(String nome) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("nome", nome);
		return (NaturezaJuridica) QueryUtil.<NaturezaJuridica>getSingleResultFromNamedQuery("findNaturezaJuridicaByNome", criteria);
	}

}
