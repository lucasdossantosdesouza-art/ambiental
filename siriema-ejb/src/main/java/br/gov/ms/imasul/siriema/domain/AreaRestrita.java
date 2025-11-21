package br.gov.ms.imasul.siriema.domain;

public class AreaRestrita  {

    private String wkt;


    private Integer projecao;

    public AreaRestrita(String wkt, Integer projecao) {
        this.wkt = wkt;
        this.projecao = projecao;
    }


    public String getWkt() {
        return wkt;
    }

    public void setWkt(String wkt) {
        this.wkt=wkt;
    }

    public Integer getProjecao() {
        return projecao;
    }

    public void setProjecao(Integer projecao) {
        this.projecao=projecao;
    }
}
