/**
 * 
 */
package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.SituacaoMovimento;
import br.gov.ms.imasul.siriema.domain.StatusMovimento;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * @author Daniel Pires Martins
 * @since 03/12/2010
 */
@Entity
@Table(name = "f_movimentoboleto")
@NamedQueries( {
		@NamedQuery(name = "MovimentoBoleto.findAllMovimentoBoleto", query = "Select mb From MovimentoBoleto mb"),
		@NamedQuery(name = "MovimentoBoleto.findByBoletoForUpdate", query = "Select mb From MovimentoBoleto mb Where mb.dataCredito is null And mb.boleto = :boleto "),
		@NamedQuery(name = "MovimentoBoleto.findByBoleto", query = "Select mb From MovimentoBoleto mb Where mb.boleto = :boleto")
})
@AttributeOverride(name = "id", column = @Column(name = "pkMovimentoBoleto"))
public class MovimentoBoleto extends BaseEntity {

	private static final long serialVersionUID = 2015480394894562435L;

	/**
	 * Boleto
	 */
	@ManyToOne(targetEntity = Boleto.class)
	@JoinColumn(name = "fkBoleto")
	private Boleto boleto;

	/**
	 * Usuário de cadastro
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * Arquivo Retorno
	 */
	@ManyToOne(targetEntity = ArquivoRetorno.class)
	@JoinColumn(name = "fkArquivoRetorno")
	private ArquivoRetorno arquivoRetorno;
	
	/**
	 * Número sequencial do movimento, incremental mantido pela instituição bancária
	 */
	private Integer numeroSequencialMovimento;

	/**
	 * Status do movimento: Débito ou Crédito
	 */
	@Enumerated(EnumType.ORDINAL)
	private StatusMovimento statusMovimento;

	/**
	 * Situação do movimento: Pago, Restituído, Cancelado
	 */
	@Enumerated(EnumType.ORDINAL)
	private SituacaoMovimento situacaoMovimento;

	/**
	 * Valor do movimento
	 */
	private Double valorMovimento;

	/**
	 * Data de cadastro do movimento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCadastro;

	/**
	 * Data do movimento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataMovimento;

	/**
	 * Data de credito do movimento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCredito;
	
	/**
	 * Descrição do movimento
	 */
	private String observacao;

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
	 * @return the numeroSequencialMovimento
	 */
	public Integer getNumeroSequencialMovimento() {
		return numeroSequencialMovimento;
	}

	/**
	 * @param numeroSequencialMovimento
	 *            the codigoBanco to set
	 */
	public void setNumeroSequencialMovimento(Integer numeroSequencialMovimento) {
		this.numeroSequencialMovimento = numeroSequencialMovimento;
	}

	/**
	 * @return the statusMovimento
	 */
	public StatusMovimento getStatusMovimento() {
		return statusMovimento;
	}

	/**
	 * @param statusMovimento
	 *            the statusMovimento to set
	 */
	public void setStatusMovimento(StatusMovimento statusMovimento) {
		this.statusMovimento = statusMovimento;
	}

	/**
	 * @return the situacaoMovimento
	 */
	public SituacaoMovimento getSituacaoMovimento() {
		return situacaoMovimento;
	}

	/**
	 * @param situacaoMovimento
	 *            the situacaoMovimento to set
	 */
	public void setSituacaoMovimento(SituacaoMovimento situacaoMovimento) {
		this.situacaoMovimento = situacaoMovimento;
	}

	/**
	 * @return the valorMovimento
	 */
	public Double getValorMovimento() {
		return valorMovimento;
	}

	/**
	 * @param valorMovimento
	 *            the valorMovimento to set
	 */
	public void setValorMovimento(Double valorMovimento) {
		this.valorMovimento = valorMovimento;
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

	/**
	 * @return the dataMovimento
	 */
	public Date getDataMovimento() {
		return dataMovimento;
	}

	/**
	 * @param dataMovimento
	 *            the dataMovimento to set
	 */
	public void setDataMovimento(Date dataMovimento) {
		this.dataMovimento = dataMovimento;
	}

	/**
	 * @return the dataCredito
	 */
	public Date getDataCredito() {
		return dataCredito;
	}

	/**
	 * @param dataCredito the dataCredito to set
	 */
	public void setDataCredito(Date dataCredito) {
		this.dataCredito = dataCredito;
	}

	/**
	 * @return the observacao
	 */
	public String getObservacao() {
		return observacao;
	}

	/**
	 * @param descricao
	 *            the observacao to set
	 */
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}
	
	/**
	 * @return the arquivoRetorno
	 */
	public ArquivoRetorno getArquivoRetorno() {
		return arquivoRetorno;
	}

	/**
	 * @param arquivoRetorno the arquivoRetorno to set
	 */
	public void setArquivoRetorno(ArquivoRetorno arquivoRetorno) {
		this.arquivoRetorno = arquivoRetorno;
	}

	
}
