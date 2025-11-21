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
 * Title: Model de representação da entidade CentroInformacao.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um Centro de Informação .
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
 * @see Tecnico
 * @see EtapaCentroInformacao
 */

@Entity
@Table(name = "f_CentroInformacao")
@NamedQueries( {
		@NamedQuery(name = "CentroInformacao.getRoot", query = "Select ci From CentroInformacao ci "
		//+ " Where ci.pkCentroInformacao = ci.centroInformacao.pkCentroInformacao"),
			    + " Where ci.pkCentroInformacao = 46"),
		@NamedQuery(name = "CentroInformacao.getSub", query = "Select ci From CentroInformacao ci "
				+ " Where ci.pkCentroInformacao <> :fkCentroInformacao"
				+ " And ci.centroInformacao.pkCentroInformacao = :pkCentroInformacao"
				+ " order by ci.codigo "),
		@NamedQuery(name = "findCentroInformacaoByNomeAndCentroInformacao", query = "Select ci From CentroInformacao ci "
				+ " Where ci.nome LIKE :nome"
				+ " And ci.centroInformacao.pkCentroInformacao = :fkCentroInformacao"
				+ " order by ci.nome "),
		@NamedQuery(name = "findCentroInformacaoByCodigoAndCentroInformacao", query = "Select ci From CentroInformacao ci "
				+ " Where ci.codigo = :codigo"
				+ " And ci.centroInformacao.pkCentroInformacao = :fkCentroInformacao"
				+ " order by ci.codigo "),
		@NamedQuery(name = "findCentroInformacaoByCentroInformacao", query = "Select ci From CentroInformacao ci "
				+ " Where ci.centroInformacao.pkCentroInformacao = :pkCentroInformacao"), 
				})
public class CentroInformacao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1577529326610698443L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkCentroInformacao;

	/**
	 * Nome do Centro de Informação..
	 */
	private String nome;

	/**
	 * Sigla do Centro de Informação..
	 */
	private String sigla;
	
	/**
	 * Código do Centro de Informação..
	 */
	private Integer codigo;

	@ManyToOne(targetEntity = CentroInformacao.class)
	@JoinColumn(name = "fkCentroInformacao")
	private CentroInformacao centroInformacao;

	/**
	 * Retorna o valor do pkCentroInformacao.
	 * 
	 * @return Integer
	 */
	public Integer getPkCentroInformacao() {
		return this.pkCentroInformacao;
	}

	public CentroInformacao getCentroInformacao() {
		return centroInformacao;
	}

	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	/**
	 * Define o valor do atributo pkCentroInformacao.
	 * 
	 * @param pkCentroInformacao
	 *            Integer
	 */
	public void setPkCentroInformacao(Integer pkCentroInformacao) {
		this.pkCentroInformacao = pkCentroInformacao;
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
	 * Retorna o valor da sigla.
	 * 
	 * @return String
	 */
	public String getSigla() {
		return this.sigla;
	}

	/**
	 * Define o valor do atributo sigla.
	 * 
	 * @param sigla
	 *            String
	 */
	public void setSigla(String sigla) {
		this.sigla = sigla;
	}
	
	/**
	 * Retorna o valor do codigo.
	 * 
	 * @return Integer
	 */
	public Integer getCodigo() {
		return this.codigo;
	}

	/**
	 * Define o valor do atributo codigo.
	 * 
	 * @param codigo
	 *            Integer
	 */
	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkCentroInformacao = [" + this.pkCentroInformacao
				+ "], nome = [" + this.nome + "], codigo = [" + this.codigo
				+ "], sigla = [" + this.sigla + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CentroInformacao> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(CentroInformacao.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CentroInformacao
	 */
	public static CentroInformacao findByPrimaryKey(Integer pk) {
		return QueryUtil.find(CentroInformacao.class, pk);
	}

	public String getNomeCompleto() {
		String nomeCompleto = "";
		if (this.codigo != null) {
			nomeCompleto = this.codigo + ". ";
		}
		nomeCompleto = nomeCompleto + this.nome;
		CentroInformacao centroInformacao = this;

		if (centroInformacao.getCentroInformacao().getCentroInformacao() != null) {
			while (centroInformacao.getCentroInformacao().getPkCentroInformacao() != centroInformacao
					.getCentroInformacao().getCentroInformacao()
					.getPkCentroInformacao()) {
				centroInformacao = centroInformacao.getCentroInformacao();
				nomeCompleto = centroInformacao.getCodigo() + "." + nomeCompleto;
			}
		}
		else {
			centroInformacao = centroInformacao.getCentroInformacao();
			nomeCompleto = centroInformacao.getCodigo() + "." + nomeCompleto;
		}
		return nomeCompleto;
	}

	public static CentroInformacao getRoot() {
		return QueryUtil
				.getSingleResultFromNamedQuery("CentroInformacao.getRoot");
	}

	public Iterator<CentroInformacao> getSub() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkCentroInformacao", this.pkCentroInformacao);
		if ((this.centroInformacao != null) && (this.centroInformacao.pkCentroInformacao != null)) {
			map.put("fkCentroInformacao", this.centroInformacao.pkCentroInformacao);
		}
		else
		{
			map.put("fkCentroInformacao", this.pkCentroInformacao);
		}

		return QueryUtil.<CentroInformacao> getResultListFromNamedQuery("CentroInformacao.getSub", map).listIterator();
	}

	public static PageIterator<CentroInformacao> findAll(Filter filter) {
		return new PageIterator<CentroInformacao>(CentroInformacao.class,
				filter);
	}
	
	public static CentroInformacao findByNomeCentroInformacao(String nome, Integer fkCentroInformacao){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("nome", nome);
		map.put("fkCentroInformacao", fkCentroInformacao);
		
		return QueryUtil.<CentroInformacao>getSingleResultFromNamedQuery("findCentroInformacaoByNomeAndCentroInformacao", map);
	}
	
	public static CentroInformacao findByCodigoCentroInformacao(Integer codigo, Integer fkCentroInformacao){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("codigo", codigo);
		map.put("fkCentroInformacao", fkCentroInformacao);
		
		return QueryUtil.<CentroInformacao>getSingleResultFromNamedQuery("findCentroInformacaoByCodigoAndCentroInformacao", map);
	}
	
	public static CentroInformacao findByCentroInformacao(Integer fkCentroInformacao){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkCentroInformacao", fkCentroInformacao);
		
		return QueryUtil.<CentroInformacao>getSingleResultFromNamedQuery("findCentroInformacaoByCentroInformacao", map);
	}	

	
}
