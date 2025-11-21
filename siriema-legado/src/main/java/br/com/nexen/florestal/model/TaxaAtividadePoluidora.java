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
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TaxaAtividadePoluidora.
 * </p>
 * <p>
 * Description: Essa entidade representa a taxa a ser paga por cada porte da
 * pessoa e potencial da atividade.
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
 */
@NamedQuery(name = "findTaxaAtividadePoluidoraByPotencialPoluidorAndPorte",
		query="SELECT tap FROM TaxaAtividadePoluidora tap WHERE tap.potencialPoluidor.pkPotencialPoluidor = :fkPotencialPoluidor and  tap.porte.pkPorte = :fkPorte"
)

@Entity
@Table(name = "f_TaxaAtividadePoluidora")
public class TaxaAtividadePoluidora implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2522928713878802864L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkTaxaAtividadePoluidora;

	/**
	 * Valor da taxa a ser paga dependendo do tipo da pessoa e potencial
	 * poluidor da atividade escolhida de acordo com o ÓRGÃO AMBIENTAL.
	 */
	private Double valorIMASUL;

	/**
	 * Valor da taxa a ser paga dependendo do tipo da pessoa e potencial
	 * poluidor da atividade escolhida de acordo com o IBAMA.
	 */
	private Double valorIBAMA;

	/**
	 * Define o objeto de referencia porte.
	 */
	@ManyToOne
	@JoinColumn(name = "fkPorte")
	private Porte porte;

	/**
	 * Representa o potencial poluidor da atividade.
	 */
	@ManyToOne
	@JoinColumn(name = "fkPotencialPoluidor")
	private PotencialPoluidor potencialPoluidor;

	/**
	 * Retorna a pkTaxaAtividadePoluidora.
	 * 
	 * @return Integer
	 */
	public Integer getPkTaxaAtividadePoluidora() {
		return this.pkTaxaAtividadePoluidora;
	}

	/**
	 * Define o valor do atributo pkTaxaAtividadePoluidora.
	 * 
	 * @param pkTaxaAtividadePoluidora
	 *            Integer
	 */
	public void setPkTaxaAtividadePoluidora(Integer pkTaxaAtividadePoluidora) {
		this.pkTaxaAtividadePoluidora = pkTaxaAtividadePoluidora;
	}

	/**
	 * Retorna o valor do valorIBAMA.
	 * 
	 * @return String
	 */
	public Double getValorIBAMA() {
		return this.valorIBAMA;
	}

	/**
	 * Define o valor do atributo valorIBAMA.
	 * 
	 * @param valorIBAMA
	 *            Double
	 */
	public void setValorIBAMA(Double valorIBAMA) {
		this.valorIBAMA = valorIBAMA;
	}

	/**
	 * Retorna o valor do valorIMASUL.
	 * 
	 * @return String
	 */
	public Double getValorIMASUL() {
		return this.valorIMASUL;
	}

	/**
	 * Define o valor do atributo valorIMASUL.
	 * 
	 * @param valorIMASUL
	 *            Double
	 */
	public void setValorIMASUL(Double valorIMASUL) {
		this.valorIMASUL = valorIMASUL;
	}

	public Porte getPorte() {
		return porte;
	}

	public void setPorte(Porte porte) {
		this.porte = porte;
	}

	public PotencialPoluidor getPotencialPoluidor() {
		return potencialPoluidor;
	}

	public void setPotencialPoluidor(PotencialPoluidor potencialPoluidor) {
		this.potencialPoluidor = potencialPoluidor;
	}

	/**
	 * Retorna a TaxaAtividadePoluidora correspondente ao porte da empresa e ao
	 * tipo de atividade praticada
	 * 
	 * @param fkPotencialPoluidor
	 * @param fkPorte
	 * @return TaxaAtividadePoluidora
	 */
	public static TaxaAtividadePoluidora findByPotencialPorte(Integer fkPotencialPoluidor, Integer fkPorte) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkPotencialPoluidor", fkPotencialPoluidor);
		map.put("fkPorte", fkPorte);
		
		return QueryUtil.getSingleResultFromNamedQuery("findTaxaAtividadePoluidoraByPotencialPoluidorAndPorte", map); 
	}

	public static TaxaAtividadePoluidora findByPotencialPorte(Integer fkPotencialPoluidor, Integer fkPorte,	EntityManager em) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkPotencialPoluidor", fkPotencialPoluidor);
		map.put("fkPorte", fkPorte);
		
		return QueryUtil.getSingleResultFromNamedQuery("findTaxaAtividadePoluidoraByPotencialPoluidorAndPorte", map, em);
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkTaxaAtividadePoluidora = [" + this.pkTaxaAtividadePoluidora
				+ "], valorIMASUL = [" + this.valorIMASUL + "] valorIBAMA = ["
				+ this.valorIBAMA + "], fkPorte = [" + this.porte
				+ "], potencialPoluidor = [" + this.potencialPoluidor;
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TaxaAtividadePoluidora> findAll() {
		String order[] = { "valorIMASUL" };
		return QueryUtil.findAll(TaxaAtividadePoluidora.class, order).listIterator();
	}

	public static PageIterator<TaxaAtividadePoluidora> findAll(Filter filter) {
		return new PageIterator<TaxaAtividadePoluidora>(TaxaAtividadePoluidora.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TaxaAtividadePoluidora
	 */
	public static TaxaAtividadePoluidora findByPrimaryKey(Integer pk) {
		return (TaxaAtividadePoluidora) QueryUtil.find(
				TaxaAtividadePoluidora.class, pk);
	}

}
