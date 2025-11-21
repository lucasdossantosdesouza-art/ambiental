package br.gov.ms.imasul.siriema.entity;


import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "f_RelatorioQualihidroInteressado")
public class Interessado extends BaseEntity{

    @JoinColumn(name = "relatorioQualihidro_id")
    @ManyToOne(targetEntity = RelatorioQualihidro.class)
    private RelatorioQualihidro relatorioQualiHidro;

    @JoinColumn(name = "pessoa_id")
    @OneToOne(targetEntity = Pessoa.class)
    private Pessoa pessoa;

    public RelatorioQualihidro getRelatorioQualiHidro() {
        return relatorioQualiHidro;
    }

    public void setRelatorioQualiHidro(RelatorioQualihidro relatorioQualiHidro) {
        this.relatorioQualiHidro = relatorioQualiHidro;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }
}
