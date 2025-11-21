package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade ImovelBacia.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade define em quais bacias se localiza um imóvel. .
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
 * @see Bacia
 * @see Imovel
 */

@Entity
@Table(name = "f_ImovelBacia")
public class ImovelBacia implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1183867553324479799L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkImovelBacia;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Bacia.class)
	@JoinColumn(name = "fkBacia")
	private Bacia bacia;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Imovel.class)
	@JoinColumn(name = "fkImovel")
	private Imovel imovel;

	/**
	 * Retorna o valor do pkImovelBacia.
	 * 
	 * @return Integer
	 */
	public Integer getPkImovelBacia() {
		return this.pkImovelBacia;
	}

	/**
	 * Define o valor do atributo pkImovelBacia.
	 * 
	 * @param pkImovelBacia
	 *            Integer
	 */
	public void setPkImovelBacia(Integer pkImovelBacia) {
		this.pkImovelBacia = pkImovelBacia;
	}

	/**
	 * Define o valor do atributo/objeto bacia.
	 * 
	 * @param bacia
	 *            Bacia
	 */
	public void setBacia(Bacia bacia) {
		this.bacia = bacia;
	}

	/**
	 * Retorna o valor do objeto bacia.
	 * 
	 * @return Bacia
	 */
	public Bacia getBacia() {
		return this.bacia;
	}

	/**
	 * Define o valor do atributo/objeto imovel.
	 * 
	 * @param imovel
	 *            Imovel
	 */
	public void setImovel(Imovel imovel) {
		this.imovel = imovel;
	}

	/**
	 * Retorna o valor do objeto imovel.
	 * 
	 * @return Imovel
	 */
	public Imovel getImovel() {
		return this.imovel;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkImovelBacia = [" + this.pkImovelBacia + "]";
	}

	public static Iterator<ImovelBacia> findAll() {
		String order[] = { "pkBacia" };
		return QueryUtil.findAll(ImovelBacia.class, order).listIterator();
	}

	public static PageIterator<ImovelBacia> findAll(Filter filter) {
		PageIterator<ImovelBacia> pg = new PageIterator<ImovelBacia>(
				ImovelBacia.class, filter);
		return pg;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ImovelBacia
	 */
	public static ImovelBacia findByPrimaryKey(Integer pk) {
		return (ImovelBacia) QueryUtil.find(ImovelBacia.class, pk);
	}

}
