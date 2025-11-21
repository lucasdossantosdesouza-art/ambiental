package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Bacia;
import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TctImovelBeneficiado.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre um tct e os imóveis beneficiados ao titulo de cotas
 * (tct)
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
 * @see Tct
 * @see Imovel
 */

@Entity
@Table( name = "f_tctImovelBeneficiado" )
@NamedQuery( name = "findTctImovelBeneficiadoByTct", query = "Select tib From TctImovelBeneficiado tib Where tib.tct.pkTct = :pkTct" )
public class TctImovelBeneficiado implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkTctImovelBeneficiado;

	/**
	 * Número de Cotas em (ha)..
	 */

	private Double cotas;

	/**
	 * MicroBacia do Imóvel..
	 */

	@Column( length = 50 )
	private String microbaciaImovel;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Tct.class )
	@JoinColumn( name = "fkTct" )
	private Tct tct;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Imovel.class )
	@JoinColumn( name = "fkImovel" )
	private Imovel imovel;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Bacia.class )
	@JoinColumn( name = "fkBacia" )
	private Bacia bacia;

	/**
	 * Retorna o valor do pkTctImovelBeneficiado.
	 * 
	 * @return Integer
	 */
	public Integer getPkTctImovelBeneficiado() {
		return this.pkTctImovelBeneficiado;
	}

	/**
	 * Define o valor do atributo pkTctImovelBeneficiado.
	 * 
	 * @param pkTctImovelBeneficiado
	 *            Integer
	 */
	public void setPkTctImovelBeneficiado( Integer pkTctImovelBeneficiado ) {
		this.pkTctImovelBeneficiado = pkTctImovelBeneficiado;
	}

	/**
	 * Define o valor do atributo/objeto tct.
	 * 
	 * @param tct
	 *            Tct
	 */
	public void setTct( Tct tct ) {
		this.tct = tct;
	}

	/**
	 * Retorna o valor do objeto tct.
	 * 
	 * @return Tct
	 */
	public Tct getTct() {
		return this.tct;
	}

	/**
	 * Define o valor do atributo/objeto essencia.
	 * 
	 * @param imovel
	 *            Imovel
	 */
	public void setImovel( Imovel imovel ) {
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
	 * Retorna o valor do objeto bacia.
	 * 
	 * @return Bacia
	 */
	public Bacia getBacia() {
		return bacia;
	}

	/**
	 * Define o valor do atributo/objeto bacia.
	 * 
	 * @param bacia
	 *            Bacia
	 */
	public void setBacia( Bacia bacia ) {
		this.bacia = bacia;
	}

	public Double getCotas() {
		return cotas;
	}

	public void setCotas( Double cotas ) {
		this.cotas = cotas;
	}

	public String getMicrobaciaImovel() {
		return microbaciaImovel;
	}

	public void setMicrobaciaImovel( String microbaciaImovel ) {
		this.microbaciaImovel = microbaciaImovel;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTctImovelBeneficiado = [" + this.pkTctImovelBeneficiado + "], cotas = [" + this.cotas
				+ "], microbacia = [" + this.microbaciaImovel + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TctImovelBeneficiado> findAll() {
		String order[] = { "cotas" };
		return QueryUtil.findAll( TctImovelBeneficiado.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<TctImovelBeneficiado> findAll( Filter filter ) {
		return new PageIterator<TctImovelBeneficiado>( TctImovelBeneficiado.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TctImovelBeneficiado
	 */
	public static TctImovelBeneficiado findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( TctImovelBeneficiado.class, pk );
	}

	public static List<TctImovelBeneficiado> findAllByTct( Tct tct ) {
		Map<String, Object> map = new Hashtable<String, Object>( 1 );
		map.put( "pkTct", tct.getPkTct() );

		return QueryUtil.getResultListFromNamedQuery( "findTctImovelBeneficiadoByTct", map );
	}

}
