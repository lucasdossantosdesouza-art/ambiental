package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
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
 * Title: Model de representação da entidade AproveitamentoLenhosoPequenoVolume.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para o Informativo de Aproveitamento de Pequeno
 * Volume de Material Lenhoso Para Uso Exclusivo Interno ao Imóvel Rural
 * </p>
 * <p>
 * Copyright: SGI/Imasul. Copyright (c) 2012
 * </p>
 * <p>
 * Company: SGI/Imasul
 * </p>
 * 
 * @author Marcelo Cancini de Souza
 * @version 1.1
 * @see AproveitamentoLenhosoPequenoVolumeQtdeExploravel
 * @see Licenca
 * @see Processo
 * @see Essencia
 * @see Imovel
 */

@Entity
@Table( name = "f_aproveitamentoLenhosoPequenoVolume" )
@NamedQuery( name = "findAproveitamentoLenhosoPequenoVolumeByProcesso", query = "Select alpv From AproveitamentoLenhosoPequenoVolume alpv Where alpv.processo.pkProcesso = :pkProcesso" )
public class AproveitamentoLenhosoPequenoVolume implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkAproveitamentoLenhosoPequenoVolume;

	/**
	 * Descrição de Acesso ao Imóvel..
	 */

	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String descricaoAcessoImovel;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Licenca.class)
	@JoinColumn( name = "fklicenca" )
	private Licenca licenca;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Processo.class)
	@JoinColumn( name = "fkprocesso" )
	private Processo processo;

	/**
	 * Retorna o valor do pkAproveitamentoLenhosoPequenoVolume.
	 * 
	 * @return Integer
	 */
	public Integer getPkAproveitamentoLenhosoPequenoVolume() {
		return this.pkAproveitamentoLenhosoPequenoVolume;
	}

	/**
	 * Define o valor do atributo pkAproveitamentoLenhosoPequenoVolume.
	 * 
	 * @param pkAproveitamentoLenhosoPequenoVolume
	 *            Integer
	 */
	public void setPkAproveitamentoLenhosoPequenoVolume( Integer pkAproveitamentoLenhosoPequenoVolume ) {
		this.pkAproveitamentoLenhosoPequenoVolume = pkAproveitamentoLenhosoPequenoVolume;
	}

	public String getDescricaoAcessoImovel() {
		return descricaoAcessoImovel;
	}

	public void setDescricaoAcessoImovel( String descricaoAcessoImovel ) {
		this.descricaoAcessoImovel = descricaoAcessoImovel;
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

	public List<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> getAproveitamentoLenhosoPequenoVolumeQtdeExploraveis() {
		return AproveitamentoLenhosoPequenoVolumeQtdeExploravel.findAllByAproveitamentoLenhosoPequenoVolume( this );
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkAproveitamentoLenhosoPequenoVolume = [" + this.pkAproveitamentoLenhosoPequenoVolume
				+ "],  descricaoAcessoImovel = [" + this.descricaoAcessoImovel + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AproveitamentoLenhosoPequenoVolume> findAll() {
		String order[] = { "descricaoAcessoImovel" };
		return QueryUtil.findAll( AproveitamentoLenhosoPequenoVolume.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<AproveitamentoLenhosoPequenoVolume> findAll( Filter filter ) {
		return new PageIterator<AproveitamentoLenhosoPequenoVolume>( AproveitamentoLenhosoPequenoVolume.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AproveitamentoLenhosoPequenoVolume
	 */
	public static AproveitamentoLenhosoPequenoVolume findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( AproveitamentoLenhosoPequenoVolume.class, pk );
	}

	public static AproveitamentoLenhosoPequenoVolume findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findAproveitamentoLenhosoPequenoVolumeByProcesso", map, em );
	}

	public static AproveitamentoLenhosoPequenoVolume findByProcesso( Processo processo) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findAproveitamentoLenhosoPequenoVolumeByProcesso", map);
	}
}
