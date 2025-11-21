package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "f_PautaFiscalizacaoItemNotificacao")
public class PautaFiscalizacaoItemNotificacao extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @JoinColumn(name = "notificacao_id")
    @ManyToOne(targetEntity = NotificacaoFiscal.class)
    private NotificacaoFiscal notificacao;

    @JoinColumn(name = "pautaFiscalizacaoItem_id")
    @ManyToOne(targetEntity = PautaFiscalizacaoItem.class)
    private PautaFiscalizacaoItem pautaFiscalizacaoItem;

    public NotificacaoFiscal getNotificacao() {
        return notificacao;
    }

    public void setNotificacao(NotificacaoFiscal notificacao) {
        this.notificacao = notificacao;
    }

    public PautaFiscalizacaoItem getPautaFiscalizacaoItem() {
        return pautaFiscalizacaoItem;
    }

    public void setPautaFiscalizacaoItem(PautaFiscalizacaoItem pautaFiscalizacaoItem) {
        this.pautaFiscalizacaoItem = pautaFiscalizacaoItem;
    }
}
