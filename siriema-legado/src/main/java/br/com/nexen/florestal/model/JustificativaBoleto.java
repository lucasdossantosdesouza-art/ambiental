/**
 * 
 */
package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * @author Daniel Pires Martins
 * @since 13/12/2010
 */
@Entity
@Table(name = "f_justificativaboleto")
public class JustificativaBoleto implements Serializable {

	private static final long serialVersionUID = 8856885984938483002L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkJustificativaBoleto;

	@ManyToOne(targetEntity = Boleto.class)
	@JoinColumn(name = "fkBoleto")
	private Boleto boleto;

	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	@Column(length = 8000)
	private String observacao;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCadastro;

	/**
	 * @return the pkJustificativaBoleto
	 */
	public Integer getPkJustificativaBoleto() {
		return pkJustificativaBoleto;
	}

	/**
	 * @param pkJustificativaBoleto
	 *            the pkJustificativaBoleto to set
	 */
	public void setPkJustificativaBoleto(Integer pkJustificativaBoleto) {
		this.pkJustificativaBoleto = pkJustificativaBoleto;
	}

	/**
	 * @return the boleto
	 */
	public Boleto getBoleto() {
		return boleto;
	}

	/**
	 * @param boleto
	 *            the boleto to set
	 */
	public void setBoleto(Boleto boleto) {
		this.boleto = boleto;
	}

	/**
	 * @return the pessoa
	 */
	public Pessoa getPessoa() {
		return pessoa;
	}

	/**
	 * @param pessoa
	 *            the pessoa to set
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	/**
	 * @return the observacao
	 */
	public String getObservacao() {
		return observacao;
	}

	/**
	 * @param observacao
	 *            the observacao to set
	 */
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	/**
	 * @return the dataCadastro
	 */
	public Date getDataCadastro() {
		return dataCadastro;
	}

	/**
	 * @param dataCadastro
	 *            the dataCadastro to set
	 */
	public void setDataCadastro(Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}
}
