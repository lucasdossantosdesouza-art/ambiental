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
 * Entidade que representa a Previsão de Geração de Energia para os Meses do Ano.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "PrevisaoGeracaoHidreletrica.findAllByHidreletrica", query = "SELECT a from PrevisaoGeracaoHidreletrica a Where a.hidreletrica = :hidreletrica ORDER BY a.mesesAno ASC")	
})
@Table(name = "f_PrevisaoGeracaoHidreletrica")
public class PrevisaoGeracaoHidreletrica extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Previsão de Geração.
	 */
	private Double previsaoGeracao;

	/**
	 * Entidade que representa a Finalidade de Uso do tipo Geração de Energia por Hidrelétrica.
	 */
	@JoinColumn(name = "hidreletrica_id")
	@ManyToOne(targetEntity = Hidreletrica.class)
	private Hidreletrica hidreletrica;
		
	/**
	 * Enum que identifica os Meses do Ano.
	 */
	@Column(name = "mesesAno_id")
	@Enumerated(EnumType.ORDINAL)
	private MesesAno mesesAno;
		
	/**
	 * 
	 */
	public Double getPrevisaoGeracao() {
		return this.previsaoGeracao;
	}

	/**
	 * 
	 */
	public void setPrevisaoGeracao(Double previsaoGeracao) {
		this.previsaoGeracao = previsaoGeracao;
	}

	/**
	 * 
	 */
	public Hidreletrica getHidreletrica() {
		return this.hidreletrica;
	}

	/**
	 * 
	 */
	public void setHidreletrica(Hidreletrica hidreletrica) {
		this.hidreletrica = hidreletrica;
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
		
}