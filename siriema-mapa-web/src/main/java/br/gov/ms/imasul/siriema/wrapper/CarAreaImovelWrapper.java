package br.gov.ms.imasul.siriema.wrapper;

public class CarAreaImovelWrapper {

    private Long id;

    private Integer cl;

    private Integer gr;

    private String geometry;

    private Double largura;

    private String wkt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

   public String getGeometry() {
        return geometry;
    }

    public void setGeometry(String geometry) {
        this.geometry = geometry;
    }

    public Double getLargura() {
        return largura;
    }

    public void setLargura(Double largura) {
        this.largura = largura;
    }

    public Integer getCl() {
        return cl;
    }

    public void setCl(Integer cl) {
        this.cl = cl;
    }

    public Integer getGr() {
        return gr;
    }

    public void setGr(Integer gr) {
        this.gr = gr;
    }

    public String getWkt() {
        return wkt;
    }

    public void setWkt(String wkt) {
        this.wkt = wkt;
    }
}
