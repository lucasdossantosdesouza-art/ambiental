package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name = "f_tipoforno")
public class TipoForno implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkTipoForno;

	/**
	 * Nome do tipo de forno..
	 */

	@Column(length = 80)
	private String nome;

	/**
	 * Retorna o valor do pkTipoForno.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoForno() {
		return this.pkTipoForno;
	}

	/**
	 * Define o valor do atributo pkTipoForno.
	 * 
	 * @param pkTipoForno
	 *            Integer
	 */
	public void setPkTipoForno(Integer pkTipoForno) {
		this.pkTipoForno = pkTipoForno;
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
		return "pkTipoForno = [" + this.pkTipoForno + "], nome = [" + this.nome
				+ "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoForno> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(TipoForno.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<TipoForno> findAll(Filter filter) {
		return new PageIterator<TipoForno>(TipoForno.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoForno
	 */
	public static TipoForno findByPrimaryKey(Integer pk) {
		return QueryUtil.find(TipoForno.class, pk);
	}

}
