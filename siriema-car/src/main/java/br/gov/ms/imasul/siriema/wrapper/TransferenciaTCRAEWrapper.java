package br.gov.ms.imasul.siriema.wrapper;

import br.gov.ms.imasul.siriema.entity.MovimentacaoCompensacao;
import br.gov.ms.imasul.siriema.entity.TransferenciaCotasTCRAE;

import java.io.Serializable;

public class TransferenciaTCRAEWrapper implements Serializable {

    private static final long serialVersionUID = 1L;

    private MovimentacaoCompensacao movimentacaoCompensacao;
    private TransferenciaCotasTCRAE transferenciaCotasTCRAE;

    public TransferenciaTCRAEWrapper() {
    }

    public TransferenciaTCRAEWrapper(MovimentacaoCompensacao movimentacaoCompensacao) {
        super();
        this.movimentacaoCompensacao = movimentacaoCompensacao;
    }

    public TransferenciaTCRAEWrapper(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        super();
        this.transferenciaCotasTCRAE = transferenciaCotasTCRAE;
    }

    public MovimentacaoCompensacao getMovimentacaoCompensacao() {
        return movimentacaoCompensacao;
    }

    public void setMovimentacaoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao) {
        this.movimentacaoCompensacao = movimentacaoCompensacao;
    }

    public TransferenciaCotasTCRAE getTransferenciaCotasTCRAE() {
        return transferenciaCotasTCRAE;
    }

    public void setTransferenciaCotasTCRAE(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        this.transferenciaCotasTCRAE = transferenciaCotasTCRAE;
    }
}
