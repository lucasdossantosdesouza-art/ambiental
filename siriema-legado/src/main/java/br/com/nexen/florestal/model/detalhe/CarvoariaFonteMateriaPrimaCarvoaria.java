package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade
 * CarvoariaFonteMateriaPrimaCarvoaria.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa uma fonte de materia prima sendo
 * utilizada por uma carvoaria. .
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
 * @see FonteMateriaPrimaCarvoaria
 * @see BateriaForno
 */

@Entity
@Table(name = "f_carvoariafontemateriaprimacarvoaria")
@NamedQuery(name="CarvoariaFonteMateriaPrimaCarvoaria.findAllByBateriaForno",query="Select cfmp From CarvoariaFonteMateriaPrimaCarvoaria cfmp Where cfmp.bateriaForno.id = :id")
public class CarvoariaFonteMateriaPrimaCarvoaria implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkCarvoariaFonteMateriaPrimaCarvoaria;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = FonteMateriaPrimaCarvoaria.class)
	@JoinColumn(name = "fkfonteMateriaPrimaCarvoaria")
	private FonteMateriaPrimaCarvoaria fonteMateriaPrimaCarvoaria;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = BateriaForno.class )
	@JoinColumn( name = "bateriaForno_id" )
	private BateriaForno bateriaForno;

	/**
	 * Retorna o valor do pkCarvoariaFonteMateriaPrimaCarvoaria.
	 * 
	 * @return int
	 */
	public Integer getPkCarvoariaFonteMateriaPrimaCarvoaria() {
		return this.pkCarvoariaFonteMateriaPrimaCarvoaria;
	}

	/**
	 * Define o valor do atributo pkCarvoariaFonteMateriaPrimaCarvoaria.
	 * 
	 * @param pkCarvoariaFonteMateriaPrimaCarvoaria
	 *            int
	 */
	public void setPkCarvoariaFonteMateriaPrimaCarvoaria(
			Integer pkCarvoariaFonteMateriaPrimaCarvoaria) {
		this.pkCarvoariaFonteMateriaPrimaCarvoaria = pkCarvoariaFonteMateriaPrimaCarvoaria;
	}

	/**
	 * Define o valor do atributo/objeto fonteMateriaPrima.
	 * 
	 * @param fonteMateriaPrima
	 *            FonteMateriaPrimaCarvoaria
	 */
	public void setFonteMateriaPrimaCarvoaria(
			FonteMateriaPrimaCarvoaria fonteMateriaPrimaCarvoaria) {
		this.fonteMateriaPrimaCarvoaria = fonteMateriaPrimaCarvoaria;
	}

	/**
	 * Retorna o valor do objeto fonteMateriaPrima.
	 * 
	 * @return FonteMateriaPrimaCarvoaria
	 */
	public FonteMateriaPrimaCarvoaria getFonteMateriaPrimaCarvoaria() {
		return this.fonteMateriaPrimaCarvoaria;
	}

	/**
	 * Define o valor do atributo/objeto BateriaForno.
	 * 
	 * @param carvoaria
	 *            Carvoaria
	 */
	public void setBateriaForno(BateriaForno bateriaForno) {
		this.bateriaForno = bateriaForno;
	}

	/**
	 * Retorna o valor do objeto BateriaForno.
	 * 
	 * @return Carvoaria
	 */
	public BateriaForno getBateriaForno() {
		return this.bateriaForno;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkCarvoariaFonteMateriaPrimaCarvoaria = ["
				+ this.pkCarvoariaFonteMateriaPrimaCarvoaria + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CarvoariaFonteMateriaPrimaCarvoaria> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(CarvoariaFonteMateriaPrimaCarvoaria.class,
				order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<CarvoariaFonteMateriaPrimaCarvoaria> findAll(
			Filter filter) {
		return new PageIterator<CarvoariaFonteMateriaPrimaCarvoaria>(
				CarvoariaFonteMateriaPrimaCarvoaria.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CarvoariaFonteMateriaPrimaCarvoaria
	 */
	public static CarvoariaFonteMateriaPrimaCarvoaria findByPrimaryKey(
			Integer pk) {
		return QueryUtil.find(CarvoariaFonteMateriaPrimaCarvoaria.class, pk);
	}

	public static List<CarvoariaFonteMateriaPrimaCarvoaria> findAllByBateriaForno(BateriaForno bateriaForno){
		Map<String, Object> map = new Hashtable<String, Object>(1);
		map.put("id", bateriaForno.getId());
		
		return QueryUtil.getResultListFromNamedQuery("CarvoariaFonteMateriaPrimaCarvoaria.findAllByBateriaForno", map);
	}

	public static List<CarvoariaFonteMateriaPrimaCarvoaria> findAllByBateriaForno(BateriaForno bateriaForno, EntityManager em){
		Map<String, Object> map = new Hashtable<String, Object>(1);
		map.put("id", bateriaForno.getId());
		
		return QueryUtil.getResultListFromNamedQuery("CarvoariaFonteMateriaPrimaCarvoaria.findAllByBateriaForno", map, em);
	}

}
