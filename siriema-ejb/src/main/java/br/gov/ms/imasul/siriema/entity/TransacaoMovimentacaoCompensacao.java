package br.gov.ms.imasul.siriema.entity;
import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.domain.SituacaoTransacaoMovimentacaoCompensacao;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import javax.persistence.*;
import java.util.Date;

/**
 * Entidade que representa uma transação de compensação de um CAR
 */
@Entity
@Table(name = "f_TransacaoMovimentacaoCompensacao")
@NamedQueries({
        @NamedQuery(name = "TransacaoMovimentacaoCompensacao.findByTransacaoMovimentacaoCompensacaoId", query = "Select t from TransacaoMovimentacaoCompensacao t where t.id = :id"),
        @NamedQuery(name = "TransacaoMovimentacaoCompensacao.findByMovimentacaoCompensacao", query = "Select tmc from TransacaoMovimentacaoCompensacao tmc "
                                                                                                     +"     inner join MovimentacaoCompensacao mc"
                                                                                                     +" where mc.transacaoMovimentacaoCompensacao.id = tmc.id  "
                                                                                                     +"    and mc.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO "
                                                                                                     +"    and mc.carDestino = :car"),

        @NamedQuery(name = "TransacaoMovimentacaoCompensacao.findAtivaByCAR", query = "Select tmc from TransacaoMovimentacaoCompensacao tmc "
                +" inner join MovimentacaoCompensacao mc"
                +" where mc.transacaoMovimentacaoCompensacao.id = tmc.id  "
                +" and mc.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO "
                +" and mc.carDestino = :car "
                +" and tmc.situacaoTransacaoMovimentacaoCompensacao <> br.gov.ms.imasul.siriema.domain.SituacaoTransacaoMovimentacaoCompensacao.CANCELADA"),

        @NamedQuery(name = "TransacaoMovimentacaoCompensacao.findTransacaoByRazaoAndCarOrigemAndCarDestino", query = "Select tmc from MovimentacaoCompensacao mc "
                +"     join mc.transacaoMovimentacaoCompensacao tmc"
                +"    where mc.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO "
                +"    and mc.carOrigem = :carOrigem and mc.carDestino = :carDestino"),
        @NamedQuery(name = "TransacaoMovimentacaoCompensacao.findTransacoesByTcraeCar", query = "Select tmc from TransacaoMovimentacaoCompensacao tmc "
                +" inner join MovimentacaoCompensacao mc on tmc = mc.transacaoMovimentacaoCompensacao"
                +" inner join ContaCorrenteCompensacao cc on mc.contaCorrenteConpensacao = cc"
                +" inner join TcraeCar tc on cc.tcraeCar = tc"
                +" where tc = :tcraeCar"),
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "TransacaoMovimentacaoCompensacao.buscarProximoNumeroSequence", query = "SELECT NEXT VALUE FOR SequenceRelatorioTransacaoMovimentacaoCompensacao "),
        @NamedNativeQuery(name = "TransacaoMovimentacaoCompensacao.restartarValorSequence", query = "ALTER SEQUENCE SequenceRelatorioTransacaoMovimentacaoCompensacao RESTART WITH 1")})
public class TransacaoMovimentacaoCompensacao extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Motivo da recusa caso transação seja recusada
     */
    private String motivoRecusa;

    /**
     * Data de aceite ou recusa da transação
     */
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataAceiteRecusa;

    /**
     * Enum de situação da transação: [PENDENTE, ACEITA ou RECUSADA]
     */
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "situacaoTransacaoMovimentacaoCompensacao")
    private SituacaoTransacaoMovimentacaoCompensacao situacaoTransacaoMovimentacaoCompensacao;

    /**
     * Id do usuário logado responsável pelo aceite ou recusa
     */
    @PessoaLoggedIn
    @JoinColumn(name = "responsavelAceiteRecusa_id")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa pessoa;

    @OneToOne(mappedBy = "transacaoMovimentacaoCompensacao")
    private SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE;

    /**
     * Caminho da Solicitação de Compensação no servidor
     */
    private String caminhoRelatorioSolicitacaoCompensacao;

    /**
     * Caminho do Termo de Compensação no servidor
     */
    private String caminhoRelatorioTermoCompensacao;

    /**
     * Sequence do relatório de compensação TCRAE
     */
    private Integer numeroRelatorio;

    @SQLDate(message = " - A data informada não é válida.")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataHoraAprovacao;

    /**
     *
     */
    @JoinColumn(name = "responsavelAprovacao")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa responsavelAprovacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataAceiteRecusaTransacao;

    @JoinColumn(name = "tecnicoResponsavelAceiteRecusaTransacao_id")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa tecnicoResponsavelAceiteRecusaTransacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataVencimentoCompensacao;

    @JoinColumn(name = "requerentePrincipal")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa requerentePrincipal;

    private String codigoSeguranca;

    public String getMotivoRecusa() {
        return motivoRecusa;
    }

    public void setMotivoRecusa(String motivoRecusa) {
        this.motivoRecusa = motivoRecusa;
    }

    public Date getDataAceiteRecusa() {
        return dataAceiteRecusa;
    }

    public void setDataAceiteRecusa(Date dataAceiteRecusa) {
        this.dataAceiteRecusa = dataAceiteRecusa;
    }

    public SituacaoTransacaoMovimentacaoCompensacao getSituacaoTransacaoMovimentacaoCompensacao() {
        return situacaoTransacaoMovimentacaoCompensacao;
    }

    public void setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao situacaoTransacaoMovimentacaoCompensacao) {
        this.situacaoTransacaoMovimentacaoCompensacao = situacaoTransacaoMovimentacaoCompensacao;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }


    public String getCaminhoRelatorioSolicitacaoCompensacao() {
        return caminhoRelatorioSolicitacaoCompensacao;
    }

    public void setCaminhoRelatorioSolicitacaoCompensacao(String caminhoRelatorioSolicitacaoCompensacao) {
        this.caminhoRelatorioSolicitacaoCompensacao = caminhoRelatorioSolicitacaoCompensacao;
    }

    public String getCaminhoRelatorioTermoCompensacao() {
        return caminhoRelatorioTermoCompensacao;
    }

    public void setCaminhoRelatorioTermoCompensacao(String caminhoRelatorioTermoCompensacao) {
        this.caminhoRelatorioTermoCompensacao = caminhoRelatorioTermoCompensacao;
    }

    public Integer getNumeroRelatorio() {
        return numeroRelatorio;
    }

    public void setNumeroRelatorio(Integer numeroRelatorio) {
        this.numeroRelatorio = numeroRelatorio;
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

    public SolicitacaoCancelamentoTCRAE getSolicitacaoCancelamentoTCRAE() {
        return solicitacaoCancelamentoTCRAE;
    }

    public void setSolicitacaoCancelamentoTCRAE(SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE) {
        this.solicitacaoCancelamentoTCRAE = solicitacaoCancelamentoTCRAE;
    }

    public Date getDataAceiteRecusaTransacao() {
        return dataAceiteRecusaTransacao;
    }

    public void setDataAceiteRecusaTransacao(Date dataAceiteRecusaTransacao) {
        this.dataAceiteRecusaTransacao = dataAceiteRecusaTransacao;
    }

    public Pessoa getTecnicoResponsavelAceiteRecusaTransacao() {
        return tecnicoResponsavelAceiteRecusaTransacao;
    }

    public void setTecnicoResponsavelAceiteRecusaTransacao(Pessoa tecnicoResponsavelAceiteRecusaTransacao) {
        this.tecnicoResponsavelAceiteRecusaTransacao = tecnicoResponsavelAceiteRecusaTransacao;
    }

    public Date getDataVencimentoCompensacao() {
        return dataVencimentoCompensacao;
    }

    public void setDataVencimentoCompensacao(Date dataVencimentoCompensacao) {
        this.dataVencimentoCompensacao = dataVencimentoCompensacao;
    }

    public String getCodigoSeguranca() {
        return codigoSeguranca;
    }

    public void setCodigoSeguranca(String codigoSeguranca) {
        this.codigoSeguranca = codigoSeguranca;
    }

    public Pessoa getRequerentePrincipal() {
        return requerentePrincipal;
    }

    public void setRequerentePrincipal(Pessoa requerentePrincipal) {
        this.requerentePrincipal = requerentePrincipal;
    }
}
