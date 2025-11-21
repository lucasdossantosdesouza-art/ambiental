package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade AtividadePotencialmentePoluidora.
 * </p>
 * <p>
 * Description: Essa entidade representa uma atividade potencialmente poluidora.
 * .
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
 * @see CteAtividadePotencialmentePoluidora
 */
@Entity
@Table(name = "f_AtividadePotencialmentePoluidora")
@NamedQueries( {
		@NamedQuery(name = "AtividadePotencialmentePoluidora.getAtividadePotencialmentePoluidoraRaiz", query = "Select app From AtividadePotencialmentePoluidora app"
				+ " Where app.pkAtividadePotencialmentePoluidora = app.atividadePotencialmentePoluidora.pkAtividadePotencialmentePoluidora "
				+ " order by app.pkAtividadePotencialmentePoluidora "),
		@NamedQuery(name = "AtividadePotencialmentePoluidora.getAtividadePontencialmentePoluidorasFilhas", query = "Select app From AtividadePotencialmentePoluidora app"
				+ " Where app.pkAtividadePotencialmentePoluidora != :pkAtividadePotencialmentePoluidora "
				+ " And app.atividadePotencialmentePoluidora.pkAtividadePotencialmentePoluidora = :fkAtividadePotencialmentePoluidora"
				+ " order by app.codigo"),
		@NamedQuery(name = "AtividadePotencialmentePoluidora.getAtividadeIBAMA", query = "Select aai From AtividadeAtividadeIBAMA aai "
				+ "Where aai.atividadePotencialmentePoluidora.pkAtividadePotencialmentePoluidora = :fkAtividadePotencialmentePoluidora") })
public class AtividadePotencialmentePoluidora implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -9167708222166817587L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkAtividadePotencialmentePoluidora;

	/**
	 * Nome da atividade potencialmente poluidora..
	 */
	private String nome;

	/** Descricao da atividade potencialmente poluidora */
	@Lob
	@Basic(fetch=FetchType.EAGER)
	private String descricao;

	/**
	 * Esse campo representa o código da atividade potencialmente poluidora,
	 * correspondente ao código na tabela de atividades vigente.
	 */
	private Integer codigo;

	/**
	 * Representa o potencial poluidor da atividade.
	 */
	@ManyToOne(targetEntity = PotencialPoluidor.class)
	@JoinColumn(name = "fkPotencialPoluidor")
	private PotencialPoluidor potencialPoluidor;

	/**
	 * Objeo da entidade AtividadePotencialmentePoluidora
	 */
	@ManyToOne(targetEntity = AtividadePotencialmentePoluidora.class)
	@JoinColumn(name = "fkAtividadePotencialmentePoluidora")
	private AtividadePotencialmentePoluidora atividadePotencialmentePoluidora;

	/**
	 * Retorna o valor do pkAtividadePotencialmentePoluidora.
	 * 
	 * @return Integer
	 */
	public Integer getPkAtividadePotencialmentePoluidora() {
		return this.pkAtividadePotencialmentePoluidora;
	}

	/**
	 * Define o valor do atributo pkAtividadePotencialmentePoluidora.
	 * 
	 * @param pkAtividadePotencialmentePoluidora
	 *            Integer
	 */
	public void setPkAtividadePotencialmentePoluidora(
			Integer pkAtividadePotencialmentePoluidora) {
		this.pkAtividadePotencialmentePoluidora = pkAtividadePotencialmentePoluidora;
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

	public PotencialPoluidor getPotencialPoluidor() {
		return potencialPoluidor;
	}

	public void setPotencialPoluidor(PotencialPoluidor potencialPoluidor) {
		this.potencialPoluidor = potencialPoluidor;
	}

	public AtividadePotencialmentePoluidora getAtividadePotencialmentePoluidora() {
		return atividadePotencialmentePoluidora;
	}

	public void setAtividadePotencialmentePoluidora(
			AtividadePotencialmentePoluidora atividadePotencialmentePoluidora) {
		this.atividadePotencialmentePoluidora = atividadePotencialmentePoluidora;
	}

	/**
	 * Retorna o codigo completo da atividade potencialmente poluidora.
	 * 
	 * @return String
	 */
	public String getCodigoCompleto() {
		String codigoCompleto = "";
		if (this.codigo != null) {
			codigoCompleto = this.codigo.toString();
		}
		AtividadePotencialmentePoluidora atividadePP = this;
		while (atividadePP.getAtividadePotencialmentePoluidora()
				.getPkAtividadePotencialmentePoluidora() != atividadePP
				.getAtividadePotencialmentePoluidora()
				.getAtividadePotencialmentePoluidora()
				.getPkAtividadePotencialmentePoluidora()) {
			atividadePP = atividadePP.getAtividadePotencialmentePoluidora();
			codigoCompleto = atividadePP.getCodigo() + "." + codigoCompleto;
		}
		return codigoCompleto;
	}

	/**
	 * Retorna o nome completo da atividade potencialmente poluidora.
	 * 
	 * @return String
	 */
	public String getNomeCompleto() {
		return this.getCodigoCompleto() + ". " + this.nome;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getDescricao() {
		return descricao;
	}

	public static AtividadePotencialmentePoluidora getRoot() {
		return QueryUtil
				.<AtividadePotencialmentePoluidora> getSingleResultFromNamedQuery("AtividadePotencialmentePoluidora.getAtividadePotencialmentePoluidoraRaiz");
	}

	public Iterator<AtividadePotencialmentePoluidora> getSub() {

		Map<String, Object> map = new HashMap<String, Object>();
		map
				.put(
						"pkAtividadePotencialmentePoluidora",
						this.atividadePotencialmentePoluidora.pkAtividadePotencialmentePoluidora);
		map.put("fkAtividadePotencialmentePoluidora",
				this.pkAtividadePotencialmentePoluidora);
		return QueryUtil
				.<AtividadePotencialmentePoluidora> getResultListFromNamedQuery(
						"AtividadePotencialmentePoluidora.getAtividadePontencialmentePoluidorasFilhas",
						map).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AtividadePotencialmentePoluidora> findAll() {
		String order[] = { "codigo" };
		return QueryUtil.<AtividadePotencialmentePoluidora> findAll(
				AtividadePotencialmentePoluidora.class, order).listIterator();
	}

	public static PageIterator<AtividadePotencialmentePoluidora> findAll(
			Filter filter) {
		return new PageIterator<AtividadePotencialmentePoluidora>(
				AtividadePotencialmentePoluidora.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AtividadePotencialmentePoluidora
	 */
	public static AtividadePotencialmentePoluidora findByPrimaryKey(Integer pk) {
		return QueryUtil.find(AtividadePotencialmentePoluidora.class, pk);
	}

	/**
	 * Recupera o objeto AtividadeIBAMA correspondente à atividade
	 * potencialmente poluidora nÓRGÃO AMBIENTAL
	 * 
	 * @return AtividadeIBAMA
	 */
	public AtividadeIBAMA getAtividadeIBAMA() {

		AtividadeAtividadeIBAMA atividadeAtividadeIBAMA = QueryUtil
				.<AtividadeAtividadeIBAMA> getSingleResultFromNamedQuery("AtividadePotencialmentePoluidora.getAtividadeIBAMA");
		if (atividadeAtividadeIBAMA == null) {
			return null;
		}

		return atividadeAtividadeIBAMA.getAtividadeIBAMA();
	}


	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkAtividadePotencialmentePoluidora = ["
				+ this.pkAtividadePotencialmentePoluidora + "], nome = ["
				+ this.nome + "], codigo = [" + this.codigo
				+ "], fkPotencialPoluidor = ["
				+ this.potencialPoluidor.getPkPotencialPoluidor() + "]";
	}
}
