package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as áreas calculadas através de sobreposições de áreas informadas no shapefile do CAR.
 */
@Entity
@Table(name = "f_SobreposicaoAreaImovel")
public class SobreposicaoAreaImovel extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Área de uso consolidado sobreposta as APPs do Imovel.
	 */
	private Double areaUsoConsolidadaSobreAPP = 0.0d;
		
	/**
	 * Área de uso não consolidado sobreposta as APPs do Imovel.
	 */
	private Double aPPDegradada = 0.0d;
		
	/**
	 * Área de Uso Consolidada sobreposta a Área de Uso Restrito
	 */
	private Double areaUsoConsolidadaSobreAUR = 0.0d;
		
	/**
	 * Área de Uso não consolidada sobreposta a Área de Uso Restrito
	 */
	private Double aURDegradada = 0.0d;
		
	/**
	 * Área de Uso Consolidada sobreposta a Área de Reserva Legal
	 */
	private Double areaUsoConsolidadaSobreARL = 0.0d;
		
	/**
	 * Área de Uso não consolidada sobreposta a Área de Reserva Legal
	 */
	private Double aRLDegradada = 0.0d;
		
	/**
	 * Área de Reserva Legal sobreposta a Área de Preservação Permanente
	 */
	private Double aRLSobreAPP = 0.0d;
	
	/**
	 * Área de Reserva Legal do shape sobreposta à Área de Reserva legal do documento
	 */
	private Double aRLShapeSobreARLDocumento = 0.0d;
	
	private Double areaRecomposicaoAUCSobreApp = 0.0d;
	

	private Double areaRecomposicaoAPPDegradada = 0.0d;
	
	public Double getAreaRecomposicaoAUCSobreApp() {
		return areaRecomposicaoAUCSobreApp;
	}

	public void setAreaRecomposicaoAUCSobreApp(Double areaRecomposicaoAUCSobreApp) {
		this.areaRecomposicaoAUCSobreApp = areaRecomposicaoAUCSobreApp;
	}

	public Double getAreaRecomposicaoAPPDegradada() {
		return areaRecomposicaoAPPDegradada;
	}

	public void setAreaRecomposicaoAPPDegradada(Double areaRecomposicaoAPPDegradada) {
		this.areaRecomposicaoAPPDegradada = areaRecomposicaoAPPDegradada;
	}

	/**
	 * 
	 */
	public Double getAreaUsoConsolidadaSobreAPP() {
		return this.areaUsoConsolidadaSobreAPP;
	}

	/**
	 * 
	 */
	public void setAreaUsoConsolidadaSobreAPP(Double areaUsoConsolidadaSobreAPP) {
		this.areaUsoConsolidadaSobreAPP = areaUsoConsolidadaSobreAPP;
	}
		
	/**
	 * 
	 */
	public Double getAPPDegradada() {
		return this.aPPDegradada;
	}

	/**
	 * 
	 */
	public void setAPPDegradada(Double aPPDegradada) {
		this.aPPDegradada = aPPDegradada;
	}
		
	/**
	 * 
	 */
	public Double getAreaUsoConsolidadaSobreAUR() {
		return this.areaUsoConsolidadaSobreAUR;
	}

	/**
	 * 
	 */
	public void setAreaUsoConsolidadaSobreAUR(Double areaUsoConsolidadaSobreAUR) {
		this.areaUsoConsolidadaSobreAUR = areaUsoConsolidadaSobreAUR;
	}
		
	/**
	 * 
	 */
	public Double getAURDegradada() {
		return this.aURDegradada;
	}

	/**
	 * 
	 */
	public void setAURDegradada(Double aURDegradada) {
		this.aURDegradada = aURDegradada;
	}
		
	/**
	 * 
	 */
	public Double getAreaUsoConsolidadaSobreARL() {
		return this.areaUsoConsolidadaSobreARL;
	}

	/**
	 * 
	 */
	public void setAreaUsoConsolidadaSobreARL(Double areaUsoConsolidadaSobreARL) {
		this.areaUsoConsolidadaSobreARL = areaUsoConsolidadaSobreARL;
	}
		
	/**
	 * 
	 */
	public Double getARLDegradada() {
		return this.aRLDegradada;
	}

	/**
	 * 
	 */
	public void setARLDegradada(Double aRLDegradada) {
		this.aRLDegradada = aRLDegradada;
	}
		
	/**
	 * 
	 */
	public Double getARLSobreAPP() {
		return this.aRLSobreAPP;
	}

	/**
	 * 
	 */
	public void setARLSobreAPP(Double aRLSobreAPP) {
		this.aRLSobreAPP = aRLSobreAPP;
	}
	
	/**
	 * 
	 */
	public Double getARLShapeSobreARLDocumento() {
		return this.aRLShapeSobreARLDocumento;
	}

	/**
	 * 
	 */
	public void setARLShapeSobreARLDocumento(Double aRLShapeSobreARLDocumento) {
		this.aRLShapeSobreARLDocumento = aRLShapeSobreARLDocumento;
	}	
}
		