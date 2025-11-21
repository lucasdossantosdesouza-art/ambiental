package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade PessoaRamoAtividade.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade define a relação entre a Pessoa e os possíveis
 * Ramos de Atividade .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Arilson Brito
 * @version 1.0
 * @see PessoaJurica
 * @see RamoAtividade
 */

@Entity
@Table(name = "f_PessoaRamoAtividade")
@NamedQuery(name="findAllPessoaRamoAtividadeByPessoa",query="Select pra From PessoaRamoAtividade pra Where pra.pessoa.pkPessoa = :pkPessoa ")
public class PessoaRamoAtividade implements Serializable{	

	/**
	 * 
	 */
	private static final long serialVersionUID = 4142740454642730093L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkPessoaRamoAtividade;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = RamoAtividade.class)
	@JoinColumn(name = "fkRamoAtividade")
	private RamoAtividade ramoAtividade;

	/**
	 * Retorna o valor do pkPessoaRamoAtividade.
	 * 
	 * @return Integer
	 */
	public Integer getPkPessoRamoAtividade() {
		return pkPessoaRamoAtividade;
	}

	/**
	 * Define o valor do atributo pkPessoaRamoAtividade.
	 * 
	 * @param pkPessoaRamoAtividade
	 *            Integer
	 */
	public void setPkPessoaRamoAtividade(Integer pkPessoaRamoAtividade) {
		this.pkPessoaRamoAtividade = pkPessoaRamoAtividade;
	}

	/**
	 * Define o valor do atributo/objeto Pessoa.
	 * 
	 * @param Pessoa
	 *            pessoa
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	/**
	 * Retorna o valor do objeto Pessoaa.
	 * 
	 * @return Pessoa
	 */
	public Pessoa getPessoa() {
		return pessoa;
	}

	/**
	 * Define o valor do atributo/objeto RamoAtividade.
	 * 
	 * @param RamoAtividade
	 *            ramoAtividade
	 */
	public void setRamoAtividade(RamoAtividade ramoAtividade) {
		this.ramoAtividade = ramoAtividade;
	}

	/**
	 * Retorna o valor do objeto RamoAtividade.
	 * 
	 * @return RamoAtividade
	 */
	public RamoAtividade getRamoAtividade() {
		return ramoAtividade;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkPessoaJuridicaRamoAtividade = [" + this.pkPessoaRamoAtividade
				+ "]";
	}

	public static Iterator<PessoaRamoAtividade> findAll() {
		String order[] = { "pkPessoaJuridicaRamoAtividade" };
		return QueryUtil.<PessoaRamoAtividade> findAll(PessoaRamoAtividade.class, order).listIterator();
	}

	public static PageIterator<PessoaRamoAtividade> findAll(Filter filter) {
		return new PageIterator<PessoaRamoAtividade>(PessoaRamoAtividade.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PessoaJuridicaRamoAtividade
	 */
	public static PessoaRamoAtividade findByPrimaryKey(Integer pk) {
		return (PessoaRamoAtividade) QueryUtil.find(
				PessoaRamoAtividade.class, pk);
	}

	public static List<PessoaRamoAtividade> findByPessoa(Pessoa pessoa) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkPessoa", pessoa.getPkPessoa());
		return QueryUtil.<PessoaRamoAtividade> getResultListFromNamedQuery("findAllPessoaRamoAtividadeByPessoa", map);
	}

	public static List<PessoaRamoAtividade> findByPessoa(Pessoa pessoa, EntityManager em) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkPessoa", pessoa.getPkPessoa());
		return QueryUtil.<PessoaRamoAtividade> getResultListFromNamedQuery("findAllPessoaRamoAtividadeByPessoa", map, em);
	}
}
