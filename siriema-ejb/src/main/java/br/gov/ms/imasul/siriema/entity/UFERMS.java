package br.gov.ms.imasul.siriema.entity;

import java.text.SimpleDateFormat;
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

/**
 * 
 */
@Entity
@Table(name = "f_UFERMS")
@AttributeOverride(name = "id", column = @Column(name = "pkUFERMS"))
@NamedQueries({
		@NamedQuery(name = "UFERMS.findAllByData", query = "Select u From UFERMS u Where u.data =:data")
})
public class UFERMS extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;

	/**
	 * 
	 */
	private Double valor;

	/**
	 * Retorna o valor do pkUFERMS.
	 * 
	 * @return Integer
	 */
	public Integer getPkUFERMS() {
		return this.id;
	}

	/**
	 * Define o valor do atributo pkUFERMS.
	 * 
	 * @param pkUFERMS
	 *            Integer
	 */
	public void setPkUFERMS(Integer pkUFERMS) {
		this.id = pkUFERMS;
	}

	/**
	 * Retorna o valor do data.
	 * 
	 * @return String
	 */
	public Date getData() {
		return this.data;
	}

	/**
	 * Define o valor do atributo data.
	 * 
	 * @param data
	 *            String
	 */
	public void setData(Date data) {
		this.data = data;
	}

	/**
	 * Retorna o valor do valor.
	 * 
	 * @return Float
	 */
	public Double getValor() {
		return this.valor;
	}

	/**
	 * Define o valor do atributo valor.
	 * 
	 * @param valor
	 *            Float
	 */
	public void setValor(Double valor) {
		this.valor = valor;
	}

	/**
	 * Retorna o valor da data Formatado para dd/mm/yyyy.
	 * 
	 * @return String
	 */
	public String getStringDataFormatada() {
		SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy");
		String dataFormatada;
		if (getData() != null) {
			dataFormatada = dfDate.format(data);
		}else{
			dataFormatada = "";
		}
		return dataFormatada;
	}

}
