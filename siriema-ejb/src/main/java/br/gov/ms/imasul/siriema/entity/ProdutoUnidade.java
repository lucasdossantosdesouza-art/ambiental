package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * <p>
 * Title: Model de representação da entidade ProdutoUnidade.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa as unidades métricas que podem ser
 * utilizadas em um determinado produto. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Marcela
 * @version 1.0
 * @see Produto
 * @see Unidade
 * @see ImovelAtividadeProduto
 */

@Entity
@NamedQueries({
	@NamedQuery(name = "ProdutoUnidade.findAllByProdutoId", query = "SELECT a from ProdutoUnidade a Where a.produto.id = :id")	
})
@Table(name = "f_ProdutoUnidade")
@AttributeOverride(name = "id", column = @Column(name = "pkProdutoUnidade"))
public class ProdutoUnidade extends BaseEntity {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Produto.class)
	@JoinColumn(name = "fkProduto")
	private Produto produto;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Unidade.class)
	@JoinColumn(name = "fkUnidade")
	private Unidade unidade;

	/**
	 * Retorna o valor do pkProdutoUnidade.
	 * 
	 * @return Integer
	 */
	public Integer getPkProdutoUnidade() {
		return this.id;
	}

	
	/**
	 * Define o valor do atributo/objeto produto.
	 * 
	 * @param produto
	 *            Produto
	 */
	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	/**
	 * Retorna o valor do objeto produto.
	 * 
	 * @return Produto
	 */
	public Produto getProduto() {
		return this.produto;
	}

	/**
	 * Define o valor do atributo/objeto unidade.
	 * 
	 * @param unidade
	 *            Unidade
	 */
	public void setUnidade(Unidade unidade) {
		this.unidade = unidade;
	}

	/**
	 * Retorna o valor do objeto unidade.
	 * 
	 * @return Unidade
	 */
	public Unidade getUnidade() {
		return this.unidade;
	}

}
