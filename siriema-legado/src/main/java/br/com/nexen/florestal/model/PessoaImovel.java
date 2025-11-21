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

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade PessoaImovel.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: .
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
 * @see PessoaAtividadeImovel
 * @see Imovel
 * @see Pessoa
 */

@Entity
@Table(name = "f_PessoaImovel")
@NamedQueries( {
		@NamedQuery(name = "findPessoaImovelByImovel", query = "Select pi From PessoaImovel pi "
				+ " Where pi.imovel.pkImovel = :fkImovel"),
		@NamedQuery(name = "findPessoaImovelByImovelAndPessoa", query = "Select pi From PessoaImovel pi "
				+ " Where pi.imovel.pkImovel = :fkImovel" + " And pi.pessoa.pkPessoa = :fkPessoa") })
public class PessoaImovel implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 24107387945826487L;

	/**
	 * .
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkPessoaImovel;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Imovel.class)
	@JoinColumn(name = "fkImovel")
	private Imovel imovel;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	public static final int YES = 1;

	/**
	 * Representa o tipo de imóvel Urbano.
	 */
	public static final int NO = 0;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = RelacaoPosse.class)
	@JoinColumn(name = "fkRelacaoPosse")
	private RelacaoPosse relacaoPosse;

	public RelacaoPosse getRelacaoPosse() {
		return relacaoPosse;
	}

	public void setRelacaoPosse(RelacaoPosse relacaoPosse) {
		this.relacaoPosse = relacaoPosse;
	}

	/**
	 * Retorna o valor do pkPessoaImovel.
	 * 
	 * @return Integer
	 */
	public Integer getPkPessoaImovel() {
		return this.pkPessoaImovel;
	}

	/**
	 * Define o valor do atributo pkPessoaImovel.
	 * 
	 * @param pkPessoaImovel
	 *            Integer
	 */
	public void setPkPessoaImovel(Integer pkPessoaImovel) {
		this.pkPessoaImovel = pkPessoaImovel;
	}

	/**
	 * Define o valor do atributo/objeto imovel.
	 * 
	 * @param imovel
	 *            Imovel
	 */
	public void setImovel(Imovel imovel) {
		this.imovel = imovel;
	}

	/**
	 * Retorna o valor do objeto imovel.
	 * 
	 * @return Imovel
	 */
	public Imovel getImovel() {
		return this.imovel;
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
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkPessoaImovel = [" + this.pkPessoaImovel + "]";
	}
	
	public String getPessoaRelacaoPosse() {
		return this.pessoa.getPkPessoa().toString()+"#"+this.relacaoPosse.getPkRelacaoPosse().toString();
	}
	
	public String getNomePessoaRelacaoPosse() {
		return this.pessoa.getNomeCompleto()+" - "+this.relacaoPosse.getNome();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PessoaImovel> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(PessoaImovel.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PessoaImovel
	 */
	public static PessoaImovel findByPrimaryKey(Integer pk) {
		return QueryUtil.find(PessoaImovel.class, pk);
	}

//	public static PessoaImovel findByImovel(Integer fkImovel) {
//		Map<String, Object> criteria = new HashMap<String, Object>();
//		criteria.put("fkImovel", fkImovel);
//		return QueryUtil.getResultListFromNamedQuery("findPessoaImovelByImovel", criteria);
//	}

	public static List<PessoaImovel> findListByImovel(Integer fkImovel) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkImovel", fkImovel);
		return QueryUtil.<PessoaImovel> getResultListFromNamedQuery("findPessoaImovelByImovel", criteria);
	}
	
	public static List<PessoaImovel> findListByImovel(Filter filter) {
		Map<String, FilterCriteria> parameters = filter.getParameters();
		Map<String, Object> criteria = new HashMap<String, Object>();
		Integer pkImovel = Integer.valueOf(parameters.get("imovel.pkImovel").getValue().toString());
		criteria.put("fkImovel", pkImovel);
		return QueryUtil.<PessoaImovel> getResultListFromNamedQuery("findPessoaImovelByImovel", criteria);
	}
	
	public static PessoaImovel findByPessoaImovel(Integer fkPessoa, Integer fkImovel) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkPessoa", fkPessoa);
		criteria.put("fkImovel", fkImovel);
		return QueryUtil.getSingleResultFromNamedQuery("findPessoaImovelByImovelAndPessoa",
				criteria);
	}

	public static PessoaImovel findByPessoaImovel(Integer fkPessoa, Integer fkImovel,
			EntityManager em) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkPessoa", fkPessoa);
		criteria.put("fkImovel", fkImovel);
		return QueryUtil.getSingleResultFromNamedQuery("findPessoaImovelByImovelAndPessoa",
				criteria, em);
	}

	public static PageIterator<PessoaImovel> findAll(Filter filter) {
		return new PageIterator<PessoaImovel>(PessoaImovel.class, filter);
	}

	public static PageIterator<PessoaImovel> findAllPlus(Filter filter) {
		Map<String, FilterCriteria> parameters = filter.getParameters();
		filter.setAscending(false);
		String qry = "Select pi From PessoaImovel pi";
		boolean where = false;

		FilterCriteria tipo = parameters.get("tipo");
		parameters.remove("tipo");
		FilterCriteria nome = parameters.get("nome");
		FilterCriteria razaoSocial = parameters.get("razaoSocial");
		FilterCriteria nomeImovel = parameters.get("nomeImovel");
		FilterCriteria pkImovel = parameters.get("pkImovel");

		if (pkImovel != null && pkImovel.getValue() != null)
			pkImovel.setValue(new Integer((String) pkImovel.getValue()));

		if (((nome != null) && (!nome.getValue().equals("")))
				|| ((razaoSocial != null) && (!razaoSocial.getValue().equals("")))) {
			/** SE FOR FILTRADO POR NOME * */
			if ((nome != null) && (!nome.getValue().equals(""))) {
				if (!where) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + "pi.pessoa.pkPessoa in ("
						+ "Select pNome.pkPessoa From PessoaFisica pNome Where pNome.nome like :nome" + ")";
			}

			/** SE FOR FILTRADO POR RAZAO SOCIAL * */
			if ((razaoSocial != null) && (!razaoSocial.getValue().equals(""))) {
				if (!where) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry
						+ "pi.pessoa.pkPessoa in ("
						+ "Select pRazao.pkPessoa From PessoaJuridica pRazao Where pRazao.razaoSocial like :razaoSocial "
						+ ")";
			}

		}

		if ((tipo != null) && (!tipo.getValue().equals(""))) {

			/** SE FOR FILTRADO POR TIPO * */
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + "pi.pessoa.pkPessoa in ("
					+ "Select pTipo.pkPessoa From Pessoa pTipo Where pTipo.tipo is not null " + ")";

			if ((tipo.getValue().equals("cpf")) || (tipo.getValue().equals("passaporte"))) {
				if (!where) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + "pi.pessoa.pkPessoa in ("
						+ "Select pId.pkPessoa From PessoaFisica pId Where pId." + tipo.getValue()
						+ " = :numeroIdentificacao)";
			} else {
				if (!where) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + "pi.pessoa.pkPessoa in ("
						+ "Select pId.pkPessoa From PessoaJuridica pId Where pId." + tipo.getValue()
						+ " = :numeroIdentificacao)";
			}
		}

		if ((nomeImovel != null) && (!nomeImovel.getValue().equals(""))) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + "pi.imovel.pkImovel in ("
					+ "Select i.pkImovel From Imovel i Where i.nome like :nomeImovel)";
		}
		if ((pkImovel != null) && (!pkImovel.getValue().equals(""))) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + "pi.imovel.pkImovel = :pkImovel";
		}

		return new PageIterator<PessoaImovel>(PessoaImovel.class, filter, qry, "pi");
	}
}
