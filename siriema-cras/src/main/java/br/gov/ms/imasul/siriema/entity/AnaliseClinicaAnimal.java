package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.ComportamentoAnimal;
import br.gov.ms.imasul.siriema.domain.EstadoNutricionalAnimal;

/**
 * Entidade que representa o Manejo de Animais do tipo Análise Clínica.
 */
@Entity
@Table(name = "f_AnaliseClinicaAnimal")
@DiscriminatorValue(value = "anali")
public class AnaliseClinicaAnimal extends ManejoAnimal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Identifica se o Animal é domesticado.
	 */
	private Boolean domesticado;
		
	/**
	 * Identifica se o Animal possui fratura.
	 */
	private Boolean fraturas;
		
	/**
	 * Identifica os locais onde o Animal possui fraturas.
	 */
	private String localFraturas;
		
	/**
	 * Identifica as lesões e doenças que o Animal possui.
	 */
	private String lesoesDoencas;
		
	/**
	 * Identifica o Comportamento do Animal.
	 */
	@Column(name = "comportamentoAnimal_id")
	@Enumerated(EnumType.ORDINAL)
	private ComportamentoAnimal comportamentoAnimal;
				
	/**
	 * Identifica o Estado Nutricional do Animal.
	 */
	@Column(name = "estadoNutricionalAnimal_id")
	@Enumerated(EnumType.ORDINAL)
	private EstadoNutricionalAnimal estadoNutricionalAnimal;
				
	/**
	 * 
	 */
	public Boolean getDomesticado() {
		return this.domesticado;
	}

	/**
	 * 
	 */
	public void setDomesticado(Boolean domesticado) {
		this.domesticado = domesticado;
	}
		
	/**
	 * 
	 */
	public Boolean getFraturas() {
		return this.fraturas;
	}

	/**
	 * 
	 */
	public void setFraturas(Boolean fraturas) {
		this.fraturas = fraturas;
	}
		
	/**
	 * 
	 */
	public String getLocalFraturas() {
		return this.localFraturas;
	}

	/**
	 * 
	 */
	public void setLocalFraturas(String localFraturas) {
		this.localFraturas = localFraturas;
	}
		
	/**
	 * 
	 */
	public String getLesoesDoencas() {
		return this.lesoesDoencas;
	}

	/**
	 * 
	 */
	public void setLesoesDoencas(String lesoesDoencas) {
		this.lesoesDoencas = lesoesDoencas;
	}
		
	/**
	 * 
	 */
	public ComportamentoAnimal getComportamentoAnimal() {
		return this.comportamentoAnimal;
	}

	/**
	 * 
	 */
	public void setComportamentoAnimal(ComportamentoAnimal comportamentoAnimal) {
		this.comportamentoAnimal = comportamentoAnimal;
	}
					
	/**
	 * 
	 */
	public EstadoNutricionalAnimal getEstadoNutricionalAnimal() {
		return this.estadoNutricionalAnimal;
	}

	/**
	 * 
	 */
	public void setEstadoNutricionalAnimal(EstadoNutricionalAnimal estadoNutricionalAnimal) {
		this.estadoNutricionalAnimal = estadoNutricionalAnimal;
	}
					
}
		