package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
 * Description: Essa entidade representa os valores dos parâmetros de cada
 * evento a ser executado. (ex: template de envio de e-mail, etc) .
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
@Table(name = "f_ValorParametro")
@NamedQueries({
	@NamedQuery(name="findValorParametroByEtapa", query="Select vp From ValorParametro vp Where vp.etapa.pkEtapa =:fkEtapa")
})
public class ValorParametro implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -9103948885266339620L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkValorParametro;

	/**
	 * Valor do parâmetro..
	 */
	private String valor;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Parametro.class)
	@JoinColumn(name = "fkParametro")
	private Parametro parametro;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Evento.class)
	@JoinColumn(name = "fkEvento")
	private Evento evento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Etapa.class)
	@JoinColumn(name = "fkEtapa")
	private Etapa etapa;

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
	 * Retorna o valor do objeto parametro.
	 * 
	 * @return Parametro
	 */
	public Parametro getParametro() {
		return parametro;
	}

	/**
	 * Define o valor do atributo/objeto parametro.
	 * 
	 * @param parametro
	 *            Parametro
	 */
	public void setParametro(Parametro parametro) {
		this.parametro = parametro;
	}

	/**
	 * Retorna o valor do pkValorParametro.
	 * 
	 * @return Integer
	 */
	public Integer getPkValorParametro() {
		return pkValorParametro;
	}

	/**
	 * Define o valor do atributo pkValorParametro.
	 * 
	 * @param pkValorParametro
	 *            Integer
	 */
	public void setPkValorParametro(Integer pkValorParametro) {
		this.pkValorParametro = pkValorParametro;
	}

	/**
	 * Retorna o valor.
	 * 
	 * @return String
	 */
	public String getValor() {
		return valor;
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            String
	 */
	public void setValor(String valor) {
		this.valor = valor;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkValorParametro = [" + this.pkValorParametro + "], valor = ["
				+ this.valor + "]";
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Parametro
	 */

	public static ValorParametro findByPrimaryKey(Integer pk) {
		return (ValorParametro) QueryUtil.find(ValorParametro.class, pk);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ValorParametro> findAll() {
		String[] order = { "" };
		return QueryUtil.<ValorParametro> findAll(ValorParametro.class, order)
				.listIterator();
	}
	
	public static Iterator<ValorParametro> findByEtapa(Integer fkEtapa){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkEtapa", fkEtapa);
		
		return QueryUtil.<ValorParametro> getResultListFromNamedQuery("findValorParametroByEtapa", map).listIterator();
	}
	
	public static Iterator<ValorParametro> findByEtapa(Integer fkEtapa, EntityManager em){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkEtapa", fkEtapa);
		
		return QueryUtil.<ValorParametro> getResultListFromNamedQuery("findValorParametroByEtapa", map, em).listIterator();
	}
	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static PageIterator<ValorParametro> findAll(Filter filter) {
		return new PageIterator<ValorParametro>(ValorParametro.class, filter);
	}

	/**
	 * Retorna uma String contendo a chave adicionada a cada item do
	 * selectMutiple na tela de edição de etapas
	 * 
	 * @return String
	 */

	public String getChaveSelectMutiple() {
		return this.evento.getPkEvento() + "-"
				+ this.parametro.getPkParametro() + "-" + this.valor;
	}

	public String getNomeCompleto() {
		String nomeCompleto = this.evento.getNome() + " | "
				+ this.parametro.getNome() + " | " + this.valor;
		return nomeCompleto;
	}

}
