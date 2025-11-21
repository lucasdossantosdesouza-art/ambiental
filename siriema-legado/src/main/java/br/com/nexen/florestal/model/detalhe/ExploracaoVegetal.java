package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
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
 * Title: Model de representação da entidade ExploracaoVegetal.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de Exploração Vegetal ou
 * solicitação de Corte De Árvores Nativas Isoladas Convertidas Para Uso Alternativo Do Solo que usarão as
 * mesmas classes/tabelas, pois são identicas para o Imasul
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
 * @see ExploracaoVegetalDestinoMaterial
 * @see Licenca
 * @see Processo
 * @see Essencia
 * @see Imovel
 */

@Entity
@Table( name = "f_exploracaoVegetal" )
@NamedQuery( name = "findExploracaoVegetalByProcesso", query = "Select ev From ExploracaoVegetal ev Where ev.processo.pkProcesso = :pkProcesso" )
public class ExploracaoVegetal implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkExploracaoVegetal;

	/**
	 * Área Remanescente do Imóvel..
	 */

	private Double areaRemanescente;

	/**
	 * Outras Áreas Não Passíveis de Supressão Vegetal na Propriedade..
	 */

	private Double outrasAreas;

	/**
	 * Formação Vegetal Autorizada..
	 */

	@Column( length = 80 )
	private String formacaoVegetalAutorizada;

	/**
	 * Área Autorizada para Aproveitamento Lenhoso..
	 */

	private Double areaAutorizada;

	/**
	 * Volume Total Autorizado..
	 */

	private Double volumeTotalAutorizado;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

	private Long numeroArt;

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
	 * Retorna o valor do pkExploracaoVegetal.
	 * 
	 * @return Integer
	 */
	public Integer getPkExploracaoVegetal() {
		return this.pkExploracaoVegetal;
	}

	/**
	 * Define o valor do atributo pkExploracaoVegetal.
	 * 
	 * @param pkExploracaoVegetal
	 *            Integer
	 */
	public void setPkExploracaoVegetal( Integer pkExploracaoVegetal ) {
		this.pkExploracaoVegetal = pkExploracaoVegetal;
	}

	public Double getAreaRemanescente() {
		return areaRemanescente;
	}

	public void setAreaRemanescente( Double areaRemanescente ) {
		this.areaRemanescente = areaRemanescente;
	}

	public Double getOutrasAreas() {
		return outrasAreas;
	}

	public void setOutrasAreas( Double outrasAreas ) {
		this.outrasAreas = outrasAreas;
	}

	public String getFormacaoVegetalAutorizada() {
		return formacaoVegetalAutorizada;
	}

	public void setFormacaoVegetalAutorizada( String formacaoVegetalAutorizada ) {
		this.formacaoVegetalAutorizada = formacaoVegetalAutorizada;
	}

	public Double getAreaAutorizada() {
		return this.areaAutorizada;
	}

	public void setAreaAutorizada( Double areaAutorizada ) {
		this.areaAutorizada = areaAutorizada;
	}

	public Double getVolumeTotalAutorizado() {
		return volumeTotalAutorizado;
	}

	public void setVolumeTotalAutorizado( Double volumeTotalAutorizado ) {
		this.volumeTotalAutorizado = volumeTotalAutorizado;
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

	public List<ExploracaoVegetalDestinoMaterial> getExploracaoVegetalDestinosMateriais() {
		return ExploracaoVegetalDestinoMaterial.findAllByExploracaoVegetal( this );
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkExploracaoVegetal = [" + this.pkExploracaoVegetal + "], areaRemanescente = ["
				+ this.areaRemanescente + "], outrasAreas = [" + this.outrasAreas
				+ "], formacaoVegetalAutorizada = [" + this.formacaoVegetalAutorizada
				+ "], areaAutorizada = [" + this.areaAutorizada + "], volumeTotalAutorizado = ["
				+ this.volumeTotalAutorizado + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ExploracaoVegetal> findAll() {
		String order[] = { "volumeTotalAutorizado" };
		return QueryUtil.findAll( ExploracaoVegetal.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<ExploracaoVegetal> findAll( Filter filter ) {
		return new PageIterator<ExploracaoVegetal>( ExploracaoVegetal.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ExploracaoVegetal
	 */
	public static ExploracaoVegetal findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( ExploracaoVegetal.class, pk );
	}

	public static ExploracaoVegetal findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findExploracaoVegetalByProcesso", map, em );
	}

	public Long getNumeroArt() {
		return numeroArt;
	}

	public void setNumeroArt(Long numeroArt) {
		this.numeroArt = numeroArt;
	}
}
