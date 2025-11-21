package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao;
import br.gov.ms.imasul.siriema.domain.SituacaoTransferencia;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.ContaCorrentePessoaRepository;
import br.gov.ms.imasul.siriema.repository.MovimentacaoCompensacaoRepository;
import br.gov.ms.imasul.siriema.repository.TransferenciaCotasTCRAERepository;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.ValorSaldoUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.util.EnumSet;
import java.util.List;

@Default
@Stateless(name = "ContaCorrentePessoaBO")
@Local(IContaCorrentePessoaBO.class)
public class ContaCorrentePessoaBO extends BaseBO<ContaCorrentePessoa> implements IContaCorrentePessoaBO {

    @Inject
    protected MovimentacaoCompensacaoRepository movimentacaoCompensacaoRepository;

    @Inject
    protected TransferenciaCotasTCRAERepository transferenciaCotasTCRAERepository;

    @Override
    public Double calculaSaldoAtualTransferencia(ContaCorrentePessoa conta) {
        Double saldoAlocado = 0.0d;

        saldoAlocado += getSaldoMovimentacoes(conta, saldoAlocado);
        saldoAlocado = getSaldoTransferencias(conta, saldoAlocado);

        return ValorSaldoUtil.ajustaValorCom5CasasDecimais(conta.getSaldo() - saldoAlocado);
    }

    @Override
    public List<TransferenciaCotasTCRAE> findAllTransferenciasTCRAE(ContaCorrentePessoa contaCorrentePessoaOrigem,
                                                                    EnumSet<SituacaoTransferencia> situacoes) {
        return transferenciaCotasTCRAERepository.findTransferenciaCotasTCRAEByContaCorrentePessoaOrigemAndSituacoes(contaCorrentePessoaOrigem, situacoes);
    }

    @Override
    public List<MovimentacaoCompensacao> findAllMovimentacoesTransferenciaTCRAE(ContaCorrentePessoa contaCorrentePessoaDestino,
                                                                                EnumSet<SituacaoMovimentoCompensacao> situacoes) {
        return movimentacaoCompensacaoRepository.findMovimentacoesByContaCorrentePessoaAndSituacoes(contaCorrentePessoaDestino, situacoes);
    }

    public TipoAlternativaCompensacaoCar getTipoAlternativaCompensacaoCar() {
        return TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE;
    }

    private Double getSaldoMovimentacoes(ContaCorrentePessoa conta, Double saldoAlocado) {
        List<MovimentacaoCompensacao> movimentacoes = findAllMovimentacoesTransferenciaTCRAE(conta, EnumSet.of(SituacaoMovimentoCompensacao.APROVADO,
                SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO));
        for (MovimentacaoCompensacao movimentacao : movimentacoes) {
            saldoAlocado += movimentacao.getValor();
        }
        return saldoAlocado;
    }

    private Double getSaldoTransferencias(ContaCorrentePessoa conta, Double saldoAlocado) {
        List<TransferenciaCotasTCRAE> transferencias = findAllTransferenciasTCRAE(conta, EnumSet.of(SituacaoTransferencia.APROVADA,
                SituacaoTransferencia.ACEITA, SituacaoTransferencia.AGUARDANDODOCUMENTACAO, SituacaoTransferencia.ENVIADA,
                SituacaoTransferencia.DOCUMENTACAORESPONDIDA));
        if(ObjectUtil.allNotNull(transferencias)) {
            for (TransferenciaCotasTCRAE transferencia : transferencias) {
                saldoAlocado += transferencia.getSaldo();
            }
        }
        return saldoAlocado;
    }
}
