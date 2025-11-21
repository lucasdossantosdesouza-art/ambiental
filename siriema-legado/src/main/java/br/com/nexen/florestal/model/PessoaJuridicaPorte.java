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
 * Title: Model de representação da entidade PessoaJuridicaPorte.
 * </p>
 * <p>
 * Description: Essa entidade representa os portes da pessoa jurídica em cada
 * ano.
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia Calmon.
 * @version 1.0
 */
@Entity
@Table(name = "f_PessoaJuridicaPorte")
@NamedQueries( { @NamedQuery(name = "findAllPessoaJuridicaPorteByPessoaJuridica", query = "Select pjp From PessoaJuridicaPorte pjp " + " Where pjp.pessoaJuridica.pkPessoa = :pkPessoa"),
		@NamedQuery(name = "findAllPessoaJuridicaPorteByPessoaJuridicaAndAno", query = "Select pjp From PessoaJuridicaPorte pjp " + " Where pjp.pessoaJuridica.pkPessoa = :pkPessoa and pjp.ano= :ano")

})
public class PessoaJuridicaPorte implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 959430388605054652L;

	/**
	 * Chave primária da entidade (artificial – seqüência)
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkPessoaJuridicaPorte;

	/**
	 * Representa o porte da pessoa
	 */
	@ManyToOne(targetEntity = PorteEmpresarial.class)
	@JoinColumn(name = "fkPorteEmpresarial")
	private PorteEmpresarial porteEmpresarial;

	/**
	 * Representa a pessoa
	 */
	@ManyToOne(targetEntity = PessoaJuridica.class)
	@JoinColumn(name = "fkPessoaJuridica")
	private PessoaJuridica pessoaJuridica;

	/**
	 * Esse campo representa o ano do porte.
	 */
	private Integer ano;

	public Integer getPkPessoaJuridicaPorte() {
		return pkPessoaJuridicaPorte;
	}

	public void setPkPessoaJuridicaPorte(Integer pkPessoaJuridicaPorte) {
		this.pkPessoaJuridicaPorte = pkPessoaJuridicaPorte;
	}

	public PessoaJuridica getPessoaJuridica() {
		return pessoaJuridica;
	}

	public void setPessoaJuridica(PessoaJuridica pessoaJuridica) {
		this.pessoaJuridica = pessoaJuridica;
	}

	public PorteEmpresarial getPorte() {
		return porteEmpresarial;
	}

	public void setPorte(PorteEmpresarial porteEmpresarial) {
		this.porteEmpresarial = porteEmpresarial;
	}

	public Integer getAno() {
		return ano;
	}

	public void setAno(Integer ano) {
		this.ano = ano;
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PessoaJuridicaPorte> findAll() {
		String order[] = { "ano" };
		return QueryUtil.findAll(PessoaJuridicaPorte.class, order).listIterator();
	}

	public static PageIterator<PessoaJuridicaPorte> findAll(Filter filter) {
		return new PageIterator<PessoaJuridicaPorte>(PessoaJuridicaPorte.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PessoaJuridicaPorte
	 */
	public static PessoaJuridicaPorte findByPrimaryKey(Integer pk) {
		return QueryUtil.find(PessoaJuridicaPorte.class, pk);
	}

	public static List<PessoaJuridicaPorte> findByPessoaJuridica(PessoaJuridica pj) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkPessoa", pj.getPkPessoa());

		return QueryUtil.getResultListFromNamedQuery("findAllPessoaJuridicaPorteByPessoaJuridica", map);
	}

	public static PessoaJuridicaPorte findByPessoaJuridicaAno(PessoaJuridica pj, Integer ano) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkPessoa", pj.getPkPessoa());
		map.put("ano", ano);

		return QueryUtil.getSingleResultFromNamedQuery("findAllPessoaJuridicaPorteByPessoaJuridicaAndAno", map);
	}
}
