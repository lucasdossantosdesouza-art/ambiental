package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.apache.commons.lang.builder.HashCodeBuilder;

import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_PradeCar")
@NamedQueries({
	@NamedQuery(name = "PradeCar.findAllByCAR", query = "Select a1 From PradeCar a1 Where a1.cAR = :cAR")
})
public class PradeCar extends BaseEntity implements DiffAsValueObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Documento que comprove o PRADE.
	 */
	private String documento;
		
	/**
	 * Indentifica se o projeto PRADA é para APP.
	 */
	private Boolean app;
		
	/**
	 * Indentifica se o projeto PRADA é para Reserva Legal.
	 */
	private Boolean reservaLegal;
		
	/**
	 * Documentos que comprovam o Projetos de Recuperação de Área Degradada (PRADE).
	 */
	@JoinColumn(name = "cAR_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR cAR;
				
	/**
	 * 
	 */
	public String getDocumento() {
		return this.documento;
	}

	/**
	 * 
	 */
	public void setDocumento(String documento) {
		this.documento = documento;
	}
		
	/**
	 * 
	 */
	public Boolean getApp() {
		return this.app;
	}

	/**
	 * 
	 */
	public void setApp(Boolean app) {
		this.app = app;
	}
		
	/**
	 * 
	 */
	public Boolean getReservaLegal() {
		return this.reservaLegal;
	}

	/**
	 * 
	 */
	public void setReservaLegal(Boolean reservaLegal) {
		this.reservaLegal = reservaLegal;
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
	 * @see br.gov.ms.sgi.crud.diff.DiffAsValueObject#diffsum()
	 */
	@Override
	public int diffsum() {
		return new HashCodeBuilder()
			.append(app)
			.append(reservaLegal)
				.toHashCode();
	}
					
}
		