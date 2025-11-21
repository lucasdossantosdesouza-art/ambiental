package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TipoProcessoTipoEmpreendimentoCondicionanteGeral.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a relação entre uma condicionante geral e um tipo de processo/Tipo
 * Empreendimento .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Marcelo C. Souza
 * @version 1.0
 * @see CondicionanteGeral
 * @see TipoProcesso
 * @see TipoEmpreendimento
 */

@Entity
@Table( name = "f_tipoprocessotipoempreendimentocondicionantegeral" )
@NamedQueries( { @NamedQuery( name = "findTipoProcessoTipoEmpreendimentoCondicionanteGeralByTipoProcessoTipoEmpreendimento", query = "Select tpcg From TipoProcessoTipoEmpreendimentoCondicionanteGeral tpcg "
		+ " Where tpcg.tipoProcesso.pkTipoProcesso = :pkTipoProcesso and tpcg.tipoEmpreendimento.pkTipoEmpreendimento = :pkTipoEmpreendimento" ), } )
public class TipoProcessoTipoEmpreendimentoCondicionanteGeral {

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkTipoProcessoTipoEmpreendimentoCondicionanteGeral;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = CondicionanteGeral.class )
	@JoinColumn( name = "fkcondicionanteGeral" )
	private CondicionanteGeral condicionanteGeral;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoProcesso.class )
	@JoinColumn( name = "fktipoProcesso" )
	private TipoProcesso tipoProcesso;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoEmpreendimento.class )
	@JoinColumn( name = "fktipoEmpreendimento" )
	private TipoEmpreendimento tipoEmpreendimento;

	/**
	 * Retorna o valor do pkTipoProcessoTipoEmpreendimentoCondicionanteGeral.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoProcessoTipoEmpreendimentoCondicionanteGeral() {
		return this.pkTipoProcessoTipoEmpreendimentoCondicionanteGeral;
	}

	/**
	 * Define o valor do atributo pkTipoProcessoTipoEmpreendimentoCondicionanteGeral.
	 * 
	 * @param pkTipoProcessoTipoEmpreendimentoCondicionanteGeral
	 *            Integer
	 */
	public void setPkTipoProcessoTipoEmpreendimentoCondicionanteGeral( Integer pkTipoProcessoTipoEmpreendimentoCondicionanteGeral ) {
		this.pkTipoProcessoTipoEmpreendimentoCondicionanteGeral =
				pkTipoProcessoTipoEmpreendimentoCondicionanteGeral;
	}

	/**
	 * Define o valor do atributo/objeto codicionanteGeral.
	 * 
	 * @param codicionanteGeral
	 *            CondicionanteGeral
	 */
	public void setCondicionanteGeral( CondicionanteGeral condicionanteGeral ) {
		this.condicionanteGeral = condicionanteGeral;
	}

	/**
	 * Retorna o valor do objeto codicionanteGeral.
	 * 
	 * @return CondicionanteGeral
	 */
	public CondicionanteGeral getCondicionanteGeral() {
		return this.condicionanteGeral;
	}

	/**
	 * Define o valor do atributo/objeto tipoProcesso.
	 * 
	 * @param tipoProcesso
	 *            TipoProcesso
	 */
	public void setTipoProcesso( TipoProcesso tipoProcesso ) {
		this.tipoProcesso = tipoProcesso;
	}

	/**
	 * Retorna o valor do objeto tipoProcesso.
	 * 
	 * @return TipoProcesso
	 */
	public TipoProcesso getTipoProcesso() {
		return this.tipoProcesso;
	}

	/**
	 * Define o valor do atributo/objeto tipoEmpreendimento.
	 * 
	 * @param tipoEmpreendimento
	 *            TipoEmpreendimento
	 */
	public void setTipoEmpreendimento( TipoEmpreendimento tipoEmpreendimento ) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}

	/**
	 * Retorna o valor do objeto TipoEmpreendimento.
	 * 
	 * @return TipoEmpreendimento
	 */
	public TipoEmpreendimento getTipoEmpreendimento() {
		return this.tipoEmpreendimento;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTipoProcessoTipoEmpreendimentoCondicionanteGeral = ["
				+ this.pkTipoProcessoTipoEmpreendimentoCondicionanteGeral + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoProcessoTipoEmpreendimentoCondicionanteGeral> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll( TipoProcessoTipoEmpreendimentoCondicionanteGeral.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<TipoProcessoTipoEmpreendimentoCondicionanteGeral> findAll( Filter filter ) {
		return new PageIterator<TipoProcessoTipoEmpreendimentoCondicionanteGeral>( TipoProcessoTipoEmpreendimentoCondicionanteGeral.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TipoProcessoCondicionanteGeral
	 */
	public static TipoProcessoTipoEmpreendimentoCondicionanteGeral findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( TipoProcessoTipoEmpreendimentoCondicionanteGeral.class, pk );
	}

	/**
	 * Método para recuperar as condicionantes gerais pelo TipoProcesso/TipoEmpreendimento
	 * 
	 * @param pkTipoProcesso
	 *            ,pkTipoEmpreendimento
	 * @return List<TipoProcessoTipoEmpreendimentoCondicionanteGeral>
	 */
	public static List<TipoProcessoTipoEmpreendimentoCondicionanteGeral> findByTipoProcessoTipoEmpreendimento( TipoProcesso tipoProcesso, TipoEmpreendimento tipoEmpreendimento ) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put( "pkTipoProcesso", tipoProcesso.getPkTipoProcesso() );
		parametros.put( "pkTipoEmpreendimento", tipoEmpreendimento.getPkTipoEmpreendimento() );
		return QueryUtil.getResultListFromNamedQuery( "findTipoProcessoTipoEmpreendimentoCondicionanteGeralByTipoProcessoTipoEmpreendimento", parametros );
	}

	public static PageIterator<TipoProcessoTipoEmpreendimentoCondicionanteGeral> findByTipoProcessoTipoEmpreendimento( Filter filter ) {
		filter.setAscending( false );
		String qry =
				"Select tpcg From TipoProcessoTipoEmpreendimentoCondicionanteGeral tpcg Where tpcg.tipoProcesso.pkTipoProcesso = :pkTipoProcesso and tpcg.tipoEmpreendimento.pkTipoEmpreendimento = :pkTipoEmpreendimento";
		return new PageIterator<TipoProcessoTipoEmpreendimentoCondicionanteGeral>( TipoProcessoTipoEmpreendimentoCondicionanteGeral.class, filter, qry, "tpcg" );
	}
}
