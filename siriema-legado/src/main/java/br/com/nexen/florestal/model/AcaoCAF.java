package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade AcaoCAF.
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
 * @author Letícia
 * @version 1.0
 * @see Caf
 * @see Pessoa
 */
@Entity
@Table(name = "f_acaocaf")
@NamedQuery(name = "findAllAcaoCAF", query = "Select ac From AcaoCAF ac Order By ac.data")
public class AcaoCAF implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8951218601583971273L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkAcaoCAF;

	/**
	 * Data da ação do CAF..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;

	/**
	 * Ação do CAF.
	 */
	private Integer acao;

	/**
	 * .
	 */
	private int ATIVACAO;

	/**
	 * .
	 */
	private int NOTIFICACAO;

	/**
	 * .
	 */
	private int SUSPENSAO;

	/**
	 * .
	 */
	private int REVALIDACAO;

	/**
	 * Justificativa..
	 */
	private String justificativa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Caf.class)
	@JoinColumn(name = "fkCaf")
	private Caf caf;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * Retorna o valor do pkAcaoCAF.
	 * 
	 * @return Integer
	 */
	public Integer getPkAcaoCAF() {
		return this.pkAcaoCAF;
	}

	/**
	 * Define o valor do atributo pkAcaoCAF.
	 * 
	 * @param pkAcaoCAF
	 *            Integer
	 */
	public void setPkAcaoCAF(Integer pkAcaoCAF) {
		this.pkAcaoCAF = pkAcaoCAF;
	}

	/**
	 * Retorna o valor do data.
	 * 
	 * @return String
	 */
	public Date getData() {
		return this.data;
	}

	/**
	 * Define o valor do atributo data.
	 * 
	 * @param data
	 *            String
	 */
	public void setData(Date data) {
		this.data = data;
	}

	/**
	 * Retorna o valor do acao.
	 * 
	 * @return Integer
	 */
	public Integer getAcao() {
		return this.acao;
	}

	/**
	 * Define o valor do atributo acao.
	 * 
	 * @param acao
	 *            Integer
	 */
	public void setAcao(Integer acao) {
		this.acao = acao;
	}

	/**
	 * Retorna o valor do ATIVACAO.
	 * 
	 * @return int
	 */
	public int getATIVACAO() {
		return this.ATIVACAO;
	}

	/**
	 * Define o valor do atributo ATIVACAO.
	 * 
	 * @param ATIVACAO
	 *            int
	 */
	public void setATIVACAO(int ATIVACAO) {
		this.ATIVACAO = ATIVACAO;
	}

	/**
	 * Retorna o valor do NOTIFICACAO.
	 * 
	 * @return int
	 */
	public int getNOTIFICACAO() {
		return this.NOTIFICACAO;
	}

	/**
	 * Define o valor do atributo NOTIFICACAO.
	 * 
	 * @param NOTIFICACAO
	 *            int
	 */
	public void setNOTIFICACAO(int NOTIFICACAO) {
		this.NOTIFICACAO = NOTIFICACAO;
	}

	/**
	 * Retorna o valor do SUSPENSAO.
	 * 
	 * @return int
	 */
	public int getSUSPENSAO() {
		return this.SUSPENSAO;
	}

	/**
	 * Define o valor do atributo SUSPENSAO.
	 * 
	 * @param SUSPENSAO
	 *            int
	 */
	public void setSUSPENSAO(int SUSPENSAO) {
		this.SUSPENSAO = SUSPENSAO;
	}

	/**
	 * Retorna o valor do REVALIDACAO.
	 * 
	 * @return int
	 */
	public int getREVALIDACAO() {
		return this.REVALIDACAO;
	}

	/**
	 * Define o valor do atributo REVALIDACAO.
	 * 
	 * @param REVALIDACAO
	 *            int
	 */
	public void setREVALIDACAO(int REVALIDACAO) {
		this.REVALIDACAO = REVALIDACAO;
	}

	/**
	 * Retorna o valor do justificativa.
	 * 
	 * @return String
	 */
	public String getJustificativa() {
		return this.justificativa;
	}

	/**
	 * Define o valor do atributo justificativa.
	 * 
	 * @param justificativa
	 *            String
	 */
	public void setJustificativa(String justificativa) {
		this.justificativa = justificativa;
	}

	/**
	 * Define o valor do atributo/objeto caf.
	 * 
	 * @param caf
	 *            Caf
	 */
	public void setCaf(Caf caf) {
		this.caf = caf;
	}

	/**
	 * Retorna o valor do objeto caf.
	 * 
	 * @return Caf
	 */
	public Caf getCaf() {
		return this.caf;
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
	public String toString() {
		return "pkAcaoCAF = [" + this.pkAcaoCAF + "], data = [" + this.data
				+ "], acao = [" + this.acao + "], ATIVACAO = [" + this.ATIVACAO
				+ "], NOTIFICACAO = [" + this.NOTIFICACAO + "], SUSPENSAO = ["
				+ this.SUSPENSAO + "], REVALIDACAO = [" + this.REVALIDACAO
				+ "], justificativa = [" + this.justificativa + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AcaoCAF> findAll() {
		return QueryUtil.<AcaoCAF> findAll(AcaoCAF.class).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AcaoCAF
	 */
	public static AcaoCAF findByPrimaryKey(Integer pk) {
		return QueryUtil.<AcaoCAF> find(AcaoCAF.class, pk);
	}

	public static PageIterator<AcaoCAF> findAll(Filter filter) {
		return new PageIterator<AcaoCAF>(AcaoCAF.class, filter);
	}

}
