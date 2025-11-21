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
 * Title: Model de representação da entidade Bacia.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma bacia hidrográfica. .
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
 * @see ImovelBacia
 */

@Entity
@Table(name = "f_Bacia")
@NamedQueries( {
		@NamedQuery(name = "getBaciaRaiz", query = "Select b From Bacia b Where b.pkBacia = b.bacia.pkBacia"),
		@NamedQuery(name = "getBaciasFilhas", query = "Select b From Bacia b Where b.pkBacia != :pkBacia "
				+ "And b.bacia.pkBacia = :fkBacia Order By b.nome "),
		@NamedQuery(name = "findBaciaByNomeAndBacia", query = "Select b From Bacia b Where b.pkBacia != :pkBacia "
				+ "And b.nome LIKE :nome Order By b.nome "),
		@NamedQuery(name = "findBaciaByNome", query = "Select b From Bacia b Where b.nome LIKE :nome Order By b.nome ")

})
public class Bacia implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5817466866211332880L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkBacia;

	/**
	 * Nome da bacia hidrográfica a qual pertence um imóvel.
	 */
	private String nome;

	@ManyToOne(targetEntity = Bacia.class)
	@JoinColumn(name = "fkBacia")
	private Bacia bacia;

	/**
	 * Retorna o valor do pkBacia.
	 * 
	 * @return Integer
	 */
	public Integer getPkBacia() {
		return this.pkBacia;
	}

	/**
	 * Define o valor do atributo pkBacia.
	 * 
	 * @param pkBacia
	 *            * Integer
	 */
	public void setPkBacia(Integer pkBacia) {
		this.pkBacia = pkBacia;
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

	public Bacia getBacia() {
		return bacia;
	}

	public void setBacia(Bacia bacia) {
		this.bacia = bacia;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkBacia = [" + this.pkBacia + "], nome = [" + this.nome + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Bacia> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Bacia.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Bacia
	 */
	public static Bacia findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Bacia.class, pk);
	}

	public static Bacia getRoot() {
		return QueryUtil.getSingleResultFromNamedQuery("getBaciaRaiz");
	}

	public Iterator<Bacia> getSub() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkBacia", this.bacia.pkBacia);
		map.put("fkBacia", this.pkBacia);
		return QueryUtil.<Bacia> getResultListFromNamedQuery("getBaciasFilhas", map).listIterator();
	}

	public String getNomeCompleto() {
		Bacia raiz = getRoot();
		String nome = this.getNome();
		Bacia bacia = this;
		do {
			bacia = bacia.getBacia();
			if (!bacia.getPkBacia().equals(raiz.getPkBacia()))
				nome = bacia.getNome() + " / " + nome;
		} while (bacia.equals(raiz));
		return nome;
	}

	public static PageIterator<Bacia> findAll(Filter filter) {
		return new PageIterator<Bacia>(Bacia.class, filter);
	}

	public static Bacia findByNomeBacia(String nome, Integer pkBacia) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		map.put("pkBacia", pkBacia);

		return QueryUtil.<Bacia> getSingleResultFromNamedQuery("findBaciaByNomeAndBacia", map);
	}

	public static Bacia findByNome(String nome) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);

		return QueryUtil.<Bacia> getSingleResultFromNamedQuery("findBaciaByNome", map);
	}
}