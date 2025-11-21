package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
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
 * Title: Model de representação da entidade AtividadeIsentas .
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma Atividade que está Isenta de Licenciamento Ambiental (Utilizado
 * para as Declarações Ambientais de Atividades Isentas)
 * </p>
 * <p>
 * Copyright: Órgão Ambiental/MS - dez/2011
 * </p>
 * 
 * @author Marcelo C. Souza
 * @version 1.0
 */

@Entity
@Table( name = "f_AtividadeIsentas" )
@NamedQueries( {
		@NamedQuery( name = "findAtividadeIsentasByNomeAndCodigoAndAtividadeIsentas", query = "Select a From AtividadeIsentas a"
				+ " where (a.nome = :nome"
				+ " Or a.codigo = :codigo)"
				+ " And a.atividadeIsentas.pkAtividadeIsentas = :fkAtividadeIsentas" + " Order by a.codigo" ),

		@NamedQuery( name = "findAtividadeIsentasByNomeAndCodigoAndAtividadeIsentasUpdate", query = "Select a From AtividadeIsentas a"
				+ " where (a.nome like concat('%',concat(:nome,'%'))"
				+ " Or a.codigo = :codigo)"
				+ " And a.atividadeIsentas.pkAtividadeIsentas = :fkAtividadeIsentas"
				+ " And a.pkAtividadeIsentas != :pkAtividadeIsentas" + " Order by a.codigo" ),

		@NamedQuery( name = "findAtividadeIsentasRaiz", query = "Select a From AtividadeIsentas a "
				+ " Where a.pkAtividadeIsentas = a.atividadeIsentas.pkAtividadeIsentas "
				+ " order by a.pkAtividadeIsentas" ),

		@NamedQuery( name = "findAtividadeIsentasFromAtividadeIsentasPai", query = "Select a From AtividadeIsentas a "
				+ " Where a.atividadeIsentas.pkAtividadeIsentas = :fkAtividadeIsentas "
				+ " and a.pkAtividadeIsentas != :pkAtividadeIsentas " + " order by a.codigo " ) } )
public class AtividadeIsentas implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7833310875364629467L;

	/**
	 * Chave primária da entidade.
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkAtividadeIsentas;

	/**
	 * Esse campo representa o nome da atividadeIsentas..
	 */
	private String nome;

	/**
	 * Esse campo representa o codigo da atividadeIsentas..
	 */
	private String codigo;

	/**
	 * Objeto da entidade AtividadeIsentas
	 */
	@ManyToOne( targetEntity = AtividadeIsentas.class )
	@JoinColumn( name = "fkAtividadeIsentas" )
	private AtividadeIsentas atividadeIsentas;

	/**
	 * Retorna o valor do pkAtividadeIsentas.
	 * 
	 * @return Integer
	 */
	public Integer getPkAtividadeIsentas() {
		return this.pkAtividadeIsentas;
	}

	/**
	 * Define o valor do atributo pkAtividadeIsentas.
	 * 
	 * @param pkAtividadeIsentas
	 *            Integer
	 */
	public void setPkAtividadeIsentas( Integer pkAtividadeIsentas ) {
		this.pkAtividadeIsentas = pkAtividadeIsentas;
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
	 * Retorna o nome completo da atividadeIsentas.
	 * 
	 * @return String
	 */
	public String getNomeCompleto() {
		String nomeCompleto = "";
		if ( this.codigo != null ) {
			nomeCompleto = this.codigo + ". ";
		}
		nomeCompleto = nomeCompleto + this.nome;
		AtividadeIsentas atividadeIsentas = this;
		while ( atividadeIsentas.getAtividadeIsentas().getPkAtividadeIsentas() != atividadeIsentas.getAtividadeIsentas().getAtividadeIsentas().getPkAtividadeIsentas() ) {
			atividadeIsentas = atividadeIsentas.getAtividadeIsentas();
			nomeCompleto = atividadeIsentas.getCodigo() + "." + nomeCompleto;
		}
		return nomeCompleto;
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

	public AtividadeIsentas getAtividadeIsentas() {
		return atividadeIsentas;
	}

	public void setAtividadeIsentas( AtividadeIsentas atividadeIsentas ) {
		this.atividadeIsentas = atividadeIsentas;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo( String codigo ) {
		this.codigo = codigo;
	}

	/**
	 * Retorna as atividadeIsentas filhas da atividadeIsentas atual
	 * 
	 * @return
	 */
	public List<AtividadeIsentas> getSub() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkAtividadeIsentas", this.pkAtividadeIsentas );
		map.put( "fkAtividadeIsentas", this.pkAtividadeIsentas );
		return QueryUtil.<AtividadeIsentas> getResultListFromNamedQuery( "findAtividadeIsentasFromAtividadeIsentasPai", map );
	}

	/**
	 * Retorna a atividadeIsentas raiz de todas
	 * 
	 * @return
	 */
	public static AtividadeIsentas getRoot() {
		return QueryUtil.<AtividadeIsentas> getSingleResultFromNamedQuery( "findAtividadeIsentasRaiz" );
	}

	public static PageIterator<AtividadeIsentas> findAll( Filter filter ) {
		String qry =
				"Select a From AtividadeIsentas a Where a.pkAtividadeIsentas in ("
						+ "Select pa.atividadeIsentas.pkAtividadeIsentas From PessoaAtividadeIsentas pa "
						+ "Where pa.pessoa.pkPessoa = :pkPessoa )";

		return new PageIterator<AtividadeIsentas>( AtividadeIsentas.class, filter, qry, "a" );
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AtividadeIsentas> findAll() {
		return QueryUtil.findAll( AtividadeIsentas.class, "nome" ).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AtividadeIsentas
	 */
	public static AtividadeIsentas findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( AtividadeIsentas.class, pk );
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkAtividadeIsentas = [" + this.pkAtividadeIsentas + "], nome = [" + this.nome + "]";
	}

	public static Iterator<AtividadeIsentas> findByNomeCodigoAtividadeIsentas( String nome, String codigo, Integer fkAtividadeIsentas ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "nome", nome );
		map.put( "codigo", codigo );
		map.put( "fkAtividadeIsentas", fkAtividadeIsentas );

		return QueryUtil.<AtividadeIsentas> getResultListFromNamedQuery( "findAtividadeIsentasByNomeAndCodigoAndAtividadeIsentas", map ).listIterator();
	}

	public static Iterator<AtividadeIsentas> findByNomeCodigoAtividadeIsentasUpdate( String nome, String codigo, Integer fkAtividadeIsentas, Integer pkAtividadeIsentas ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "nome", nome );
		map.put( "codigo", codigo );
		map.put( "fkAtividadeIsentas", fkAtividadeIsentas );
		map.put( "pkAtividadeIsentas", pkAtividadeIsentas );

		return QueryUtil.<AtividadeIsentas> getResultListFromNamedQuery( "findAtividadeIsentasByNomeAndCodigoAndAtividadeIsentasUpdate", map ).listIterator();
	}
}
