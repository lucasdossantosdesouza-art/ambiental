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
 * Title: Model de representação da entidade AproveitamentoLenhosoAAVencidaDestinoMaterial.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre um Aproveitamento Lenhoso de uma AA Vencida,o
 * DestinoMaterial e a Essencia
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
 * @see AproveitamentoLenhosoAAVencida
 * @see Essencia
 */

@Entity
@Table( name = "f_aproveitamentoLenhosoAAVencidaDestinoMaterial" )
@NamedQuery( name = "findAproveitamentoLenhosoAAVencidaDestinoMaterialByAproveitamentoLenhosoAAVencida", query = "Select alvdm From AproveitamentoLenhosoAAVencidaDestinoMaterial alvdm Where alvdm.aproveitamentoLenhosoAAVencida.pkAproveitamentoLenhosoAAVencida = :pkAproveitamentoLenhosoAAVencida" )
public class AproveitamentoLenhosoAAVencidaDestinoMaterial implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkAproveitamentoLenhosoAAVencidaDestinoMaterial;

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
	@ManyToOne( targetEntity = AproveitamentoLenhosoAAVencida.class )
	@JoinColumn( name = "fkAproveitamentoLenhosoAAVencida" )
	private AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Essencia.class )
	@JoinColumn( name = "fkEssencia" )
	private Essencia essencia;

	/**
	 * Retorna o valor do pkAproveitamentoLenhosoAAVencidaDestinoMaterial.
	 * 
	 * @return Integer
	 */
	public Integer getPkAproveitamentoLenhosoAAVencidaDestinoMaterial() {
		return this.pkAproveitamentoLenhosoAAVencidaDestinoMaterial;
	}

	/**
	 * Define o valor do atributo pkAproveitamentoLenhosoAAVencidaDestinoMaterial.
	 * 
	 * @param pkAproveitamentoLenhosoAAVencidaDestinoMaterial
	 *            Integer
	 */
	public void setPkAproveitamentoLenhosoAAVencidaDestinoMaterial( Integer pkAproveitamentoLenhosoAAVencidaDestinoMaterial ) {
		this.pkAproveitamentoLenhosoAAVencidaDestinoMaterial =
				pkAproveitamentoLenhosoAAVencidaDestinoMaterial;
	}

	/**
	 * Define o valor do atributo/objeto aproveitamentoLenhosoAAVencida.
	 * 
	 * @param aproveitamentoLenhosoAAVencida
	 *            AproveitamentoLenhosoAAVencida
	 */
	public void setAproveitamentoLenhosoAAVencida( AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida ) {
		this.aproveitamentoLenhosoAAVencida = aproveitamentoLenhosoAAVencida;
	}

	/**
	 * Retorna o valor do objeto aproveitamentoLenhosoAAVencida.
	 * 
	 * @return AproveitamentoLenhosoAAVencida
	 */
	public AproveitamentoLenhosoAAVencida getAproveitamentoLenhosoAAVencida() {
		return this.aproveitamentoLenhosoAAVencida;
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
		return "pkAproveitamentoLenhosoAAVencidaDestinoMaterial = ["
				+ this.pkAproveitamentoLenhosoAAVencidaDestinoMaterial + "], serraria = [" + this.serraria
				+ "], palanquesMouroes = [" + this.palanquesMouroes + "], postesLascas = ["
				+ this.postesLascas + "], esticadoresFirmes = [" + this.esticadoresFirmes + "], lenha = ["
				+ this.lenha + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AproveitamentoLenhosoAAVencidaDestinoMaterial> findAll() {
		String order[] = { "serraria" };
		return QueryUtil.findAll( AproveitamentoLenhosoAAVencidaDestinoMaterial.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<AproveitamentoLenhosoAAVencidaDestinoMaterial> findAll( Filter filter ) {
		return new PageIterator<AproveitamentoLenhosoAAVencidaDestinoMaterial>( AproveitamentoLenhosoAAVencidaDestinoMaterial.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AproveitamentoLenhosoAAVencidaDestinoMaterial
	 */
	public static AproveitamentoLenhosoAAVencidaDestinoMaterial findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( AproveitamentoLenhosoAAVencidaDestinoMaterial.class, pk );
	}

	public static List<AproveitamentoLenhosoAAVencidaDestinoMaterial> findAllByAproveitamentoLenhosoAAVencida( AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida ) {
		Map<String, Object> map = new Hashtable<String, Object>( 1 );
		map.put( "pkAproveitamentoLenhosoAAVencida", aproveitamentoLenhosoAAVencida.getPkAproveitamentoLenhosoAAVencida() );

		return QueryUtil.getResultListFromNamedQuery( "findAproveitamentoLenhosoAAVencidaDestinoMaterialByAproveitamentoLenhosoAAVencida", map );
	}

}
