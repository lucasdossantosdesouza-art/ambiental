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
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade ProcessoEmpreendimentoDetalhamento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre um tipo de processo
 * tipo empreendimento e seus blocos de detalhamento .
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
 * @see TipoProcessoTipoEmpreendimento
 * @see BlocoDetalhamento
 */

@Entity
@Table(name = "f_ProcessoEmpreendimentoDetalhamento")
@NamedQuery(name="ProcessoEmpreendimentoDetalhamento.findAllByTipoProcessoTipoEmpreendimento", query="Select ped From ProcessoEmpreendimentoDetalhamento ped" +
		" Where ped.tipoProcessoTipoEmpreendimento.pkTipoProcessoTipoEmpreendimento = :pkTipoProcessoTipoEmpreendimento ")
public class ProcessoEmpreendimentoDetalhamento implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2145105510859851791L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkProcessoEmpreendimentoDetalhamento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne
	@JoinColumn(name = "fkTipoProcessoTipoEmpreendimento")
	private TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne
	@JoinColumn(name = "fkBlocoDetalhamento")
	private BlocoDetalhamento blocoDetalhamento;

	/**
	 * Retorna o valor do pkProcessoEmpreendimentoDetalhamento.
	 * 
	 * @return Integer
	 */
	public Integer getPkProcessoEmpreendimentoDetalhamento() {
		return this.pkProcessoEmpreendimentoDetalhamento;
	}

	/**
	 * Define o valor do atributo pkProcessoEmpreendimentoDetalhamento.
	 * 
	 * @param pkProcessoEmpreendimentoDetalhamento
	 *            Integer
	 */
	public void setPkProcessoEmpreendimentoDetalhamento(
			Integer pkProcessoEmpreendimentoDetalhamento) {
		this.pkProcessoEmpreendimentoDetalhamento = pkProcessoEmpreendimentoDetalhamento;
	}

	/**
	 * Define o valor do atributo/objeto tipoProcesso.
	 * 
	 * @param tipoProcesso
	 *            TipoProcesso
	 */
	public void setTipoProcessoTipoEmpreendimento(
			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento) {
		this.tipoProcessoTipoEmpreendimento = tipoProcessoTipoEmpreendimento;
	}

	/**
	 * Retorna o valor do objeto tipoProcessoTipoEmpreendimento.
	 * 
	 * @return TipoProcessoTipoEmpreendimento
	 */
	public TipoProcessoTipoEmpreendimento getTipoProcessoTipoEmpreendimento() {
		return this.tipoProcessoTipoEmpreendimento;
	}

	/**
	 * Define o valor do atributo/objeto blocoDetalhamento.
	 * 
	 * @param blocoDetalhamento
	 *            BlocoDetalhamento
	 */
	public void setBlocoDetalhamento(BlocoDetalhamento blocoDetalhamento) {
		this.blocoDetalhamento = blocoDetalhamento;
	}

	/**
	 * Retorna o valor do objeto blocoDetalhamento.
	 * 
	 * @return BlocoDetalhamento
	 */
	public BlocoDetalhamento getBlocoDetalhamento() {
		return this.blocoDetalhamento;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkProcessoEmpreendimentoDetalhamento = ["
				+ this.pkProcessoEmpreendimentoDetalhamento
				+ "], tipoProcessoTipoEmpreendimento = ["
				+ this.tipoProcessoTipoEmpreendimento
				+ "], blocoDetalhamento = [" + this.blocoDetalhamento + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ProcessoEmpreendimentoDetalhamento> findAll() {
		String order[] = { "pkProcessoEmpreendimentoDetalhamento" };
		return QueryUtil.findAll(ProcessoEmpreendimentoDetalhamento.class,
				order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<ProcessoEmpreendimentoDetalhamento> findAll(
			Filter filter) {
		return new PageIterator<ProcessoEmpreendimentoDetalhamento>(
				ProcessoEmpreendimentoDetalhamento.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ProcessoEmpreendimentoDetalhamento
	 */
	public static ProcessoEmpreendimentoDetalhamento findByPrimaryKey(Integer pk) {
		return (ProcessoEmpreendimentoDetalhamento) QueryUtil.find(
				ProcessoEmpreendimentoDetalhamento.class, pk);
	}

	
	public static List<ProcessoEmpreendimentoDetalhamento> findAllByTipoProcessoTipoEmpreendimento( TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkTipoProcessoTipoEmpreendimento", tipoProcessoTipoEmpreendimento.getPkTipoProcessoTipoEmpreendimento() );
		return QueryUtil.<ProcessoEmpreendimentoDetalhamento> getResultListFromNamedQuery( "ProcessoEmpreendimentoDetalhamento.findAllByTipoProcessoTipoEmpreendimento", map);
	}

}
