package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade PotencialPoluidor.
 * </p>
 * <p>
 * Description: Essa entidade representa o potencial poluidor de cada atividade.
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia Calmon.
 * @version 1.0
 */

@Entity
@Table(name = "f_PotencialPoluidor")
public class PotencialPoluidor implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2913167883489668952L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkPotencialPoluidor;

	/**
	 * Nome do potencial poluidor.
	 */
	private String nome;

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
	 * Retorna o valor do pkPotencialPoluidor.
	 * 
	 * @return Integer
	 */
	public Integer getPkPotencialPoluidor() {
		return pkPotencialPoluidor;
	}

	/**
	 * Define o valor do atributo pkPotencialPoluidor.
	 * 
	 * @param pkPotencialPoluidor
	 *            Integer
	 */
	public void setPkPotencialPoluidor(Integer pkPotencialPoluidor) {
		this.pkPotencialPoluidor = pkPotencialPoluidor;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkPotencialPoluidor = [" + this.pkPotencialPoluidor
				+ "], nome = [" + this.nome + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PotencialPoluidor> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<PotencialPoluidor> findAll(PotencialPoluidor.class,
				order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return PageIterator
	 */
	public static PageIterator<PotencialPoluidor> findAll(Filter filter) {
		return new PageIterator<PotencialPoluidor>(PotencialPoluidor.class,
				filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PotencialPoluidor
	 */
	public static PotencialPoluidor findByPrimaryKey(Integer pk) {
		return (PotencialPoluidor) QueryUtil.find(PotencialPoluidor.class, pk);
	}
}
