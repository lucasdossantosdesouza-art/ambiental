package br.gov.ms.imasul.siriema.entity;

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
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Documentos de Reserva Legal associados a um Processo Administrativo.
 * @author Rayner Correa
 * @since 21/11/2013
 * @version 1.0
 */
@Entity
@Table(name = "f_DocumentoReservaLegalAprovada")
@NamedQueries({
	@NamedQuery(name = "DocumentoReservaLegalAprovada.findAllByCAR", query = "Select a1 From DocumentoReservaLegalAprovada a1 Where a1.cAR = :cAR"),
	@NamedQuery(name = "DocumentoReservaLegalAprovada.findAllByCARSemTermo", query = "Select a1 From DocumentoReservaLegalAprovada a1 Where a1.cAR = :cAR And a1.processoTermo Is null"),
	@NamedQuery(name = "DocumentoReservaLegalAprovada.findAllByCARComTermo", query = "Select a1 From DocumentoReservaLegalAprovada a1 Where a1.cAR = :cAR And a1.processoTermo Is Not null"),
	@NamedQuery(name = "DocumentoReservaLegalAprovada.SomaAreaCompensadaByCAR", query = "Select SUM(a1.areaCompensada) From DocumentoReservaLegalAprovada a1 Where a1.cAR = :car" +
																						" And a1.tipoDocumentoReservaLegal in (br.gov.ms.imasul.siriema.domain.TipoDocumentoReservaLegal.TCTC," +
																						" br.gov.ms.imasul.siriema.domain.TipoDocumentoReservaLegal.TCUC)")
})
public class DocumentoReservaLegalAprovada extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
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
	 * 
	 */
	@JoinColumn(name = "cAR_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR cAR;
				
	/**
	 * Orgão expeditor do documento de comprovação.
	 */
	@JoinColumn(name = "orgao_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgao;
				
	/**
	 * Processo termo de aprovação.
	 */
	@JoinColumn(name = "processoTermo_id")
	@ManyToOne(targetEntity = Processo.class)
	private Processo processoTermo;
				
	/**
	 * 
	 */
	@Column(name = "tipoDocumentoReservaLegal_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoDocumentoReservaLegal tipoDocumentoReservaLegal;
				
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
	public String getTipoDocumentoOrgao() {
		return this.tipoDocumentoOrgao;
	}

	/**
	 * 
	 */
	public void setTipoDocumentoOrgao(String tipoDocumentoOrgao) {
		this.tipoDocumentoOrgao = tipoDocumentoOrgao;
	}
		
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
	public Orgao getOrgao() {
		return this.orgao;
	}

	/**
	 * 
	 */
	public void setOrgao(Orgao orgao) {
		this.orgao = orgao;
	}
					
	/**
	 * 
	 */
	public Processo getProcessoTermo() {
		return this.processoTermo;
	}

	/**
	 * 
	 */
	public void setProcessoTermo(Processo processoTermo) {
		this.processoTermo = processoTermo;
	}
					
	/**
	 * 
	 */
	public TipoDocumentoReservaLegal getTipoDocumentoReservaLegal() {
		return this.tipoDocumentoReservaLegal;
	}

	/**
	 * 
	 */
	public void setTipoDocumentoReservaLegal(TipoDocumentoReservaLegal tipoDocumentoReservaLegal) {
		this.tipoDocumentoReservaLegal = tipoDocumentoReservaLegal;
	}

	public Double getAreaCompensada() {
		return areaCompensada;
	}

	public void setAreaCompensada(Double areaCompensada) {
		this.areaCompensada = areaCompensada;
	}
	
	public boolean isTermoCompensacao() {
		return EnumSet.of(TipoDocumentoReservaLegal.TCTC, TipoDocumentoReservaLegal.TCUC)
					.contains(this.tipoDocumentoReservaLegal);
	}
					
}