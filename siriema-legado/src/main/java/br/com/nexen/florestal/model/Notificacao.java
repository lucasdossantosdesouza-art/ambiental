package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.*;

import javax.persistence.*;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Notificacao.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a notificacao do processo .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author
 * @version 1.0
 * @see Notificacao
 */

@Entity
@Table(name = "f_Notificacao")
@NamedQuery(name="Notificacao.findAllByProcessoAndStatus", query="Select despacho From Notificacao despacho" +
		" Where despacho.processo.pkProcesso = :fkProcesso And despacho.statusNotificacao In :status")
public class Notificacao implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 8115980424856337348L;

	/**
	 * Chave primária da entidade(artificial - sequência)
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkNotificacaoProcesso;

	/**
	 * Tipo de notificação...
	 */
	private Integer tipoNotificacao;

	/**
	 * .
	 */
	public static int PARECER = 0;

	/**
	 * .
	 */
	public static int DOCUMENTO = 1;

	/**
	 * .
	 */
	public static int PENDENCIA = 2;

	/**
	 * .
	 */
	public static int DESPACHO = 3;

	/**
	 * Observação da notificação...
	 */
	@Lob
	@Basic(fetch=FetchType.EAGER)
	private String observacao;

	/**
	 * Anexo da notificação...
	 */
	private String anexo;

	/**
	 * Host da notificação...
	 */
	private String host;

	/**
	 * Data da notificação
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;

	/**
	 * Define se a notificação é publica...
	 */
	private Integer publico;

	/**
	 * Titulo da notificação...
	 */
	private String titulo;

	/**
	 * Processo ao qual a Notificação pertence
	 */
	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkProcesso")
	private Processo processo;
	
	/**
	 * Técnico que cadastrou a notificação
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * Status da Notificacao
	 */
	@Enumerated(EnumType.ORDINAL)
	private StatusNotificacao statusNotificacao;

	/**
	 * ENUM do Status da Notificacao (Para permitir Exclusão de Uma Notificacao (Despacho)
	 * 0 = EXCLUIDO
	 * 1 = CRIADO
	 * 2 = CONCLUIDO
	 */
	public enum StatusNotificacao {EXCLUIDO, CRIADO, CONCLUIDO};

	/**
	 * @return the pkNotificacaoProcesso
	 */
	public Integer getPkNotificacaoProcesso() {
		return pkNotificacaoProcesso;
	}

	/**
	 * @param pkNotificacaoProcesso
	 *            the pkNotificacaoProcesso to set
	 */
	public void setPkNotificacaoProcesso(Integer pkNotificacaoProcesso) {
		this.pkNotificacaoProcesso = pkNotificacaoProcesso;
	}

	/**
	 * @return the tipoNotificacao
	 */
	public Integer getTipoNotificacao() {
		return tipoNotificacao;
	}

	/**
	 * @param tipoNotificacao
	 *            the tipoNotificacao to set
	 */
	public void setTipoNotificacao(Integer tipoNotificacao) {
		this.tipoNotificacao = tipoNotificacao;
	}

	/**
	 * @return the observacao
	 */
	public String getObservacao() {
		return observacao;
	}

	/**
	 * @param observacao
	 *            the observacao to set
	 */
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	/**
	 * @return the anexo
	 */
	public String getAnexo() {
		return anexo;
	}

	/**
	 * @param anexo
	 *            the anexo to set
	 */
	public void setAnexo(String anexo) {
		this.anexo = anexo;
	}

	/**
	 * @return the host
	 */
	public String getHost() {
		return host;
	}

	/**
	 * @param host
	 *            the host to set
	 */
	public void setHost(String host) {
		this.host = host;
	}

	/**
	 * @return the data
	 */
	public Date getData() {
		return data;
	}

	/**
	 * @param data
	 *            the data to set
	 */
	public void setData(Date data) {
		this.data = data;
	}

	/**
	 * @return the publico
	 */
	public Integer getPublico() {
		return publico;
	}

	/**
	 * @param publico
	 *            the publico to set
	 */
	public void setPublico(Integer publico) {
		this.publico = publico;
	}

	/**
	 * @return the processo
	 */
	public Processo getProcesso() {
		return processo;
	}

	/**
	 * @param processo
	 *            the processo to set
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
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
	 * @return the titulo
	 */
	public String getTitulo() {
		return titulo;
	}

	/**
	 * @param titulo
	 *            the titulo to set
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public StatusNotificacao getStatusNotificacao() {
		return statusNotificacao;
	}

	public void setStatusNotificacao(StatusNotificacao statusNotificacao) {
		this.statusNotificacao = statusNotificacao;
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Notificacao> findAll() {
		String order[] = { "" };
		return QueryUtil.<Notificacao> findAll(Notificacao.class, order)
				.listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<Notificacao> findAll(Filter filter) {
		return new PageIterator<Notificacao>(Notificacao.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Notificacao
	 */
	public static Notificacao findByPrimaryKey(Integer pk) {
		return (Notificacao) QueryUtil.find(Notificacao.class, pk);
	}

	public static List<Notificacao> findAllByProcessoAndStatusNotificacao(Integer fkProcesso, EnumSet<StatusNotificacao> status) {
		Map<String, Object> map = new HashMap<>();
		map.put("fkProcesso", fkProcesso);
		map.put("status", status);
		return QueryUtil.<Notificacao> getResultListFromNamedQuery("Notificacao.findAllByProcessoAndStatus", map);
	}
}
