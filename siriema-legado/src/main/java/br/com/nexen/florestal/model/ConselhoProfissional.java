package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Conselho Profissional.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa um Conselho Profissional/Orgão de Classe .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Marcelo C. Souza
 * @version 1.0
 * @see PessoaFisica
 */

@Entity
@Table( name = "f_conselhoprofissional" )
public class ConselhoProfissional implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1577529326610698443L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkConselhoProfissional;

	/**
	 * Nome do Conselho Profissional
	 */
	private String nome;

	/**
	 * Sigla do Conselho Profissional
	 */
	private String sigla;

	/**
	 * Retorna o valor do pkConselhoProfissional.
	 * 
	 * @return Integer
	 */
	public Integer getPkConselhoProfissional() {
		return this.pkConselhoProfissional;
	}

	/**
	 * Define o valor do atributo pkConselhoProfissional.
	 * 
	 * @param pkConselhoProfissional
	 *            Integer
	 */
	public void setPkConselhoProfissional( Integer pkConselhoProfissional ) {
		this.pkConselhoProfissional = pkConselhoProfissional;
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
	public void setNome( String nome ) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor da sigla.
	 * 
	 * @return String
	 */
	public String getSigla() {
		return this.sigla;
	}

	/**
	 * Define o valor do atributo sigla.
	 * 
	 * @param sigla
	 *            String
	 */
	public void setSigla( String sigla ) {
		this.sigla = sigla;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkConselhoProfissional = [" + this.pkConselhoProfissional + "], nome = [" + this.nome
				+ "], sigla = [" + this.sigla + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ConselhoProfissional> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll( ConselhoProfissional.class, order ).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ConselhoProfissional
	 */
	public static ConselhoProfissional findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( ConselhoProfissional.class, pk );
	}

	public static PageIterator<ConselhoProfissional> findAll( Filter filter ) {
		return new PageIterator<ConselhoProfissional>( ConselhoProfissional.class, filter );
	}

}
