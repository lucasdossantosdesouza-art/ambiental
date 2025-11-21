package br.gov.ms.imasul.siriema.domain;


import br.gov.ms.imasul.siriema.deserializer.GeometryDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.vividsolutions.jts.geom.Geometry;

import java.io.Serializable;


public class Aquifero implements Serializable{

    private static final long serialVersionUID = 1L;


    private Integer id;

    private String nome;

    private Integer corpodagua;

    private Integer projecao;

    @JsonDeserialize(using = GeometryDeserializer.class)
    private Geometry geometry;

    private String wkt;

    public Aquifero() {
    }

    public Aquifero(Integer id, String nome, Integer corpodagua, Integer projecao, Geometry geometry, String wkt) {
        this.id = id;
        this.nome = nome;
        this.corpodagua = corpodagua;
        this.projecao = projecao;
        this.geometry = geometry;
        this.wkt = wkt;

    }
    public Aquifero(Integer id, String nome, Integer corpodagua, Integer projecao, Geometry geometry) {
        this.id = id;
        this.nome = nome;
        this.corpodagua = corpodagua;
        this.projecao = projecao;
        this.geometry = geometry;

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getCorpodagua() {
        return corpodagua;
    }

    public void setCorpodagua(Integer corpodagua) {
        this.corpodagua = corpodagua;
    }
    public Integer getProjecao() {
        return projecao;
    }

    public void setProjecao(Integer projecao) {
        this.projecao = projecao;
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


}
