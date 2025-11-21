package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.*;

import javax.persistence.*;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade ParecerProcesso.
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
 * @see Pessoa
 * @see Processo
 */

@Entity
@Table(name = "f_ParecerProcesso")
@NamedQuery(name="ParecerProcesso.findAllByProcessoAndStatus", query="Select parecerProcesso From ParecerProcesso parecerProcesso" +
		" Where parecerProcesso.processo.pkProcesso = :fkProcesso And parecerProcesso.statusParecer = :status")
public class ParecerProcesso implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -7899286987393445387L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkParecerProcesso;

	/**
	 * Texto do parecer..
	 */
	private String texto;

	/**
	 * Data do parecer..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;

	/**
	 * Tipo do parecer..
	 */
	private Integer tipo;

	/**
	 * Parecer do tipo Técnico.
	 */
	public static final int TECNICO = 0;

	/**
	 * Parecer do tipo Jurídico.
	 */

	public static final int JURIDICO = 1;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkProcesso")
	private Processo processo;

	/**
	 * Arquivo do parecer...
	 */
	private String arquivo;

	public static final Integer EXCLUIDO = 0;

	public static final Integer CRIADO = 1;

	public static final Integer CONCLUIDO = 2;

	/**
	 * Situação do objeto.
	 */
	private Integer statusParecer = CRIADO;

	/**
	 * Retorna o valor do pkParecerProcesso.
	 *
	 * @return Integer
	 */
	public Integer getPkParecerProcesso() {
		return this.pkParecerProcesso;
	}

	/**
	 * @return the arquivo
	 */
	public String getArquivo() {
		return arquivo;
	}

	/**
	 * @param arquivo
	 *            the arquivo to set
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	/**
	 * Define o valor do atributo pkParecerProcesso.
	 *
	 * @param pkParecerProcesso
	 *            Integer
	 */
	public void setPkParecerProcesso(Integer pkParecerProcesso) {
		this.pkParecerProcesso = pkParecerProcesso;
	}

	/**
	 * Retorna o valor do texto.
	 *
	 * @return String
	 */
	public String getTexto() {
		return this.texto;
	}

	/**
	 * Define o valor do atributo texto.
	 *
	 * @param texto
	 *            String
	 */
	public void setTexto(String texto) {
		this.texto = texto;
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
	 * Retorna o valor do tipo.
	 *
	 * @return Integer
	 */
	public Integer getTipo() {
		return this.tipo;
	}

	/**
	 * Define o valor do atributo tipo.
	 *
	 * @param tipo
	 *            Integer
	 */
	public void setTipo(Integer tipo) {
		this.tipo = tipo;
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

	public Integer getStatusParecer() {
		return statusParecer;
	}

	public void setStatusParecer(Integer statusParecer) {
		this.statusParecer = statusParecer;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 *
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkParecerProcesso = [" + this.pkParecerProcesso + "], texto = [" + this.texto
				+ "], data = [" + this.data + "], tipo = [" + this.tipo + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 *
	 * @return Iterator
	 */
	public static Iterator<ParecerProcesso> findAll() {
		String order[] = { "texto" };
		return QueryUtil.<ParecerProcesso> findAll(ParecerProcesso.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 *
	 * @param filter
	 * @return
	 */
	public static PageIterator<ParecerProcesso> findAll(Filter filter) {
		String qry = "Select pp from ParecerProcesso pp join pp.processo p where p.pkProcesso = :pkProcesso ";
		FilterCriteria status = filter.getParameters().get("statusParecer");
		if(status != null && (status.getValue().equals(CRIADO))) {
			qry += "and pp.statusParecer in (:statusParecer, 2)"; //busca todos com status criado e concluido
		} else if(status != null && status.getValue().equals(EXCLUIDO)) {
			qry += "and pp.statusParecer = :statusParecer"; //busca todos com status excluido
		}
		return new PageIterator<ParecerProcesso>(ParecerProcesso.class, filter, qry, "pp");
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 *
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ParecerProcesso
	 */
	public static ParecerProcesso findByPrimaryKey(Integer pk) {
		return QueryUtil.find(ParecerProcesso.class, pk);
	}

	/**
	 * Retorna o nome do tipo
	 *
	 * @return String
	 */
	public String getNomeTipo() {
		String nomeTipo = null;
		switch (this.tipo.intValue()) {
			case ParecerProcesso.TECNICO: {
				nomeTipo = "TÉCNICO";
				break;
			}
			case ParecerProcesso.JURIDICO: {
				nomeTipo = "JURÍDICO";
				break;
			}
		}
		return nomeTipo;
	}

	public static List<ParecerProcesso> findAllByProcessoAndStatus(Integer fkProcesso, Integer status) {
		Map<String, Object> map = new HashMap<>();
		map.put("fkProcesso", fkProcesso);
		map.put("status", status);
		return QueryUtil.<ParecerProcesso> getResultListFromNamedQuery("ParecerProcesso.findAllByProcessoAndStatus", map);
	}

}
