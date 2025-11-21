package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoProdutoAproximacao;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os produtos gerados na Aproximação.
 */
@Entity
@Table(name = "f_AproximacaoProduto")
@NamedQueries({
	@NamedQuery(name = "AproximacaoProduto.findAllByAproximacao", query = "Select a1 From AproximacaoProduto a1 Where a1.aproximacao = :aproximacao")
})
public class AproximacaoProduto extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Descritivo do Produto gerado.
	 */
	private String descritivo;
		
	/**
	 * Aproximação em que o Produto foi gerado.
	 */
	@JoinColumn(name = "aproximacao_id")
	@ManyToOne(targetEntity = Aproximacao.class)
	private Aproximacao aproximacao;
				
	/**
	 * Tipo do Produto gerado nesta Aproximação.
	 */
	@Column(name = "tipoProdutoAproximacao_id")
	@Enumerated(EnumType.ORDINAL)
	public TipoProdutoAproximacao tipoProdutoAproximacao;
				
	/**
	 * 
	 */
	public String getDescritivo() {
		return this.descritivo;
	}

	/**
	 * 
	 */
	public void setDescritivo(String descritivo) {
		this.descritivo = descritivo;
	}
		
	/**
	 * 
	 */
	public Aproximacao getAproximacao() {
		return this.aproximacao;
	}

	/**
	 * 
	 */
	public void setAproximacao(Aproximacao aproximacao) {
		this.aproximacao = aproximacao;
	}
					
	/**
	 * 
	 */
	public TipoProdutoAproximacao getTipoProdutoAproximacao() {
		return this.tipoProdutoAproximacao;
	}

	/**
	 * 
	 */
	public void setTipoProdutoAproximacao(TipoProdutoAproximacao tipoProdutoAproximacao) {
		this.tipoProdutoAproximacao = tipoProdutoAproximacao;
	}
					
}