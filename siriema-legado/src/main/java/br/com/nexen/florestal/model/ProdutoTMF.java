package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.text.NumberFormat;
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

import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.XContext;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade ProdutoTMF.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um produto a ser transportado, onde é
 * cobrada a TMF .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Gabriela
 * @version 1.0
 * @see TMF
 * @see TipoOrigem
 * @see ProdutoUnidade
 */

@NamedQueries( {
		@NamedQuery(name = "findAllProdutoTMFByTMF", query = "SELECT ptmf FROM ProdutoTMF ptmf WHERE ptmf.tMF.pkTMF = :fkTMF"),

		@NamedQuery(name = "findAllProdutosByTMF", query = "SELECT ptmf FROM ProdutoTMF ptmf WHERE ptmf.tMF.pkTMF = :fkTMF"),

		@NamedQuery(name = "ProdutoTMF.getProdutoAjustado", query = "SELECT ptmf FROM ProdutoTMF ptmf "
				+ "WHERE ptmf.tMF.pkTMF = :fkTMF and ptmf.tipoOrigem.pkTipoOrigem = :fkTipoOrigem and ptmf.produtoUnidade.pkProdutoUnidade = :fkProdutoUnidade"), })
@Entity
@Table(name = "f_ProdutoTMF")
public class ProdutoTMF implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7298137800603185655L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private int pkProdutoTMF;

	/**
	 * Volume desse produto em uma nota fiscal.
	 */
	private Double volume;

	/**
	 * Valor da TMF a ser cobrada por esse produto.
	 */
	private Double valorTMF;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne
	@JoinColumn(name = "fkTMF")
	private TMF tMF;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne
	@JoinColumn(name = "fkTipoOrigem")
	private TipoOrigem tipoOrigem;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne
	@JoinColumn(name = "fkProdutoUnidade")
	private ProdutoUnidade produtoUnidade;

	/**
	 * Retorna o valor do pkProdutoTMF.
	 * 
	 * @return int
	 */
	public int getPkProdutoTMF() {
		return this.pkProdutoTMF;
	}

	/**
	 * Define o valor do atributo pkProdutoTMF.
	 * 
	 * @param pkProdutoTMF
	 *            int
	 */
	public void setPkProdutoTMF(int pkProdutoTMF) {
		this.pkProdutoTMF = pkProdutoTMF;
	}

	/**
	 * Retorna o valor do volume.
	 * 
	 * @return Double
	 */
	public Double getVolume() {
		return this.volume;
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
	 * Retorna o valor do valorTMF.
	 * 
	 * @return Double
	 */
	public Double getValorTMF() {
		return this.valorTMF;
	}

	/**
	 * Define o valor do atributo valorTMF.
	 * 
	 * @param valorTMF
	 *            String
	 */
	public void setValorTMF(Double valorTMF) {
		this.valorTMF = valorTMF;
	}

	/**
	 * Define o valor do atributo/objeto tMF.
	 * 
	 * @param tMF
	 *            TMF
	 */
	public void setTMF(TMF tMF) {
		this.tMF = tMF;
	}

	/**
	 * Retorna o valor do objeto tMF.
	 * 
	 * @return TMF
	 */
	public TMF getTMF() {
		return this.tMF;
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
	 * Define o valor do atributo/objeto produtoUnidade.
	 * 
	 * @param produtoUnidade
	 *            ProdutoUnidade
	 */
	public void setProdutoUnidade(ProdutoUnidade produtoUnidade) {
		this.produtoUnidade = produtoUnidade;
	}

	/**
	 * Retorna o valor do objeto produtoUnidade.
	 * 
	 * @return ProdutoUnidade
	 */
	public ProdutoUnidade getProdutoUnidade() {
		return this.produtoUnidade;
	}

	/**
	 * Retora o valor da configuração da TMF referente àquele produto, unidade e
	 * tipo de origem. Este valor multiplicado pelo volume é o próprio valor da
	 * TMF.
	 * 
	 * @return String
	 */
	public String getCoeficienteTMF() {
		NumberFormat nf = NumberFormat.getInstance();
		nf.setMinimumFractionDigits(4);
		
		ConfiguracaoTMF configuracaoTMF = ConfiguracaoTMF
				.findByProdutoUnidadeTipoOrigem(this.produtoUnidade
						.getPkProdutoUnidade(), this.tipoOrigem
						.getPkTipoOrigem());
		Double valorConfig = null;
		Double valorRetorno = 0.0;
		// Se a busca for retornada, em valorConfig guarda o valor da
		// configuracao da TMF para o calculo
		if (configuracaoTMF != null) {
			valorConfig = configuracaoTMF.getValor();
		}
		// Retornando o valor em UFERMS
		Double valorUferms = NumberUtil.convertToDouble(XContext.VariableModule
				.getVariableByName("VALOR.UFERMS"));
		// Atribuindo o valorTmf para o Objeto garantindo o calculo para as
		// possiveis situacoes
		if (valorConfig != null && valorUferms != null) {
			valorRetorno = valorUferms * valorConfig;
		} else if (valorUferms != null) {
			valorRetorno = valorUferms;
		}

		return nf.format(valorRetorno);
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkProdutoTMF = [" + this.pkProdutoTMF + "], volume = ["
				+ this.volume + "], valorTMF = [" + this.valorTMF + "], getCoeficiente = [" + this.getCoeficienteTMF() + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<ProdutoTMF> findAll() {
		String order[] = { "volume" };
		return QueryUtil.findAll(ProdutoTMF.class, order).listIterator();
	}

	public static PageIterator<ProdutoTMF> findAll(Filter filter) {
		return new PageIterator<ProdutoTMF>(ProdutoTMF.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return ProdutoTMF
	 */
	public static ProdutoTMF findByPrimaryKey(Integer pk) {

		return QueryUtil.find(ProdutoTMF.class, pk);
	}

	/**
	 * Retorna todos os objetos dessa classe que contenha a fkTMF.
	 * 
	 * @param fkTMF
	 *            Integer.
	 * @return Iterator
	 */
	public static List<ProdutoTMF> findByTMF(Integer fkTMF) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkTMF", fkTMF);
		return QueryUtil.<ProdutoTMF> getResultListFromNamedQuery(
				"findAllProdutoTMFByTMF", map);
	}

	/**
	 * Retorna todos os objetos dessa classe que contenha a fkTMF.
	 * 
	 * @param fkTMF
	 *            Integer.
	 * @return List
	 */
	public static List<ProdutoTMF> findProdutosByTMF(Integer fkTMF) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkTMF", fkTMF);
		return QueryUtil.getResultListFromNamedQuery("findAllProdutosByTMF",
				map);
	}

	public ProdutoTMF getProdutoAjustado(Integer fkTmfAjustada) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkProdutoUnidade", this.produtoUnidade.getPkProdutoUnidade());
		map.put("fkTipoOrigem", this.tipoOrigem.getPkTipoOrigem());
		map.put("fkTMF", fkTmfAjustada);
		return QueryUtil.<ProdutoTMF> getSingleResultFromNamedQuery("ProdutoTMF.getProdutoAjustado", map);
	}

}
