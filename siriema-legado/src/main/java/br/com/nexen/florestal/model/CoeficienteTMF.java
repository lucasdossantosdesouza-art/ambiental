/**
 * 
 */
package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Classe para gerenciamento do coeficiente da TMF. Os ajustes poderão ser
 * mensais com base na média do preço do valor real pesquisado para carvão
 * vegetal, com finalidade industrial, apurado no mês anterior ao da cobrança.
 * DECRETO Nº 13.052, DE 1º DE OUTUBRO DE 2010
 * 
 * @author Daniel Pires Martins
 * @since 13/10/2010
 * 
 */
@Entity
@Table(name = "f_CoeficienteTMF")
@NamedQueries( {
		@NamedQuery(name = "findCoeficienteTMFAllTMFByAtivo", query = "Select c From CoeficienteTMF c"),
		@NamedQuery(name = "findCoeficienteTMFByValorPautaCarvao", query = "Select c From CoeficienteTMF c Where "
				+ "(c.precoPautaInicial is Null And :precoPautaTMF < c.precoPautaFinal) Or "
				+ "(:precoPautaTMF >= c.precoPautaInicial And :precoPautaTMF <= c.precoPautaFinal) Or "
				+ "(c.precoPautaFinal is Null And :precoPautaTMF > c.precoPautaInicial)"), })
public class CoeficienteTMF implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CoeficienteTMF() {
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkCoeficienteTMF;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCadastro;

	private Double precoPautaInicial;

	private Double precoPautaFinal;

	private Double percentualTMF;

	@Enumerated(EnumType.ORDINAL)
	@Column(columnDefinition = "smallint")
	private Active active;

	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * @return the pkCoeficienteTMF
	 */
	public Integer getPkCoeficienteTMF() {
		return pkCoeficienteTMF;
	}

	/**
	 * @param pkCoeficienteTMF
	 *            the pkCoeficienteTMF to set
	 */
	public void setPkCoeficienteTMF(Integer pkCoeficienteTMF) {
		this.pkCoeficienteTMF = pkCoeficienteTMF;
	}

	/**
	 * @return the dataCadastro
	 */
	public Date getDataCadastro() {
		return dataCadastro;
	}

	/**
	 * @param dataCadastro
	 *            the dataCadastro to set
	 */
	public void setDataCadastro(Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	/**
	 * @return the precoPautaInicial
	 */
	public Double getPrecoPautaInicial() {
		return precoPautaInicial;
	}

	/**
	 * @param precoPautaInicial
	 *            the precoPautaInicial to set
	 */
	public void setPrecoPautaInicial(Double precoPautaInicial) {
		this.precoPautaInicial = precoPautaInicial;
	}

	/**
	 * @return the precoPautaFinal
	 */
	public Double getPrecoPautaFinal() {
		return precoPautaFinal;
	}

	/**
	 * @param precoPautaFinal
	 *            the precoPautaFinal to set
	 */
	public void setPrecoPautaFinal(Double precoPautaFinal) {
		this.precoPautaFinal = precoPautaFinal;
	}

	/**
	 * @return the percentualTMF
	 */
	public Double getPercentualTMF() {
		return percentualTMF;
	}

	/**
	 * @param percentualTMF
	 *            the percentualTMF to set
	 */
	public void setPercentualTMF(Double percentualTMF) {
		this.percentualTMF = percentualTMF;
	}

	/**
	 * @return the pessoa
	 */
	public Pessoa getPessoa() {
		return pessoa;
	}

	/**
	 * @param pessoa
	 *            the pessoa to set
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	/**
	 * @return the active
	 */
	public Active getActive() {
		return active;
	}

	/**
	 * @param active
	 *            the active to set
	 */
	public void setActive(Active active) {
		this.active = active;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CoeficienteTMF
	 */
	public static CoeficienteTMF findByPrimaryKey(Integer pk) {
		return QueryUtil.find(CoeficienteTMF.class, pk);
	}

	/**
	 * Método para recuperar o objeto pela pk
	 * 
	 * @param filter
	 * @return
	 */
	public static CoeficienteTMF findByPrimaryKey(Filter filter) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkCoeficienteTMF", filter.getParameters().get("pkCoeficienteTMF").getValue());
		return QueryUtil.find(CoeficienteTMF.class, map);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CoeficienteTMF> findAll() {
		String order[] = { "" };
		return QueryUtil.<CoeficienteTMF> findAll(CoeficienteTMF.class, order).listIterator();
	}

	public static PageIterator<CoeficienteTMF> findAll(Filter filter) {
		return new PageIterator<CoeficienteTMF>(CoeficienteTMF.class, filter);
	}

	/**
	 * Método para recuperar o percentual da TMF pelo valor do preço da paula
	 * 
	 * @param precoPautaTMF
	 * @return CoeficienteTMF
	 */
	public static CoeficienteTMF findByPrecoPautaTMF(Double precoPautaTMF) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("precoPautaTMF", precoPautaTMF);
		return QueryUtil.<CoeficienteTMF> getSingleResultFromNamedQuery(
				"findCoeficienteTMFByValorPautaCarvao", parametros);
	}
}
