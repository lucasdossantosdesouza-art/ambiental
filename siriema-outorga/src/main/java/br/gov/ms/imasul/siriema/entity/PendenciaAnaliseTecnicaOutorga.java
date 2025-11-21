package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_PendenciaAnaliseTecnicaOutorga")
@NamedQueries({ @NamedQuery(name = "PendenciaAnaliseTecnicaOutorga.findByPendencia", query = "Select p from PendenciaAnaliseTecnicaOutorga p Where "
		+ "p.pendencia = :pendencia") })
public class PendenciaAnaliseTecnicaOutorga extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Etapa de analise que a pendencia pertence
	 */
	
	public PendenciaAnaliseTecnicaOutorga() {

	}
	
	public PendenciaAnaliseTecnicaOutorga(ProcessoAdministrativoPendencia pendencia, AnaliseTecnicaOutorga analiseTecnicaOutorga) {
		this.analiseTecnica = analiseTecnicaOutorga;
		this.pendencia = pendencia;
	}
	
	@JoinColumn(name = "analiseTecnica_id")
	@ManyToOne(targetEntity = AnaliseTecnicaOutorga.class)
	private AnaliseTecnicaOutorga analiseTecnica;
				
	/**
	 * Pendencia registrada para uma etapa da analise tecnica
	 */
	@JoinColumn(name = "pendencia_id")
	@OneToOne(targetEntity = ProcessoAdministrativoPendencia.class)
	private ProcessoAdministrativoPendencia pendencia;
				
	/**
	 * 
	 */
	public AnaliseTecnicaOutorga getAnaliseTecnica() {
		return this.analiseTecnica;
	}

	/**
	 * 
	 */
	public void setAnaliseTecnica(AnaliseTecnicaOutorga analiseTecnica) {
		this.analiseTecnica = analiseTecnica;
	}
					
	/**
	 * 
	 */
	public ProcessoAdministrativoPendencia getPendencia() {
		return this.pendencia;
	}

	/**
	 * 
	 */
	public void setPendencia(ProcessoAdministrativoPendencia pendencia) {
		this.pendencia = pendencia;
	}
					
}
		