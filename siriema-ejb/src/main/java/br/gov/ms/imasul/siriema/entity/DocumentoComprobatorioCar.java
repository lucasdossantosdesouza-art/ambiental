package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.TipoAreaDocumentoComprobatorio;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa um documento que comprova Áreas de Servidão Administrativa, Servidão Ambiental e Reserva Particular de Patrimônio Natural (RPPN)
 */
@Entity
@Table(name = "f_DocumentoComprobatorioCar")
@NamedQueries({
	@NamedQuery(name = "DocumentoComprobatorioCar.findAllByCAR", query = "Select a1 From DocumentoComprobatorioCar a1 Where a1.cAR = :cAR")
})
public class DocumentoComprobatorioCar extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Arquivo que comprove a ervidão Administrativa, Servidão Ambiental ou Reserva Particular de Patrimônio Natural (RPPN).
	 */
	private String arquivo;
		
	/**
	 * Data de Publicação da RPPN
	 */
	@SQLDate(message = "Data de Publicação da RPPN - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPublicacaoRPPN;
		
	/**
	 * Número do decreto/portaria da RPPN.
	 */
	private String numeroDecretoPortariaRPPN;
		
	/**
	 * Documentos que comprovam Servidão Administrativa, Servidão Ambiental ou Reserva Particular de Patrimônio Natural (RPPN).
	 */
	@JoinColumn(name = "cAR_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR cAR;
				
	/**
	 * 
	 */
	@Column(name = "tipoArea_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAreaDocumentoComprobatorio tipoArea;
				
	/**
	 * 
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 * 
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
		
	/**
	 * 
	 */
	public Date getDataPublicacaoRPPN() {
		return this.dataPublicacaoRPPN;
	}

	/**
	 * 
	 */
	public void setDataPublicacaoRPPN(Date dataPublicacaoRPPN) {
		this.dataPublicacaoRPPN = dataPublicacaoRPPN;
	}
		
	/**
	 * 
	 */
	public String getNumeroDecretoPortariaRPPN() {
		return this.numeroDecretoPortariaRPPN;
	}

	/**
	 * 
	 */
	public void setNumeroDecretoPortariaRPPN(String numeroDecretoPortariaRPPN) {
		this.numeroDecretoPortariaRPPN = numeroDecretoPortariaRPPN;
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
	public TipoAreaDocumentoComprobatorio getTipoArea() {
		return this.tipoArea;
	}

	/**
	 * 
	 */
	public void setTipoArea(TipoAreaDocumentoComprobatorio tipoArea) {
		this.tipoArea = tipoArea;
	}
					
}
		