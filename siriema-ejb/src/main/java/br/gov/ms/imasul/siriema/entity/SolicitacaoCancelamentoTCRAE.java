package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.SituacaoSolicitacaoCancelamentoTCRAE;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "f_SolicitacaoCancelamentoTCRAE")
@NamedQueries({
		@NamedQuery(name = "SolicitacaoCancelamentoTCRAE.findByTransacao",
				query = " select tmc.solicitacaoCancelamentoTCRAE "+
						"  from MovimentacaoCompensacao mc join "+
						"  mc.transacaoMovimentacaoCompensacao tmc join" +
						"  tmc.solicitacaoCancelamentoTCRAE sct"+
						" where sct.transacaoMovimentacaoCompensacao = :transacaoMovimentacao" +
						"	and mc.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO"),
		@NamedQuery(name = "SolicitacaoCancelamentoTCRAE.findSolicitacoesCancelamentoTcraeAndSituacaoSolicitacao",
				query = "      select tmc.solicitacaoCancelamentoTCRAE "+
						"      from MovimentacaoCompensacao mc join "+
						"      mc.transacaoMovimentacaoCompensacao tmc join tmc.solicitacaoCancelamentoTCRAE sct"+
						"      where mc.carDestino = :car " +
						"	   and mc.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO" +
						"	   and sct.situacaoSolicitacaoCancelamentoTCRAE = :situacaoSolicitacaoCancelamentoTCRAE	")

})
public class SolicitacaoCancelamentoTCRAE extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	private String caminhoRelatorioSolicitacaoCancelamento;

	private String caminhoRelatorioTermoCancelamento;

	private String motivo;

	@JoinColumn(name = "transacaoMovimentacaoCompensacao_id")
	@OneToOne(targetEntity = TransacaoMovimentacaoCompensacao.class)
	private TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao;

	@Column(name = "situacaoSolicitacaoCancelamentoTCRAE_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoSolicitacaoCancelamentoTCRAE situacaoSolicitacaoCancelamentoTCRAE;

	@JoinColumn(name = "fkPessoaResponsavelCriacao")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoaResponsavelCriacao;

	private Integer numeroRelatorio;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAceiteRecusaSolicitacaoCancelamento;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAceiteRecusaTermoCancelamento;

	@JoinColumn(name = "tecnicoResponsavelAceiteRecusaSolicitacaoCancelamento_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa tecnicoResponsavelAceiteRecusaSolicitacaoCancelamento;

	@JoinColumn(name = "tecnicoResponsavelAceiteRecusaTermoCancelamento_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa tecnicoResponsavelAceiteRecusaTermoCancelamento;

	private String codigoSeguranca;

	public TransacaoMovimentacaoCompensacao getTransacaoMovimentacaoCompensacao() {
		return transacaoMovimentacaoCompensacao;
	}

	public void setTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
		this.transacaoMovimentacaoCompensacao = transacaoMovimentacaoCompensacao;
	}

	public void setSituacaoSolicitacaoCancelamentoTCRAE(SituacaoSolicitacaoCancelamentoTCRAE situacaoSolicitacaoCancelamentoTCRAE) {
		this.situacaoSolicitacaoCancelamentoTCRAE = situacaoSolicitacaoCancelamentoTCRAE;
	}

	public SituacaoSolicitacaoCancelamentoTCRAE getSituacaoSolicitacaoCancelamentoTCRAE() {
		return situacaoSolicitacaoCancelamentoTCRAE;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public String getCaminhoRelatorioSolicitacaoCancelamento() {
		return caminhoRelatorioSolicitacaoCancelamento;
	}

	public void setCaminhoRelatorioSolicitacaoCancelamento(String caminhoRelatorioSolicitacaoCancelamento) {
		this.caminhoRelatorioSolicitacaoCancelamento = caminhoRelatorioSolicitacaoCancelamento;
	}

	public String getCaminhoRelatorioTermoCancelamento() {
		return caminhoRelatorioTermoCancelamento;
	}

	public void setCaminhoRelatorioTermoCancelamento(String caminhoRelatorioTermoCancelamento) {
		this.caminhoRelatorioTermoCancelamento = caminhoRelatorioTermoCancelamento;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public Pessoa getPessoaResponsavelCriacao() {
		return pessoaResponsavelCriacao;
	}

	public void setPessoaResponsavelCriacao(Pessoa pessoaResponsavelCriacao) {
		pessoaResponsavelCriacao = pessoaResponsavelCriacao;
	}

	public Integer getNumeroRelatorio() {
		return numeroRelatorio;
	}

	public void setNumeroRelatorio(Integer numeroRelatorio) {
		this.numeroRelatorio = numeroRelatorio;
	}

	public Date getDataAceiteRecusaSolicitacaoCancelamento() {
		return dataAceiteRecusaSolicitacaoCancelamento;
	}

	public void setDataAceiteRecusaSolicitacaoCancelamento(Date dataAceiteRecusaSolicitacaoCancelamento) {
		this.dataAceiteRecusaSolicitacaoCancelamento = dataAceiteRecusaSolicitacaoCancelamento;
	}

	public Date getDataAceiteRecusaTermoCancelamento() {
		return dataAceiteRecusaTermoCancelamento;
	}

	public void setDataAceiteRecusaTermoCancelamento(Date dataAceiteRecusaTermoCancelamento) {
		this.dataAceiteRecusaTermoCancelamento = dataAceiteRecusaTermoCancelamento;
	}

	public Pessoa getTecnicoResponsavelAceiteRecusaSolicitacaoCancelamento() {
		return tecnicoResponsavelAceiteRecusaSolicitacaoCancelamento;
	}

	public void setTecnicoResponsavelAceiteRecusaSolicitacaoCancelamento(Pessoa tecnicoResponsavelAceiteRecusaSolicitacaoCancelamento) {
		this.tecnicoResponsavelAceiteRecusaSolicitacaoCancelamento = tecnicoResponsavelAceiteRecusaSolicitacaoCancelamento;
	}

	public Pessoa getTecnicoResponsavelAceiteRecusaTermoCancelamento() {
		return tecnicoResponsavelAceiteRecusaTermoCancelamento;
	}

	public void setTecnicoResponsavelAceiteRecusaTermoCancelamento(Pessoa tecnicoResponsavelAceiteRecusaTermoCancelamento) {
		this.tecnicoResponsavelAceiteRecusaTermoCancelamento = tecnicoResponsavelAceiteRecusaTermoCancelamento;
	}

	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}
}
		