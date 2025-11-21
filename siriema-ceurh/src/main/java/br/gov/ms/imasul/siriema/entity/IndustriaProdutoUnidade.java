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

import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.domain.TipoProduto;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Produtos produzidos por uma Industria em determinada Unidade de medida.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "IndustriaProdutoUnidade.findAllByIndustria", query = "SELECT a from IndustriaProdutoUnidade a Where a.industria = :industria ORDER BY a.produto ASC, a.mesesAno ASC")	
})
@Table(name = "f_IndustriaProdutoUnidade")
public class IndustriaProdutoUnidade extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Produção Diária deste Produto.
	 */
	private Double producaoDiaria;

	/**
	 * Produção Mensal deste Produto.
	 */
	private Double producaoMensal;

	/**
	 * Produto produzido pela Indústria.
	 */
	private String produto;

	/**
	 * Produtos produzidos pela Indústria.
	 */
	@JoinColumn(name = "industria_id")
	@ManyToOne(targetEntity = Industria.class)
	public Industria industria;
		
	/**
	 * Meses do Ano no quais o Produto será produzido.
	 */
	@Column(name = "mesesAno_id")
	@Enumerated(EnumType.ORDINAL)
	private MesesAno mesesAno;
		
	/**
	 * Tipo de Produto que a Indústria produz.
	 */
	@Column(name = "tipoProduto_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoProduto tipoProduto;
		
	/**
	 * Unidade de Medida da produção diária do Produto.
	 */
	@JoinColumn(name = "unidadeProducaoDiaria_id")
	@ManyToOne(targetEntity = Unidade.class)
	public Unidade unidadeProducaoDiaria;
		
	/**
	 * Unidade de medida da produção  mensal do Produto.
	 */
	@JoinColumn(name = "unidadeProducaoMensal_id")
	@ManyToOne(targetEntity = Unidade.class)
	public Unidade unidadeProducaoMensal;
		
	/**
	 * 
	 */
	public Double getProducaoDiaria() {
		return this.producaoDiaria;
	}

	/**
	 * 
	 */
	public void setProducaoDiaria(Double producaoDiaria) {
		this.producaoDiaria = producaoDiaria;
	}

	/**
	 * 
	 */
	public Double getProducaoMensal() {
		return this.producaoMensal;
	}

	/**
	 * 
	 */
	public void setProducaoMensal(Double producaoMensal) {
		this.producaoMensal = producaoMensal;
	}

	/**
	 * 
	 */
	public String getProduto() {
		return this.produto;
	}

	/**
	 * 
	 */
	public void setProduto(String produto) {
		this.produto = produto;
	}

	/**
	 * 
	 */
	public Industria getIndustria() {
		return this.industria;
	}

	/**
	 * 
	 */
	public void setIndustria(Industria industria) {
		this.industria = industria;
	}
		
	/**
	 * 
	 */
	public MesesAno getMesesAno() {
		return this.mesesAno;
	}

	/**
	 * 
	 */
	public void setMesesAno(MesesAno mesesAno) {
		this.mesesAno = mesesAno;
	}
		
	/**
	 * 
	 */
	public TipoProduto getTipoProduto() {
		return this.tipoProduto;
	}

	/**
	 * 
	 */
	public void setTipoProduto(TipoProduto tipoProduto) {
		this.tipoProduto = tipoProduto;
	}
		
	/**
	 * 
	 */
	public Unidade getUnidadeProducaoDiaria() {
		return this.unidadeProducaoDiaria;
	}

	/**
	 * 
	 */
	public void setUnidadeProducaoDiaria(Unidade unidadeProducaoDiaria) {
		this.unidadeProducaoDiaria = unidadeProducaoDiaria;
	}
		
	/**
	 * 
	 */
	public Unidade getUnidadeProducaoMensal() {
		return this.unidadeProducaoMensal;
	}

	/**
	 * 
	 */
	public void setUnidadeProducaoMensal(Unidade unidadeProducaoMensal) {
		this.unidadeProducaoMensal = unidadeProducaoMensal;
	}
		
}