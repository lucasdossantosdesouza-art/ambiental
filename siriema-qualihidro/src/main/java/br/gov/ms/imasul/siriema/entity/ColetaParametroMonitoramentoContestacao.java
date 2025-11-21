package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.ResultadoParametroMonitoramento;
import br.gov.ms.imasul.siriema.domain.SituacaoContestacaoColeta;
import br.gov.ms.imasul.siriema.domain.SituacaoParametroMonitoramento;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Entidade que representa os Contestações dos Parâmetros de Monitoramento selecionados para Coleta.
 */
@Entity
@Table(name = "f_ColetaParametroMonitoramentoContestacao")
@NamedQueries({
        @NamedQuery(name = "ColetaParametroMonitoramentoContestacao.findAllByColetaParametroMonitoramento", query = "SELECT cpmc from ColetaParametroMonitoramentoContestacao cpmc WHERE cpmc.coletaParametroMonitoramento = :coletaParametroMonitoramento"),
        @NamedQuery(name = "ColetaParametroMonitoramentoContestacao.findAllPendentesByColetaParametroMonitoramento", query = "SELECT cpmc from ColetaParametroMonitoramentoContestacao cpmc WHERE cpmc.coletaParametroMonitoramento = :coletaParametroMonitoramento AND cpmc.situacaoContestacaoColeta = :situacao "),
        @NamedQuery(name = "ColetaParametroMonitoramentoContestacao.findAllByColetaParametroMonitoramentoAndDeterminacao", query = "SELECT cpmc from ColetaParametroMonitoramentoContestacao cpmc WHERE cpmc.coletaParametroMonitoramento = :coletaParametroMonitoramento AND cpmc.situacaoContestacaoColeta = br.gov.ms.imasul.siriema.domain.SituacaoContestacaoColeta.PENDENTE AND cpmc.coletaParametroMonitoramento.parametroMonitoramento.determinacaoValor = :determinacao")
})
public class ColetaParametroMonitoramentoContestacao extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Descricao da Contestacao do Parâmetro de Monitoramento coletado.
	 */
	private String descricao;

    /**
     * Valor contestado do Parâmetro de Monitoramento coletado.
     */
    private String valorContestado;

	/**
	 * Amostra no qual o Parâmetro de Monitoramento será analisado.
	 */
	@JoinColumn(name = "coletaParametroMonitoramento_id")
	@ManyToOne(targetEntity = ColetaParametroMonitoramento.class)
	private ColetaParametroMonitoramento coletaParametroMonitoramento;

	/**
	 * Identifica a Situação da Contestação do Parâmetro de Monitoramento Coletado.
	 */
	@Column(name = "situacaoContestacaoColeta_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoContestacaoColeta situacaoContestacaoColeta;

    /**
     * Identifica a Data e hora da Contestação do Parâmetro de Monitoramento Coletado.
     */
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataContestacao;

    /**
     * Identifica a Pessoa responsável por contestar o Parâmetro de Monitoramento Coletado.
     */
    @JoinColumn(name = "responsavelContestacao_id")
    @ManyToOne(targetEntity = PessoaFisica.class)
    private PessoaFisica responsavelContestacao;

    /**
     * Identifica a Data e hora da Alteração da Contestação do Parâmetro de Monitoramento Coletado.
     */
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataAlteracaoContestacao;

    /**
     * Identifica a Pessoa responsável por contestar o Parâmetro de Monitoramento Coletado.
     */
    @JoinColumn(name = "responsavelAlteracaoContestacao_id")
    @ManyToOne(targetEntity = PessoaFisica.class)
    private PessoaFisica responsavelAlteracaoContestacao;

    public ColetaParametroMonitoramentoContestacao() {
    }

    public ColetaParametroMonitoramentoContestacao(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        this();
	    this.coletaParametroMonitoramento = coletaParametroMonitoramento;
	}

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ColetaParametroMonitoramento getColetaParametroMonitoramento() {
        return coletaParametroMonitoramento;
    }

    public void setColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        this.coletaParametroMonitoramento = coletaParametroMonitoramento;
    }

    public SituacaoContestacaoColeta getSituacaoContestacaoColeta() {
        return situacaoContestacaoColeta;
    }

    public void setSituacaoContestacaoColeta(SituacaoContestacaoColeta situacaoContestacaoColeta) {
        this.situacaoContestacaoColeta = situacaoContestacaoColeta;
    }

    public Date getDataContestacao() {
        return dataContestacao;
    }

    public void setDataContestacao(Date dataContestacao) {
        this.dataContestacao = dataContestacao;
    }

    public PessoaFisica getResponsavelContestacao() {
        return responsavelContestacao;
    }

    public void setResponsavelContestacao(PessoaFisica responsavelContestacao) {
        this.responsavelContestacao = responsavelContestacao;
    }

    public Date getDataAlteracaoContestacao() {
        return dataAlteracaoContestacao;
    }

    public void setDataAlteracaoContestacao(Date dataAlteracaoContestacao) {
        this.dataAlteracaoContestacao = dataAlteracaoContestacao;
    }

    public PessoaFisica getResponsavelAlteracaoContestacao() {
        return responsavelAlteracaoContestacao;
    }

    public void setResponsavelAlteracaoContestacao(PessoaFisica responsavelAlteracaoContestacao) {
        this.responsavelAlteracaoContestacao = responsavelAlteracaoContestacao;
    }

    public String getValorContestado() {
        return valorContestado;
    }

    public void setValorContestado(String valorContestado) {
        this.valorContestado = valorContestado;
    }
}