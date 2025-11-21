package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "f_AssinaturaFiscal")
public class AssinaturaFiscal extends BaseEntity {

    private String arquivo;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "tipoAssinaturaFiscal_id")
    private TipoAssinaturaFiscal tipoAssinaturaFiscal;

    @JoinColumn(name = "responsavel_id")
    @ManyToOne(targetEntity = PessoaFisica.class)
    private Pessoa responsavel;

    public AssinaturaFiscal() {
    }

    public AssinaturaFiscal(String arquivo, TipoAssinaturaFiscal tipoAssinaturaFiscal, Pessoa responsavel) {
        this.arquivo = arquivo;
        this.tipoAssinaturaFiscal = tipoAssinaturaFiscal;
        this.responsavel = responsavel;
    }

    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public TipoAssinaturaFiscal getTipoAssinaturaFiscal() {
        return tipoAssinaturaFiscal;
    }

    public void setTipoAssinaturaFiscal(TipoAssinaturaFiscal tipoAssinaturaFiscal) {
        this.tipoAssinaturaFiscal = tipoAssinaturaFiscal;
    }

    public Pessoa getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Pessoa responsavel) {
        this.responsavel = responsavel;
    }
}
