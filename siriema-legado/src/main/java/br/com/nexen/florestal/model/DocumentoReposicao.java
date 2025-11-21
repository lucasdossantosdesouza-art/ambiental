package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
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

import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade DocumentoReposicao.
 * </p>
 * <p>
 * Project: CFLORESTAL - Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um documento que fornece credito de
 * reposicao florestal .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Danilo Mota, Ronaldo Florence, Weber Souza
 * @version 1.0
 * @see CarimboEletronico
 * @see Entidade
 * @see Orgao
 */

@Entity
@Table(name = "f_DocumentoReposicao")
@NamedQueries( {
		@NamedQuery(name = "DocumentoReposicao.getCarimbosDataPeriodo", query = "Select ce From CarimboEletronico ce "
				+ " Where ce.documentoReposicao.pkDocumentoReposicao = :pkDocumentoReposicao"
				+ "  And ce.status != :status "
				+ "  And ce.dataEmissao >= :dataInicio "
				+ "  And ce.dataEmissao <= :dataFim "),
		@NamedQuery(name = "DocumentoReposicao.getCarimbosDataPosterior", query = "Select ce From CarimboEletronico ce "
				+ " Where ce.documentoReposicao.pkDocumentoReposicao = :pkDocumentoReposicao"
				+ "  And ce.status != :status "
				+ "  And ce.dataEmissao >= :dataInicio "),
		@NamedQuery(name = "DocumentoReposicao.getCarimbosDataAnterior", query = "Select ce From CarimboEletronico ce "
				+ " Where ce.documentoReposicao.pkDocumentoReposicao = :pkDocumentoReposicao"
				+ "  And ce.status != :status "
				+ "  And ce.dataEmissao <= :dataFim "),
		@NamedQuery(name = "DocumentoReposicao.getProdutos", query = "Select drp.produto From DocumentoReposicaoProduto drp "
				+ " Where drp.documentoReposicao.pkDocumentoReposicao = :pkDocumentoReposicao") })
public class DocumentoReposicao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4191390610533629909L;

	/**
	 * Define a chave primaria da entidade.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkDocumentoReposicao;

	/**
	 * Define os atributos do objeto.
	 */
	@Column(length = 20)
	private String numero;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissao;

	private Double volume;

	public enum Status {
		Pendente, Aprovado, Cancelado, Bloqueado, Extornado
	}
	
	@Enumerated(EnumType.ORDINAL)
	private Status status = Status.Pendente;

	/**
	 * Define os objetos de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	@ManyToOne(targetEntity = Imovel.class)
	@JoinColumn(name = "fkImovel")
	private Imovel imovel;

	@ManyToOne(targetEntity = User.class)
	@JoinColumn(name = "fkAutor")
	private User autor;

	@ManyToOne(targetEntity = Essencia.class)
	@JoinColumn(name = "fkEssencia")
	private Essencia essencia;

	@ManyToOne(targetEntity = Orgao.class)
	@JoinColumn(name = "fkOrgao")
	private Orgao orgao;

	@ManyToOne(targetEntity = DocumentoReposicao.class)
	@JoinColumn(name = "fkDocumentoReposicao")
	private DocumentoReposicao documentoReposicao;

	/**
	 * Retorna o valor do pkDocumentoReposicao.
	 * 
	 * @return Integer
	 */
	public Integer getPkDocumentoReposicao() {
		return this.pkDocumentoReposicao;
	}

	/**
	 * Define o valor do atributo pkDocumentoReposicao.
	 * 
	 * @param pkDocumentoReposicao
	 *            Integer
	 */
	public void setPkDocumentoReposicao(Integer pkDocumentoReposicao) {
		this.pkDocumentoReposicao = pkDocumentoReposicao;
	}

	/**
	 * Retorna o valor do numero.
	 * 
	 * @return String
	 */
	public String getNumero() {
		return this.numero;
	}

	/**
	 * Define o valor do atributo numero.
	 * 
	 * @param numero
	 *            String
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}

	/**
	 * Retorna o valor do volume.
	 * 
	 * @return Double
	 */
	public Double getVolume() {
		return volume;
	}

	/**
	 * Define o valor do atributo volume.
	 * 
	 * @param volume
	 *            Double
	 */
	public void setVolume(Double volume) {
		this.volume = volume;
	}

	/**
	 * Retorna o valor do dataEmissao.
	 * 
	 * @return Date
	 */
	public Date getDataEmissao() {
		return this.dataEmissao;
	}

	/**
	 * Define o valor do atributo dataEmissao.
	 * 
	 * @param dataEmissao
	 *            Date
	 */
	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	/**
	 * Retorna o valor do status.
	 * 
	 * @return Status
	 */
	public Status getStatus() {
		return status;
	}

	/**
	 * Define o valor do atributo status.
	 * 
	 * @param status
	 *            Status
	 */
	public void setStatus(Status status) {
		this.status = status;
	}

	/**
	 * Retorna o valor do objeto pessoa.
	 * 
	 * @return Pessoa
	 */
	public Pessoa getPessoa() {
		return pessoa;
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
	 * Retorna o valor do objeto documentoReposicao.
	 * 
	 * @return DocumentoReposicao
	 */
	public DocumentoReposicao getDocumentoReposicao() {
		return documentoReposicao;
	}

	/**
	 * Define o valor do atributo/objeto documentoReposicao.
	 * 
	 * @param documentoReposicao
	 *            DocumentoReposicao
	 */
	public void setDocumentoReposicao(DocumentoReposicao documentoReposicao) {
		this.documentoReposicao = documentoReposicao;
	}

	/**
	 * Retorna o valor do objeto documentoReposicao.
	 * 
	 * @return Imovel
	 */
	public Imovel getImovel() {
		return imovel;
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
	 * Retorna o valor do objeto autor.
	 * 
	 * @return User
	 */
	public User getAutor() {
		return autor;
	}

	/**
	 * Define o valor do atributo/objeto autor.
	 * 
	 * @param autor
	 *            User
	 */
	public void setAutor(User autor) {
		this.autor = autor;
	}

	/**
	 * Retorna o valor do objeto essencia.
	 * 
	 * @return Essencia
	 */
	public Essencia getEssencia() {
		return essencia;
	}

	/**
	 * Define o valor do atributo/objeto essencia.
	 * 
	 * @param essencia
	 *            Essencia
	 */
	public void setEssencia(Essencia essencia) {
		this.essencia = essencia;
	}

	/**
	 * Retorna o valor do objeto orgao.
	 * 
	 * @return Orgao
	 */
	public Orgao getOrgao() {
		return this.orgao;
	}

	/**
	 * Define o valor do atributo/objeto orgao.
	 * 
	 * @param orgao
	 *            Orgao
	 */
	public void setOrgao(Orgao orgao) {
		this.orgao = orgao;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkDocumentoReposicao = [" + this.pkDocumentoReposicao
				+ "], numero = [" + this.numero + "], dataEmissao = ["
				+ this.dataEmissao + "], volume = [" + this.volume + "]";
	}

	/**
	 * Retorna a coleção de Carimbos Eletronicos.
	 * 
	 * @return List
	 */
	public List<CarimboEletronico> getCarimbosEletronicos() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("documentoReposicao.pkDocumentoReposicao",
				this.pkDocumentoReposicao);
		return QueryUtil.findAll(CarimboEletronico.class, criteria);
	}

	/**
	 * Retorna a coleção de Produtos.
	 * 
	 * @return List
	 */
	public List<Produto> getProdutos() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("documentoReposicao.pkDocumentoReposicao",
				this.pkDocumentoReposicao);
		return QueryUtil.<Produto> getResultListFromNamedQuery(
				"DocumentoReposicao.getProdutos", criteria);
	}

	/**
	 * Retorna o objeto pela chave primaria.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return DocumentoReposicao
	 */
	public static DocumentoReposicao findByPrimaryKey(Integer pk) {
		return QueryUtil.find(DocumentoReposicao.class, pk);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return List ordenado pelo numero
	 */
	public static List<DocumentoReposicao> findAll() {
		String order[] = { "numero" };
		return QueryUtil.findAll(DocumentoReposicao.class, order);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<DocumentoReposicao> findAll(Filter filter) {
		return new PageIterator<DocumentoReposicao>(DocumentoReposicao.class,
				filter);
	}

	/**
	 * Retorna os documentos de reposicao para a pessoa informada
	 * 
	 * @param pessoa
	 *            Pessoa
	 * @return List
	 */
	public static List<DocumentoReposicao> findByPessoa(Pessoa pessoa) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pessoa.pkEntidade", pessoa.getPkPessoa());
		return QueryUtil.findAll(DocumentoReposicao.class, criteria);
	}

	/**
	 * Retorna o documento de reposicao do numero informado
	 * 
	 * @param numero
	 *            String
	 * @return DocumentoReposicao
	 */
	public static DocumentoReposicao findByNumero(String numero) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("numero", numero);
		return QueryUtil.find(DocumentoReposicao.class, criteria);
	}

	/**
	 * Retorna o todos os documentos de reposicao associados a um determinado
	 * imovel.
	 * 
	 * @param imovel
	 *            Imovel
	 * @return List
	 */
	public static List<DocumentoReposicao> findByImovel(Imovel imovel) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("imovel.pkImovel", imovel.getPkImovel());

		return QueryUtil.findAll(DocumentoReposicao.class, criteria);
	}

	/**
	 * Retorna o carimbos cadastrados durante o periodo informado
	 * 
	 * @param dataInicio
	 *            Date
	 * @param dataFim
	 *            Date
	 * @return List
	 */
	public List<CarimboEletronico> getCarimbosDataPeriodo(Date dataInicio,
			Date dataFim) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pkDocumentoReposicao", this.pkDocumentoReposicao);
		criteria.put("status", DocumentoReposicao.Status.Cancelado.ordinal());
		criteria.put("dataInicio", dataInicio);
		criteria.put("dataFim", dataFim);
		return QueryUtil.<CarimboEletronico> getResultListFromNamedQuery(
				"DocumentoReposicao.getCarimbosDataPeriodo", criteria);
	}

	/**
	 * Retorna o carimbos cadastrados até a data informada
	 * 
	 * @param dataFim
	 *            Date
	 * @return List
	 */
	public List<CarimboEletronico> getCarimbosDataAnterior(Date dataFim) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkDocumentoReposicao", this.pkDocumentoReposicao);
		criteria.put("status", DocumentoReposicao.Status.Cancelado.ordinal());
		criteria.put("dataFim", dataFim);
		return QueryUtil.<CarimboEletronico> getResultListFromNamedQuery(
				"DocumentoReposicao.getCarimbosDataAnterior", criteria);
	}

	/**
	 * Retorna o carimbos cadastrados a partir da data informada
	 * 
	 * @param dataInicio
	 *            Date
	 * @return List
	 */
	public List<CarimboEletronico> getCarimbosDataPosterior(Date dataInicio) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkDocumentoReposicao", this.pkDocumentoReposicao);
		criteria.put("status", DocumentoReposicao.Status.Cancelado.ordinal());
		criteria.put("dataInicio", dataInicio);
		return QueryUtil.<CarimboEletronico> getResultListFromNamedQuery(
				"DocumentoReposicao.getCarimbosDataPosterior", criteria);
	}
	
	public Double getVolumeDisponivel() {
		return this.getVolume();
	}
	public Double getVolumeBloqueado() {
		return this.getVolume();
	}
	public Double getVolumeTransferido() {
		return this.getVolume();
	}
	public Double getVolumeCompensado() {
		return this.getVolume();
	}
}
