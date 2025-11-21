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
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Substâncias Minerais extraídas na Mineração.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "MineracaoSubstanciaMineral.findAllByMineracao", query = "SELECT a from MineracaoSubstanciaMineral a Where a.mineracao = :mineracao ORDER BY a.substanciaMineral.id ASC, a.mesesAno ASC")	
})
@Table(name = "f_MineracaoSubstanciaMineral")
public class MineracaoSubstanciaMineral extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Consumo de Água para esta Substância Mineral.
	 */
	private Double consumoAgua;

	/**
	 * Produção Diária desta Substância Mineral.
	 */
	private Double producaoDiaria;

	/**
	 * Produção Mensal desta Substância Mineral.
	 */
	private Double producaoMensal;

	/**
	 * Meses do Ano em que a Substância Mineral é extraída.
	 */
	@Column(name = "mesesAno_id")
	@Enumerated(EnumType.ORDINAL)
	private MesesAno mesesAno;
		
	/**
	 * Entidade que representa a Finalidade de Uso do tipo Mineração.
	 */
	@JoinColumn(name = "mineracao_id")
	@ManyToOne(targetEntity = Mineracao.class)
	private Mineracao mineracao;
		
	/**
	 * Entidade que representa as Substâncias Minerais extraídas na Mineração.
	 */
	@JoinColumn(name = "substanciaMineral_id")
	@ManyToOne(targetEntity = SubstanciaMineral.class)
	private SubstanciaMineral substanciaMineral;
		
	/**
	 * Unidade de medida referente à Produção Diária da Substância Mineral.
	 */
	@JoinColumn(name = "unidadeProducaoDiaria_id")
	@ManyToOne(targetEntity = Unidade.class)
	private Unidade unidadeProducaoDiaria;
		
	/**
	 * Unidade de medida referente à Produção Mensal da Substância Mineral.
	 */
	@JoinColumn(name = "unidadeProducaoMensal_id")
	@ManyToOne(targetEntity = Unidade.class)
	private Unidade unidadeProducaoMensal;
		
	/**
	 * 
	 */
	public Double getConsumoAgua() {
		return this.consumoAgua;
	}

	/**
	 * 
	 */
	public void setConsumoAgua(Double consumoAgua) {
		this.consumoAgua = consumoAgua;
	}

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
	public Mineracao getMineracao() {
		return this.mineracao;
	}

	/**
	 * 
	 */
	public void setMineracao(Mineracao mineracao) {
		this.mineracao = mineracao;
	}
		
	/**
	 * 
	 */
	public SubstanciaMineral getSubstanciaMineral() {
		return this.substanciaMineral;
	}

	/**
	 * 
	 */
	public void setSubstanciaMineral(SubstanciaMineral substanciaMineral) {
		this.substanciaMineral = substanciaMineral;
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