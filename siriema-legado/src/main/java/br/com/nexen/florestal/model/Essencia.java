package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.*;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Essencia.
 * </p>
 * <p>
 * Project: CFLORESTAL. Controle Florestal.
 * </p>
 * <p>
 * Description:
 * <p>
 * Title: Model de representação da entidade Essência.
 * </p>
 * &#xD;&#xA;
 * <p>
 * Project: Semarh - cflorestal. Semarh - cflorestal.
 * </p>
 * &#xD;&#xA;
 * <p>
 * Description: Essa entidade representa os registros de essência de produtos florestais.
 * </p>
 * &#xD;&#xA;
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * &#xD;&#xA;
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * .</p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Vinícius Costa
 * @version 1.0
 * @see CarimboProduto
 * @see DocumentoProducaoProduto
 */
@Entity
@Table( name = "f_Essencia" )
@NamedQueries({
	@NamedQuery(name = "Essencia.findAllByAtivo", query = "Select e From Essencia e Where e.ativo = true order by e.nome")
})
public class Essencia implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6002959663070659739L;

	/**
	 * .
	 */
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkEssencia;

	/**
	 * .
	 */
	@Column( length = 255, nullable = false )
	private String nome;

	@Column( length = 255, nullable = false )
	private String nomeCientifico;

	private Boolean ativo;

	/**
	 * .
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String descricao;

	/**
	 * Retorna o valor do pkEssencia.
	 * 
	 * @return Integer
	 */
	public Integer getPkEssencia() {
		return this.pkEssencia;
	}

	/**
	 * Define o valor do atributo pkEssencia.
	 * 
	 * @param pkEssencia
	 *            Integer
	 */
	public void setPkEssencia( Integer pkEssencia ) {
		this.pkEssencia = pkEssencia;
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

	public void setNomeCientifico( String nomeCientifico ) {
		this.nomeCientifico = nomeCientifico;
	}

	public String getNomeCientifico() {
		return nomeCientifico;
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
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome_Cientifico() {
		return this.nome + '/' + this.nomeCientifico;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkEssencia = [" + this.pkEssencia + "], nome = [" + this.nome + "], descricao = ["
				+ this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Essencia> findAll() {
		return QueryUtil.<Essencia>getResultListFromNamedQuery("Essencia.findAllByAtivo").listIterator();
	}

	public static PageIterator<Essencia> findAll( Filter filter ) {
		return new PageIterator<Essencia>( Essencia.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Essencia
	 */
	public static Essencia findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Essencia.class, pk );
	}

}
