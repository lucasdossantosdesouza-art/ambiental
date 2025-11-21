package br.gov.ms.imasul.siriema.wrapper;


import br.gov.ms.imasul.siriema.domain.AcaoTransacaoCompensacaoTCRAE;
import br.gov.ms.imasul.siriema.entity.MovimentacaoCompensacao;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.util.ObjectUtil;

public class CompensacaoTCRAEWrapper {

    private AcaoTransacaoCompensacaoTCRAE acao;
    private Pessoa usuarioAceiteRecusa;
    private String motivoRecusa;
    private MovimentacaoCompensacao movimentacaoDoacao;
    private boolean isCompensacaoContaCorrentePessoaOrigem = false;

    public CompensacaoTCRAEWrapper(AcaoTransacaoCompensacaoTCRAE acao, Pessoa usuarioAceiteRecusa, String motivoRecusa, MovimentacaoCompensacao movimentacaoDoacao) {
        this.acao = acao;
        this.usuarioAceiteRecusa = usuarioAceiteRecusa;
        this.motivoRecusa = motivoRecusa;
        this.movimentacaoDoacao = movimentacaoDoacao;
    }

    public AcaoTransacaoCompensacaoTCRAE getAcao() {
        return acao;
    }

    public void setAcao(AcaoTransacaoCompensacaoTCRAE acao) {
        this.acao = acao;
    }

    public Pessoa getUsuarioAceiteRecusa() {
        return usuarioAceiteRecusa;
    }

    public void setUsuarioAceiteRecusa(Pessoa usuarioAceiteRecusa) {
        this.usuarioAceiteRecusa = usuarioAceiteRecusa;
    }

    public String getMotivoRecusa() {
        return motivoRecusa;
    }

    public void setMotivoRecusa(String motivoRecusa) {
        this.motivoRecusa = motivoRecusa;
    }

    public MovimentacaoCompensacao getMovimentacaoDoacao() {
        return movimentacaoDoacao;
    }

    public void setMovimentacaoDoacao(MovimentacaoCompensacao movimentacaoDoacao) {
        this.movimentacaoDoacao = movimentacaoDoacao;
    }

    public boolean isCompensacaoContaCorrentePessoaOrigem() {
        if(movimentacaoDoacao != null) {
            return ObjectUtil.allNotNull(movimentacaoDoacao.getContaCorrentePessoaOrigem())
                    && !ObjectUtil.allNotNull(movimentacaoDoacao.getContaCorrenteConpensacao());
        }
        return isCompensacaoContaCorrentePessoaOrigem;
    }
}
