package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Essencia;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade ManejoFlorestalVolumeExploravel.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre um ManejoFlorestal e o VolumeExploravel e a Essencia
 * </p>
 * <p>
 * Copyright: SGI/Imasul. Copyright (c) 2011
 * </p>
 * <p>
 * Company: SGI/Imasul
 * </p>
 * 
 * @author Marcelo Cancini de Souza
 * @version 1.0
 * @see ManejoFlorestal
 * @see Essencia
 */

@Entity
@Table( name = "f_manejoFlorestalVolumeExploravel" )
@NamedQuery( name = "findManejoFlorestalVolumeExploravelByManejoFlorestal", query = "Select mfve From ManejoFlorestalVolumeExploravel mfve Where mfve.manejoFlorestal.pkManejoFlorestal = :pkManejoFlorestal" )
public class ManejoFlorestalVolumeExploravel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkManejoFlorestalVolumeExploravel;

	/**
	 * Volume Total Exploravel da Essencia para o Manejo Florestal Sustentável..
	 */

	private Double volumeExploravel;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = ManejoFlorestal.class )
	@JoinColumn( name = "fkManejoFlorestal" )
	private ManejoFlorestal manejoFlorestal;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Essencia.class )
	@JoinColumn( name = "fkEssencia" )
	private Essencia essencia;

	/**
	 * Retorna o valor do pkManejoFlorestalVolumeExploravel.
	 * 
	 * @return Integer
	 */
	public Integer getPkManejoFlorestalVolumeExploravel() {
		return this.pkManejoFlorestalVolumeExploravel;
	}

	/**
	 * Define o valor do atributo pkManejoFlorestalVolumeExploravel.
	 * 
	 * @param pkManejoFlorestalVolumeExploravel
	 *            Integer
	 */
	public void setPkManejoFlorestalVolumeExploravel( Integer pkManejoFlorestalVolumeExploravel ) {
		this.pkManejoFlorestalVolumeExploravel = pkManejoFlorestalVolumeExploravel;
	}

	/**
	 * Define o valor do atributo/objeto manejoFlorestal.
	 * 
	 * @param manejoFlorestal
	 *            ManejoFlorestal
	 */
	public void setManejoFlorestal( ManejoFlorestal manejoFlorestal ) {
		this.manejoFlorestal = manejoFlorestal;
	}

	/**
	 * Retorna o valor do objeto manejoFlorestal.
	 * 
	 * @return ManejoFlorestal
	 */
	public ManejoFlorestal getManejoFlorestal() {
		return this.manejoFlorestal;
	}

	/**
	 * Define o valor do atributo/objeto essencia.
	 * 
	 * @param essencia
	 *            Essencia
	 */
	public void setEssencia( Essencia essencia ) {
		this.essencia = essencia;
	}

	/**
	 * Retorna o valor do objeto essencia.
	 * 
	 * @return Essencia
	 */
	public Essencia getEssencia() {
		return this.essencia;
	}

	public Double getVolumeExploravel() {
		return volumeExploravel;
	}

	public void setVolumeExploravel( Double volumeExploravel ) {
		this.volumeExploravel = volumeExploravel;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkManejoFlorestalVolumeExploravel = [" + this.pkManejoFlorestalVolumeExploravel
				+ "], volumeExploravel = [" + this.volumeExploravel + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ManejoFlorestalVolumeExploravel> findAll() {
		String order[] = { "volumeExploravel" };
		return QueryUtil.findAll( ManejoFlorestalVolumeExploravel.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<ManejoFlorestalVolumeExploravel> findAll( Filter filter ) {
		return new PageIterator<ManejoFlorestalVolumeExploravel>( ManejoFlorestalVolumeExploravel.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ManejoFlorestalVolumeExploravel
	 */
	public static ManejoFlorestalVolumeExploravel findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( ManejoFlorestalVolumeExploravel.class, pk );
	}

	public static List<ManejoFlorestalVolumeExploravel> findAllByManejoFlorestal( ManejoFlorestal manejoFlorestal ) {
		Map<String, Object> map = new Hashtable<String, Object>( 1 );
		map.put( "pkManejoFlorestal", manejoFlorestal.getPkManejoFlorestal() );

		return QueryUtil.getResultListFromNamedQuery( "findManejoFlorestalVolumeExploravelByManejoFlorestal", map );
	}

}
