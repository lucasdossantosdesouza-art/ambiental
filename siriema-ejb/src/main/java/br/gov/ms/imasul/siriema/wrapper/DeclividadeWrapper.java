package br.gov.ms.imasul.siriema.wrapper;


import br.gov.ms.sgi.crud.entity.BaseWrapper;

import java.io.Serializable;

public class DeclividadeWrapper extends BaseWrapper implements Serializable {

    private Double areaDeclividade;
    private Double porcentagemDeclividade;
    private String graus;
    private Integer classe;
    private String porcentagem;

    public Double getAreaDeclividade() {
        return areaDeclividade;
    }

    public void setAreaDeclividade(Double areaDeclividade) {
        this.areaDeclividade = areaDeclividade;
    }

    public Double getPorcentagemDeclividade() {
        return porcentagemDeclividade;
    }

    public void setPorcentagemDeclividade(Double porcentagemDeclividade) {
        this.porcentagemDeclividade = porcentagemDeclividade;
    }

    public String getGraus() {
        return graus;
    }

    public void setGraus(String graus) {
        this.graus = graus;
    }

    public Integer getClasse() {
        return classe;
    }

    public void setClasse(Integer classe) {
        this.classe = classe;
    }

    public String getPorcentagem() {
        return porcentagem;
    }

    public void setPorcentagem(String porcentagem) {
        this.porcentagem = porcentagem;
    }
}
