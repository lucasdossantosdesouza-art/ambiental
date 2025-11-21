package br.com.nexen.florestal.model;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

import static javax.persistence.GenerationType.IDENTITY;

/**
 * <p>
 * Title: Model de representação da entidade ProcessoDocumento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa os documentos entregues em um processo
 * .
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
 * @see Processo
 * @see Documento
 */

@Entity
@Table(name = "f_ProcessoDocumento")
@NamedQuery(name="ProcessoDocumento.findAllByProcesso", query="Select pd From ProcessoDocumento pd Where pd.processo.pkProcesso = :pkProcesso")
public class ProcessoDocumento implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -468310640295755139L;

	private static final String SEPARATOR = "_";
	private static final String SEPARATOR_PKPROCESSODOCUMENTO = "-";

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkProcessoDocumento;

	/**
	 * Versão digital do documento..
	 */
	private String arquivo;

	/**
	 * Status do documento.
	 */
	private Integer status;

	/**
	 * status
	 */
	public static final int PENDENTE = 0;

	/**
	 * status
	 */
	public static final int APROVADO = 1;

	public static final int RECUSADO = 2;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkProcesso")
	private Processo processo;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Documento.class)
	@JoinColumn(name = "fkDocumento")
	private Documento documento;

	/**
	 * Data de recebimento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRecebimento;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	/**
	 * Técnico responsável pelo cadastro do documento
	 */
	@ManyToOne(targetEntity = PessoaFisica.class)
	@JoinColumn(name = "fkTecnico")
	private PessoaFisica tecnico;

	@ManyToOne( targetEntity = Pessoa.class )
	@JoinColumn( name = "fkPessoaGRF" )
	private Pessoa pessoaGRF;

	@Transient
	private boolean docObrigatorio;

	@Transient
	private String keyDocumentoParticipante;

	private boolean prioritarioOrdenacao;

	private boolean ativo = true;
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "responsalvelExclusao_id")
	private Pessoa	responsalvelExclusao;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataExclusao;

	private String justificativaExclusao;

	/**
	 * Retorna o valor do pkProcessoDocumento.
	 * 
	 * @return Integer
	 */
	public Integer getPkProcessoDocumento() {
		return this.pkProcessoDocumento;
	}

	/**
	 * Define o valor do atributo pkProcessoDocumento.
	 * 
	 * @param pkProcessoDocumento
	 *            Integer
	 */
	public void setPkProcessoDocumento(Integer pkProcessoDocumento) {
		this.pkProcessoDocumento = pkProcessoDocumento;
	}

	/**
	 * Retorna o valor do arquivo.
	 * 
	 * @return String
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 * Define o valor do atributo arquivo.
	 * 
	 * @param arquivo
	 *            String
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	/**
	 * Retorna o valor do status.
	 * 
	 * @return Integer
	 */
	public Integer getStatus() {
		return this.status;
	}

	/**
	 * Define o valor do atributo status.
	 * 
	 * @param status
	 *            Integer
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * Define o valor do atributo/objeto processo.
	 * 
	 * @param processo
	 *            Processo
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	/**
	 * Retorna o valor do objeto processo.
	 * 
	 * @return Processo
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	/**
	 * Define o valor do atributo/objeto documento.
	 * 
	 * @param documento
	 *            Documento
	 */
	public void setDocumento(Documento documento) {
		this.documento = documento;
	}

	/**
	 * Retorna o valor do objeto documento.
	 * 
	 * @return Documento
	 */
	public Documento getDocumento() {
		return this.documento;
	}

	/**
	 * @return the dataRecebimento
	 */
	public Date getDataRecebimento() {
		return dataRecebimento;
	}

	/**
	 * @param dataRecebimento
	 *            the dataRecebimento to set
	 */
	public void setDataRecebimento(Date dataRecebimento) {
		this.dataRecebimento = dataRecebimento;
	}

	/**
	 * @return the tecnico
	 */
	public PessoaFisica getTecnico() {
		return tecnico;
	}

	/**
	 * @param tecnico the tecnico to set
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkProcessoDocumento = [" + this.pkProcessoDocumento + "], arquivo = ["
				+ this.arquivo + "], status = [" + this.status + "], PENDENTE = [" + PENDENTE
				+ "], APROVADO = [" + APROVADO + "], RECUSADO = [" + RECUSADO + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ProcessoDocumento> findAll() {
		String order[] = { "file" };
		return QueryUtil.findAll(ProcessoDocumento.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<ProcessoDocumento> findAll(Filter filter) {
		return new PageIterator<ProcessoDocumento>(ProcessoDocumento.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ProcessoDocumento
	 */
	public static ProcessoDocumento findByPrimaryKey(Integer pk) {
		return QueryUtil.find(ProcessoDocumento.class, pk);
	}
	
	public static List<ProcessoDocumento> findAllByProcesso(Processo processo){
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put("pkProcesso", processo.getPkProcesso());
		return QueryUtil.getResultListFromNamedQuery("ProcessoDocumento.findAllByProcesso", map);
	}

	public boolean isDocObrigatorio() {
		return docObrigatorio;
	}

	public void setDocObrigatorio(boolean docObrigatorio) {
		this.docObrigatorio = docObrigatorio;
	}

	public Pessoa getPessoaGRF() {
		return pessoaGRF;
	}

	public void setPessoaGRF(Pessoa pessoaGRF) {
		this.pessoaGRF = pessoaGRF;
	}

	public String getKeyDocumentoParticipante() {
		String keyDocumentoParticipante = "";

		if (pessoaGRF != null){
			keyDocumentoParticipante = pessoaGRF.getPkPessoa().toString() + ProcessoDocumento.SEPARATOR;
		} else if (pkProcessoDocumento != null) {
			keyDocumentoParticipante = pkProcessoDocumento + ProcessoDocumento.SEPARATOR_PKPROCESSODOCUMENTO;
		}

		return this.keyDocumentoParticipante = keyDocumentoParticipante + documento.getPkDocumento();
	}

	public void setKeyDocumentoParticipante(String keyDocumentoParticipante) {
		this.keyDocumentoParticipante = keyDocumentoParticipante;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public static List<SituacaoProcessoDocumento> populaList(){

	    return   Arrays.asList(SituacaoProcessoDocumento.APROVADO, SituacaoProcessoDocumento.PENDENTE);
    }

	public boolean isPrioritarioOrdenacao() {
		return prioritarioOrdenacao;
	}

	public void setPrioritarioOrdenacao(boolean prioritarioOrdenacao) {
		this.prioritarioOrdenacao = prioritarioOrdenacao;
	}

	public boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}

	public Pessoa getResponsalvelExclusao() {
		return responsalvelExclusao;
	}

	public void setResponsalvelExclusao(Pessoa responsalvelExclusao) {
		this.responsalvelExclusao = responsalvelExclusao;
	}

	public Date getDataExclusao() {
		return dataExclusao;
	}

	public void setDataExclusao(Date dataExclusao) {
		this.dataExclusao = dataExclusao;
	}

	public String getJustificativaExclusao() {
		return justificativaExclusao;
	}

	public void setJustificativaExclusao(String justificativaExclusao) {
		this.justificativaExclusao = justificativaExclusao;
	}
}
