package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os títulos de cota de reserva legal de um CAR.
 */
@Entity
@Table(name = "f_TituloCotaReservaLegal")
@NamedQueries({
	@NamedQuery(name = "TituloCotaReservaLegal.findByCAR", query = "Select a1 From TituloCotaReservaLegal a1 Where a1.car = :car")
})
public class TituloCotaReservaLegal extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Número do termo.
	 */
	private String numeroTermo;
		
	/**
	 * Data do documento de emissão do termo
	 */
	@SQLDate(message = "Data de Emissão - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissao;
		
	/**
	 * Quantidade de cotas.
	 */
	private Double quantidadeCotas;
	
	/**
	 * 
	 */
	@JoinColumn(name = "car_id")
	@OneToOne(targetEntity = CAR.class)
	private CAR car;
		
	/**
	 * 
	 */
	public String getNumeroTermo() {
		return this.numeroTermo;
	}

	/**
	 * 
	 */
	public void setNumeroTermo(String numeroTermo) {
		this.numeroTermo = numeroTermo;
	}
		
	/**
	 * 
	 */
	public Date getDataEmissao() {
		return this.dataEmissao;
	}

	/**
	 * 
	 */
	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	public Double getQuantidadeCotas() {
		return quantidadeCotas;
	}

	public void setQuantidadeCotas(Double quantidadeCotas) {
		this.quantidadeCotas = quantidadeCotas;
	}

	public CAR getCar() {
		return car;
	}

	public void setCar(CAR car) {
		this.car = car;
	}

}
		