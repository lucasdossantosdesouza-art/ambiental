package br.gov.ms.imasul.siriema.domain;

import br.gov.ms.imasul.siriema.deserializer.GeometryDeserializer;
import br.gov.ms.imasul.siriema.serializer.GeometrySerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.vividsolutions.jts.geom.Geometry;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;


public class CarAreaImovelTcrae {


    private Integer id;

    private Integer car;

    @JsonDeserialize(using = GeometryDeserializer.class)
    private Geometry geometry;

    private boolean ativo;

    private String numerotcrae;

    private Integer classe;


    private String wkt;


    private Integer projecao;

    private Integer tcraeId;

    public CarAreaImovelTcrae(Integer id, Integer car, Geometry geometry, boolean ativo, String numerotcrae, Integer classe, String wkt, Integer projecao, Integer tcraeId) {
        this.id = id;
        this.car = car;
        this.geometry = geometry;
        this.ativo = ativo;
        this.numerotcrae = numerotcrae;
        this.classe = classe;
        this.wkt = wkt;
        this.projecao = projecao;
        this.tcraeId = tcraeId;
    }

    public CarAreaImovelTcrae() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id=id;
    }

    public Integer getCar() {
        return car;
    }

    public void setCar(Integer car) {
        this.car=car;
    }

    public Geometry getGeometry() {
        return geometry;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry=geometry;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo=ativo;
    }

    public String getNumerotcrae() {
        return numerotcrae;
    }

    public void setNumerotcrae(String numerotcrae) {
        this.numerotcrae=numerotcrae;
    }

    public Integer getClasse() {
        return classe;
    }

    public void setClasse(Integer classe) {
        this.classe=classe;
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

    public Integer getTcraeId() {
        return tcraeId;
    }

    public void setTcraeId(Integer tcraeId) {
        this.tcraeId = tcraeId;
    }
}
