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
 * Title: Model de representação da entidade SupressaoVegetalDestinoMaterial.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre uma Supressão Vegetal e o DestinoMaterial e a
 * Essencia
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
 * @see SupressaoVegetal
 * @see Essencia
 */

@Entity
@Table( name = "f_supressaoVegetalDestinoMaterial" )
@NamedQuery( name = "findSupressaoVegetalDestinoMaterialBySupressaoVegetal", query = "Select svdm From SupressaoVegetalDestinoMaterial svdm Where svdm.supressaoVegetal.pkSupressaoVegetal = :pkSupressaoVegetal" )
public class SupressaoVegetalDestinoMaterial implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkSupressaoVegetalDestinoMaterial;

	/**
	 * Volume para Serraria do Destino do Material da Supressão Vegetal..
	 */

	private Double serraria;

	/**
	 * Volume para Palanques/Mourões do Destino do Material da Supressão Vegetal..
	 */
	private Double palanquesMouroes;

	/**
	 * Volume para Postes/Lascas do Destino do Material da Supressão Vegetal..
	 */

	private Double postesLascas;

	/**
	 * Volume para Esticadores Firmes do Destino do Material da Supressão Vegetal..
	 */

	private Double esticadoresFirmes;

	/**
	 * Volume para Lenha do Destino do Material da Supressão Vegetal..
	 */

	private Double lenha;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = SupressaoVegetal.class )
	@JoinColumn( name = "fkSupressaoVegetal" )
	private SupressaoVegetal supressaoVegetal;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Essencia.class )
	@JoinColumn( name = "fkEssencia" )
	private Essencia essencia;

	/**
	 * Retorna o valor do pkSupressaoVegetalDestinoMaterial.
	 * 
	 * @return Integer
	 */
	public Integer getPkSupressaoVegetalDestinoMaterial() {
		return this.pkSupressaoVegetalDestinoMaterial;
	}

	/**
	 * Define o valor do atributo pkSupressaoVegetalDestinoMaterial.
	 * 
	 * @param pkSupressaoVegetalDestinoMaterial
	 *            Integer
	 */
	public void setPkSupressaoVegetalDestinoMaterial( Integer pkSupressaoVegetalDestinoMaterial ) {
		this.pkSupressaoVegetalDestinoMaterial = pkSupressaoVegetalDestinoMaterial;
	}

	/**
	 * Define o valor do atributo/objeto supressaoVegetal.
	 * 
	 * @param supressaoVegetal
	 *            SupressaoVegetal
	 */
	public void setSupressaoVegetal( SupressaoVegetal supressaoVegetal ) {
		this.supressaoVegetal = supressaoVegetal;
	}

	/**
	 * Retorna o valor do objeto supressaoVegetal.
	 * 
	 * @return SupressaoVegetal
	 */
	public SupressaoVegetal getSupressaoVegetal() {
		return this.supressaoVegetal;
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

	public Double getSerraria() {
		return serraria;
	}

	public void setSerraria( Double serraria ) {
		this.serraria = serraria;
	}

	public Double getPalanquesMouroes() {
		return palanquesMouroes;
	}

	public void setPalanquesMouroes( Double palanquesMouroes ) {
		this.palanquesMouroes = palanquesMouroes;
	}

	public Double getPostesLascas() {
		return postesLascas;
	}

	public void setPostesLascas( Double postesLascas ) {
		this.postesLascas = postesLascas;
	}

	public Double getEsticadoresFirmes() {
		return esticadoresFirmes;
	}

	public void setEsticadoresFirmes( Double esticadoresFirmes ) {
		this.esticadoresFirmes = esticadoresFirmes;
	}

	public Double getLenha() {
		return lenha;
	}

	public void setLenha( Double lenha ) {
		this.lenha = lenha;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkSupressaoVegetalDestinoMaterial = [" + this.pkSupressaoVegetalDestinoMaterial
				+ "], serraria = [" + this.serraria + "], palanquesMouroes = [" + this.palanquesMouroes
				+ "], postesLascas = [" + this.postesLascas + "], esticadoresFirmes = ["
				+ this.esticadoresFirmes + "], lenha = [" + this.lenha + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<SupressaoVegetalDestinoMaterial> findAll() {
		String order[] = { "serraria" };
		return QueryUtil.findAll( SupressaoVegetalDestinoMaterial.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<SupressaoVegetalDestinoMaterial> findAll( Filter filter ) {
		return new PageIterator<SupressaoVegetalDestinoMaterial>( SupressaoVegetalDestinoMaterial.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return SupressaoVegetalDestinoMaterial
	 */
	public static SupressaoVegetalDestinoMaterial findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( SupressaoVegetalDestinoMaterial.class, pk );
	}

	public static List<SupressaoVegetalDestinoMaterial> findAllBySupressaoVegetal( SupressaoVegetal supressaoVegetal ) {
		Map<String, Object> map = new Hashtable<String, Object>( 1 );
		map.put( "pkSupressaoVegetal", supressaoVegetal.getPkSupressaoVegetal() );

		return QueryUtil.getResultListFromNamedQuery( "findSupressaoVegetalDestinoMaterialBySupressaoVegetal", map );
	}

}
