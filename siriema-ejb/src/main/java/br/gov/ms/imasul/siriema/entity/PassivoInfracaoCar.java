package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_PassivoInfracaoCar")
@NamedQueries({
	@NamedQuery(name = "PassivoInfracaoCar.findAllByCAR", query = "Select a1 From PassivoInfracaoCar a1 Where a1.cAR = :cAR")
})
public class PassivoInfracaoCar extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Número do Auto de Infração.
	 */
	private String numero;
		
	/**
	 * Ano de emissão.
	 */
	private String anoEmissao;
		
	/**
	 * 
	 */
	@JoinColumn(name = "cAR_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR cAR;
				
	/**
	 * Órgão Emissor do Auto de Infração.
	 */
	@JoinColumn(name = "orgao_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgao;
				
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
	public String getAnoEmissao() {
		return this.anoEmissao;
	}

	/**
	 * 
	 */
	public void setAnoEmissao(String anoEmissao) {
		this.anoEmissao = anoEmissao;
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
					
}
		