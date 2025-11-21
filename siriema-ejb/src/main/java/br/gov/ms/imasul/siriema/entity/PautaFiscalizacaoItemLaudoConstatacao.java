package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "f_PautaFiscalizacaoItemLaudoConstatacao")
public class PautaFiscalizacaoItemLaudoConstatacao extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @JoinColumn(name = "laudoConstatacao_id")
    @ManyToOne(targetEntity = LaudoConstatacao.class)
    private LaudoConstatacao laudoConstatacao;

    @JoinColumn(name = "pautaFiscalizacaoItem_id")
    @ManyToOne(targetEntity = PautaFiscalizacaoItem.class)
    private PautaFiscalizacaoItem pautaFiscalizacaoItem;

    public LaudoConstatacao getLaudoConstatacao() {
        return laudoConstatacao;
    }

    public void setLaudoConstatacao(LaudoConstatacao laudoConstatacao) {
        this.laudoConstatacao = laudoConstatacao;
    }

    public PautaFiscalizacaoItem getPautaFiscalizacaoItem() {
        return pautaFiscalizacaoItem;
    }

    public void setPautaFiscalizacaoItem(PautaFiscalizacaoItem pautaFiscalizacaoItem) {
        this.pautaFiscalizacaoItem = pautaFiscalizacaoItem;
    }
}
