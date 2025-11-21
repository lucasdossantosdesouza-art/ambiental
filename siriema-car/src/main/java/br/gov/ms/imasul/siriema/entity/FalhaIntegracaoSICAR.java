package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a falha de Integração do CAR com o Car Nacional - SICAR
 */
@Entity
@Table(name = "f_FalhaIntegracaoSICAR")
@NamedQueries({
	@NamedQuery(name = "FalhaIntegracaoSICAR.findAllByCAR", query = "Select a1 From FalhaIntegracaoSICAR a1 Where a1.cAR = :cAR")
})
public class FalhaIntegracaoSICAR extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Mensagem de Erro.
	 */
	private String MensagemDeErro;
		
	/**
	 * 
	 */
	@JoinColumn(name = "cAR_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR cAR;
				
	/**
	 * 
	 */
	public String getMensagemDeErro() {
		return this.MensagemDeErro;
	}

	/**
	 * 
	 */
	public void setMensagemDeErro(String MensagemDeErro) {
		this.MensagemDeErro = MensagemDeErro;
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
	
	public FalhaIntegracaoSICAR(CAR car) {
		this.cAR = car;
	}
	
	public FalhaIntegracaoSICAR() {
	}
}
		