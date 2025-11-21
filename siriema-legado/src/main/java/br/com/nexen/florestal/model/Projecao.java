package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>Title: Model de representação da entidade Projecao. </p>
 * <p>Project: Controle Florestal. Sistema de Controle Florestal.</p>
 * <p>Description: Essa entidade representa a projecao que os cadastros georeferenciados podem ser apresentados.</p>
 * <p>Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004</p>
 * <p>Company: Nexen Tecnologia </p>
 * @author Isis do Val
 * @version 1.0
 * @see Empreendimento, Imovel, UnidadeConservacao, Bacia 
 */

@Entity
@Table(name = "f_Projecao")
public class Projecao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5838122848727119910L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkProjecao;

	/**
	 * Nome da Projecao.
	 */
	private String nome;

	/**
	 * Código da Projecao.
	 */
	private String codigo;
	
	/**
	 * Descrição da Projecao.
	 */
	private String descricao;

	/**
	 * Formato WKT padrao OGC da Projecao
	 */
	private String wkt;
	
	
	/**
	 * 
	 */
	private Boolean depreciado;
	
	/**
	 * Retorna o valor da pkProjecao.
	 * @return Integer
	 */
	public Integer getPkProjecao() {
		return this.pkProjecao;
	}

	/**
	 * Define o valor do atributo pkProjecao.
	 * @param pkProjecao Integer
	 */
	public void setPkProjecao(Integer pkProjecao) {
		this.pkProjecao = pkProjecao;
	}

	/**
	 * Retorna o valor do nome.
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Define o valor do atributo nome.
	 * @param nome String
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do descricao.
	 * @return String
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * Define o valor do atributo descricao.
	 * @param descricao String
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * @return String
	 */
	public String toString() {
		return "pkProjecao = [" + this.pkProjecao + "], nome = [" + this.nome
				+ "], descricao = [" + this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * @return Iterator
	 */
	public static Iterator<Projecao> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Projecao.class, order).listIterator();
	}

	public static PageIterator<Projecao> findAll(Filter filter) {
		return new PageIterator<Projecao>(Projecao.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * @param pk Integer Identificador do objeto.
	 * @return Projecao
	 */
	public static Projecao findByPrimaryKey(Integer pk) {
		return (Projecao) QueryUtil.find(Projecao.class, pk);
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getWkt() {
		return wkt;
	}

	public void setWkt(String wkt) {
		this.wkt = wkt;
	}

	public Boolean getDepreciado() {
		return depreciado;
	}

	public void setDepreciado(Boolean depreciado) {
		this.depreciado = depreciado;
	}


}
