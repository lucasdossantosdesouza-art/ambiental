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

/**
 * <p>
 * Title: Model de representação da entidade FonteMateriaPrimaCarvoaria.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa uma fonte de materia prima para
 * carvoaria. .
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
 * @see CarvoariaFonteMateriaPrimaCarvoaria
 */

@Entity
@Table(name = "f_fontemateriaprimacarvoaria")
public class FonteMateriaPrimaCarvoaria implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkFonteMateriaPrimaCarvoaria;

	/**
	 * Nome da fonte de materia prima para carvoaria..
	 */

	@Column(length = 80)
	private String nome;

	/**
	 * Retorna o valor do pkFonteMateriaPrimaCarvoaria.
	 * 
	 * @return Integer
	 */
	public Integer getPkFonteMateriaPrimaCarvoaria() {
		return this.pkFonteMateriaPrimaCarvoaria;
	}

	/**
	 * Define o valor do atributo pkFonteMateriaPrimaCarvoaria.
	 * 
	 * @param pkFonteMateriaPrimaCarvoaria
	 *            Integer
	 */
	public void setPkFonteMateriaPrimaCarvoaria(
			Integer pkFonteMateriaPrimaCarvoaria) {
		this.pkFonteMateriaPrimaCarvoaria = pkFonteMateriaPrimaCarvoaria;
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
		return "pkFonteMateriaPrimaCarvoaria = ["
				+ this.pkFonteMateriaPrimaCarvoaria + "], nome = [" + this.nome
				+ "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<FonteMateriaPrimaCarvoaria> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(FonteMateriaPrimaCarvoaria.class, order)
				.listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<FonteMateriaPrimaCarvoaria> findAll(Filter filter) {
		return new PageIterator<FonteMateriaPrimaCarvoaria>(
				FonteMateriaPrimaCarvoaria.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return FonteMateriaPrimaCarvoaria
	 */
	public static FonteMateriaPrimaCarvoaria findByPrimaryKey(Integer pk) {
		return QueryUtil.find(FonteMateriaPrimaCarvoaria.class, pk);
	}

}
