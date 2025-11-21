package br.gov.ms.imasul.siriema.dto.request.blockchain;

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

public class DocumentoComprobatorioCarRequestDTO {

	private Integer id;

	/**
	 * Arquivo que comprove a ervidão Administrativa, Servidão Ambiental ou Reserva Particular de Patrimônio Natural (RPPN).
	 */
	private String arquivo;
		
	/**
	 * Data de Publicação da RPPN
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPublicacaoRPPN;
		
	/**
	 * Número do decreto/portaria da RPPN.
	 */
	private String numeroDecretoPortariaRPPN;

	/**
	 * 
	 */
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
	public TipoAreaDocumentoComprobatorio getTipoArea() {
		return this.tipoArea;
	}

	/**
	 * 
	 */
	public void setTipoArea(TipoAreaDocumentoComprobatorio tipoArea) {
		this.tipoArea = tipoArea;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		