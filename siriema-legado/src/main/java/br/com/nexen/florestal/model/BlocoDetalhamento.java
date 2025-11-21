package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade BlocoDetalhamento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um bloco de detalhamento a ser utilizado na configuracao de um tipo
 * de processo.
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia
 * @version 1.0
 * @see ProcessoEmpreendimentoDetalhamento
 */

@Entity
@Table( name = "f_BlocoDetalhamento" )
@NamedQueries( {
		@NamedQuery( name = "findAllPorTipoEmpreendimento", query = "select obj from BlocoDetalhamento obj, ProcessoEmpreendimentoDetalhamento ped, TipoProcessoTipoEmpreendimento tpte "
				+ " where obj.pkBlocoDetalhamento = ped.blocoDetalhamento.pkBlocoDetalhamento "
				+ " and ped.tipoProcessoTipoEmpreendimento.pkTipoProcessoTipoEmpreendimento = tpte.pkTipoProcessoTipoEmpreendimento"
				+ " and tpte.tipoEmpreendimento.pkTipoEmpreendimento = :pkTipoEmpreendimento " ),
		@NamedQuery( name = "findPorTipoEmpreendimento", query = "select obj from BlocoDetalhamento obj, ProcessoEmpreendimentoDetalhamento ped, TipoProcessoTipoEmpreendimento tpte "
				+ " where obj.pkBlocoDetalhamento = ped.blocoDetalhamento.pkBlocoDetalhamento "
				+ " and ped.tipoProcessoTipoEmpreendimento.pkTipoProcessoTipoEmpreendimento = tpte.pkTipoProcessoTipoEmpreendimento"
				+ " and tpte.tipoEmpreendimento.pkTipoEmpreendimento = :pkTipoEmpreendimento " ),
		@NamedQuery( name = "findPorTipoEmpreendimentoTipoProcesso", query = "select obj from BlocoDetalhamento obj, ProcessoEmpreendimentoDetalhamento ped, TipoProcessoTipoEmpreendimento tpte "
				+ " where obj.pkBlocoDetalhamento = ped.blocoDetalhamento.pkBlocoDetalhamento "
				+ " and ped.tipoProcessoTipoEmpreendimento.pkTipoProcessoTipoEmpreendimento = tpte.pkTipoProcessoTipoEmpreendimento"
				+ " and tpte.tipoEmpreendimento.pkTipoEmpreendimento = :pkTipoEmpreendimento and ped.tipoProcessoTipoEmpreendimento.tipoProcesso.pkTipoProcesso = :pkTipoProcesso" ), } )
public class BlocoDetalhamento implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6785949431092909370L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkBlocoDetalhamento;

	/**
	 * Nome do bloco de detalhamento.
	 */
	@Column( length = 80 )
	private String nome;

	/**
	 * Descrição do bloco de detalhamento.
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String descricao;

	/**
	 * Model do Bloco de Detalhamento.
	 */
	@Column( length = 80 )
	private String model;

	/**
	 * Model do Bloco de Detalhamento.
	 */
	@Column( length = 80 )
	private String persistFacade;

	@Column( length = 80 )
	private String loadFacade;

	@Column( length = 80 )
	private String deleteFacade;

	/**
	 * Url da página do Bloco de Detalhamento..
	 */
	@Column( length = 80 )
	private String url;

	/**
	 * Retorna o valor do pkBlocoDetalhamento.
	 * 
	 * @return Integer
	 */
	public Integer getPkBlocoDetalhamento() {
		return this.pkBlocoDetalhamento;
	}

	/**
	 * Define o valor do atributo pkBlocoDetalhamento.
	 * 
	 * @param pkBlocoDetalhamento
	 *            Integer
	 */
	public void setPkBlocoDetalhamento( Integer pkBlocoDetalhamento ) {
		this.pkBlocoDetalhamento = pkBlocoDetalhamento;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            String
	 */
	public void setNome( String nome ) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do descricao.
	 * 
	 * @return String
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * Define o valor do atributo descricao.
	 * 
	 * @param descricao
	 *            String
	 */
	public void setDescricao( String descricao ) {
		this.descricao = descricao;
	}

	/**
	 * Retorna o valor do url.
	 * 
	 * @return String
	 */
	public String getUrl() {
		return this.url;
	}

	/**
	 * Define o valor do atributo url.
	 * 
	 * @param url
	 *            String
	 */
	public void setUrl( String url ) {
		this.url = url;
	}

	public String getModel() {
		return model;
	}

	public void setModel( String model ) {
		this.model = model;
	}

	public void setPersistFacade( String persistFacade ) {
		this.persistFacade = persistFacade;
	}

	public String getPersistFacade() {
		return persistFacade;
	}

	public String getLoadFacade() {
		return loadFacade;
	}

	public void setLoadFacade( String loadFacade ) {
		this.loadFacade = loadFacade;
	}

	public void setDeleteFacade( String deleteFacade ) {
		this.deleteFacade = deleteFacade;
	}

	public String getDeleteFacade() {
		return deleteFacade;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkBlocoDetalhamento = [" + this.pkBlocoDetalhamento + "], nome = [" + this.nome
				+ "], descricao = [" + this.descricao + "], model = [" + this.model + "], url = [" + this.url
				+ "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<BlocoDetalhamento> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll( BlocoDetalhamento.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<BlocoDetalhamento> findAll( Filter filter ) {
		return new PageIterator<BlocoDetalhamento>( BlocoDetalhamento.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return BlocoDetalhamento
	 */
	public static BlocoDetalhamento findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( BlocoDetalhamento.class, pk );
	}

	public static List<BlocoDetalhamento> findAllPorTipoEmpreendimento( Integer pkTipoEmpreendimento ) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "pkTipoEmpreendimento", pkTipoEmpreendimento );
		return QueryUtil.getResultListFromNamedQuery( "findAllPorTipoEmpreendimento", criteria );
	}

	/**
	 * Método para recuperar os blocos de detalhamentos pelo tipo de empreendimento
	 * 
	 * @param pkTipoEmpreendimento
	 * @return List<BlocoDetalhamento>
	 */
	public static List<BlocoDetalhamento> findPorTipoEmpreendimento( Integer pkTipoEmpreendimento ) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "pkTipoEmpreendimento", pkTipoEmpreendimento );
		return QueryUtil.getResultListFromNamedQuery( "findPorTipoEmpreendimento", criteria );
	}

	/**
	 * Método para recuperar os blocos de detalhamentos pelo tipo de empreendimento e tipo de processo
	 * 
	 * @param pkTipoEmpreendimento
	 * @param pkTipoProcesso
	 * @return List<BlocoDetalhamento>
	 */
	public static List<BlocoDetalhamento> findPorTipoEmpreendimentoTipoProcesso( TipoProcesso tipoProcesso, TipoEmpreendimento tipoEmpreendimento ) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "pkTipoEmpreendimento", tipoEmpreendimento.getPkTipoEmpreendimento() );
		criteria.put( "pkTipoProcesso", tipoProcesso.getPkTipoProcesso() );
		return QueryUtil.getResultListFromNamedQuery( "findPorTipoEmpreendimentoTipoProcesso", criteria );
	}

}
