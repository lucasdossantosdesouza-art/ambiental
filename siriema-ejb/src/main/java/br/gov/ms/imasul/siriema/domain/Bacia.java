package br.gov.ms.imasul.siriema.domain;

import br.gov.ms.imasul.siriema.deserializer.GeometryDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.vividsolutions.jts.geom.Geometry;

import java.io.Serializable;


public class Bacia implements Serializable {


    private Integer id;


    private Integer idBacia;


    private Boolean ativo;

    @JsonDeserialize(using = GeometryDeserializer.class)
    private Geometry geometry;

    private Integer projecao;

    private String wkt;


    public Bacia(Integer gid, Integer idBacia, Boolean ativo, Geometry geometry, Integer projecao, String wkt) {
        this.id = gid;
        this.idBacia = idBacia;
        this.ativo = ativo;
        this.geometry = geometry;
        this.projecao = projecao;
        this.wkt = wkt;
    }

    public Bacia() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdBacia() {
        return idBacia;
    }

    public void setIdBacia(Integer idBacia) {
        this.idBacia=idBacia;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo=ativo;
    }

    public Geometry getGeometry() {
        return geometry;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry=geometry;
    }

    public Integer getProjecao() {
        return projecao;
    }

    public void setProjecao(Integer projecao) {
        this.projecao = projecao;
    }

    public String getWkt() {
        return wkt;
    }

    public void setWkt(String wkt) {
        this.wkt = wkt;
    }
}
