package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa o(s) Documento(s) de dispensa de reserva legal
 */
@Entity
@Table(name = "f_DispensaDocumento")
@NamedQueries({
	@NamedQuery(name = "DispensaDocumento.findAllByCAR", query = "Select a1 From DispensaDocumento a1 Where a1.cAR = :cAR")
})
public class DispensaDocumento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Título da pendência.
	 */
	private String justificativa;
		
	/**
	 * 
	 */
	@JoinColumn(name = "cAR_id")
	@OneToOne(targetEntity = CAR.class)
	private CAR cAR;
				
	/**
	 * 
	 */
	public String getJustificativa() {
		return this.justificativa;
	}

	/**
	 * 
	 */
	public void setJustificativa(String justificativa) {
		this.justificativa = justificativa;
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
	 * Documento que comprovam a ausencia de reserva legal
	 */
	@OneToMany(mappedBy = "dispensaDocumento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ComprovanteDispensaDocumento> comprovanteDispensaDocumentos = new ArrayList<ComprovanteDispensaDocumento>();
	
	/**
	 * 
	 */
	public List<ComprovanteDispensaDocumento> getComprovanteDispensaDocumentos() {
		return comprovanteDispensaDocumentos;
	}
		
}
		