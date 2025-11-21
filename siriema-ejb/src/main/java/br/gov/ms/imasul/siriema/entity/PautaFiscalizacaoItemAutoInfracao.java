package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "f_PautaFiscalizacaoItemAutoInfracao")
public class PautaFiscalizacaoItemAutoInfracao extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @JoinColumn(name = "autoInfracao_id")
    @ManyToOne(targetEntity = AutoInfracao.class)
    private AutoInfracao autoInfracao;

    @JoinColumn(name = "pautaFiscalizacaoItem_id")
    @ManyToOne(targetEntity = PautaFiscalizacaoItem.class)
    private PautaFiscalizacaoItem pautaFiscalizacaoItem;

    public AutoInfracao getAutoInfracao() {
        return autoInfracao;
    }

    public void setAutoInfracao(AutoInfracao autoInfracao) {
        this.autoInfracao = autoInfracao;
    }

    public PautaFiscalizacaoItem getPautaFiscalizacaoItem() {
        return pautaFiscalizacaoItem;
    }

    public void setPautaFiscalizacaoItem(PautaFiscalizacaoItem pautaFiscalizacaoItem) {
        this.pautaFiscalizacaoItem = pautaFiscalizacaoItem;
    }
}
