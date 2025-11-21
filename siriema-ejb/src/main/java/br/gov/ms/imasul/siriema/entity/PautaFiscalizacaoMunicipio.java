package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "f_PautaFiscalizacaoMunicipio")
public class PautaFiscalizacaoMunicipio extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @JoinColumn(name = "municipio_id")
    @ManyToOne(targetEntity = Municipio.class)
    private Municipio municipio;

    @JoinColumn(name = "pautaFiscalizacao_id")
    @ManyToOne(targetEntity = PautaFiscalizacao.class)
    private PautaFiscalizacao pautaFiscalizacao;

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public PautaFiscalizacao getPautaFiscalizacao() {
        return pautaFiscalizacao;
    }

    public void setPautaFiscalizacao(PautaFiscalizacao pautaFiscalizacao) {
        this.pautaFiscalizacao = pautaFiscalizacao;
    }
}
