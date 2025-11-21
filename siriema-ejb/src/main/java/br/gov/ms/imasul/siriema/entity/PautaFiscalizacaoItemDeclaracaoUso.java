package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "f_PautaFiscalizacaoItemDeclaracaoUso")
public class PautaFiscalizacaoItemDeclaracaoUso extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @JoinColumn(name = "declaracaoUso_id")
    @ManyToOne(targetEntity = DeclaracaoUso.class)
    private DeclaracaoUso declaracaoUso;

    @JoinColumn(name = "pautaFiscalizacaoItem_id")
    @ManyToOne(targetEntity = PautaFiscalizacaoItem.class)
    private PautaFiscalizacaoItem pautaFiscalizacaoItem;

    public DeclaracaoUso getDeclaracaoUso() {
        return declaracaoUso;
    }

    public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
        this.declaracaoUso = declaracaoUso;
    }

    public PautaFiscalizacaoItem getPautaFiscalizacaoItem() {
        return pautaFiscalizacaoItem;
    }

    public void setPautaFiscalizacaoItem(PautaFiscalizacaoItem pautaFiscalizacaoItem) {
        this.pautaFiscalizacaoItem = pautaFiscalizacaoItem;
    }
}
