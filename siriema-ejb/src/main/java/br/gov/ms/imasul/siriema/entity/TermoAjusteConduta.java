package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_TermoAjusteConduta")
public class TermoAjusteConduta extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Data de Assinatura do termo
	 */
	@SQLDate(message = "Data de Assinatura - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAssinatura;
		
	/**
	 * Data de Encerramento do termo
	 */
	@SQLDate(message = "Data de Encerramento - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEncerramento;
		
	/**
	 * Órgão Emissor do Termo De ajuste Conduta
	 */
	@JoinColumn(name = "orgao_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgao;
				
	/**
	 * 
	 */
	public Date getDataAssinatura() {
		return this.dataAssinatura;
	}

	/**
	 * 
	 */
	public void setDataAssinatura(Date dataAssinatura) {
		this.dataAssinatura = dataAssinatura;
	}
		
	/**
	 * 
	 */
	public Date getDataEncerramento() {
		return this.dataEncerramento;
	}

	/**
	 * 
	 */
	public void setDataEncerramento(Date dataEncerramento) {
		this.dataEncerramento = dataEncerramento;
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
					
}
		