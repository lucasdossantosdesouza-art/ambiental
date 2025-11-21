package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade CondicionanteGeral.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa uma condicionante geral de uma licença.
 * .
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
 * @see TipoProcessoCondicionanteGeral
 */

@Entity
@Table(name = "f_condicionantegeral")
public class CondicionanteGeral implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkCondicionanteGeral;

	/**
	 * Número da condicionante a ser exibido na licença ambiental..
	 */

	private Integer numero;

	/**
	 * Título da condicionate..
	 */
	private String titulo;

	/**
	 * Conteúdo legal da condicionate..
	 */

	@Lob
	private String texto;

	/**
	 * Retorna o valor do pkCondicionanteGeral.
	 * 
	 * @return Integer
	 */
	public Integer getPkCondicionanteGeral() {
		return this.pkCondicionanteGeral;
	}

	/**
	 * Define o valor do atributo pkCondicionanteGeral.
	 * 
	 * @param pkCondicionanteGeral
	 *            Integer
	 */
	public void setPkCondicionanteGeral(Integer pkCondicionanteGeral) {
		this.pkCondicionanteGeral = pkCondicionanteGeral;
	}

	/**
	 * Retorna o valor do numero.
	 * 
	 * @return Integer
	 */
	public Integer getNumero() {
		return this.numero;
	}

	/**
	 * Define o valor do atributo numero.
	 * 
	 * @param numero
	 *            Integer
	 */
	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	/**
	 * @return the titulo
	 */
	public String getTitulo() {
		return titulo;
	}

	/**
	 * @param titulo the titulo to set
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	/**
	 * Retorna o valor do texto.
	 * 
	 * @return String
	 */
	public String getTexto() {
		return this.texto;
	}

	/**
	 * Define o valor do atributo texto.
	 * 
	 * @param texto
	 *            String
	 */
	public void setTexto(String texto) {
		this.texto = texto;
	}

	public String getTextoCompleto(){
		return this.numero + " - " + this.texto;
	}
	
	public String getNumeroTitulo() {
		return this.numero+" - "+this.titulo;
	}
	
	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkCondicionanteGeral = [" + this.pkCondicionanteGeral
				+ "], numero = [" + this.numero + "], texto = [" + this.texto
				+ "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CondicionanteGeral> findAll() {
		String order[] = { "numero" };
		return QueryUtil.findAll(CondicionanteGeral.class, order)
				.listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<CondicionanteGeral> findAll(Filter filter) {
		return new PageIterator<CondicionanteGeral>(CondicionanteGeral.class,
				filter);
	}
	
	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CondicionanteGeral
	 */
	public static CondicionanteGeral findByPrimaryKey(Integer pk) {
		return QueryUtil.find(CondicionanteGeral.class, pk);
	}

}
