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

import br.gov.ms.imasul.siriema.domain.TipoDocumentoReservaLegal;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os possíveis processos de Reserva legal atualmente em andamento no imasul
 */
@Entity
@Table(name = "f_ProcessoReservaLegalAndamentoCAR")
@NamedQueries({
	@NamedQuery(name = "ProcessoReservaLegalAndamentoCAR.findAllByCAR", query = "Select a1 From ProcessoReservaLegalAndamentoCAR a1 Where a1.cAR = :cAR")
})
public class ProcessoReservaLegalAndamentoCAR extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Número do processo de reserva legal Aprovada que se encontra em andamento no imasul 00000/AAAA. Ex: 00113/2012.
	 */
	private String numero;
		
	/**
	 * Processo de Reserva legal Aprovada em andamento no imasul
	 */
	@JoinColumn(name = "cAR_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR cAR;
				
	/**
	 * Tipo do processo de Reserva legal
	 */
	@Column(name = "tipoProcesso_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoDocumentoReservaLegal tipoProcesso;
				
	/**
	 * 
	 */
	public String getNumero() {
		return this.numero;
	}

	/**
	 * 
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}
		
	/**
	 * 
	 */
	public CAR getCAR() {
		return this.cAR;
	}

	/**
	 * 
	 */
	public void setCAR(CAR cAR) {
		this.cAR = cAR;
	}
					
	/**
	 * 
	 */
	public TipoDocumentoReservaLegal getTipoProcesso() {
		return this.tipoProcesso;
	}

	/**
	 * 
	 */
	public void setTipoProcesso(TipoDocumentoReservaLegal tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}
					
}
		