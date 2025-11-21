package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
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
 * Title: Model de representação da entidade PessoaAtividade.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa classe representa a associação entre uma pessoa e seus
 * imóveis. .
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
 * @see Pessoa
 * @see PessoaAtividadeImovel
 * @see Atividade
 */

@Entity
@Table(name = "f_PessoaAtividade")
@NamedQueries( {
		

		@NamedQuery(name = "findPessoaAtividadeByPessoaAndAtividade", query = "Select pa From PessoaAtividade pa "
				+ " Where pa.pessoa.pkPessoa = :fkPessoa"
				+ " And pa.atividade.pkAtividade = :fkAtividade"
				+ " Order by pa.atividade.codigo, pa.atividade.nome"),

		@NamedQuery(name = "findPessoaAtividadeByPessoa", query = "Select pa From PessoaAtividade pa "
				+ " Where pa.pessoa.pkPessoa = :fkPessoa"),

		@NamedQuery(name = "findPessoaAtividadeByAtividade", query = "Select pa From PessoaAtividade pa "
				+ " Where pa.atividade.pkAtividade = :fkAtividade")

})
public class PessoaAtividade implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6863366632894923713L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkPessoaAtividade;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Atividade.class)
	@JoinColumn(name = "fkAtividade")
	private Atividade atividade;

	/**
	 * Retorna o valor do pkPessoaAtividade.
	 * 
	 * @return Integer
	 */
	public Integer getPkPessoaAtividade() {
		return this.pkPessoaAtividade;
	}

	/**
	 * Define o valor do atributo pkPessoaAtividade.
	 * 
	 * @param pkPessoaAtividade
	 *            Integer
	 */
	public void setPkPessoaAtividade(Integer pkPessoaAtividade) {
		this.pkPessoaAtividade = pkPessoaAtividade;
	}

	/**
	 * Define o valor do atributo/objeto pessoa.
	 * 
	 * @param pessoa
	 *            Pessoa
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	/**
	 * Retorna o valor do objeto pessoa.
	 * 
	 * @return Pessoa
	 */
	public Pessoa getPessoa() {
		return this.pessoa;
	}

	/**
	 * Define o valor do atributo/objeto atividade.
	 * 
	 * @param atividade
	 *            Atividade
	 */
	public void setAtividade(Atividade atividade) {
		this.atividade = atividade;
	}

	/**
	 * Retorna o valor do objeto atividade.
	 * 
	 * @return Atividade
	 */
	public Atividade getAtividade() {
		return this.atividade;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkPessoaAtividade = [" + this.pkPessoaAtividade + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PessoaAtividade> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(PessoaAtividade.class, order).listIterator();
	}

	public static PageIterator<PessoaAtividade> findAll(Filter filter) {
		return new PageIterator<PessoaAtividade>(PessoaAtividade.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PessoaAtividade
	 */
	public static PessoaAtividade findByPrimaryKey(Integer pk) {
		return QueryUtil.find(PessoaAtividade.class, pk);
	}

	public static PessoaAtividade findByPessoaAtividade(Integer fkPessoa,
			Integer fkAtividade) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkPessoa", fkPessoa);
		criteria.put("fkAtividade", fkAtividade);
		return QueryUtil.getSingleResultFromNamedQuery(
				"findPessoaAtividadeByPessoaAndAtividade", criteria);
	}

	public static Iterator<PessoaAtividade> findByPessoa(Integer fkPessoa) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkPessoa", fkPessoa);
		return QueryUtil.<PessoaAtividade> getResultListFromNamedQuery(
				"findPessoaAtividadeByPessoa", criteria).listIterator();
	}

	public static Iterator<PessoaAtividade> findPessoaAtividadeByAtividade(
			Integer fkAtividade) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkAtividade", fkAtividade);
		return QueryUtil.<PessoaAtividade> getResultListFromNamedQuery(
				"findPessoaAtividadeByAtividade", map).listIterator();
	}
}
