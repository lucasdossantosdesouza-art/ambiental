package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TipoEmpreendimento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa os papeis que um imovel pode assumir em um empreendimento .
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
 * @see TipoEmpreendimento
 * @see Empreendimento
 */

@Entity
@Table( name = "f_TipoEmpreendimento" )
@NamedQuery(name = "findAllWithBlocoDetalhamento", query = "Select te From TipoEmpreendimento te where te in"
		+ " (Select tpte.tipoEmpreendimento from TipoProcessoTipoEmpreendimento tpte"
		+ "  Where tpte in (Select ped.tipoProcessoTipoEmpreendimento From ProcessoEmpreendimentoDetalhamento ped))"
		+ "  And te.ativo = true"
		+ "  Order by te.nome")
public class TipoEmpreendimento implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 9102900481062510511L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkTipoEmpreendimento;

	/**
	 * Numero do item desse tipo empreendimento na tabela anexa ao manual de licenciamento
	 */
	private String item;

	/**
	 * Nome do papel do empreendimento do imóvel..
	 */
	private String nome;

	/**
	 * Descrição do papel do empreendimento do imóvel..
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String descricao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Topologia.class )
	@JoinColumn( name = "fkTopologia" )
	private Topologia topologia;

	/**
	 * Shapefile Obrigatório ou Opcional..
	 */
	private Boolean shapefile;

	/**
	 * Retorna o valor ativo ou inatio da entidade.
	 */
	private Boolean ativo;

	private Boolean impedeProcesso;

	/**
	 * Retorna o valor do pkTipoEmpreendimento.
	 *
	 * @return Integer
	 */
	public Integer getPkTipoEmpreendimento() {
		return this.pkTipoEmpreendimento;
	}

	/**
	 * Define o valor do atributo pkTipoEmpreendimentoImovel.
	 *
	 * @param pkTipoEmpreendimentoImovel
	 *            Integer
	 */
	public void setPkTipoEmpreendimento( Integer pkTipoEmpreendimento ) {
		this.pkTipoEmpreendimento = pkTipoEmpreendimento;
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
	 * @param item the item to set
	 */
	public void setItem( String item ) {
		this.item = item;
	}

	/**
	 * @return the item
	 */
	public String getItem() {
		return item;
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

	public Boolean isShapefile() {
		return shapefile;
	}

	public Boolean getShapefile() {
		return shapefile;
	}

	public void setShapefile( Boolean shapefile ) {
		this.shapefile = shapefile;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 *
	 * @return String
	 */
	public String toString() {
		return "pkTipoEmpreendimento = [" + this.pkTipoEmpreendimento + "], nome = [" + this.nome
				+ "], descricao = [" + this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 *
	 * @return Iterator
	 */
	public static Iterator<TipoEmpreendimento> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<TipoEmpreendimento> findAll( TipoEmpreendimento.class, order ).listIterator();
	}

	public static PageIterator<TipoEmpreendimento> findAll( Filter filter ) {
		return new PageIterator<TipoEmpreendimento>( TipoEmpreendimento.class, filter );
	}

	/**
	 * Método para recuperar uma lista de Tipos de Empreendimentos que possuem Bloco de Detalhamento
	 *
	 * @param
	 * @return
	 */
	public static List<TipoEmpreendimento> findAllWithBlocoDetalhamento() {
		return QueryUtil.<TipoEmpreendimento> getResultListFromNamedQuery("findAllWithBlocoDetalhamento");
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 *
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoEmpreendimento
	 */
	public static TipoEmpreendimento findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( TipoEmpreendimento.class, pk );
	}

	public Topologia getTopologia() {
		return topologia;
	}

	public void setTopologia( Topologia topologia ) {
		this.topologia = topologia;
	}

	public String getNomeTopologia() {
		return this.topologia.getNome();
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public Boolean getImpedeProcesso() {
		return impedeProcesso;
	}

	public void setImpedeProcesso(Boolean impedeProcesso) {
		this.impedeProcesso = impedeProcesso;
	}
}
