package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Transicao.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma transicao entre duas etapas .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia, Daniel Pires Martins
 * 
 * @version 2.0
 * 
 * @see Etapa
 * @see Etapa
 */

@Entity
@Table( name = "f_Transicao" )
@NamedQueries( { @NamedQuery(
		name = "Transicao.findByEtapa",
		query = "Select t From Transicao t Where t.etapaAnterior.pkEtapa = :fkEtapa Order By t.etapaAnterior.nome" ) } )
public class Transicao implements Serializable {

	private static final long serialVersionUID = -6574995716676003659L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkTransicao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Etapa.class )
	@JoinColumn( name = "fkEtapaAnterior" )
	private Etapa etapaAnterior;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Etapa.class )
	@JoinColumn( name = "fkProximaEtapa" )
	private Etapa proximaEtapa;

	/**
	 * Retorna o valor do pkTransicao.
	 * 
	 * @return Integer
	 */
	public Integer getPkTransicao() {
		return this.pkTransicao;
	}

	/**
	 * Define o valor do atributo pkTransicao.
	 * 
	 * @param pkTransicao
	 *            Integer
	 */
	public void setPkTransicao( Integer pkTransicao ) {
		this.pkTransicao = pkTransicao;
	}

	/**
	 * Define o valor do atributo/objeto etapaAnterior.
	 * 
	 * @param etapaAnterior
	 *            Etapa
	 */
	public void setEtapaAnterior( Etapa etapaAnterior ) {
		this.etapaAnterior = etapaAnterior;
	}

	/**
	 * Retorna o valor do objeto etapaAnterior.
	 * 
	 * @return Etapa
	 */
	public Etapa getEtapaAnterior() {
		return this.etapaAnterior;
	}

	/**
	 * Define o valor do atributo/objeto proximaEtapa.
	 * 
	 * @param proximaEtapa
	 *            Etapa
	 */
	public void setProximaEtapa( Etapa proximaEtapa ) {
		this.proximaEtapa = proximaEtapa;
	}

	/**
	 * Retorna o valor do objeto proximaEtapa.
	 * 
	 * @return Etapa
	 */
	public Etapa getProximaEtapa() {
		return this.proximaEtapa;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTransicao = [" + this.pkTransicao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Transicao> findAll() {
		String order[] = { "" };
		return QueryUtil.<Transicao> findAll( Transicao.class, order ).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Transicao
	 */
	public static Transicao findByPrimaryKey( Integer pk ) {
		return (Transicao) QueryUtil.find( Transicao.class, pk );
	}

	public static PageIterator<Transicao> findAll( Filter filter ) {
		return new PageIterator<Transicao>( Transicao.class, filter );
	}

	/**
	 * Método para recuperar a lista de transições a partir da etapa
	 * 
	 * @param pkEtapa
	 * @return
	 */
	public static List<Transicao> findByEtapa( Integer pkEtapa ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "fkEtapa", pkEtapa );
		return QueryUtil.<Transicao> getResultListFromNamedQuery( "Transicao.findByEtapa", map );
	}
}