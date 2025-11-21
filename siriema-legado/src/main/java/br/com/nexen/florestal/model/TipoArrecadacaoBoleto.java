/**
 * 
 */
package br.com.nexen.florestal.model;

import java.util.Iterator;

import javax.persistence.*;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * @author Daniel Pires Martins
 * @since 03/12/2010
 */
@Entity
@Table(name = "f_tipoarrecadacaoboleto")
@NamedQueries({ @NamedQuery(name = "findTipoArrecadacaoBoletoAllSemRaiz", query = "Select t from TipoArrecadacaoBoleto t Where t.pkTipoArrecadacaoBoleto > 1 Order By t.nome") })
public class TipoArrecadacaoBoleto {

	/**
	 * Chave primária
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkTipoArrecadacaoBoleto;

	/**
	 * Nome do tipo de arrecadação de boleto
	 */
	private String nome;

	/**
	 * Código informado pelo administrador
	 */
	private String codigo;

	/**
	 * Auto relacionamento pq esta entidade eh uma árvore.
	 */
	@ManyToOne(targetEntity = TipoArrecadacaoBoleto.class)
	@JoinColumn(name = "fkTipoArrecadacaoBoleto")
	private TipoArrecadacaoBoleto tipoArrecadacaoBoleto;

	@Transient
	private String codigoComNome;

	/**
	 * @return the pkTipoArrecadacaoBoleto
	 */
	public Integer getPkTipoArrecadacaoBoleto() {
		return pkTipoArrecadacaoBoleto;
	}

	/**
	 * @param pkTipoArrecadacaoBoleto
	 *            the pkTipoArrecadacaoBoleto to set
	 */
	public void setPkTipoArrecadacaoBoleto(Integer pkTipoArrecadacaoBoleto) {
		this.pkTipoArrecadacaoBoleto = pkTipoArrecadacaoBoleto;
	}

	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * @param nome
	 *            the nome to set
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * @return the codigo
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * @param codigo
	 *            the codigo to set
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * @return the tipoArrecadacaoBoleto
	 */
	public TipoArrecadacaoBoleto getTipoArrecadacaoBoleto() {
		return tipoArrecadacaoBoleto;
	}

	/**
	 * @param tipoArrecadacaoBoleto
	 *            the tipoArrecadacaoBoleto to set
	 */
	public void setTipoArrecadacaoBoleto(TipoArrecadacaoBoleto tipoArrecadacaoBoleto) {
		this.tipoArrecadacaoBoleto = tipoArrecadacaoBoleto;
	}

	/**
	 * Método para recuperar todos os registros
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<TipoArrecadacaoBoleto> findAll(Filter filter) {
		return new PageIterator<TipoArrecadacaoBoleto>(TipoArrecadacaoBoleto.class,
				filter);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoArrecadacaoBoleto> findAll() {
		String order[] = { "codigo", "nome" };
		return QueryUtil.findAll(TipoArrecadacaoBoleto.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TipoArrecadacaoBoleto> findAllSemRaiz() {
		return QueryUtil.<TipoArrecadacaoBoleto> getResultListFromNamedQuery(
				"findTipoArrecadacaoBoletoAllSemRaiz").listIterator();
	}

	/**
	 * Método para recuperar o objeto pela chave primária
	 * 
	 * @param pkTipoArrecadacaoBoleto
	 * @return
	 */
	public static TipoArrecadacaoBoleto findByPrimaryKey(Integer pkTipoArrecadacaoBoleto) {
		return QueryUtil.find(TipoArrecadacaoBoleto.class, pkTipoArrecadacaoBoleto);
	}

	public String getCodigoComNome(){
		return this.nome + " - " + this.codigo;
	}

	public void setCodigoComNome(String codigoComNome) {
		this.codigoComNome = this.nome + " - " + this.codigo;
	}
}
