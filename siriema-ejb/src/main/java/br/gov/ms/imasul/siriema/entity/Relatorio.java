package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "x_rep")
@AttributeOverride(name = "id", column = @Column(name = "pk_x_rep"))
@NamedQueries({
	@NamedQuery(name = "Relatorio.findByName", query = "Select r From Relatorio r Where r.name = :name "),
	@NamedQuery(name = "Relatorio.findAllByProcesso", query = "Select tpr.report From TipoProcessoReport tpr, Processo p " + 
													"Where tpr.tipoProcesso = p.tipoProcesso " + 
													"And p = :processo ORDER BY tpr.report.name")
})
public class Relatorio extends BaseEntity{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String name;

	@Lob
	@Basic(fetch = FetchType.EAGER)
	private String description;

	@Column(name = "file_name")
	private String fileName;

	@Column(name = "file_parameter")
	private String fileParameter;

	@Column(name = "stored_procedure")
	private String storedProcedure;
	
	public Integer getPk_x_rep() {
		return id;
	}

	public void setPk_x_rep(Integer pk_x_rep) {
		this.id = pk_x_rep;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileParameter() {
		return fileParameter;
	}

	public void setFileParameter(String fileParameter) {
		this.fileParameter = fileParameter;
	}

	public String getStoredProcedure() {
		return storedProcedure;
	}

	public void setStoredProcedure(String storedProcedure) {
		this.storedProcedure = storedProcedure;
	}
	
}
