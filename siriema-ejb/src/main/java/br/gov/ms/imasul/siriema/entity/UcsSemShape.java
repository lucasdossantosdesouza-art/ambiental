package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

/**
 * Entidade que representa uma Unidade de Conservação Sem Shape
 */
@Entity
@NamedQueries({
    @NamedQuery(name = "UcsSemShape.findAllInMunicipio",
        query = " SELECT ucs FROM UcsSemShape ucs JOIN ucs.municipio muni WHERE muni.codigoIBGE = :codigoIBGE")
})
@Table(name = "ucs_sem_shape")
public class UcsSemShape extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String nome;

    private String decreto;

    @ManyToOne
    @JoinColumn(name = "pkmunicipio")
    private Municipio municipio;

    public UcsSemShape() {
    }

    public UcsSemShape(String nome, String decreto, Municipio municipio) {
        this.nome = nome;
        this.decreto = decreto;
        this.municipio = municipio;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDecreto() {
        return decreto;
    }

    public void setDecreto(String decreto) {
        this.decreto = decreto;
    }

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }
}