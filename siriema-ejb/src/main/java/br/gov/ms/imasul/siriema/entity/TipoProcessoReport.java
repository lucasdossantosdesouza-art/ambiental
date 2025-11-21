package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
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
@Table(name = "f_tipoprocessoreport")
@AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoReport"))
@NamedQueries( {
	@NamedQuery(name = "TipoProcessoReport.findAllByTipoProcesso", query = "Select tpr From TipoProcessoReport tpr Where tpr.tipoProcesso = :tipoProcesso" +
																		   " ORDER BY tpr.report.name")
	})
public class TipoProcessoReport extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Relatorio.class)
	@JoinColumn(name = "fkreport")
	private Relatorio report;
	
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoProcesso.class)
	@JoinColumn(name = "fktipoProcesso")
	private TipoProcesso tipoProcesso;
	
	public Integer getPkTipoProcessoReport() {
		return id;
	}
	public void setPkTipoProcessoReport(Integer pkTipoProcessoReport) {
		this.id = pkTipoProcessoReport;
	}
	public Relatorio getReport() {
		return report;
	}
	public void setReport(Relatorio report) {
		this.report = report;
	}
	public TipoProcesso getTipoProcesso() {
		return tipoProcesso;
	}
	public void setTipoProcesso(TipoProcesso tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}
}
