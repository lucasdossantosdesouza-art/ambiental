package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "f_TermoAssinaturaFiscal")
public class TermoAssinaturaFiscal extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @JoinColumn(name = "assinaturaFiscal_id")
    @ManyToOne(targetEntity = AssinaturaFiscal.class, cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
    private AssinaturaFiscal assinaturaFiscal;

    @JoinColumn(name = "termoApreensaoParalisacao_id")
    @ManyToOne(targetEntity = TermoApreensaoParalisacao.class)
    private TermoApreensaoParalisacao termoApreensaoParalisacao;

    public TermoAssinaturaFiscal() {
    }

    public TermoAssinaturaFiscal(AssinaturaFiscal assinaturaFiscal, TermoApreensaoParalisacao termoApreensaoParalisacao) {
        this.assinaturaFiscal = assinaturaFiscal;
        this.termoApreensaoParalisacao = termoApreensaoParalisacao;
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public AssinaturaFiscal getAssinaturaFiscal() {
        return assinaturaFiscal;
    }

    public void setAssinaturaFiscal(AssinaturaFiscal assinaturaFiscal) {
        this.assinaturaFiscal = assinaturaFiscal;
    }

    public TermoApreensaoParalisacao getTermoApreensaoParalisacao() {
        return termoApreensaoParalisacao;
    }

    public void setTermoApreensaoParalisacao(TermoApreensaoParalisacao termoApreensaoParalisacao) {
        this.termoApreensaoParalisacao = termoApreensaoParalisacao;
    }
}
