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
 * Title: Model de representação da entidade AproveitamentoLenhosoPequenoVolumeQtdeExploravel.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre um AproveitamentoLenhosoPequenoVolume, a
 * QuantidadeExploravel e a Essencia
 * </p>
 * <p>
 * Copyright: SGI/Imasul. Copyright (c) 2012
 * </p>
 * <p>
 * Company: SGI/Imasul
 * </p>
 * 
 * @author Marcelo Cancini de Souza
 * @version 1.0
 * @see AproveitamentoLenhosoPequenoVolume
 * @see Essencia
 */

@Entity
@Table( name = "f_aproveitamentoLenhosoPequenoVolumeQtdeExploravel" )
@NamedQuery( name = "findAproveitamentoLenhosoPequenoVolumeQtdeExploravelByAproveitamentoLenhosoPequenoVolume", query = "Select alpvqe From AproveitamentoLenhosoPequenoVolumeQtdeExploravel alpvqe Where alpvqe.aproveitamentoLenhosoPequenoVolume.pkAproveitamentoLenhosoPequenoVolume = :pkAproveitamentoLenhosoPequenoVolume" )
public class AproveitamentoLenhosoPequenoVolumeQtdeExploravel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel;

	/**
	 * Volume Total Exploravel da Essencia para o Aproveitamento Lenhoso de Pequeno Volume..
	 */

	private Double volumeExploravel;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = AproveitamentoLenhosoPequenoVolume.class )
	@JoinColumn( name = "fkAproveitamentoLenhosoPequenoVolume" )
	private AproveitamentoLenhosoPequenoVolume aproveitamentoLenhosoPequenoVolume;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Essencia.class )
	@JoinColumn( name = "fkEssencia" )
	private Essencia essencia;

	/**
	 * Retorna o valor do pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel.
	 * 
	 * @return Integer
	 */
	public Integer getPkAproveitamentoLenhosoPequenoVolumeQtdeExploravel() {
		return this.pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel;
	}

	/**
	 * Define o valor do atributo pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel.
	 * 
	 * @param pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel
	 *            Integer
	 */
	public void setPkAproveitamentoLenhosoPequenoVolumeQtdeExploravel( Integer pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel ) {
		this.pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel =
				pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel;
	}

	/**
	 * Define o valor do atributo/objeto aproveitamentoLenhosoPequenoVolume.
	 * 
	 * @param aproveitamentoLenhosoPequenoVolume
	 *            AproveitamentoLenhosoPequenoVolume
	 */
	public void setAproveitamentoLenhosoPequenoVolume( AproveitamentoLenhosoPequenoVolume aproveitamentoLenhosoPequenoVolume ) {
		this.aproveitamentoLenhosoPequenoVolume = aproveitamentoLenhosoPequenoVolume;
	}

	/**
	 * Retorna o valor do objeto aproveitamentoLenhosoPequenoVolume.
	 * 
	 * @return AproveitamentoLenhosoPequenoVolume
	 */
	public AproveitamentoLenhosoPequenoVolume getAproveitamentoLenhosoPequenoVolume() {
		return this.aproveitamentoLenhosoPequenoVolume;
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
		return "pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel = ["
				+ this.pkAproveitamentoLenhosoPequenoVolumeQtdeExploravel + "], volumeExploravel = ["
				+ this.volumeExploravel + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> findAll() {
		String order[] = { "volumeExploravel" };
		return QueryUtil.findAll( AproveitamentoLenhosoPequenoVolumeQtdeExploravel.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> findAll( Filter filter ) {
		return new PageIterator<AproveitamentoLenhosoPequenoVolumeQtdeExploravel>( AproveitamentoLenhosoPequenoVolumeQtdeExploravel.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AproveitamentoLenhosoPequenoVolumeQtdeExploravel
	 */
	public static AproveitamentoLenhosoPequenoVolumeQtdeExploravel findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( AproveitamentoLenhosoPequenoVolumeQtdeExploravel.class, pk );
	}

	public static List<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> findAllByAproveitamentoLenhosoPequenoVolume( AproveitamentoLenhosoPequenoVolume aproveitamentoLenhosoPequenoVolume ) {
		Map<String, Object> map = new Hashtable<String, Object>( 1 );
		map.put( "pkAproveitamentoLenhosoPequenoVolume", aproveitamentoLenhosoPequenoVolume.getPkAproveitamentoLenhosoPequenoVolume() );

		return QueryUtil.getResultListFromNamedQuery( "findAproveitamentoLenhosoPequenoVolumeQtdeExploravelByAproveitamentoLenhosoPequenoVolume", map );
	}

}
