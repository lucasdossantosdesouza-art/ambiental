/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.gov.ms.imasul.siriema.domain;

import br.gov.ms.imasul.siriema.deserializer.GeometryDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.vividsolutions.jts.geom.Geometry;

import java.io.Serializable;


public class CarAreaImovelRecomposicao implements Serializable {

    private static final long serialVersionUID = 1L;


    private Long id;


    private Integer car;


    private Long area;


    private Integer app;

    @JsonDeserialize(using = GeometryDeserializer.class)
    private Geometry geometry;


    private String tipo;


    private String wkt;


    private Integer projecao;

    public CarAreaImovelRecomposicao() {

    }

    public CarAreaImovelRecomposicao(Integer car, Long area, Integer app, Geometry geometry, String tipo) {
        this.car=car;
        this.area=area;
        this.app=app;
        this.geometry=geometry;
        this.tipo=tipo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id=id;
    }

    public Integer getCar() {
        return car;
    }

    public void setCar(Integer car) {
        this.car=car;
    }

    public Long getArea() {
        return area;
    }

    public void setArea(Long area) {
        this.area=area;
    }

    public Integer getApp() {
        return app;
    }

    public void setApp(Integer app) {
        this.app=app;
    }

    public Geometry getGeometry() {
        return geometry;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry=geometry;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo=tipo;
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
