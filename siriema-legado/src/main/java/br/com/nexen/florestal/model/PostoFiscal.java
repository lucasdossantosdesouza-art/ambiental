package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade PostoFiscal.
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
 * @author Gabriela
 * @version 1.0
 * @see Fiscal
 * @see Trecho
 */
@Entity
@Table(name = "f_PostoFiscal")
public class PostoFiscal implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8123872443619440099L;

	/**
	 * .
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkPostoFiscal;

	/**
	 * .
	 */
	@Column(length = 250)
	private String identificacao;

	/**
	 * .
	 */
	private Integer tipo;

	/**
	 * .
	 */
	private final static int FIXO = 0;

	/**
	 * .
	 */
	private final static int MOVEL = 1;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Trecho.class)
	@JoinColumn(name = "fkTrecho")
	private Trecho trecho;

	/**
	 * Retorna o valor do pkPostoFiscal.
	 * 
	 * @return Integer
	 */
	public Integer getPkPostoFiscal() {
		return this.pkPostoFiscal;
	}

	/**
	 * Define o valor do atributo pkPostoFiscal.
	 * 
	 * @param pkPostoFiscal
	 *            Integer
	 */
	public void setPkPostoFiscal(Integer pkPostoFiscal) {
		this.pkPostoFiscal = pkPostoFiscal;
	}

	/**
	 * Retorna o valor do identificacao.
	 * 
	 * @return String
	 */
	public String getIdentificacao() {
		return this.identificacao;
	}

	/**
	 * Define o valor do atributo identificacao.
	 * 
	 * @param identificacao
	 *            String
	 */
	public void setIdentificacao(String identificacao) {
		this.identificacao = identificacao;
	}

	/**
	 * Retorna o valor do tipo.
	 * 
	 * @return Integer
	 */
	public Integer getTipo() {
		return this.tipo;
	}

	/**
	 * Define o valor do atributo tipo.
	 * 
	 * @param tipo
	 *            Integer
	 */
	public void setTipo(Integer tipo) {
		this.tipo = tipo;
	}

	public String getNomeTipo() {
		if (this.tipo.equals(Integer.valueOf(PostoFiscal.FIXO)))
			return "FIXO";
		else
			return "MÓVEL";
	}

	/**
	 * Define o valor do atributo/objeto trecho.
	 * 
	 * @param trecho
	 *            Trecho
	 */
	public void setTrecho(Trecho trecho) {
		this.trecho = trecho;
	}

	/**
	 * Retorna o valor do objeto trecho.
	 * 
	 * @return Trecho
	 */
	public Trecho getTrecho() {
		return this.trecho;
	}

	public String getNomeTrecho() {
		return this.trecho.getNome();
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkPostoFiscal = [" + this.pkPostoFiscal
				+ "], identificacao = [" + this.identificacao + "], tipo = ["
				+ this.tipo + "], FIXO = [" + FIXO + "], MOVEL = [" + MOVEL
				+ "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PostoFiscal> findAll() {
		String order[] = { "identificacao" };
		return QueryUtil.findAll(PostoFiscal.class, order).listIterator();
	}

	public static PageIterator<PostoFiscal> findAll(Filter filter) {
		return new PageIterator<PostoFiscal>(PostoFiscal.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PostoFiscal
	 */
	public static PostoFiscal findByPrimaryKey(Integer pk) {
		return QueryUtil.find(PostoFiscal.class, pk);
	}

}
