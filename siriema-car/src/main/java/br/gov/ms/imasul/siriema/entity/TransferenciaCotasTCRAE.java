package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.domain.SituacaoTransferencia;
import br.gov.ms.imasul.siriema.domain.TipoTransferencia;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "f_TransferenciaCotasTCRAE")
@NamedNativeQueries({
		@NamedNativeQuery(name = "TransferenciaCotasTCRAE.buscarProximoNumeroSequence", query = "SELECT NEXT VALUE FOR SequenceTransferenciaCotasTCRAE"),
		@NamedNativeQuery(name = "TransferenciaCotasTCRAE.restartarValorSequence", query = "ALTER SEQUENCE SequenceTransferenciaCotasTCRAE RESTART WITH 1")
})
@NamedQueries({
		@NamedQuery(name = "TransferenciaCotasTCRAE.findAllByPessoaLogada", query = "Select t From TransferenciaCotasTCRAE t " +
				"JOIN ContaCorrentePessoa ccp ON t.contaCorrentePessoaDestino = ccp where ccp.pessoa = :pessoa order by t.id desc"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.countByPessoaLogada", query = "Select count(t) From TransferenciaCotasTCRAE t " +
				"JOIN ContaCorrentePessoa ccp ON t.contaCorrentePessoaDestino = ccp where ccp.pessoa = :pessoa"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.findNumeroTermoByContaCorrenteCarOrigem", query = "Select t From TransferenciaCotasTCRAE t " +
				"where t.contaCorrentePessoaDestino = :contaCorrentePessoaOrigem"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.findByNumeroTermo", query = "Select t From TransferenciaCotasTCRAE t where t.numero = :numeroTermo " +
				"and t.situacaoTransferencia not in (br.gov.ms.imasul.siriema.domain.SituacaoTransferencia.CANCELADA," +
				"br.gov.ms.imasul.siriema.domain.SituacaoTransferencia.PENDENTE, br.gov.ms.imasul.siriema.domain.SituacaoTransferencia.RECUSADA)"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.findTransferenciaCotasTCRAEByContaCorrenteCAROrigemAndSituacoes", query = "Select t From TransferenciaCotasTCRAE t " +
				"where t.contaCorrenteCarOrigem = :contaCorrenteCarOrigem and t.situacaoTransferencia in :situacoes"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.findTransferenciaCotasTCRAEByContaCorrentePessoaDestinoAndSituacoes", query = "Select t From TransferenciaCotasTCRAE t " +
				"where t.contaCorrentePessoaOrigem = :contaCorrentePessoaDestino and t.situacaoTransferencia in :situacoes"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.findAllTransferenciasByTCRAEAndNotInSituacoes", query = "Select t From TransferenciaCotasTCRAE t " +
				"Join t.contaCorrenteCarOrigem ccc where ccc.tcraeCar = :tcraeCar and t.situacaoTransferencia not in :situacoes"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.findAllTransferenciaCotasTCRAEBySituacaoAndCAROrigemNotNull", query = "Select t From TransferenciaCotasTCRAE t " +
				"where t.contaCorrenteCarOrigem is not null and t.situacaoTransferencia in :situacoes"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.findAllTransferenciaCotasTCRAEByContaAndTcrae",
				query = "Select t From TransferenciaCotasTCRAE t " +
				"Join t.contaCorrenteCarOrigem ccc " +
				"Join ccc.tcraeCar tc where tc = :tcrae"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.findNumeroTransferenciaByTransacaoMovimentacaoCompensacao", query = "SELECT tft.numero"+
				" FROM TransferenciaCotasTCRAE tft"+
				" INNER JOIN ContaCorrentePessoa ccp on tft.contaCorrentePessoaDestino = ccp"+
				" INNER JOIN MovimentacaoCompensacao mc ON ccp = mc.contaCorrentePessoaOrigem "+
				" WHERE mc.transacaoMovimentacaoCompensacao = :transacaoMovimentacaoCompensacao"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.findTransferenciaByTransacaoMovimentacaoCompensacao", query = "SELECT tft"+
				" FROM TransferenciaCotasTCRAE tft"+
				" INNER JOIN ContaCorrentePessoa ccp on tft.contaCorrentePessoaDestino = ccp"+
				" INNER JOIN MovimentacaoCompensacao mc ON ccp = mc.contaCorrentePessoaOrigem "+
				" WHERE mc.transacaoMovimentacaoCompensacao = :transacaoMovimentacaoCompensacao"),
		@NamedQuery(name = "TransferenciaCotasTCRAE.findTransferenciaByAntecessora",
				query = "SELECT tft FROM TransferenciaCotasTCRAE tft"+
						" WHERE tft.contaCorrentePessoaDestino = :contaCorrentePessoaDestino")
})
public class TransferenciaCotasTCRAE extends BaseEntity {

	private static final long serialVersionUID = 1L;

	private Double saldo;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	private String numero;

	@Enumerated(EnumType.ORDINAL)
	@Column(name = "situacao_id")
	private SituacaoTransferencia situacaoTransferencia;

	@Enumerated(EnumType.ORDINAL)
	@Column(name = "tipoTransferencia_id")
	private TipoTransferencia tipoTransferencia;

	@ManyToOne
	@JoinColumn(name = "contaCorrenteCarOrigem_id")
	private ContaCorrenteCompensacao contaCorrenteCarOrigem;

	@ManyToOne
	@JoinColumn(name = "contaCorrentePessoaOrigem_id")
	private ContaCorrentePessoa contaCorrentePessoaOrigem;

	@ManyToOne
	@JoinColumn(name = "contaCorrentePessoaDestino_id")
	private ContaCorrentePessoa contaCorrentePessoaDestino;

	private String caminhoSolicitacao;

	private String caminhoTermo;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAceiteRecusa;

	@PessoaLoggedIn
	@JoinColumn(name = "responsavelAceiteRecusa_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavelAceiteRecusa;

	private String motivoRecusa;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAceiteRecusaTransferencia;

	@JoinColumn(name = "tecnicoResponsavelAceiteRecusaTransferencia_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa tecnicoResponsavelAceiteRecusaTransferencia;

	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraAprovacao;

	@JoinColumn(name = "responsavelAprovacao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavelAprovacao;

	@ManyToOne
	@JoinColumn(name = "transferenciaOrigem_id")
	private TransferenciaCotasTCRAE transferenciaOrigem;

	private String codigoSeguranca;

	public TransferenciaCotasTCRAE() {
	}

	public TransferenciaCotasTCRAE(String numero, Double saldo, Date dataCriacao, SituacaoTransferencia situacaoTransferencia,
								   TipoTransferencia tipoTransferencia, ContaCorrenteCompensacao contaCorrenteCarOrigem,
								   ContaCorrentePessoa contaCorrentePessoaOrigem, ContaCorrentePessoa contaCorrentePessoaDestino,
								   TransferenciaCotasTCRAE transferenciaOrigem) {
		this.saldo = saldo;
		this.numero = numero;
		this.dataCriacao = dataCriacao;
		this.situacaoTransferencia = situacaoTransferencia;
		this.tipoTransferencia = tipoTransferencia;
		this.contaCorrenteCarOrigem = contaCorrenteCarOrigem;
		this.contaCorrentePessoaOrigem = contaCorrentePessoaOrigem;
		this.contaCorrentePessoaDestino = contaCorrentePessoaDestino;
		this.transferenciaOrigem = transferenciaOrigem;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public SituacaoTransferencia getSituacaoTransferencia() {
		return situacaoTransferencia;
	}

	public void setSituacaoTransferencia(SituacaoTransferencia situacaoTransferencia) {
		this.situacaoTransferencia = situacaoTransferencia;
	}

	public TipoTransferencia getTipoTransferencia() {
		return tipoTransferencia;
	}

	public void setTipoTransferencia(TipoTransferencia tipoTransferencia) {
		this.tipoTransferencia = tipoTransferencia;
	}

	public ContaCorrenteCompensacao getContaCorrenteCarOrigem() {
		return contaCorrenteCarOrigem;
	}

	public void setContaCorrenteCarOrigem(ContaCorrenteCompensacao contaCorrenteCarOrigem) {
		this.contaCorrenteCarOrigem = contaCorrenteCarOrigem;
	}

	public ContaCorrentePessoa getContaCorrentePessoaOrigem() {
		return contaCorrentePessoaOrigem;
	}

	public void setContaCorrentePessoaOrigem(ContaCorrentePessoa contaCorrentePessoaOrigem) {
		this.contaCorrentePessoaOrigem = contaCorrentePessoaOrigem;
	}

	public ContaCorrentePessoa getContaCorrentePessoaDestino() {
		return contaCorrentePessoaDestino;
	}

	public void setContaCorrentePessoaDestino(ContaCorrentePessoa contaCorrentePessoaDestino) {
		this.contaCorrentePessoaDestino = contaCorrentePessoaDestino;
	}

	public String getCaminhoSolicitacao() {
		return caminhoSolicitacao;
	}

	public void setCaminhoSolicitacao(String caminhoSolicitacao) {
		this.caminhoSolicitacao = caminhoSolicitacao;
	}

	public String getCaminhoTermo() {
		return caminhoTermo;
	}

	public void setCaminhoTermo(String caminhoTermo) {
		this.caminhoTermo = caminhoTermo;
	}

	public Date getDataAceiteRecusa() {
		return dataAceiteRecusa;
	}

	public void setDataAceiteRecusa(Date dataAceiteRecusa) {
		this.dataAceiteRecusa = dataAceiteRecusa;
	}

	public Pessoa getResponsavelAceiteRecusa() {
		return responsavelAceiteRecusa;
	}

	public void setResponsavelAceiteRecusa(Pessoa responsavelAceiteRecusa) {
		this.responsavelAceiteRecusa = responsavelAceiteRecusa;
	}

	public String getMotivoRecusa() {
		return motivoRecusa;
	}

	public void setMotivoRecusa(String motivoRecusa) {
		this.motivoRecusa = motivoRecusa;
	}

	public Date getDataAceiteRecusaTransferencia() {
		return dataAceiteRecusaTransferencia;
	}

	public void setDataAceiteRecusaTransferencia(Date dataAceiteRecusaTransferencia) {
		this.dataAceiteRecusaTransferencia = dataAceiteRecusaTransferencia;
	}

	public Pessoa getTecnicoResponsavelAceiteRecusaTransferencia() {
		return tecnicoResponsavelAceiteRecusaTransferencia;
	}

	public void setTecnicoResponsavelAceiteRecusaTransferencia(Pessoa tecnicoResponsavelAceiteRecusaTransferencia) {
		this.tecnicoResponsavelAceiteRecusaTransferencia = tecnicoResponsavelAceiteRecusaTransferencia;
	}

	public Date getDataHoraAprovacao() {
		return dataHoraAprovacao;
	}

	public void setDataHoraAprovacao(Date dataHoraAprovacao) {
		this.dataHoraAprovacao = dataHoraAprovacao;
	}

	public Pessoa getResponsavelAprovacao() {
		return responsavelAprovacao;
	}

	public void setResponsavelAprovacao(Pessoa responsavelAprovacao) {
		this.responsavelAprovacao = responsavelAprovacao;
	}

	public TransferenciaCotasTCRAE getTransferenciaOrigem() {
		return transferenciaOrigem;
	}

	public void setTransferenciaOrigem(TransferenciaCotasTCRAE transferenciaOrigem) {
		this.transferenciaOrigem = transferenciaOrigem;
	}

	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}
}
		