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
	@NamedQuery(name = "PrevisaoGeracaoTermeletrica.findAllByTermeletrica", query = "SELECT a from PrevisaoGeracaoTermeletrica a Where a.termeletrica = :termeletrica Order By a.mesesAno ASC" )	
})
@Table(name = "f_PrevisaoGeracaoTermeletrica")
public class PrevisaoGeracaoTermeletrica extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Previsão de Geração.
	 */
	private Double previsaoGeracao;

	/**
	 * Enum que identifica os Meses do Ano.
	 */
	@Column(name = "mesesAno_id")
	@Enumerated(EnumType.ORDINAL)
	private MesesAno mesesAno;
		
	/**
	 * Entidade que representa a Finalidade de Uso do tipo Geração de Energia por Termelétrica.
	 */
	@JoinColumn(name = "termeletrica_id")
	@ManyToOne(targetEntity = Termeletrica.class)
	private Termeletrica termeletrica;
		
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
	public Termeletrica getTermeletrica() {
		return this.termeletrica;
	}

	/**
	 * 
	 */
	public void setTermeletrica(Termeletrica termeletrica) {
		this.termeletrica = termeletrica;
	}
		
}