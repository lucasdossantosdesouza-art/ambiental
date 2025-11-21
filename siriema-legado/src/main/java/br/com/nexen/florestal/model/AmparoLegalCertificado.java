package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade AmparoLegalCertificado.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia
 * @version 1.0
 */

@Entity
@Table(name = "f_amparolegalcertificado")
@NamedQuery(name = "findAllAmparoLegalCertificados", query = "Select alc From AmparoLegalCertificado alc")
public class AmparoLegalCertificado  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6582408117924534377L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkAmparoLegalCertificado;

	/**
	 * Nome do Certificado.
	 */
	private String nomeCetificado;

	/**
	 * OId do Relatório.
	 */
	private Integer oidRelatorio;

	/**
	 * Texto.
	 */
	@Lob
	private String texto;

	/**
	 * Retorna o valor do pkAmparoLegalCertificado.
	 * 
	 * @return Integer
	 */
	public Integer getPkAmparoLegalCertificado() {
		return this.pkAmparoLegalCertificado;
	}

	/**
	 * Define o valor do atributo pkAmparoLegalCertificado.
	 * 
	 * @param pkAmparoLegalCertificado
	 *            Integer
	 */
	public void setPkAmparoLegalCertificado(Integer pkAmparoLegalCertificado) {
		this.pkAmparoLegalCertificado = pkAmparoLegalCertificado;
	}

	/**
	 * Retorna o valor do nomeCetificado.
	 * 
	 * @return String
	 */
	public String getNomeCetificado() {
		return this.nomeCetificado;
	}

	/**
	 * Define o valor do atributo nomeCetificado.
	 * 
	 * @param nomeCetificado
	 *            String
	 */
	public void setNomeCetificado(String nomeCetificado) {
		this.nomeCetificado = nomeCetificado;
	}

	/**
	 * Retorna o valor do oidRelatorio.
	 * 
	 * @return Integer
	 */
	public Integer getOidRelatorio() {
		return this.oidRelatorio;
	}

	/**
	 * Define o valor do atributo oidRelatorio.
	 * 
	 * @param oidRelatorio
	 *            Integer
	 */
	public void setOidRelatorio(Integer oidRelatorio) {
		this.oidRelatorio = oidRelatorio;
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

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkAmparoLegalCertificado = [" + this.pkAmparoLegalCertificado
				+ "], nomeCetificado = [" + this.nomeCetificado
				+ "], oidRelatorio = [" + this.oidRelatorio + "], texto = ["
				+ this.texto + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AmparoLegalCertificado> findAll() {
		return QueryUtil.<AmparoLegalCertificado> getResultListFromNamedQuery(
				"findAllAmparoLegalCertificado").listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AmparoLegalCertificado
	 */
	public static AmparoLegalCertificado findByPrimaryKey(Integer pk) {
		return QueryUtil.<AmparoLegalCertificado> find(
				AmparoLegalCertificado.class, pk);
	}

	public static PageIterator<AmparoLegalCertificado> findAll(Filter filter) {
		return new PageIterator<AmparoLegalCertificado>(
				AmparoLegalCertificado.class, filter);
	}

}
