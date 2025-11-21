/**
 * 
 */
package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;


@Entity
@Table(name = "f_arquivoRetorno")
@NamedQueries( {
		@NamedQuery(name = "findAllArquivoRetorno", query = "Select ar From ArquivoRetorno ar"),
		@NamedQuery(name = "findByNumeroSequencialArquivo", query = "Select ar From ArquivoRetorno ar"
				+" Where ar.numeroSequencialArquivo = :numeroSequencialArquivo"),
		@NamedQuery(name = "findByTipoAndNumeroSequencialArquivo", query = "Select ar From ArquivoRetorno ar"
				+" Where ar.tipo = :tipo And ar.numeroSequencialArquivo = :numeroSequencialArquivo")
})
@AttributeOverride(name = "id", column = @Column(name = "pkArquivoRetorno"))
public class ArquivoRetorno extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataGeracaoArquivo;
   
	private Integer numeroSequencialArquivo;
   
	private Integer totalRegistro;
   
	private Double valorTotalRegistro  = 0d;
	
	private String tipo;

	public ArquivoRetorno() {
	}
	
	public ArquivoRetorno(String tipo) {
		this.tipo = tipo;
	}
   
	/**
	 * @return the dataGeracaoArquivo
	 */
	public java.util.Date getDataGeracaoArquivo() {
		return dataGeracaoArquivo;
	}

	/**
	 * @param dataGeracaoArquivo the dataGeracaoArquivo to set
	 */
	public void setDataGeracaoArquivo(java.util.Date dataGeracaoArquivo) {
		this.dataGeracaoArquivo = dataGeracaoArquivo;
	}

	/**
	 * @return the numeroSequencialArquivo
	 */
	public Integer getNumeroSequencialArquivo() {
		return numeroSequencialArquivo;
	}

	/**
	 * @param numeroSequencialArquivo the numeroSequencialArquivo to set
	 */
	public void setNumeroSequencialArquivo(Integer numeroSequencialArquivo) {
		this.numeroSequencialArquivo = numeroSequencialArquivo;
	}

	/**
	 * @return the totalRegistro
	 */
	public Integer getTotalRegistro() {
		return totalRegistro;
	}

	/**
	 * @param totalRegistro the totalRegistro to set
	 */
	public void setTotalRegistro(Integer totalRegistro) {
		this.totalRegistro = totalRegistro;
	}

	/**
	 * @return the valorTotalRegisto
	 */
	public Double getValorTotalRegistro() {
		return valorTotalRegistro;
	}

	/**
	 * @param valorTotalRegistro the valorTotalRegisto to set
	 */
	public void setValorTotalRegistro(Double valorTotalRegistro) {
		this.valorTotalRegistro = valorTotalRegistro;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

}