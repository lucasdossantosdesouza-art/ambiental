package br.gov.ms.imasul.siriema.domain;

import br.gov.ms.imasul.siriema.deserializer.GeometryDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.vividsolutions.jts.geom.Geometry;

import java.io.Serializable;


public class Municipio implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private Double outerId;

    private String geocodm;

    private String municipio;

    @JsonDeserialize(using = GeometryDeserializer.class)
    private Geometry geometry;

    private Double area;

    private String wkt;

    private Integer projecao;

    public Municipio(Integer id, Double outerId, String geocodm, String municipio,
                     Geometry geometry, String wkt, Integer projecao,Double area) {
        this.id = id;
        this.outerId = outerId;
        this.geocodm = geocodm;
        this.municipio = municipio;
        this.geometry = geometry;
        this.wkt = wkt;
        this.projecao = projecao;
        this.area = area;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getOuterId() {
        return outerId;
    }

    public void setOuterId(Double outerId) {
        this.outerId = outerId;
    }

    public String getGeocodm() {
        return geocodm;
    }

    public void setGeocodm(String geocodm) {
        this.geocodm = geocodm;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public Geometry getGeometry() {
        return geometry;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry = geometry;
    }

    public String getWkt() {
        return wkt;
    }

    public void setWkt(String wkt) {
        this.wkt = wkt;
    }

    public Integer getProjecao() {
        return projecao;
    }

    public void setProjecao(Integer projecao) {
        this.projecao = projecao;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }
}
