package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.StatusImovelSicar;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import java.util.Date;

/**
 * 
 */
@Entity
@Table(name = "f_RetornoSicar")
@NamedQueries({
	@NamedQuery(name = "RetornoSicar.findAllByCAR", query = "Select a1 From RetornoSicar a1 Where a1.cAR = :cAR"),
	@NamedQuery(name = "RetornoSicar.findAllByCarWithoutRecibo", query = "Select a1 From RetornoSicar a1 Where a1.success = true And  a1.cAR.reciboCarNacional is null And a1.cAR.ativo = true"),
	@NamedQuery(name = "RetornoSicar.findCodigoImovelComMascaraByCar", query = "Select a1 From RetornoSicar a1 where a1.cAR.id = :cAR_id and a1.codigoImovelComMascara is not null")
})

public class RetornoSicar extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private String codigoImovelComMascara;
		
	/**
	 * 
	 */
	private String urlReciboInscricao;
		
	/**
	 * 
	 */
	private Integer countFail;
		
	/**
	 * 
	 */
	private Boolean success;
		
	/**
	 * 
	 */
	@JoinColumn(name = "cAR_id")
	@OneToOne(targetEntity = CAR.class)
	private CAR cAR;


	@JoinColumn(name = "statusImovelSicar")
	@Enumerated(EnumType.ORDINAL)
	private StatusImovelSicar statusImovelSicar;

	@SQLDate
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCancelamento;

	public RetornoSicar(String codigoImovelComMascara,
			String urlReciboInscricao, CAR cAR) {
		this();
		this.codigoImovelComMascara = codigoImovelComMascara;
		this.urlReciboInscricao = urlReciboInscricao;
		this.cAR = cAR;
	}
	
	public RetornoSicar() {
		countFail = 0;
	}

	/**
	 * 
	 */
	public String getCodigoImovelComMascara() {
		return this.codigoImovelComMascara;
	}

	/**
	 * 
	 */
	public void setCodigoImovelComMascara(String codigoImovelComMascara) {
		this.codigoImovelComMascara = codigoImovelComMascara;
	}
		
	/**
	 * 
	 */
	public String getUrlReciboInscricao() {
		return this.urlReciboInscricao;
	}

	/**
	 * 
	 */
	public void setUrlReciboInscricao(String urlReciboInscricao) {
		this.urlReciboInscricao = urlReciboInscricao;
	}
		
	/**
	 * 
	 */
	public Integer getCountFail() {
		return this.countFail;
	}
		
	/**
	 * 
	 */
	public Boolean getSuccess() {
		return this.success != null && this.success;
	}

	/**
	 * 
	 */
	public void setSuccess(Boolean success) {
		this.success = success;
	}
	
	public void setCountFail(Integer countFail) {
		if(this.countFail == null){
			this.countFail = countFail;
		}else{
			this.countFail += countFail;
		}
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

	public StatusImovelSicar getStatusImovelSicar() {
		return statusImovelSicar;
	}

	public void setStatusImovelSicar(StatusImovelSicar statusImovelSicar) {
		this.statusImovelSicar = statusImovelSicar;
	}

	public Date getDataCancelamento() {
		return dataCancelamento;
	}

	public void setDataCancelamento(Date dataCancelamento) {
		this.dataCancelamento = dataCancelamento;
	}
}
		
