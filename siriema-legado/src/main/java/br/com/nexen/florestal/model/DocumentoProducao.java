package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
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

@Entity
@Table(name = "f_DocumentoProducao")
@NamedQueries( {
		@NamedQuery(name = "DocumentoProducao.getCarimbosPeriodo", query = "Select ce From CarimboEletronico ce "
				+ " Where ce.documentoProducao.pkDocumentoProducao = :pkDocumentoProducao "
				+ "   And ce.status != :status "
				+ "   And ce.dataEmissao >= :dataInicio"
				+ "   And ce.dataEmissao <= :dataFim"),
		@NamedQuery(name = "DocumentoProducao.getCarimboData", query = "Select ce From CarimboEletronico ce "
				+ " Where ce.documentoProducao.pkDocumentoProducao = :pkDocumentoProducao"
				+ "   And ce.status != :status"
				+ "   And ce.dataEmissao <= :dataFim"),
		@NamedQuery(name = "DocumentoProducao.getCarimbosDataAnterior", query = "Select ce From CarimboEletronico ce "
				+ " Where ce.documentoProducao.pkDocumentoProducao = :pkDocumentoProducao"
				+ "   And ce.status = :status"
				+ "   And ce.dataEmissao < :dataFim")
})
public class DocumentoProducao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1715714083952651211L;

	/**
	 * Esse campo representa a chave primária da entidade.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkDocumentoProducao;

	/**
	 * Esse campo representa o número do documento de origem.
	 */
	@Column(length = 20)
	private String numero;

	/**
	 * Esse campo representa a data de emissão do documento.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Orgao.class)
	@JoinColumn(name = "fkOrgao")
	private Orgao orgao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoOrigem.class)
	@JoinColumn(name = "fkTipoOrigem")
	private TipoOrigem tipoOrigem;

	/**
	 * Define o status do documento de producao
	 */
	@Enumerated(EnumType.ORDINAL)
	private Status status;
	
	/**
	 * Dominio do status de documento de producao.
	 */
	public enum Status{Pendente, Aprovado, Cancelado, Bloqueado};

	
	@ManyToOne(targetEntity = User.class)
	@JoinColumn(name = "fkUsuario")
	private User usuario;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	@ManyToOne(targetEntity = Imovel.class)
	@JoinColumn(name = "fkImovel")
	private Imovel imovel;

	

	/**
	 * Retorna o valor do pkDocumentoProducao.
	 * 
	 * @return Integer
	 */
	public Integer getPkDocumentoProducao() {
		return this.pkDocumentoProducao;
	}

	/**
	 * Define o valor do atributo pkDocumentoProducao.
	 * 
	 * @param pkDocumentoProducao
	 *            Integer
	 */
	public void setPkDocumentoProducao(Integer pkDocumentoProducao) {
		this.pkDocumentoProducao = pkDocumentoProducao;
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
	 * Retorna o valor do dataEmissao.
	 * 
	 * @return String
	 */
	public Date getDataEmissao() {
		return this.dataEmissao;
	}

	/**
	 * Define o valor do atributo dataEmissao.
	 * 
	 * @param dataEmissao
	 *            String
	 */
	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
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
	 * Retorna o valor do objeto orgao.
	 * 
	 * @return Orgao
	 */
	public Orgao getOrgao() {
		return this.orgao;
	}

	/**
	 * Define o valor do atributo/objeto tipoOrigem.
	 * 
	 * @param tipoOrigem
	 *            TipoOrigem
	 */
	public void setTipoOrigem(TipoOrigem tipoOrigem) {
		this.tipoOrigem = tipoOrigem;
	}

	/**
	 * Retorna o valor do objeto tipoOrigem.
	 * 
	 * @return TipoOrigem
	 */
	public TipoOrigem getTipoOrigem() {
		return this.tipoOrigem;
	}

	/**
	 * Define o valor do atributo/objeto entidade.
	 * 
	 * @param entidade
	 *            Entidade
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public void setImovel(Imovel imovel) {
		this.imovel = imovel;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	/**
	 * Retorna o valor do objeto entidade.
	 * 
	 * @return Entidade
	 */
	public Pessoa getPessoa() {
		return this.pessoa;
	}

	public Imovel getImovel() {
		return imovel;
	}

	public Status getStatus() {
		return status;
	}

	public void setUsuario(User usuario) {
		this.usuario = usuario;
	}

	public User getUsuario() {
		return usuario;
	}

	/**
	 * Retorna o resultado da coleção de DocumentoProduto.
	 * 
	 * @return Integer
	 */
	public Iterator<DocumentoProducaoProduto> getDocumentoProdutos() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("documentoProducao.pkDocumentoProducao",
				this.pkDocumentoProducao);

		return QueryUtil.findAll(DocumentoProducaoProduto.class, criteria,
				"documentoProducao").listIterator();
	}

	/**
	 * Retorna o resultado da coleção de CarimboEletronico.
	 * 
	 * @return Integer
	 */
	public Iterator<CarimboEletronico> getCarimboEletronicos() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("documentoProducao.pkDocumentoProducao",
				this.pkDocumentoProducao);

		return QueryUtil.findAll(CarimboEletronico.class, criteria,
				"documentoProducao").listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<DocumentoProducao> findAll() {
		String order[] = { "numero" };
		return QueryUtil.findAll(DocumentoProducao.class, order).listIterator();
	}
	
	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static PageIterator<DocumentoProducao> findAll(Filter filter) {
		return new PageIterator<DocumentoProducao> (DocumentoProducao.class,filter);
	}
	
	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return DocumentoProducao
	 */
	public static DocumentoProducao findByPrimaryKey(Integer pk) {
		return QueryUtil.find(DocumentoProducao.class, pk);
	}

	/**
	 * Retorna o todos os documentos de produção associados a um determinado
	 * imovel.
	 * 
	 * @param fk
	 *            Integer Fk do Imovel
	 * @return Iterator
	 */
	public static Iterator<DocumentoProducao> findByImovel(Integer fk) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("imovel.pkImovel", fk);

		return QueryUtil.findAll(DocumentoProducao.class, criteria,
				" imovel.pkImovel").listIterator();
	}



	/**
	 * Retorna o carimbos cadastrados durante um periodo
	 * 
	 * @param dInicio
	 *            String
	 * @param dFim
	 *            String
	 * @return Iterator
	 */
	public Iterator<CarimboEletronico> getCarimbosPeriodo(String dInicio,
			String dFim) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pkDocumentoProducao", this.pkDocumentoProducao);
		criteria.put("status", CarimboEletronico.Status.Cancelado);
		criteria.put("dataInicio", dInicio);
		criteria.put("dataFinal", dFim);
		return QueryUtil.<CarimboEletronico> getResultListFromNamedQuery(
				"DocumentoProducao.getCarimbosPeriodo", criteria)
				.listIterator();

	}


	/**
	 * Retorna o carimbos cadastrados até uma determinada data
	 * 
	 * @param dInicio
	 *            String
	 * @param dFim
	 *            String
	 * @return Iterator
	 */
	public Iterator<CarimboEletronico> getCarimbosData(String dFim) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkDocumentoProducao", this.pkDocumentoProducao);
		criteria.put("status", CarimboEletronico.Status.Cancelado);
		criteria.put("dataEmissao", dFim);
		return QueryUtil.<CarimboEletronico> getResultListFromNamedQuery(
				"DocumentoProducao.getCarimbosData", criteria).listIterator();
	}


	/**
	 * Retorna o carimbos cadastrados até uma determinada data
	 * 
	 * @param dInicio
	 *            String
	 * @param dFim
	 *            String
	 * @return Iterator
	 */
	public Iterator<CarimboEletronico> getCarimbosDataAnterior(String dFim) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkDocumentoProducao", this.pkDocumentoProducao);
		criteria.put("status", CarimboEletronico.Status.Cancelado.ordinal());
		criteria.put("dataEmissao", dFim);
		return QueryUtil.<CarimboEletronico> getResultListFromNamedQuery(
				"DocumentoProducao.getCarimbosDataAnterior", criteria)
				.listIterator();
	}

	public static DocumentoProducao findByNumeroEntidade(String numero,
			Pessoa pessoa) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("numero", numero);
		criteria.put("pessoa.pkPessoa", pessoa.getPkPessoa());

		return QueryUtil.find(DocumentoProducao.class, criteria);
	}

	public static DocumentoProducao findByNumeroEntidadeDocumentoProducao(
			String numero, Pessoa pessoa, Integer pkDocumentoProducao) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("numero", numero);
		criteria.put("pessoa.pkPessoa", pessoa.getPkPessoa());
		criteria.put("pkDocumentoProducao", pkDocumentoProducao);

		return QueryUtil.find(DocumentoProducao.class, criteria);
	}
	

	public static List<DocumentoProducao> findByEntidade(
			Pessoa pessoa) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pessoa.pkPessoa", pessoa.getPkPessoa());

		return QueryUtil.findAll(DocumentoProducao.class, criteria, "numero");
	}
}
