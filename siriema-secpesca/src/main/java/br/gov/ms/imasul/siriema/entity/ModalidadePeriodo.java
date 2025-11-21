
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.PeriodoModalidadePesca;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import java.util.Date;

/**
 * Entidade que representa as Modalidades associados aos Períodos.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "ModalidadePeriodo.findAllByModalidade", query = "SELECT m from ModalidadePeriodo m Where m.modalidade = :modalidade")	
})
@Table(name = "f_ModalidadePeriodo")
public class ModalidadePeriodo extends BaseEntity {

	private static final long serialVersionUID = 1L;
	
	/**
	 * Quantidade UFERMS necessária para o calculo do valor da autorização ambiental de pesca amadora/desportiva.
	 */
	private Double quantidadeUFERMS;
		
	/**
	 * Enum que identifica o Período da Modalidade de Pesca.
	 */
	@Column(name = "periodoModalidadePesca_id")
	@Enumerated(EnumType.ORDINAL)
	public PeriodoModalidadePesca periodoModalidadePesca;

	/**
	 * Entidade que representa a Modalidade da Modalidade do Período de Pesca.
	 */
	@JoinColumn(name = "modalidade_id")
	@ManyToOne(targetEntity = Modalidade.class)
	public Modalidade modalidade;

	private Boolean ativo = true;
	
	/**
	 * 
	 */
	public Double getQuantidadeUFERMS() {
		return this.quantidadeUFERMS;
	}

	/**
	 * 
	 */
	public void setQuantidadeUFERMS(Double quantidadeUFERMS) {
		this.quantidadeUFERMS = quantidadeUFERMS;
	}
		
	/**
	 * 
	 */
	public PeriodoModalidadePesca getPeriodoModalidadePesca() {
		return this.periodoModalidadePesca;
	}

	/**
	 * 
	 */
	public void setPeriodoModalidadePesca(PeriodoModalidadePesca periodoModalidadePesca) {
		this.periodoModalidadePesca = periodoModalidadePesca;
	}

	/**
	 * @return the modalidade
	 */
	public Modalidade getModalidade() {
		return modalidade;
	}

	/**
	 * @param modalidade the modalidade to set
	 */
	public void setModalidade(Modalidade modalidade) {
		this.modalidade = modalidade;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}
}
		