package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Carvoaria.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de carvoaria nÓRGÃO AMBIENTAL .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Ronaldo Florence
 * @version 1.1
 * @see CarvoariaTipoOrigem
 * @see CarvoariaTipoForno
 * @see Licenca
 * @see CarvoariaFonteMateriaPrimaCarvoaria
 * @see Processo
 * @see Imovel
 */

@Entity
@Table( name = "f_carvoaria" )
@NamedQuery( name = "findCarvoariaByProcesso", query = "Select c From Carvoaria c Where c.processo.pkProcesso = :pkProcesso" )
public class Carvoaria implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkCarvoaria;


	/**
	 * Área da Carvoaria..
	 */

	private Double areaCarvoaria;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Licenca.class )
	@JoinColumn( name = "fklicenca" )
	private Licenca licenca;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkprocesso" )
	private Processo processo;
	
	/**
	 * Retorna o valor do pkCarvoaria.
	 * 
	 * @return Integer
	 */
	public Integer getPkCarvoaria() {
		return this.pkCarvoaria;
	}

	/**
	 * Define o valor do atributo pkCarvoaria.
	 * 
	 * @param pkCarvoaria
	 *            Integer
	 */
	public void setPkCarvoaria( Integer pkCarvoaria ) {
		this.pkCarvoaria = pkCarvoaria;
	}


	/**
	 * Retorna o valor da areaCarvoaria.
	 * 
	 * @return Double
	 */
	public Double getAreaCarvoaria() {
		return areaCarvoaria;
	}

	/**
	 * Define o valor do atributo areaCarvoaria.
	 * 
	 * @param areaCarvoaria
	 *            Double
	 */
	public void setAreaCarvoaria( Double areaCarvoaria ) {
		this.areaCarvoaria = areaCarvoaria;
	}


	/**
	 * Define o valor do atributo/objeto licenca.
	 * 
	 * @param licenca
	 *            Licenca
	 */
	public void setLicenca( Licenca licenca ) {
		this.licenca = licenca;
	}

	/**
	 * Retorna o valor do objeto licenca.
	 * 
	 * @return Licenca
	 */
	public Licenca getLicenca() {
		return this.licenca;
	}

	/**
	 * Define o valor do atributo/objeto processo.
	 * 
	 * @param processo
	 *            Processo
	 */
	public void setProcesso( Processo processo ) {
		this.processo = processo;
	}

	/**
	 * Retorna o valor do objeto processo.
	 * 
	 * @return Processo
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkCarvoaria = [" + this.pkCarvoaria + "], area da carvoaria = ["+ this.areaCarvoaria + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Carvoaria> findAll() {
		String order[] = { "distanciaFonteMateria" };
		return QueryUtil.findAll( Carvoaria.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<Carvoaria> findAll( Filter filter ) {
		return new PageIterator<Carvoaria>( Carvoaria.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Carvoaria
	 */
	public static Carvoaria findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Carvoaria.class, pk );
	}

	public static Carvoaria findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findCarvoariaByProcesso", map, em );
	}
}
