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
 * Title: Model de representação da entidade ObservaoesCeritifcados.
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
@Table(name = "f_ObservacoesCertificados")
public class ObservacoesCertificados implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5749709877042725325L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkObservacoesCertificados;

	/**
	 * Nome do Certificado.
	 */
	private String nomeCertificado;

	/**
	 * OId do Relatório.
	 */
	private Integer oidRelatorio;

	/**
	 * Texto.
	 */
	private String texto;

	/**
	 * Retorna o valor do pkObservaoesCeritifcados.
	 * 
	 * @return Integer
	 */
	public Integer getPkObservacoesCertificados() {
		return this.pkObservacoesCertificados;
	}

	/**
	 * Define o valor do atributo pkObservaoesCeritifcados.
	 * 
	 * @param pkObservaoesCeritifcados
	 *            Integer
	 */
	public void setPkObservacoesCertificados(Integer pkObservacoesCertificados) {
		this.pkObservacoesCertificados = pkObservacoesCertificados;
	}

	/**
	 * Retorna o valor do nomeCertificado.
	 * 
	 * @return String
	 */
	public String getNomeCertificado() {
		return this.nomeCertificado;
	}

	/**
	 * Define o valor do atributo nomeCertificado.
	 * 
	 * @param nomeCertificado
	 *            String
	 */
	public void setNomeCertificado(String nomeCertificado) {
		this.nomeCertificado = nomeCertificado;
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
		return "pkObservaoesCeritifcados = [" + this.pkObservacoesCertificados
				+ "], nomeCertificado = [" + this.nomeCertificado
				+ "], oidRelatorio = [" + this.oidRelatorio + "], texto = ["
				+ this.texto + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ObservacoesCertificados> findAll() {
		String order[] = { "nomeCertificado" };
		return QueryUtil.findAll(ObservacoesCertificados.class, order)
				.listIterator();
	}

	public static PageIterator<ObservacoesCertificados> findAll(Filter filter) {
		return new PageIterator<ObservacoesCertificados>(
				ObservacoesCertificados.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ObservaoesCeritifcados
	 */
	public static ObservacoesCertificados findByPrimaryKey(Integer pk) {
		return QueryUtil.find(ObservacoesCertificados.class, pk);
	}

}
