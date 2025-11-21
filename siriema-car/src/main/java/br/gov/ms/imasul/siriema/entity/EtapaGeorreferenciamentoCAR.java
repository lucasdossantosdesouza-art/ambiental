package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as etapas de processamento do CAR
 */
@Entity
@Table(name = "f_EtapaGeorreferenciamentoCAR")
@NamedQueries({
	@NamedQuery(name = "EtapaGeorreferenciamentoCAR.findEtapaGeorreferenciamentoByCAR", query = "Select a From EtapaGeorreferenciamentoCAR a where a.car = :car")
})
public class EtapaGeorreferenciamentoCAR extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public EtapaGeorreferenciamentoCAR(CAR car) {
		this.car = car;
	}
	
	public EtapaGeorreferenciamentoCAR() {
		
	}
	
	/**
	 * 
	 */
	private Boolean processouPre;
		
	/**
	 * 
	 */
	private Boolean processouPos;
		
	/**
	 * 
	 */
	private Boolean processouAreas;
		
	/**
	 * 
	 */
	private Boolean processouSobreposicoes;
		
	/**
	 * 
	 */
	@JoinColumn(name = "car_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR car;
				
	/**
	 * 
	 */
	public Boolean getProcessouPre() {
		return this.processouPre != null && this.processouPre;
	}

	/**
	 * 
	 */
	public void setProcessouPre(Boolean processouPre) {
		this.processouPre = processouPre;
	}
		
	/**
	 * 
	 */
	public Boolean getProcessouPos() {
		return this.processouPos != null && this.processouPos;
	}

	/**
	 * 
	 */
	public void setProcessouPos(Boolean processouPos) {
		this.processouPos = processouPos;
	}
		
	/**
	 * 
	 */
	public Boolean getProcessouAreas() {
		return this.processouAreas != null && this.processouAreas;
	}

	/**
	 * 
	 */
	public void setProcessouAreas(Boolean processouAreas) {
		this.processouAreas = processouAreas;
	}
		
	/**
	 * 
	 */
	public Boolean getProcessouSobreposicoes() {
		return this.processouSobreposicoes != null && this.processouSobreposicoes;
	}

	/**
	 * 
	 */
	public void setProcessouSobreposicoes(Boolean processouSobreposicoes) {
		this.processouSobreposicoes = processouSobreposicoes;
	}
		
	/**
	 * 
	 */
	public CAR getCar() {
		return this.car;
	}

	/**
	 * 
	 */
	public void setCar(CAR car) {
		this.car = car;
	}
	
	public enum Opcao {
		PRE, AREAS, POS, SOBREPOSICOES;
	}
	
	public EtapaGeorreferenciamentoCAR processado(Opcao opcao) {
		switch (opcao) {
		case PRE:
			setProcessouPre(true);
			break;
			
		case AREAS:
			setProcessouAreas(true);
			break;
			
		case POS:
			setProcessouPos(true);
			break;
			
		case SOBREPOSICOES:
			setProcessouSobreposicoes(true);
			break;
			
		default:
			break;
		}
		
		return this;
	}
	
	public boolean isProcessado() {
		if (this.getProcessouPre()
			&& this.getProcessouAreas()
			&& this.getProcessouPos()
			&& this.getProcessouSobreposicoes()) {
			return true;
		}
		return false;
	}
}
		