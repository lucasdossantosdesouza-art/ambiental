package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Documento que comprovam a ausencia de reserva legal
 */
@Entity
@Table(name = "f_ComprovanteDispensaDocumento")
@NamedQueries({
	@NamedQuery(name = "ComprovanteDispensaDocumento.findAllByDispensaDocumento", query = "Select a1 From ComprovanteDispensaDocumento a1 Where a1.dispensaDocumento = :dispensaDocumento")
})
public class ComprovanteDispensaDocumento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ComprovanteDispensaDocumento() {
		
	}
	
	public ComprovanteDispensaDocumento(DispensaDocumento dispensaDocumento, String file){
		this.dispensaDocumento = dispensaDocumento;
		this.arquivo = file;
	}
	
	/**
	 * Arquivo que comprova a ausencia de reserva legal
	 */
	private String arquivo;
		
	/**
	 * Documento que comprovam a ausencia de reserva legal
	 */
	@JoinColumn(name = "dispensaDocumento_id")
	@ManyToOne(targetEntity = DispensaDocumento.class)
	private DispensaDocumento dispensaDocumento;
				
	/**
	 * 
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 * 
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
		
	/**
	 * 
	 */
	public DispensaDocumento getDispensaDocumento() {
		return this.dispensaDocumento;
	}

	/**
	 * 
	 */
	public void setDispensaDocumento(DispensaDocumento dispensaDocumento) {
		this.dispensaDocumento = dispensaDocumento;
	}
					
}
		