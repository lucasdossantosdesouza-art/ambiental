package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * @author FCorrea
 * @since 16/03/2015
 */
@Entity
@Table(name = "f_justificativaboleto")
@AttributeOverride(name = "id", column = @Column(name = "pkJustificativaBoleto"))
public class JustificativaBoleto extends BaseEntity {

	private static final long serialVersionUID = 1L;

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
