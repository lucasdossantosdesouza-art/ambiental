package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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
 * Title: Model de representação da entidade EtapaCentroInformacao.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa os centros de informação possíveis da
 * etapa .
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
 * @see Etapa
 * @see CentroInformacao
 */

@NamedQueries({ @NamedQuery(name = "EtapaCentroInformacaoByCentroInformacao", query = "Select obj From EtapaCentroInformacao obj "
		+ " join obj.centroInformacao ci" + " Where obj.etapa.pkEtapa = :pkEtapa") })
@Entity
@Table(name = "f_EtapaCentroInformacao")
public class EtapaCentroInformacao implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5032979267055901156L;

	public EtapaCentroInformacao(Integer pkCentroInformacao, String nome) {
		if (getCentroInformacao() == null)
			setCentroInformacao(new CentroInformacao());
		getCentroInformacao().setPkCentroInformacao(pkCentroInformacao);
		getCentroInformacao().setNome(nome);
	}

	public EtapaCentroInformacao() {

	}

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkEtapaCentroInformacao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Etapa.class)
	@JoinColumn(name = "fkEtapa")
	private Etapa etapa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = CentroInformacao.class)
	@JoinColumn(name = "fkCentroInformacao")
	private CentroInformacao centroInformacao;

	/**
	 * Retorna o valor do pkEtapaCentroInformacao.
	 * 
	 * @return Integer
	 */
	public Integer getPkCentroInformacao() {
		return this.pkEtapaCentroInformacao;
	}

	/**
	 * Define o valor do atributo pkEtapaCentroInformacao.
	 * 
	 * @param pkEtapaCentroInformacao
	 *            Integer
	 */
	public void setPkEtapaCentroInformacao(Integer pkCentroInformacao) {
		this.pkEtapaCentroInformacao = pkCentroInformacao;
	}

	/**
	 * Define o valor do atributo/objeto etapa.
	 * 
	 * @param etapa
	 *            Etapa
	 */
	public void setEtapa(Etapa etapa) {
		this.etapa = etapa;
	}

	/**
	 * Retorna o valor do objeto etapa.
	 * 
	 * @return Etapa
	 */
	public Etapa getEtapa() {
		return this.etapa;
	}

	/**
	 * Define o valor do atributo/objeto centroInformacao.
	 * 
	 * @param centroInformacao
	 *            CentroInformacao
	 */
	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	/**
	 * Retorna o valor do objeto centroInformacao.
	 * 
	 * @return CentroInformacao
	 */
	public CentroInformacao getCentroInformacao() {
		return this.centroInformacao;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkEtapaCentroInformacao = [" + this.pkEtapaCentroInformacao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<EtapaCentroInformacao> findAll() {
		String order[] = { "pkEtapaCentroInformacao" };
		return QueryUtil.findAll(EtapaCentroInformacao.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<EtapaCentroInformacao> findAll(Filter filter) {
		return new PageIterator<EtapaCentroInformacao>(EtapaCentroInformacao.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return EtapaCentroInformacao
	 */
	public static EtapaCentroInformacao findByPrimaryKey(Integer pk) {
		return QueryUtil.find(EtapaCentroInformacao.class, pk);
	}

	/**
	 * Busca no banco todos as
	 * 
	 * @param pkEtapa
	 *            EtapaCentroInformacao com pkEtapa igual ao passado no
	 *            parametro
	 * @return
	 * @author mcancini
	 */
	public static List<EtapaCentroInformacao> findEtapaCentroInformacaoByEtapa(Integer pkEtapa) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkEtapa", pkEtapa);
		return QueryUtil.<EtapaCentroInformacao> getResultListFromNamedQuery(
				"EtapaCentroInformacaoByCentroInformacao", map);
	}

}
