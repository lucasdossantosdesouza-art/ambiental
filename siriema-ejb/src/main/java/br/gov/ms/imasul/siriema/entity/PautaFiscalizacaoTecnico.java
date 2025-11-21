package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "f_PautaFiscalizacaoTecnico")
public class PautaFiscalizacaoTecnico extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @JoinColumn(name = "tecnico_id")
    @ManyToOne(targetEntity = PessoaFisica.class)
    private PessoaFisica tecnico;

    @JoinColumn(name = "pautaFiscalizacao_id")
    @ManyToOne(targetEntity = PautaFiscalizacao.class)
    private PautaFiscalizacao pautaFiscalizacao;

    public PessoaFisica getTecnico() {
        return tecnico;
    }

    public void setTecnico(PessoaFisica tecnico) {
        this.tecnico = tecnico;
    }

    public PautaFiscalizacao getPautaFiscalizacao() {
        return pautaFiscalizacao;
    }

    public void setPautaFiscalizacao(PautaFiscalizacao pautaFiscalizacao) {
        this.pautaFiscalizacao = pautaFiscalizacao;
    }
}
