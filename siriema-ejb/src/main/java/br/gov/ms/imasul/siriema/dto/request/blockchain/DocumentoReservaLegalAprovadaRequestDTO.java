package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.EnumSet;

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
import br.gov.ms.imasul.siriema.entity.Orgao;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.sgi.crud.entity.BaseEntity;

public class DocumentoReservaLegalAprovadaRequestDTO {

	private Integer id;
	/**
	 * Número do documento.
	 */
	private String numero;
		
	/**
	 * Tipo do documento.
	 */
	private String tipoDocumentoOrgao;
		
	/**
	 * Arquivo que comprove a aprovação da reserva legal.
	 */
	private String arquivo;
	
	/**
	 * Área compensada em hectare (ha).
	 */
	private Double areaCompensada;
		

	/**
	 * Orgão expeditor do documento de comprovação.
	 */
	@JoinColumn(name = "orgao_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgao;
				
	/**
	 * Processo termo de aprovação.
	 */
	private ProcessoRequestDTO processoTermo;
				
	/**
	 * 
	 */
	@Column(name = "tipoDocumentoReservaLegal_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoDocumentoReservaLegal tipoDocumentoReservaLegal;


	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getTipoDocumentoOrgao() {
		return tipoDocumentoOrgao;
	}

	public void setTipoDocumentoOrgao(String tipoDocumentoOrgao) {
		this.tipoDocumentoOrgao = tipoDocumentoOrgao;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public Double getAreaCompensada() {
		return areaCompensada;
	}

	public void setAreaCompensada(Double areaCompensada) {
		this.areaCompensada = areaCompensada;
	}

	public Orgao getOrgao() {
		return orgao;
	}

	public void setOrgao(Orgao orgao) {
		this.orgao = orgao;
	}

	public ProcessoRequestDTO getProcessoTermo() {
		return processoTermo;
	}

	public void setProcessoTermo(ProcessoRequestDTO processoTermo) {
		this.processoTermo = processoTermo;
	}

	public TipoDocumentoReservaLegal getTipoDocumentoReservaLegal() {
		return tipoDocumentoReservaLegal;
	}

	public void setTipoDocumentoReservaLegal(TipoDocumentoReservaLegal tipoDocumentoReservaLegal) {
		this.tipoDocumentoReservaLegal = tipoDocumentoReservaLegal;
	}


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}