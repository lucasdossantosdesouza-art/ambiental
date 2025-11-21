package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "f_TermoApreensaoTecnico")
public class TermoApreensaoTecnico extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @JoinColumn(name = "tecnico_id")
    @ManyToOne(targetEntity = PessoaFisica.class)
    private PessoaFisica tecnico;

    @JoinColumn(name = "termoApreensaoParalisacao_id")
    @ManyToOne(targetEntity = TermoApreensaoParalisacao.class)
    private TermoApreensaoParalisacao termoApreensaoParalisacao;

    public PessoaFisica getTecnico() {
        return tecnico;
    }

    public void setTecnico(PessoaFisica tecnico) {
        this.tecnico = tecnico;
    }

    public TermoApreensaoParalisacao getTermoApreensaoParalisacao() {
        return termoApreensaoParalisacao;
    }

    public void setTermoApreensaoParalisacao(TermoApreensaoParalisacao termoApreensaoParalisacao) {
        this.termoApreensaoParalisacao = termoApreensaoParalisacao;
    }
}
