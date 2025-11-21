/**
 * 
 */
package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.apache.log4j.Logger;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Classe de modelo para Pessoa/Empreendimento
 * 
 * @author Daniel Pires Martins
 * @since 29/04/2011
 */
@Entity
@Table(name = "f_PessoaEmpreendimento")
@NamedQueries( {
		@NamedQuery(name = "PessoaEmpreendimento.getImoveis", query = "Select pe From PessoaEmpreendimento pe"),
		@NamedQuery(name = "PessoaEmpreendimento.findByEmpreendimento", query = "Select pe From PessoaEmpreendimento pe Where pe.empreendimento.pkEmpreendimento = :pkEmpreendimento"),
		@NamedQuery(name = "PessoaEmpreendimento.findByPessoaAndEmpreendimento", query = "Select pe From PessoaEmpreendimento pe Where pe.empreendimento.pkEmpreendimento = :pkEmpreendimento "
				+ " and pe.pessoa.pkPessoa = :pkPessoa ") })
public class PessoaEmpreendimento implements Serializable {

	private static final Logger logger = Logger.getLogger(PessoaEmpreendimento.class);
	/**
	 * 
	 */
	private static final long serialVersionUID = -5823357826120374223L;

	/**
	 * Chave primária
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkPessoaEmpreendimento;

	/**
	 * Pessoa responsável
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * Empreendimento
	 */
	@ManyToOne(targetEntity = Empreendimento.class)
	@JoinColumn(name = "fkEmpreendimento")
	private Empreendimento empreendimento;

	/**
	 * Papel do responsável
	 */
	@ManyToOne(targetEntity = Papel.class)
	@JoinColumn(name = "fkPapel")
	private Papel papel;

	public Integer getPkPessoaEmpreendimento() {
		return pkPessoaEmpreendimento;
	}

	public void setPkPessoaEmpreendimento(Integer pkPessoaEmpreendimento) {
		this.pkPessoaEmpreendimento = pkPessoaEmpreendimento;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public Empreendimento getEmpreendimento() {
		return empreendimento;
	}

	public void setEmpreendimento(Empreendimento empreendimento) {
		this.empreendimento = empreendimento;
	}

	public Papel getPapel() {
		return papel;
	}

	public void setPapel(Papel papel) {
		this.papel = papel;
	}

	@Override
	public String toString() {
		return "Id: "
				+ this.pkPessoaEmpreendimento
				+ ", Pessoa: ["
				+ this.pessoa.getPkPessoa()
				+ ", "
				+ this.pessoa.getPkPessoa()
				+ "], Empreendimento: ["
				+ (this.empreendimento != null ? this.empreendimento.getNome() + ", "
						+ this.empreendimento.getPkEmpreendimento() : "") + "], Papel: "
				+ this.papel.getNome();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PessoaEmpreendimento> findAll() {
		String order[] = { "" };
		return QueryUtil.<PessoaEmpreendimento> findAll(PessoaEmpreendimento.class, order)
				.listIterator();
	}

	public static PageIterator<PessoaEmpreendimento> findAll(Filter filter) {
		return new PageIterator<PessoaEmpreendimento>(PessoaEmpreendimento.class, filter);
	}

	
	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PessoaEmpreendimento
	 */
	public static PessoaEmpreendimento findByPrimaryKey(Integer pk) {
		return QueryUtil.find(PessoaEmpreendimento.class, pk);
	}

	/**
	 * Método para recuperar os registros pelo empreendimento
	 * 
	 * @param pkEmpreendimento
	 * @return
	 */
	public static List<PessoaEmpreendimento> findByEmpreendimento(Integer pkEmpreendimento) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkEmpreendimento", pkEmpreendimento);
		return QueryUtil.<PessoaEmpreendimento> getResultListFromNamedQuery(
				"PessoaEmpreendimento.findByEmpreendimento", map);
	}

	public static List<PessoaEmpreendimento> findByEmpreendimento(Integer pkEmpreendimento, EntityManager em) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkEmpreendimento", pkEmpreendimento);
		return QueryUtil.<PessoaEmpreendimento> getResultListFromNamedQuery(
				"PessoaEmpreendimento.findByEmpreendimento", map, em);
	}

	
	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param filter
	 *            Filter Identificador do objeto.
	 * @return PessoaEmpreendimento
	 */
	public static List<PessoaEmpreendimento> findByEmpreendimento(Filter filter) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		Map<String, Object> p = new HashMap<String, Object>();
		if (parametros != null && parametros.get("pkEmpreendimento") != null) {
			p.put("pkEmpreendimento", parametros.get("pkEmpreendimento").getValue());
			return QueryUtil.getResultListFromNamedQuery(
					"PessoaEmpreendimento.findByEmpreendimento", p);
		} else {
			logger.error("[PESSOA EMPREENDIMENTO] Chave primária do Empreendimento esperado.");
			return null;
		}
	}

	public static PessoaEmpreendimento findByPessoaEmpreendimento(Pessoa pessoa,
			Empreendimento empreendimento) {
		Map<String, Object> map = new HashMap<String, Object>(2);
		map.put("pkPessoa", pessoa.getPkPessoa());
		map.put("pkEmpreendimento", empreendimento.getPkEmpreendimento());

		return QueryUtil.getSingleResultFromNamedQuery(
				"PessoaEmpreendimento.findByPessoaAndEmpreendimento", map);
	}
}