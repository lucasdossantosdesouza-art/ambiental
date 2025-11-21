package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "f_PautaFiscalizacaoItemAnexo")
public class PautaFiscalizacaoItemAnexo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String arquivo;

    private String nomeArquivo;

    @JoinColumn(name = "pautaFiscalizacaoItem_id")
    @ManyToOne(targetEntity = PautaFiscalizacaoItem.class)
    private PautaFiscalizacaoItem pautaFiscalizacaoItem;

    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public PautaFiscalizacaoItem getPautaFiscalizacaoItem() {
        return pautaFiscalizacaoItem;
    }

    public void setPautaFiscalizacaoItem(PautaFiscalizacaoItem pautaFiscalizacaoItem) {
        this.pautaFiscalizacaoItem = pautaFiscalizacaoItem;
    }
}
