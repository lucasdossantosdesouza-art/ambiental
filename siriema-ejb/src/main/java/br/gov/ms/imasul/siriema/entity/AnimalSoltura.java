package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "f_AnimalSoltura")
@NamedQueries({
        @NamedQuery(name = "AnimalSoltura.findAll", query = "Select a1 From AnimalSoltura a1 Order By a1.id DESC"),
        @NamedQuery(name = "AnimalSoltura.findAllByTermoApreensaoParalisacao", query = "Select a1 From AnimalSoltura a1 Where a1.termoApreensaoParalisacao = :termoApreensaoParalisacao")
})
public class AnimalSoltura extends BaseEntity {

    private String descricao;

    @JoinColumn(name = "termoApreensaoParalisacao_id")
    @ManyToOne(targetEntity = TermoApreensaoParalisacao.class)
    private TermoApreensaoParalisacao termoApreensaoParalisacao;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public TermoApreensaoParalisacao getTermoApreensaoParalisacao() {
        return termoApreensaoParalisacao;
    }

    public void setTermoApreensaoParalisacao(TermoApreensaoParalisacao termoApreensaoParalisacao) {
        this.termoApreensaoParalisacao = termoApreensaoParalisacao;
    }
}
