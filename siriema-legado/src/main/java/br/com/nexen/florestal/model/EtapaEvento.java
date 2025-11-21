package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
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
 * Title: Model de representação da entidade Parametro.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a relação entre Etapa e Evento .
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
 * @see Evento
 * @see Etapa
 */

@Entity
@Table(name = "f_EtapaEvento")
@NamedQueries({
	@NamedQuery(name="findEtapaEventoByEtapa", query="Select e From EtapaEvento e Where e.etapa.pkEtapa =:fkEtapa")
})
public class EtapaEvento implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7875919425502061429L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkEtapaEvento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Etapa.class)
	@JoinColumn(name = "fkEtapa")
	private Etapa etapa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Evento.class)
	@JoinColumn(name = "fkEvento")
	private Evento evento;

	/**
	 * Retorna o valor do pkEtapaEvento.
	 * 
	 * @return Integer
	 */
	public Integer getPkEtapaEvento() {
		return pkEtapaEvento;
	}

	/**
	 * Define o valor do atributo pkEtapaEvento.
	 * 
	 * @param pkEtapaEvento
	 *            Integer
	 */
	public void setPkEtapaEvento(Integer pkEtapaEvento) {
		this.pkEtapaEvento = pkEtapaEvento;
	}

	/**
	 * Retorna o valor do objeto etapa.
	 * 
	 * @return Etapa
	 */
	public Etapa getEtapa() {
		return etapa;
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
	 * Retorna o valor do objeto evento.
	 * 
	 * @return Evento
	 */
	public Evento getEvento() {
		return evento;
	}

	/**
	 * Define o valor do atributo/objeto evento.
	 * 
	 * @param evento
	 *            Evento
	 */
	public void setEvento(Evento evento) {
		this.evento = evento;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkEtapaEvento = [" + this.pkEtapaEvento + "]";
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Parametro
	 */
	public static EtapaEvento findByPrimaryKey(Integer pk) {
		return QueryUtil.find(EtapaEvento.class, pk);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<EtapaEvento> findAll() {
		return QueryUtil.findAll(EtapaEvento.class).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static PageIterator<EtapaEvento> findAll(Filter filter) {
		return new PageIterator<EtapaEvento>(EtapaEvento.class, filter);
	}
	
	public static Iterator<EtapaEvento> findByEtapa(Integer fkEtapa){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkEtapa", fkEtapa);
		
		return QueryUtil.<EtapaEvento> getResultListFromNamedQuery("findEtapaEventoByEtapa", map).listIterator();
	}

	public static Iterator<EtapaEvento> findByEtapa(Integer fkEtapa, EntityManager em){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkEtapa", fkEtapa);
		
		return QueryUtil.<EtapaEvento> getResultListFromNamedQuery("findEtapaEventoByEtapa", map, em).listIterator();
	}

}
