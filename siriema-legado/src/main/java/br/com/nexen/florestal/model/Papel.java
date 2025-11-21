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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Papel.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa os papeis que uma pessoa pode assumir
 * em um processo .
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
 * @see PessoaProcesso
 */

@Entity
@Table(name = "f_Papel")
@NamedQueries({
		@NamedQuery(name = "findPapelByNome", query = "Select p From Papel p Where p.nome = :nome"),
		@NamedQuery(name = "findPapelByCodigo", query = "Select p From Papel p Where p.codigo = :codigo"),
		@NamedQuery(name = "findPapeisLicenciamentoAmbiental", query = "Select p From Papel p Where p.codigo <> 'requerente_transferencia' order by p.nome")
})
public class Papel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5638600604949227680L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkPapel;

	/**
	 * Nome do papel de processos.
	 */
	private String nome;

	/**
	 * Descrição do papel de processo.
	 */
	private String descricao;

	/**
	 * Indica se o papel possui ou não dependência de algum cadastro na
	 * secretaria.
	 */
	private Integer dependencia;
	
	/**
	 * Identificador único do Papel, gerado automaticamente na criação do Papel e nunca poderá ser alterado.
	 */
	private String codigo;

	public static final int SIM = 1;

	public static final int NAO = 0;

	/**
	 * Nomes padrões para requerente e responsável técnico
	 */
	public static final String REQUERENTE = "REQUERENTE";

	public static final String RESPONSAVEL_TECNICO = "RESPONSÁVEL TÉCNICO";

	/**
	 * Retorna o valor do pkPapel.
	 * 
	 * @return Integer
	 */
	public Integer getPkPapel() {
		return this.pkPapel;
	}

	/**
	 * Define o valor do atributo pkPapel.
	 * 
	 * @param pkPapel
	 *            Integer
	 */
	public void setPkPapel(Integer pkPapel) {
		this.pkPapel = pkPapel;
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
	public void setNome(String nome) {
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
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	/**
	 * Retorna o valor do atributo dependencia.
	 * 
	 * @return Integer
	 */
	public Integer getDependencia() {
		return dependencia;
	}

	/**
	 * Define o valor do atributo dependencia.
	 * 
	 * @param dependencia
	 *            Integer
	 */
	public void setDependencia(Integer dependencia) {
		this.dependencia = dependencia;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkPapel = [" + this.pkPapel + "], nome = [" + this.nome + "], descricao = ["
				+ this.descricao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Papel> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(Papel.class, order).listIterator();
	}

	public static List<Papel> findAllLicenciamentoAmbiental() {
		return QueryUtil.getResultListFromNamedQuery("findPapeisLicenciamentoAmbiental");
	}

	public static PageIterator<Papel> findAll(Filter filter) {
		return new PageIterator<Papel>(Papel.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Papel
	 */
	public static Papel findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Papel.class, pk);
	}

	/**
	 * Retorna o objeto desta classe pelo Nome.
	 * 
	 * @param nome
	 *            String .
	 * @return Papel
	 */
	public static Papel findByName(String nome) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("nome", nome);
		return QueryUtil.<Papel> getSingleResultFromNamedQuery("findPapelByNome", criteria);
	}
	
	/**
	 * Retorna o objeto desta classe pelo Código.
	 * 
	 * @param codigo
	 *            String .
	 * @return Papel
	 */
	public static Papel findByCodigo(String codigo) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("codigo", codigo);
		return QueryUtil.<Papel> getSingleResultFromNamedQuery("findPapelByCodigo", criteria);
	}

}
