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

import br.com.nexen.florestal.model.Essencia;
import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade ManejoFlorestal.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de Plano de Manejo Florestal
 * Sustentável - PMFS
 * </p>
 * <p>
 * Copyright: SGI/Imasul. Copyright (c) 2011
 * </p>
 * <p>
 * Company: SGI/Imasul
 * </p>
 * 
 * @author Marcelo Cancini de Souza
 * @version 1.1
 * @see ManejoFlorestalVolumeExploravel
 * @see Licenca
 * @see Processo
 * @see Essencia
 * @see Imovel
 */

@Entity
@Table( name = "f_manejoFlorestal" )
@NamedQuery( name = "findManejoFlorestalByProcesso", query = "Select mf From ManejoFlorestal mf Where mf.processo.pkProcesso = :pkProcesso" )
public class ManejoFlorestal implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkManejoFlorestal;

	/**
	 * Área Autorizada para o Manejo Florestal..
	 */

	private Double areaAutorizada;

	/**
	 * Número de Etapas/Talhões a ser Explorado no Manejo Florestal..
	 */

	private Integer numeroEtapa;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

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
	 * Retorna o valor do pkManejoFlorestal.
	 * 
	 * @return Integer
	 */
	public Integer getPkManejoFlorestal() {
		return this.pkManejoFlorestal;
	}

	/**
	 * Define o valor do atributo pkManejoFlorestal.
	 * 
	 * @param pkManejoFlorestal
	 *            Integer
	 */
	public void setPkManejoFlorestal( Integer pkManejoFlorestal ) {
		this.pkManejoFlorestal = pkManejoFlorestal;
	}

	public Double getAreaAutorizada() {
		return this.areaAutorizada;
	}

	public void setAreaAutorizada( Double areaAutorizada ) {
		this.areaAutorizada = areaAutorizada;
	}

	public Integer getNumeroEtapa() {
		return numeroEtapa;
	}

	public void setNumeroEtapa( Integer numeroEtapa ) {
		this.numeroEtapa = numeroEtapa;
	}

	public Integer getDistanciaImasul() {
		return distanciaImasul;
	}

	public void setDistanciaImasul( Integer distanciaImasul ) {
		this.distanciaImasul = distanciaImasul;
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

	public List<ManejoFlorestalVolumeExploravel> getManejoFlorestalVolumesExploraveis() {
		return ManejoFlorestalVolumeExploravel.findAllByManejoFlorestal( this );
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkManejoFlorestal = [" + this.pkManejoFlorestal + "],  areaAutorizada = ["
				+ this.areaAutorizada + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ManejoFlorestal> findAll() {
		String order[] = { "areaAutorizada" };
		return QueryUtil.findAll( ManejoFlorestal.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<ManejoFlorestal> findAll( Filter filter ) {
		return new PageIterator<ManejoFlorestal>( ManejoFlorestal.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ManejoFlorestal
	 */
	public static ManejoFlorestal findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( ManejoFlorestal.class, pk );
	}

	public static ManejoFlorestal findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findManejoFlorestalByProcesso", map, em );
	}
}
