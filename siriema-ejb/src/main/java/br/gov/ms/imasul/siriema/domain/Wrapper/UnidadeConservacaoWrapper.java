package br.gov.ms.imasul.siriema.domain.Wrapper;

import br.gov.ms.imasul.siriema.domain.DominioUnidadeConservacao;
import br.gov.ms.imasul.siriema.domain.GrupoUnidadeConservacao;

import java.io.Serializable;

public class UnidadeConservacaoWrapper implements Serializable {

    private String nome;

    private String descricao;

    private DominioUnidadeConservacao dominioUnidadeConservacao;

    private GrupoUnidadeConservacao grupoUnidadeConservacao;

    private String geom;


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public DominioUnidadeConservacao getDominioUnidadeConservacao() {
        return dominioUnidadeConservacao;
    }

    public void setDominioUnidadeConservacao(DominioUnidadeConservacao dominioUnidadeConservacao) {
        this.dominioUnidadeConservacao = dominioUnidadeConservacao;
    }

    public GrupoUnidadeConservacao getGrupoUnidadeConservacao() {
        return grupoUnidadeConservacao;
    }

    public void setGrupoUnidadeConservacao(GrupoUnidadeConservacao grupoUnidadeConservacao) {
        this.grupoUnidadeConservacao = grupoUnidadeConservacao;
    }

    public String getGeom() {
        return geom;
    }

    public void setGeom(String geom) {
        this.geom = geom;
    }
}
