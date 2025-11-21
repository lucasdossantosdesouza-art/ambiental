package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao;
import br.gov.ms.imasul.siriema.domain.SituacaoTransferencia;
import br.gov.ms.imasul.siriema.entity.ContaCorrentePessoa;
import br.gov.ms.imasul.siriema.entity.MovimentacaoCompensacao;
import br.gov.ms.imasul.siriema.entity.TransferenciaCotasTCRAE;
import br.gov.ms.sgi.crud.bo.IBaseBO;

import javax.ejb.Local;
import java.util.EnumSet;
import java.util.List;

/**
 *
 */
@Local
public interface IContaCorrentePessoaBO extends IBaseBO<ContaCorrentePessoa> {

    Double calculaSaldoAtualTransferencia(ContaCorrentePessoa conta);

    List<TransferenciaCotasTCRAE> findAllTransferenciasTCRAE(ContaCorrentePessoa contaCorrentePessoaOrigem, EnumSet<SituacaoTransferencia> situacoes);

    List<MovimentacaoCompensacao> findAllMovimentacoesTransferenciaTCRAE(ContaCorrentePessoa contacontaCorrentePessoaOrigem, EnumSet<SituacaoMovimentoCompensacao> situacoes);
}
			