package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.jfree.util.Log;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade RamoAtividade.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um Ramo de Atividade .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Marcela
 * @version 1.0
 */

@Entity
@Table( name = "f_RamoAtividade" )
@NamedQueries( {
		@NamedQuery( name = "RamoAtividade.getRaiz", query = "Select r From RamoAtividade r "
				+ " Where r.ramoAtividade.pkRamoAtividade = r.pkRamoAtividade " ),
		@NamedQuery( name = "RamoAtividade.getFilhos",
				query = "Select r From RamoAtividade r Where r.pkRamoAtividade != :pkRamoAtividade "
						+ "And r.ramoAtividade.pkRamoAtividade = :fkRamoAtividade  Order By r.codigo " )

} )
public class RamoAtividade implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4298867924750649376L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkRamoAtividade;

	/**
	 * Nome da ramo de atividade a qual pertence um imóvel.
	 */
	private String nome;

	private String codigo;

	@ManyToOne( targetEntity = RamoAtividade.class )
	@JoinColumn( name = "fkRamoAtividade" )
	private RamoAtividade ramoAtividade;

	/**
	 * Retorna o valor do pkRamoAtividade.
	 * 
	 * @return Integer
	 */
	public Integer getPkRamoAtividade() {
		return this.pkRamoAtividade;
	}

	/**
	 * Define o valor do atributo pkRamoAtividade.
	 * 
	 * @param pkRamoAtividade
	 *            Integer
	 */
	public void setPkRamoAtividade( Integer pkRamoAtividade ) {
		this.pkRamoAtividade = pkRamoAtividade;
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
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkRamoAtividade = [" + this.pkRamoAtividade + "], nome = [" + this.nome + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<RamoAtividade> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<RamoAtividade> findAll( RamoAtividade.class, order ).listIterator();
	}

	public static PageIterator<RamoAtividade> findAll( Filter filter ) {
		String qry = "Select ra From RamoAtividade ra ";
		Map<String, FilterCriteria> parameters = filter.getParameters();
		FilterCriteria filterCriteria = parameters.get( "fkPessoa" );
		if ( filterCriteria != null ) {
			qry =
					qry + " Where ra.pkRamoAtividade in ("
							+ " Select p.ramoAtividade.pkRamoAtividade From PessoaRamoAtividade p "
							+ " Where p.pessoa.pkPessoa = :fkPessoa " + ") ";
		}
		return new PageIterator<RamoAtividade>( RamoAtividade.class, filter, qry, "ra" );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return RamoAtividade
	 */
	public static RamoAtividade findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( RamoAtividade.class, pk );
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static RamoAtividade findByPrimaryKey( Filter filter ) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		if ( parametros != null && parametros.get( "pkRamoAtividade" ) != null ) {
			Integer pk = (Integer) parametros.get( "pkRamoAtividade" ).getValue();
			return QueryUtil.find( RamoAtividade.class, pk );
		} else {
			Log.error( "[RAMOATIVIDADE] Chave primária de Ramo Atividade esperada." );
			return null;
		}

	}

	public static RamoAtividade getRoot() {
		// Criteria criteria = new Criteria();
		// criteria.addEqualToField("pkRamoAtividade", "fkRamoAtividade");
		// return (RamoAtividade)
		// QueryUtil.findObject(RamoAtividade.class,criteria);
		return QueryUtil.getSingleResultFromNamedQuery( "RamoAtividade.getRaiz" );
	}

	public Iterator<RamoAtividade> getSub() {
		// Criteria criteria = new Criteria();
		// criteria.addNotEqualTo("pkRamoAtividade", this.fkRamoAtividade);
		// criteria.addEqualTo("fkRamoAtividade", this.pkRamoAtividade);
		// criteria.addOrderBy("codigo", true);
		// return QueryUtil.findAll(RamoAtividade.class, criteria);
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkRamoAtividade", this.ramoAtividade.pkRamoAtividade );
		map.put( "fkRamoAtividade", this.pkRamoAtividade );
		return QueryUtil.<RamoAtividade> getResultListFromNamedQuery( "RamoAtividade.getFilhos", map ).listIterator();
	}

	public RamoAtividade getRamoAtividade() {
		return ramoAtividade;
	}

	public void setRamoAtividade( RamoAtividade ramoAtividade ) {
		this.ramoAtividade = ramoAtividade;
	}

	public String getCodigo() {
		return this.codigo;
	}

	public void setCodigo( String codigo ) {
		this.codigo = codigo;
	}

	public String getNomeCompleto() {
		String nomeCompleto = "";
		if ( this.codigo != null ) {
			nomeCompleto = this.codigo + ". ";
		}
		nomeCompleto = nomeCompleto + this.nome;
		RamoAtividade ramoAtividade = this;
		while ( ramoAtividade.getRamoAtividade().getPkRamoAtividade() != ramoAtividade.getRamoAtividade().getRamoAtividade().getPkRamoAtividade() ) {
			ramoAtividade = ramoAtividade.getRamoAtividade();
			nomeCompleto = ramoAtividade.getCodigo() + "." + nomeCompleto;
		}
		return nomeCompleto;
	}

}
